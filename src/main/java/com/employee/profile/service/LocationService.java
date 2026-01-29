package com.employee.profile.service;

import com.employee.profile.dao.LocationDao;
import com.employee.profile.entity.Location;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationDao locationDao;

    public List<Location> getLocations() {

        return locationDao.findAll();
    }
}
