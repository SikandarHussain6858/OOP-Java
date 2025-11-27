package lab5;

class StopWatch{
    private long starttime;
    private long endtime;

    public  StopWatch() {
        this.starttime=System.currentTimeMillis();
    }

    public void start(){
        this.starttime = System.currentTimeMillis();
    }
    public void stop(){
        this.endtime = System.currentTimeMillis();
    }

    public long getstarttime(){
        return starttime;
    }
    public long getendtime(){
        return endtime;
    }
    public long gettimeelapsed(){
        return endtime-starttime;
    }
}
public class task5{
    public static void main(String[] args) {
        StopWatch stopwatch = new StopWatch();
        System.out.println("stopwatch time started....");
        try {
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        stopwatch.stop();
        System.out.println("Stop watch stopped ");
        System.out.println("Elapsed time :"+stopwatch.gettimeelapsed()+"milleseconds");
    }
}