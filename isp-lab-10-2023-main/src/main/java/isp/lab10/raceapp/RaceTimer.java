package isp.lab10.raceapp;

class RaceTimer extends Thread {
    private volatile boolean running = true;
    private long timeElapsed=0;

    public void run(){
        while(running){
            try{
                Thread.sleep(10);
                timeElapsed += 10;
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }

    public void stopTimer(){
        running = false;
    }
    public long getTimeElapsed(){
        return timeElapsed;
    }
}
