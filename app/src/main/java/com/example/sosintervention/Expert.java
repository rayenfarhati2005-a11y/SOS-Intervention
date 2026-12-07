package com.example.sosintervention;

public class Expert {
    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;

    // bch na3mlou creation te3 expert jdid
    public Expert(String nom, String specialite,
                  double tarifHoraire, String telephone,
                  String email, double latitude,
                  double longitude, boolean estDisponible,
                  int iconeResId) {

        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // bch nraj3ou esm l expert
    public String getNom() {
        return nom;
    }

    // bch nraj3ou specialite l expert
    public String getSpecialite() {
        return specialite;
    }

    // bch nraj3ou tarif l expert
    public double getTarifHoraire() {
        return tarifHoraire;
    }

    // bch nraj3ou telephone l expert
    public String getTelephone() {
        return telephone;
    }

    // bch nraj3ou email l expert
    public String getEmail() {
        return email;
    }

    // bch nraj3ou latitude l expert
    public double getLatitude() {
        return latitude;
    }

    // bch nraj3ou longitude l expert
    public double getLongitude() {
        return longitude;
    }

    // bch na3mlou check l disponibilité ta3 l expert
    public boolean isEstDisponible() {
        return estDisponible;
    }

    // bch nraj3ou icone l expert
    public int getIconeResId() {
        return iconeResId;
    }
}
