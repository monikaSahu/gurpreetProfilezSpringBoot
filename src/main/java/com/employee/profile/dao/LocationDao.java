package com.employee.profile.dao;

import com.employee.profile.entity.Location;
import com.employee.profile.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocationDao extends JpaRepository<Location, Integer> {
}
