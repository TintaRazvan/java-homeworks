package isp.lab11;

import java.util.UUID;

public class DummyAircraft implements Runnable{

    private final String id;
    String lock = UUID.randomUUID().toString();
    private int k = 0;
    private boolean isStarted = false;

    public DummyAircraft(String id) {
        this.id = id;
        System.out.println("Aircraft "+id+" is created. Ready to take off.");
    }

    public synchronized void start(){
        if(isStarted){
            isStarted = false;
            new Thread(this).start();
        }else{
            System.out.println("Aircraft "+id+" is already started.");
        }
    }

    public void run(){

        while(k<20){
            System.out.println("Aircraft "+id+" is flying");
            k++;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(k==15){
                System.out.println("Aircraft "+id+" is flying");
                synchronized (this){
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }//.while
        System.out.println("Aircraft "+id+" is landing.");
    }

    public void land(){
        synchronized (lock){
            lock.notify();
        }
    }

    public static void main(String[] args) {
        DummyAircraft da = new DummyAircraft("1");
        //da.start();
        Thread t  = new Thread(da);
        t.start();
    }
}
