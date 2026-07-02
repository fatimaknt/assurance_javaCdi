package sn.gl.gestion_perso_isi_26.repository;


import jakarta.ejb.Local;
import sn.gl.gestion_perso_isi_26.entity.Assurance;


public interface IAssuranceRepository extends ICrud<Assurance>{

    public void insert(Assurance assurance);

    public Assurance findById(int id);

    public void update(Assurance assurance);

    public void delete(int id);
}
