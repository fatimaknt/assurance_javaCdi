package sn.gl.gestion_perso_isi_26.repository.implement;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import sn.gl.gestion_perso_isi_26.entity.TypeAssurance;
import sn.gl.gestion_perso_isi_26.repository.ITypeAssuranceRepository;


import java.util.List;

@ApplicationScoped
@Named("typeAssuranceRepository")  // ✅ Nom explicite
//@Transactional
public class TypeAssuranceRepository implements ITypeAssuranceRepository {
//necessaire
    @PersistenceContext(unitName = "PERSISTENCE")
    private EntityManager entityManager;

//    public TypeAssuranceRepository() {
//        entityManager = JPUtils.getFactoryEntityManagerFactory().createEntityManager();
//    }

    @Override
    @Transactional
    public void insert(TypeAssurance typeAssurance) {
        //JTA gère automatiquement
//        entityManager.getTransaction().begin();
        entityManager.persist(typeAssurance);
//        entityManager.getTransaction().commit();
    }

    @Override
    @Transactional
    public void update(TypeAssurance typeAssurance) {
//        entityManager.getTransaction().begin();
        entityManager.merge(typeAssurance);
//        entityManager.getTransaction().commit();
    }

    @Override
    @Transactional
    public void delete(int id) {
        TypeAssurance typeAssurance = findById(id);
        if (typeAssurance != null) {
//            entityManager.getTransaction().begin();
            entityManager.remove(typeAssurance);
//            entityManager.getTransaction().commit();
        }
    }

    @Override
    public boolean existsById(int id) {
        return false;
    }

    @Override
    public TypeAssurance findById(int id) {
        return entityManager.find(TypeAssurance.class, id);
    }



    @Override
    public List<TypeAssurance> findAll() {
        try {
            TypedQuery<TypeAssurance> query = entityManager.createQuery(
                    "SELECT t FROM TypeAssurance t", TypeAssurance.class
            );
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of(); // Retourne une liste vide en cas d'erreur
        }
    }
}