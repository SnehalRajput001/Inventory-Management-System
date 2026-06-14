package com.snehal.dao;

import javax.persistence.EntityManager;

import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.snehal.manager.Manager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Repository
@Transactional
public class ManagerDao {

    private static final Logger logger = LoggerFactory.getLogger(ManagerDao.class);

    @PersistenceContext
    private EntityManager entityManager;
    
    @Autowired
    private HibernateTemplate hibernateTemplate;

    public Manager getManager(String email) {
        try {
            Manager manager = this.hibernateTemplate.get(Manager.class, email);
            if (manager != null) {
                return manager;
            } else {
                logger.warn("No manager found with email: {}", email);
                return null;
            }
        } catch (Exception e) {
            logger.error("Error retrieving manager with email: {}", email, e);
            return null;
        }
    }

    public void updateManager(Manager manager) {
        try {
            this.hibernateTemplate.update(manager);
            logger.info("Manager updated successfully: {}", manager.getEmail());
        } catch (Exception e) {
            logger.error("Error updating manager: {}", manager.getEmail(), e);
        }
    }
}
