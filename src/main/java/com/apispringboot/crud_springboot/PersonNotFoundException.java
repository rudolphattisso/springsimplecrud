package com.apispringboot.crud_springboot;

//exception personnalisée pour indiquer qu'une personne n'a pas été trouvée.

public class PersonNotFoundException extends RuntimeException {

    public PersonNotFoundException(String message) {
        super(message);
    
    }
    
}
