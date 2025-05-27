package isp.lab11;
import java.util.HashMap;
import java.util.Map;

public class ATC {
    private final Map<String, DummyAircraft> aircrafts = new HashMap<>();


    public void addAircraft(String id){
        DummyAircraft da=new DummyAircraft(id);
        aircrafts.put(id, da);
        System.out.println("Aircraft with id " + id + " added");
    }

    public void sendCommand(String id, AtcCommand command){
        DummyAircraft da=aircrafts.get(id);
        if(da==null){
            System.out.println("Aircraft with id " + id + " not found");
            return;
        }
        System.out.println("Aircraft with id " + id + " received command " + command);
        switch(command.command.toLowerCase()){
            case "take off":
                da.start();
                break;
                case "land":
                    da.land();
                    break;
                    default:
                        System.out.println("Unknown command " + command.command);
        }
    }

    public void showAircrafts(){
        System.out.println("Registred Aircrafts:");
        for(String id:aircrafts.keySet()){
            System.out.println(id);
        }
    }
}

class AtcCommand {
    String command;

    public AtcCommand(String command) {
        this.command = command;
    }

    @Override
    public String toString() {
        return "AtcCommand{" +
                "command='" + command + '\'' +
                '}';
    }
}
