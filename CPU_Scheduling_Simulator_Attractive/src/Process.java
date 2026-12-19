public class Process {
    private final String id;
    private final int arrivalTime, burstTime, priority;
    private int remainingTime, completionTime, waitingTime, turnaroundTime;
    public Process(String id,int arrivalTime,int burstTime,int priority){
        if(id==null||id.isBlank()||arrivalTime<0||burstTime<=0) throw new IllegalArgumentException("Invalid process details.");
        this.id=id;this.arrivalTime=arrivalTime;this.burstTime=burstTime;this.priority=priority;this.remainingTime=burstTime;
    }
    public String getId(){return id;} public int getArrivalTime(){return arrivalTime;}
    public int getBurstTime(){return burstTime;} public int getPriority(){return priority;}
    public int getRemainingTime(){return remainingTime;} public void setRemainingTime(int v){remainingTime=v;}
    public void finish(int t){completionTime=t;turnaroundTime=t-arrivalTime;waitingTime=turnaroundTime-burstTime;}
    public int getCompletionTime(){return completionTime;} public int getWaitingTime(){return waitingTime;}
    public int getTurnaroundTime(){return turnaroundTime;}
}