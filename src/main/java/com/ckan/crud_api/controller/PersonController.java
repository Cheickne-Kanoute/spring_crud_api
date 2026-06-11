package com.ckan.crud_api.controller;

import com.ckan.crud_api.service.PersonService;
import com.ckan.crud_api.entity.PersonEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/persons")
public class PersonController {

    @Autowired
    private PersonService personService;

    @GetMapping
    public ResponseEntity<List<PersonEntity>> getAllPersons(){
        return  new ResponseEntity<>(personService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonEntity> getPersonById(@PathVariable Long id){
        PersonEntity person = personService.getById(id);
        return person != null ? new ResponseEntity<>(person, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<PersonEntity> savePerson(@RequestBody PersonEntity person){
        PersonEntity personCreated = personService.saveOrUpdate(person);
        return new ResponseEntity<>(personCreated, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonEntity> updatePerson(@PathVariable Long id, @RequestBody PersonEntity person){

        PersonEntity existingPerson = personService.getById(id);

        if(existingPerson != null){
            existingPerson.setName(person.getName());
            existingPerson.setCity(person.getCity());

            PersonEntity personUpdated = personService.saveOrUpdate(person);

            return new ResponseEntity<>(personUpdated, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        PersonEntity person = personService.getById(id);

        if(person != null){
            personService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
