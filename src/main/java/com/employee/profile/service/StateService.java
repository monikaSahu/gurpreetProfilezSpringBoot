package com.employee.profile.service;

import com.employee.profile.dao.StateDao;
import com.employee.profile.entity.State;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StateService {
    private final StateDao stateDao;

    public State getStateByCode(String code) {
       //Optional<State> state = Optional.ofNullable(stateDao.findByStateCode(id));
       return stateDao.findByStateCode(code);
    }

    public void save(State state) {
        stateDao.save(state);
    }
}
