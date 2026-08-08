package model;
public enum StepState {
     PENDING,
     ANNOUNCED,
     WAITING_ACK,
     WAITING_CONFIRMATION,
     FAILED,
     COMPLETED,
     EASCALATED,
     BLOCKED,
     CANCELLED
}