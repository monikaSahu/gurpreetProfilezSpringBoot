package com.employee.profile.controller;

import com.employee.profile.entity.Location;
import com.employee.profile.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    public ResponseEntity<List<Location>> getLocations(){

        List<Location> locations = new ArrayList<>();
        locations =  locationService.getLocations();

        return new ResponseEntity(locations, HttpStatus.CREATED);
    }
}
