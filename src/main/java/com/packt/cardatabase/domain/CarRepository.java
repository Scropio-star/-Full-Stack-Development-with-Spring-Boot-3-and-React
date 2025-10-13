package com.packt.cardatabase.domain;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CarRepository extends CrudRepository<Car, Long> {

    //Spring Data 会自动解析方法名中的关键词，生成 SQL 查询

    List<Car> findByModel(String model);

    List<Car> findByBrandAndModel(String brand, String model);

    List<Car> findByModelAndBrand(String model, String brand);

    List<Car> findByBrandOrderByModelYearAsc(String brand);

  // Fetch cars by brand using SQL
  @Query("select c from Car c where c.brand = ?1")
  List<Car> findByBrand(String brand);
}
