package engine;

public class EngineHolder {

    public static CommandChainEngine engine;

    static {

        try {

            engine = new CommandChainEngine();

            Thread t =
                    new Thread(engine::start);

            t.start();

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }
}