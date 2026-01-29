package com.employee.profile.dao;

import com.employee.profile.entity.State;

public interface StateDaoCustom {
    public State findByStateCode(String code);
}
