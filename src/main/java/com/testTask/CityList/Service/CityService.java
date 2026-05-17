package com.testTask.CityList.Service;

import com.testTask.CityList.Entity.City;
import com.testTask.CityList.repository.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {
    private final CityRepository repository;
    public Long createNewCity(String name, String url){
        return repository.save(new City(name,url)).getId();
    }
    public List<City> findAll(){
        return repository.findAll();
    }
    public City findByName(String name){
        return repository.findByName(name);
    }
    public City updateByName(String oldName, String newName, String imageUrl){
        City city = repository.findByName(oldName);
        city.setName(newName);
        city.setImageUrl(imageUrl);
        return repository.save(city);
    }
    public void deleteCityByName(String name){
        repository.deleteByName(name);
    }
}
