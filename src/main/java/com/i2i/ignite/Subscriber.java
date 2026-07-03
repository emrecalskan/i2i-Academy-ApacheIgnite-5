package com.i2i.ignite;

public class Subscriber {

    private String customerId;

    private double dataUsage;

    private int smsUsage;

    private int callUsage;

    public Subscriber() {
    }

    public Subscriber(
            String customerId,
            double dataUsage,
            int smsUsage,
            int callUsage
    ) {
        this.customerId = customerId;
        this.dataUsage = dataUsage;
        this.smsUsage = smsUsage;
        this.callUsage = callUsage;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public double getDataUsage() {
        return dataUsage;
    }

    public void setDataUsage(double dataUsage) {
        this.dataUsage = dataUsage;
    }

    public int getSmsUsage() {
        return smsUsage;
    }

    public void setSmsUsage(int smsUsage) {
        this.smsUsage = smsUsage;
    }

    public int getCallUsage() {
        return callUsage;
    }

    public void setCallUsage(int callUsage) {
        this.callUsage = callUsage;
    }

    public void addUsage(
            double additionalDataUsage,


            int additionalSmsUsage,

            int additionalCallUsage
    ) {
        this.dataUsage += additionalDataUsage;
        this.smsUsage += additionalSmsUsage;
        this.callUsage += additionalCallUsage;
    }

    @Override
    public String toString() {
        return "Subscriber{" +
                "customerId='" + customerId + '\'' +
                ", dataUsage=" + String.format("%.2f MB", dataUsage) +
                
                ", smsUsage=" + smsUsage +
                ", callUsage=" + callUsage + " minutes" +
                '}';
    }
}