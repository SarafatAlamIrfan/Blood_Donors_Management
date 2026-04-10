package com.yourname.blooddonors; // KEEP YOUR PACKAGE NAME!

public class Donor {
    private String name;
    private String bloodGroup;
    private String phone;
    private String address;

    // Constructor (How we create a new donor object)
    public Donor(String name, String bloodGroup, String phone, String address) {
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.address = address;
    }

    // Getters (How we read the data)
    public String getName() { return name; }
    public String getBloodGroup() { return bloodGroup; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
}