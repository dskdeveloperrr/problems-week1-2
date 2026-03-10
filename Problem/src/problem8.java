import java.util.*;

class ParkingSpot {
    String plate;
    long entryTime;

    ParkingSpot(String plate) {
        this.plate = plate;
        this.entryTime = System.currentTimeMillis();
    }
}

public class problem8 {

    static final int SIZE = 500;
    static ParkingSpot[] table = new ParkingSpot[SIZE];

    static int hash(String plate) {
        return Math.abs(plate.hashCode()) % SIZE;
    }

    static void parkVehicle(String plate) {

        int index = hash(plate);
        int probes = 0;

        while (table[index] != null) {
            index = (index + 1) % SIZE;
            probes++;
        }

        table[index] = new ParkingSpot(plate);

        System.out.println("Assigned spot #" + index + " (" + probes + " probes)");
    }

    static void exitVehicle(String plate) {

        for (int i = 0; i < SIZE; i++) {

            if (table[i] != null && table[i].plate.equals(plate)) {

                long duration = System.currentTimeMillis() - table[i].entryTime;
                table[i] = null;

                System.out.println("Spot #" + i + " freed. Duration(ms): " + duration);
                return;
            }
        }

        System.out.println("Vehicle not found");
    }

    public static void main(String[] args) {

        parkVehicle("ABC1234");
        parkVehicle("XYZ9999");

        exitVehicle("ABC1234");
    }
}