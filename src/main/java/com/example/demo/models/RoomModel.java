package com.example.demo.models;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection="rooms")
@Data
public class RoomModel{

    @Id
    String id;
    String admin;
    List<String> Members = new ArrayList<>();

}