package isp.lab7.safehome;

public class Door {
    private DoorStatus status;

    public DoorStatus getStatus() {
        return status;
    }
    public void setStatus(DoorStatus status) {
        this.status = status;
    }
    public void lockDoor(){
        this.status=DoorStatus.CLOSE;
    }
    public void unlockDoor(){
        this.status=DoorStatus.OPEN;
    }
    public void toggleDoor(){
        if(status == DoorStatus.OPEN){
            lockDoor();
        }
        else{
            unlockDoor();
        }
    }
}
