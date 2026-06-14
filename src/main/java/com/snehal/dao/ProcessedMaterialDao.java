package com.snehal.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.snehal.processedMaterial.ProcessedMaterial;

@Repository
@Transactional
public class ProcessedMaterialDao {

    @PersistenceContext
    private EntityManager entityManager;

    public ProcessedMaterial getMaterial(int id) {
        return entityManager.find(ProcessedMaterial.class, id);
    }

    public void updateProcessedMaterial(ProcessedMaterial processedMaterial) {
        entityManager.merge(processedMaterial);
    }

    public int insert(ProcessedMaterial processedMaterial) {
        entityManager.persist(processedMaterial);
        return processedMaterial.getProId(); // Assuming the ID is generated and set automatically
    }

    public void deleteRaw(int id) {
        ProcessedMaterial processedMaterial = getMaterial(id);
        if (processedMaterial != null) {
            entityManager.remove(processedMaterial);
        }
    }

    @SuppressWarnings("unchecked")
    public List<ProcessedMaterial> getAllMaterials() {
        return entityManager.createQuery("from ProcessedMaterial").getResultList();
    }
}