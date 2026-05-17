package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.RoomModel;

@Repository
public interface RoomRepository extends MongoRepository<RoomModel, String>{


}