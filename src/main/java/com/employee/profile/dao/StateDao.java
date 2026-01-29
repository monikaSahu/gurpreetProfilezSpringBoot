package com.employee.profile.dao;

import com.employee.profile.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StateDao extends JpaRepository<State, String> ,StateDaoCustom {


}
