package sn.gl.gestion_perso_isi_26.entity;

import jakarta.persistence.*;

@Entity
public class Assurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;

    @ManyToOne
    @JoinColumn(name = "type_assurance_id", nullable = false)
    private TypeAssurance typeAssurance;

    protected String nom;

    @Column(name = "numero")
    protected String numero;

    protected double montant;

    private static int compteur = 0;

    // Constructeur par défaut (OBLIGATOIRE pour JPA)
    // CONSTRUCTEURS
    // Constructeur par défaut (nécessaire pour JPA/Hibernate)
    public Assurance() {
        this.numero = getGenereNumero();
    }

    // Constructeur avec nom et montant seulement
    public Assurance(String nomClient, double montant) {
        this.nom = nomClient;
        this.montant = montant;
        this.numero = getGenereNumero();
    }

    // Constructeur avec nom, montant et type
    public Assurance(String nomClient, double montant, TypeAssurance typeAssurance) {
        this.nom = nomClient;
        this.montant = montant;
        this.typeAssurance = typeAssurance;
        this.numero = getGenereNumero();
    }

    // Constructeur avec nom, montant et type (String) - pour compatibilité
    public Assurance(String nomClient, double montant, String typeLibelle) {
        this.nom = nomClient;
        this.montant = montant;
        // Créer un TypeAssurance temporaire avec le libellé
        this.typeAssurance = new TypeAssurance(typeLibelle);
        this.numero = getGenereNumero();
    }

    // Getters et Setters
    private String getGenereNumero() {
        return String.format("ASS%04d", ++compteur);
    }

    public TypeAssurance getTypeAssurance() {
        return typeAssurance;
    }

    public void setTypeAssurance(TypeAssurance typeAssurance) {
        this.typeAssurance = typeAssurance;
    }

    public static int getCompteur() {
        return compteur;
    }

    @Override
    public String toString() {
        return "Assurance{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", numero='" + numero + '\'' +
                ", montant=" + montant +
                ", typeAssurance=" + (typeAssurance != null ? typeAssurance.getLibelle() : "null") +
                '}';
    }

    public String getNomClient() {
        return nom;
    }

    public void setNomClient(String nomClient) {
        this.nom = nomClient;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}