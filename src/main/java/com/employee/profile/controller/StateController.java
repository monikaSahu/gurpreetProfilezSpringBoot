package com.employee.profile.controller;

import com.employee.profile.entity.State;
import com.employee.profile.model.StateVo;
import com.employee.profile.service.StateService;
import com.mysql.cj.exceptions.AssertionFailedException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class StateController {

    private final StateService stateService;

    @GetMapping("/{code}")
    public StateVo getStateByCode(@PathVariable String code){

        State state = stateService.getStateByCode(code);
        System.out.println("Test : "+state);
        if (state != null) {
            return new StateVo(state.getState_Code(), state.getState_Name());
        } else {
            // Handle the case when the state is not found
            throw new RuntimeException("State not found with code: " + code);
        }
    }

    @PostMapping("/addState")
    public ResponseEntity addBookImplementation(@RequestBody State state){
        stateService.save(state);
        return new ResponseEntity("Success",HttpStatus.CREATED);
    }



}
