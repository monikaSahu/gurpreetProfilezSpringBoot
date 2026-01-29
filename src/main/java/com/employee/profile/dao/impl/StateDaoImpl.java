package com.employee.profile.dao.impl;

import com.employee.profile.dao.StateDao;
import com.employee.profile.dao.StateDaoCustom;
import com.employee.profile.entity.State;
import jakarta.persistence.*;

public class StateDaoImpl implements StateDaoCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public State findByStateCode(String code) {
        try {
            //HQL
            TypedQuery<State> query = entityManager.createQuery("SELECT s FROM State s WHERE s.state_Code = :code", State.class);
            query.setParameter("code", code);
            return query.getSingleResult();
        } catch (NoResultException e) {
            // Handle case when no result is found
            return null;
        } catch (NonUniqueResultException e) {
            // Handle case when more than one result is found
            throw new IllegalStateException("Multiple states found with the same state code: " + code, e);
        }
    }

}