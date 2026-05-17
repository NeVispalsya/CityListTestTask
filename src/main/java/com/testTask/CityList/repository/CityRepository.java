package com.testTask.CityList.repository;

import com.testTask.CityList.Entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface CityRepository extends JpaRepository<City,Long> {
    public City findByName(String name);
    @Transactional
    public void deleteByName(String name);
}
