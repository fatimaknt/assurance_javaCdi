package sn.gl.gestion_perso_isi_26.repository.implement;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import sn.gl.gestion_perso_isi_26.entity.Assurance;
import sn.gl.gestion_perso_isi_26.repository.IAssuranceRepository;

import java.util.List;

@ApplicationScoped
@Named("assuranceRepository")
public class AssuranceRepository implements IAssuranceRepository {

    @PersistenceContext(unitName = "PERSISTENCE")
    private EntityManager entityManager;

    @Override
    @Transactional
    public void insert(Assurance assurance) {
        entityManager.persist(assurance);
    }

    @Override
    @Transactional
    public void update(Assurance assurance) {
        entityManager.merge(assurance);
    }

    @Override
    @Transactional
    public void delete(int id) {
        Assurance assurance = findById(id);
        if (assurance != null) {
            entityManager.remove(assurance);
        }
    }

    @Override
    public Assurance findById(int id) {
        return entityManager.find(Assurance.class, id);
    }

    @Override
    public List<Assurance> findAll() {
        try {
            TypedQuery<Assurance> query = entityManager.createQuery(
                    "SELECT a FROM Assurance a", Assurance.class
            );
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }



    @Override
    public boolean existsById(int id) {
        return findById(id) != null;
    }
}