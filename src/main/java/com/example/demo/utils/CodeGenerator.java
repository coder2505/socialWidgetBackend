package com.example.demo.utils;

import java.security.SecureRandom;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class CodeGenerator {

    final private SecureRandom roomGenerator = new SecureRandom();
    final private String generatorCode = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890!@#";
    final private int CODE_LENGTH = 6;


    public String generateCode(){

        return roomGenerator.ints(CODE_LENGTH, 0, generatorCode.length())
                .mapToObj(generatorCode::charAt)
                .map(Object::toString)
                .collect(Collectors.joining());
    
    }

}
