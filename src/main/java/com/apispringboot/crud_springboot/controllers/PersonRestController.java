package com.apispringboot.crud_springboot.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.apispringboot.crud_springboot.entities.Person;
import com.apispringboot.crud_springboot.repositories.PersonRepository;

@Controller
@RequestMapping
public class PersonRestController {


private final PersonRepository personRepository;


//injection de dépendance via le constructeur
public PersonRestController(PersonRepository personRepository) {
    this.personRepository = personRepository;
}

@GetMapping("/")
public ResponseEntity<List<Person>> getAllPersons() {
    List<Person> persons = personRepository.findAll();
    return ResponseEntity.ok(persons);
}

}

