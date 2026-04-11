package com.project.blooddonors; // Keep your correct package name!

public class Donor {
    public String name, username, bloodGroup, phone, address, password;

    // 1. CRITICAL: Firebase requires an empty constructor to read/write data!
    public Donor() {
    }

    // 2. The 6-piece constructor (Used by your Signup Screen)
    public Donor(String name, String username, String bloodGroup, String phone, String address, String password) {
        this.name = name;
        this.username = username;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.address = address;
        this.password = password;
    }

    // 3. NEW: The 4-piece constructor (Used by your Dashboard Screen)
    public Donor(String name, String bloodGroup, String phone, String address) {
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.address = address;
    }

    // GETTERS: Required for your Search Bar to filter through the list
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getBloodGroup() { return bloodGroup; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getPassword() { return password; }
}