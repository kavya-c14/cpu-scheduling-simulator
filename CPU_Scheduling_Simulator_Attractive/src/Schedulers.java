import java.util.*;
abstract class BaseScheduler implements Scheduler {
 protected List<Process> copy(List<Process> in){List<Process> o=new ArrayList<>();for(Process p:in)o.add(new Process(p.getId(),p.getArrivalTime(),p.getBurstTime(),p.getPriority()));return o;}
 protected void add(List<ScheduleResult.Segment> l,String id,int s,int e){if(e>s)l.add(new ScheduleResult.Segment(id,s,e));}
}
class FCFSScheduler extends BaseScheduler {
 public ScheduleResult schedule(List<Process> in,int q){List<Process> p=copy(in);p.sort(Comparator.comparingInt(Process::getArrivalTime));List<ScheduleResult.Segment> l=new ArrayList<>();int t=0;
 for(Process x:p){int s=Math.max(t,x.getArrivalTime());t=s+x.getBurstTime();add(l,x.getId(),s,t);x.finish(t);}return new ScheduleResult(p,l);}
}
class SJFScheduler extends BaseScheduler {
 public ScheduleResult schedule(List<Process> in,int q){List<Process> p=copy(in),d=new ArrayList<>();List<ScheduleResult.Segment> l=new ArrayList<>();int t=0;
 while(d.size()<p.size()){Process b=null;for(Process x:p)if(!d.contains(x)&&x.getArrivalTime()<=t&&(b==null||x.getBurstTime()<b.getBurstTime()))b=x;
 if(b==null){t++;continue;}int s=t;t+=b.getBurstTime();add(l,b.getId(),s,t);b.finish(t);d.add(b);}return new ScheduleResult(p,l);}
}
class PriorityScheduler extends BaseScheduler {
 public ScheduleResult schedule(List<Process> in,int q){List<Process> p=copy(in),d=new ArrayList<>();List<ScheduleResult.Segment> l=new ArrayList<>();int t=0;
 while(d.size()<p.size()){Process b=null;for(Process x:p)if(!d.contains(x)&&x.getArrivalTime()<=t&&(b==null||x.getPriority()<b.getPriority()))b=x;
 if(b==null){t++;continue;}int s=t;t+=b.getBurstTime();add(l,b.getId(),s,t);b.finish(t);d.add(b);}return new ScheduleResult(p,l);}
}
class RoundRobinScheduler extends BaseScheduler {
 public ScheduleResult schedule(List<Process> in,int q){if(q<=0)throw new IllegalArgumentException("Quantum must be greater than zero.");List<Process> p=copy(in);p.sort(Comparator.comparingInt(Process::getArrivalTime));
 List<ScheduleResult.Segment> l=new ArrayList<>();Queue<Process> r=new ArrayDeque<>();int t=0,n=0,done=0;
 while(done<p.size()){while(n<p.size()&&p.get(n).getArrivalTime()<=t)r.add(p.get(n++));if(r.isEmpty()){t=p.get(n).getArrivalTime();continue;}
 Process x=r.remove();int s=t,run=Math.min(q,x.getRemainingTime());t+=run;x.setRemainingTime(x.getRemainingTime()-run);add(l,x.getId(),s,t);
 while(n<p.size()&&p.get(n).getArrivalTime()<=t)r.add(p.get(n++));if(x.getRemainingTime()>0)r.add(x);else{x.finish(t);done++;}}
 return new ScheduleResult(p,l);}
}