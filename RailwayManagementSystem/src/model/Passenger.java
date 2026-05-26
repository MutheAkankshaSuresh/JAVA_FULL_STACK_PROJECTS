package model;

public class Passenger {
    private int passengerId;
    private String passengerName;
    private int age;
    private int trainId;

    public Passenger(int passengerId, String passengerName, int age, int trainId) {
        this.passengerId = passengerId;
        this.passengerName = passengerName;
        this.age = age;
        this.trainId = trainId;
    }

    public int getPassengerId() { return passengerId; }
    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    public int getTrainId() { return trainId; }
}
