package com.employee.profile.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

@Entity
public class State {
    @Id
    private String state_Code;
    private String state_Name;

    public State(String state_Code, String state_Name) {
        this.state_Code = state_Code;
        this.state_Name = state_Name;
    }
    public State() {
    }


    public String getState_Code() {
        return state_Code;
    }

    public void setState_Code(String state_Code) {
        this.state_Code = state_Code;
    }

    public String getState_Name() {
        return state_Name;
    }

    public void setState_Name(String state_Name) {
        this.state_Name = state_Name;
    }
}
