package sn.gl.gestion_perso_isi_26.repository;


import jakarta.ejb.Local;
import sn.gl.gestion_perso_isi_26.entity.Assurance;
import sn.gl.gestion_perso_isi_26.entity.TypeAssurance;


public interface ITypeAssuranceRepository extends ICrud<TypeAssurance>{
    void insert(TypeAssurance typeAssurance);
    void update(TypeAssurance typeAssurance);
    void delete(int id);
    TypeAssurance findById(int id);

}