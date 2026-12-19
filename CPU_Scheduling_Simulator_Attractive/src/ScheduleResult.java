import java.util.List;
public class ScheduleResult {
    public static class Segment { public final String process; public final int start,end;
        public Segment(String p,int s,int e){process=p;start=s;end=e;} }
    public final List<Process> processes; public final List<Segment> timeline;
    public ScheduleResult(List<Process> p,List<Segment> t){processes=p;timeline=t;}
}