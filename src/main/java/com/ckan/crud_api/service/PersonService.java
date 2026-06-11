package com.ckan.crud_api.service;

import com.ckan.crud_api.entity.PersonEntity;
import com.ckan.crud_api.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;

    public List<PersonEntity> getAll(){
        return personRepository.findAll();
    }

    public PersonEntity getById(Long id){
        return personRepository.findById(id).orElse(null);
    }

    public PersonEntity saveOrUpdate(PersonEntity personEntity){
        return personRepository.save(personEntity);
    }

    public void deleteById(Long id){
        personRepository.deleteById(id);
    }

}
