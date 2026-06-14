package com.snehal.dao;

import java.util.List;
import java.util.ArrayList;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.snehal.processedMaterial.IssueProcessed;

@Repository
@Transactional
public class IssueProcessedDao {

    @PersistenceContext
    private EntityManager entityManager;
    
    @Autowired
    private HibernateTemplate hibernateTemplate;

    public void save(IssueProcessed issueProcessed) {
        hibernateTemplate.save(issueProcessed);
    }

    public IssueProcessed getById(int id) {
        return hibernateTemplate.get(IssueProcessed.class, id);
    }

    public List<IssueProcessed> getAll() {
        return hibernateTemplate.loadAll(IssueProcessed.class);
    }

    public void update(IssueProcessed issueProcessed) {
        hibernateTemplate.update(issueProcessed);
    }

    public void delete(int id) {
        IssueProcessed issueProcessed = getById(id);
        if (issueProcessed != null) {
            hibernateTemplate.delete(issueProcessed);
        }
    }
}