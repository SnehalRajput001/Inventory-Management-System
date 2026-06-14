package com.snehal.dao;

import java.util.List;


import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.snehal.rawMaterial.IssueRaw;

@Repository
@Transactional
public class IssueRawDao {

    @PersistenceContext
    private EntityManager entityManager;
    
    @Autowired
    private HibernateTemplate hibernateTemplate;
    @Transactional
    public void save(IssueRaw issueRaw) {
        hibernateTemplate.save(issueRaw);
    }
    
    public IssueRaw getById(int id) {
        return hibernateTemplate.get(IssueRaw.class, id);
    }

    public List<IssueRaw> getAll() {
        return hibernateTemplate.loadAll(IssueRaw.class);
    }
    @Transactional
    public void update(IssueRaw issueRaw) {
        hibernateTemplate.update(issueRaw);
    }
    @Transactional
    public void delete(int id) {
        IssueRaw issueRaw = getById(id);
        if (issueRaw != null) {
            hibernateTemplate.delete(issueRaw);
        }
    }
}
