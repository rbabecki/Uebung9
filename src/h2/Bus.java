package h2;

import java.util.ArrayList;

public class Bus {
    ArrayList<Passenger> passengers = new ArrayList<Passenger>();

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    private void exitBus() {
        for (int i = 0; i < passengers.size(); i++) {
            Passenger a = passengers.get(i);
            if (a.visited == a.planned){
                passengers.remove(a);
                i--;
            }
        }
    }
    public void nextStop(Passenger[] boarding){
        for (int i = 0; i < passengers.size(); i++) {
            Passenger a = passengers.get(i);
            a.visited++;
        }
        exitBus();
        for  (int i = 0; i < boarding.length; i++) {
            passengers.add(boarding[i]);
        }
    }
    public void nextStop(){
        for (int i = 0; i < passengers.size(); i++) {
            Passenger a = passengers.get(i);
            a.visited++;
        }
        exitBus();
    }
    public ArrayList<Passenger> findPassengersWithoutTickets(){
        ArrayList<Passenger> removedPassengers = new ArrayList<Passenger>();
        for (int i = 0; i < passengers.size(); i++) {
            Passenger a = passengers.get(i);
            if (a.ticket == false){
                removedPassengers.add(a);
                passengers.remove(a);
                i--;
            }
        }
        return removedPassengers;
    }
    public void transferPassengers(Bus otherBus, String[] passengerNames){
        for (int i = 0; i < passengerNames.length; i++) {
            for (int j = 0; j < passengers.size(); j++) {
                Passenger a = passengers.get(j);
                if (passengerNames[i].equals(a.name)) {
                    otherBus.passengers.add(a);
                    passengers.remove(a);
                    j--;
                }
            }
        }
    }
}