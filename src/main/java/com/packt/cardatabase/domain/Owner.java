package com.packt.cardatabase.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Owner {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long ownerid;
  private String firstName;
  private String lastName;
  @OneToMany(cascade = CascadeType.ALL, mappedBy = "owner")
  private List<Car> cars = new ArrayList<>();


  public Owner() {

  }

  public Owner(String firstName, String lastName) {
    this.firstName = firstName;
    this.lastName = lastName;
  }

  public Long getOwnerid() {
    return ownerid;
  }

  public void setOwnerid(Long id) {
    this.ownerid = id;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }


  public List<Car> getCars() {
    return cars;
  }

  public void setCars(List<Car> cars) {
    this.cars = cars;
  }
}
