package com.project.blooddonors;

public class BloodRequest {
    public String requestId, requesterUsername, patientName, bloodGroup, location, contactPhone, notes;

    // 1. CRITICAL: Firebase requires an empty constructor to read/write data!
    public BloodRequest() {
    }

    // 2. The constructor we use to package the data
    public BloodRequest(String requestId, String requesterUsername, String patientName, String bloodGroup, String location, String contactPhone, String notes) {
        this.requestId = requestId;
        this.requesterUsername = requesterUsername; // So we know WHO asked for it
        this.patientName = patientName;
        this.bloodGroup = bloodGroup;
        this.location = location;
        this.contactPhone = contactPhone;
        this.notes = notes;
    }

    // 3. Getters (We will need these later for the ViewRequests screen)
    public String getRequestId() { return requestId; }
    public String getRequesterUsername() { return requesterUsername; }
    public String getPatientName() { return patientName; }
    public String getBloodGroup() { return bloodGroup; }
    public String getLocation() { return location; }
    public String getContactPhone() { return contactPhone; }
    public String getNotes() { return notes; }
}