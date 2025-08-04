package com.fieldworkIS.field.organization;

import com.fieldworkIS.field.appLetter.ApplicationLetter;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String organizationName;
    private String address;
    private String postalAddress;
    private String country;

    @OneToMany(mappedBy = "organization", cascade = CascadeType.ALL)
    private List<ApplicationLetter> applicationLetters;

    public Organization() {
    }

    public Organization(int id, String organizationName, String address, String postalAddress, String country, List<ApplicationLetter> applicationLetters) {
        this.id = id;
        this.organizationName = organizationName;
        this.address = address;
        this.postalAddress = postalAddress;
        this.country = country;
        this.applicationLetters = applicationLetters;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPostalAddress() {
        return postalAddress;
    }

    public void setPostalAddress(String postalAddress) {
        this.postalAddress = postalAddress;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<ApplicationLetter> getApplicationLetters() {
        return applicationLetters;
    }

    public void setApplicationLetters(List<ApplicationLetter> applicationLetters) {
        this.applicationLetters = applicationLetters;
    }
}
