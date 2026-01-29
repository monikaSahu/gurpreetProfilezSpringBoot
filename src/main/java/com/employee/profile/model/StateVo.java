package com.employee.profile.model;

public class StateVo {

    private String state_Code;
    private String state_Name;

    public StateVo(String state_Code, String state_Name) {
        this.state_Code = state_Code;
        this.state_Name = state_Name;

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
