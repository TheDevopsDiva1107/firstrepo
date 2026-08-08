package model;
import java.util.*;
import model.TypeOfStep;
import model.StepState;
public class State {
    private String stepId;
    private  TypeOfStep stepType;
    private  StepState stepState;
    private String applicationName;
    private String stepDescripition;
    private String actionTeam;
    private String actionOwner;
    private String remedyQueue;
    private String plannedStartDateAndTime;
    private String plannedEndDateAndTime;
    private int plannedDuration;
    private String actualStartDateAndTime;
    private String actualEndDateAndTime;
    private int  actualDuration;
    private List<String> messageStack;
    private Boolean ackRecived=false;
    private Boolean configurationRecived=false;
    private Boolean failureRecived=false;
    private String remarks;
    
    public String getStepId() {
        return stepId;
    }

    public void setStepId(String stepId) {
        this.stepId = stepId;
    }

    public TypeOfStep getStepType() {
        return stepType;
    }

    public void setStepType(TypeOfStep stepType) {
        this.stepType = stepType;
    }

    public StepState getStepState() {
        return stepState;
    }

    public void setStepState(StepState stepState) {
        this.stepState = stepState;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public String getStepDescripition() {
        return stepDescripition;
    }

    public void setStepDescripition(String stepDescripition) {
        this.stepDescripition = stepDescripition;
    }

    public String getActionTeam() {
        return actionTeam;
    }

    public void setActionTeam(String actionTeam) {
        this.actionTeam = actionTeam;
    }

    public String getActionOwner() {
        return actionOwner;
    }

    public void setActionOwner(String actionOwner) {
        this.actionOwner = actionOwner;
    }

    public String getRemedyQueue() {
        return remedyQueue;
    }

    public void setRemedyQueue(String remedyQueue) {
        this.remedyQueue = remedyQueue;
    }

    public String getPlannedStartDateAndTime() {
        return plannedStartDateAndTime;
    }

    public void setPlannedStartDateAndTime(String plannedStartDateAndTime) {
        this.plannedStartDateAndTime = plannedStartDateAndTime;
    }

    public String getPlannedEndDateAndTime() {
        return plannedEndDateAndTime;
    }

    public void setPlannedEndDateAndTime(String plannedEndDateAndTime) {
        this.plannedEndDateAndTime = plannedEndDateAndTime;
    }

    public int getPlannedDuration() {
        return plannedDuration;
    }

    public void setPlannedDuration(int plannedDuration) {
        this.plannedDuration = plannedDuration;
    }

    public String getActualStartDateAndTime() {
        return actualStartDateAndTime;
    }

    public void setActualStartDateAndTime(String actualStartDateAndTime) {
        this.actualStartDateAndTime = actualStartDateAndTime;
    }

    public String getActualEndDateAndTime() {
        return actualEndDateAndTime;
    }

    public void setActualEndDateAndTime(String actualEndDateAndTime) {
        this.actualEndDateAndTime = actualEndDateAndTime;
    }

    public int getActualDuration() {
        return actualDuration;
    }

    public void setActualDuration(int actualDuration) {
        this.actualDuration = actualDuration;
    }

    public List<String> getMessageStack() {
        return messageStack;
    }

    public void setMessageStack(List<String> messageStack) {
        this.messageStack = messageStack;
    }

    public Boolean getAckRecived() {
        return ackRecived;
    }

    public void setAckRecived(Boolean ackRecived) {
        this.ackRecived = ackRecived;
    }

    public Boolean getConfigurationRecived() {
        return configurationRecived;
    }

    public void setConfigurationRecived(Boolean configurationRecived) {
        this.configurationRecived = configurationRecived;
    }

    public Boolean getFailureRecived() {
        return failureRecived;
    }

    public void setFailureRecived(Boolean failureRecived) {
        this.failureRecived = failureRecived;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public State()
    {

    }

 
     public State(String stepId, String applicationName, String  stepDescripition, String actionTeam, String actionOwner, 
        String remedyQueue, String   plannedStartDateAndTime, String plannedEndDateAndTime, int  plannedDuration ,
        String   actualStartDateAndTime, String actualEndDateAndTime, int  actualDuration ){
        this.stepId=stepId;
        this.stepType =  TypeOfStep.MIDDLE;
        this.stepState = StepState.PENDING;
        this.applicationName = applicationName;
        this.stepDescripition = stepDescripition;
        this.actionTeam = actionTeam;
        this.actionOwner = actionOwner;
        this.actualStartDateAndTime = actualStartDateAndTime;
        this.actualEndDateAndTime = actualEndDateAndTime;
        this.actualDuration = actualDuration;
        this.plannedStartDateAndTime = plannedStartDateAndTime;
        this.plannedEndDateAndTime = plannedEndDateAndTime;
        this.plannedDuration = plannedDuration;
        this.remedyQueue = remedyQueue; 
    }

    public int movetoannounce(){ 
        this.stepState = stepState.ANNOUNCED;
        return 1;
    }

    public int movetoWaitingAck()
    {
        this.stepState = stepState.WAITING_ACK;
        return 1;
    }

    public int movetowaitingconfirmation()
    {
        this.stepState = stepState.WAITING_CONFIRMATION;
        return 1;
    }
    public int movetocompleted(){
        this.stepState = stepState.COMPLETED;
        return 1;
    }
    public int movetoFailed()
    {
        this.stepState = stepState.FAILED;
        return 1;
    }
    public int movetoEscallated()
    {
        this.stepState = stepState.EASCALATED;
        return 1;
    }
    public int movetoBlocked()
    {
        this.stepState = stepState.BLOCKED;
        return 1;
    }
    public int movetCancelled()
    {
        this.stepState = stepState.CANCELLED;
        return 1;
    }


}
