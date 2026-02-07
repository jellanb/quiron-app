package com.quirom_app.demo.dto;

import java.util.Objects;

public class AppointmentRequest {
    public String name;
    public String rut;
    public String email;
    public String date;
    public String time;

    public AppointmentRequest() {
    }

    public AppointmentRequest(String name, String rut, String email, String date, String time) {
        this.name = name;
        this.rut = rut;
        this.email = email;
        this.date = date;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "AppointmentRequest{" +
                "name='" + name + '\'' +
                ", rut='" + rut + '\'' +
                ", email='" + email + '\'' +
                ", date='" + date + '\'' +
                ", time='" + time + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        AppointmentRequest that = (AppointmentRequest) o;
        return Objects.equals(name, that.name) &&
                Objects.equals(rut, that.rut) &&
                Objects.equals(email, that.email) &&
                Objects.equals(date, that.date) &&
                Objects.equals(time, that.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, rut, email, date, time);
    }
}


