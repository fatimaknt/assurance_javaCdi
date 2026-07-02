package sn.gl.gestion_perso_isi_26.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class TypeAssurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String libelle;

    @OneToMany(mappedBy = "typeAssurance", cascade = CascadeType.ALL)
    private List<Assurance> assurances;

    // Constructeurs
    public TypeAssurance() {
    }

    public TypeAssurance(String libelle) {
        this.libelle = libelle;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public List<Assurance> getAssurances() {
        return assurances;
    }

    public void setAssurances(List<Assurance> assurances) {
        this.assurances = assurances;
    }

    @Override
    public String toString() {
        return libelle;
    }
}