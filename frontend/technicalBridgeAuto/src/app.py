import asyncio
import requests

from azure.identity import ManagedIdentityCredential
from microsoft_teams.api import MessageActivity, TypingActivityInput
from microsoft_teams.apps import ActivityContext, App
from config import Config

config = Config()

JAVA_BASE_URL = "http://localhost:9999"


def create_token_factory():
    def get_token(scopes, tenant_id=None):
        credential = ManagedIdentityCredential(client_id=config.APP_ID)

        if isinstance(scopes, str):
            scopes_list = [scopes]
        else:
            scopes_list = scopes

        token = credential.get_token(*scopes_list)
        return token.token

    return get_token


app = App(
    token=create_token_factory()
    if config.APP_TYPE == "UserAssignedMsi"
    else None
)


@app.on_message
async def handle_message(ctx: ActivityContext[MessageActivity]):

    await ctx.reply(TypingActivityInput())

    try:

        user_message = ctx.activity.text.strip()

        #
        # Start workflow
        #
        if user_message.lower() == "start":

            response = requests.get(
                f"{JAVA_BASE_URL}/start",
                timeout=10
            )

            await ctx.send(response.text)
            return

        #
        # Continue workflow
        #
        response = requests.post(
            f"{JAVA_BASE_URL}/message",
            data=user_message,
            timeout=10
        )

        ack_message = response.text

        #
        # Fetch next workflow step
        #

        next_step_response = requests.get(
            f"{JAVA_BASE_URL}/start",
            timeout=10
        )

        next_step = next_step_response.text

        final_message = (
            ack_message
            + "\n\n"
            + next_step
        )

        await ctx.send(final_message)
        

    except Exception as ex:

        await ctx.send(
            f"Workflow Engine Error: {str(ex)}"
        )

"""
    
@app.on_message
async def handle_message(ctx: ActivityContext[MessageActivity]):

    await ctx.reply(TypingActivityInput())

    try:

        user_message = ctx.activity.text.strip()

        #
        # Start workflow
        #
        if user_message.lower() == "start":

            response = requests.get(
                f"{JAVA_BASE_URL}/start",
                timeout=30
            )

            await ctx.send(response.text)
            return

        #
        # Continue workflow
        #
        response = requests.post(
            f"{JAVA_BASE_URL}/message",
            data=user_message,
            timeout=30
        )

        await ctx.send(response.text)

    except Exception as ex:

        await ctx.send(
            f"Workflow Engine Error: {str(ex)}"
        )
"""
if __name__ == "__main__":
    asyncio.run(app.start())