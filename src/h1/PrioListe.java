package h1;

import java.util.ArrayList;

public class PrioListe {
    ArrayList<Patient> myList;
    public PrioListe() {
        myList = new ArrayList<Patient>();
    }
    public void addPatient(Patient p) {
        if (myList.isEmpty()) {
            myList.add (p);
            return;
        }
        else {
            for  (int i = 0; i < myList.size(); i++) {
                Patient a = myList.get(i);
                if (a.getPrio() > p.getPrio()) {
                    myList.add(i, p);
                    return;
                }
            }
        }
        myList.add (p);
        }
    public Patient getNextPatient() {
        if (myList.isEmpty()) {
            return null;
        }
        Patient d = myList.get(0);
        myList.remove(0);
        return d;
    }
    public int getPosition(Patient p){
        if (!myList.contains(p)) {
            return -1;
        }
        return myList.indexOf(p);
    }
}