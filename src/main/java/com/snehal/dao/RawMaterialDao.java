package com.snehal.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.snehal.rawMaterial.RawMaterial;

@Repository
@Transactional
public class RawMaterialDao {

    @PersistenceContext
    private EntityManager entityManager;

    public RawMaterial getMaterial(int id) {
        return entityManager.find(RawMaterial.class, id);
    }

    public void updateRawmaterial(RawMaterial rawmaterial) {
        entityManager.merge(rawmaterial);
    }

    public int insert(RawMaterial rawmaterial) {
        entityManager.persist(rawmaterial);
        return rawmaterial.getRawId(); 
    }

    public void deleteRaw(int id) {
        RawMaterial rawmaterial = getMaterial(id);
        if (rawmaterial != null) {
            entityManager.remove(rawmaterial);
        }
    }

    @SuppressWarnings("unchecked")
    public List<RawMaterial> getAllMaterials() {
        return entityManager.createQuery("from RawMaterial").getResultList();
    }
}
