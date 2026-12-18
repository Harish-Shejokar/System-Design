package Simple_ParkingLot;




class CarParking {
    int parkingNumber;
    boolean isParked = false;
    String vehicleNumber = "";

    public CarParking() {
    }

    public CarParking(boolean isParked, String vehicleNumber,int parkingNumber) {
        this.isParked = isParked;
        this.vehicleNumber = vehicleNumber;
        this.parkingNumber = parkingNumber;
    }

}


// class ParkingSpot {


// }


class ParkingLot {
    private int totalParkingSpots;
    CarParking[] parkingSpots;
    
    public ParkingLot(int totalParkingSpots) {

        this.totalParkingSpots = totalParkingSpots;
        parkingSpots = new CarParking[totalParkingSpots];

        //created a parkingLot
        for (int i = 0; i < totalParkingSpots; i++) {
            parkingSpots[i] = new CarParking(false, "", i + 1);
        }
    }

    public int searchEmptyParkingSpot() {

        for (int i = 0; i < totalParkingSpots; i++) {
            if (parkingSpots[i].isParked == false) {
                return i;
            }
        }

        return -1;
    }

    public void parkCar(String carNumber) {
        int parkingSpotNumber = searchEmptyParkingSpot();

        if (parkingSpotNumber == -1) {
            System.out.println("Pakring is Full...");
            return;
        }

        parkingSpots[parkingSpotNumber].isParked = true;
        parkingSpots[parkingSpotNumber].vehicleNumber = carNumber;
    }
    
    public int removeCar(String carNumber) {

        for (int i = 0; i < totalParkingSpots; i++) {
            if ( carNumber.equals(parkingSpots[i].vehicleNumber) ) {
                parkingSpots[i].isParked = false;
                parkingSpots[i].vehicleNumber = "";
                return i;
            }
        }

        throw new Error("Enter valid Car Number");
    }
    
    public void displayAllSpots() {
        for (int i = 0; i < totalParkingSpots; i++) {
            CarParking currSpot = parkingSpots[i];
            System.out.println("Parking No. - " + currSpot.parkingNumber + "--" + currSpot.isParked + "--" + currSpot.vehicleNumber + "--" );
        }
    }
    

}


public class Main {
    ParkingLot xyz = new ParkingLot(10);
    

}
