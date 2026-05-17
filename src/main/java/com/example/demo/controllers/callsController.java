package com.example.demo.controllers;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.RoomModel;
import com.example.demo.repository.RoomRepository;
import com.example.demo.utils.CodeGenerator;


@RestController
public class callsController {

   private final CodeGenerator code;
   private final RoomRepository roomRepository;


    public callsController(RoomRepository room, CodeGenerator code) {
        this.roomRepository = room;
        this.code = code;
    }

   
    @PostMapping("/create/{playerName}")
    public String createRoom(@PathVariable String playerName) {
        String roomCode;

        do{
            roomCode = code.generateCode();
        }while(roomRepository.existsById(roomCode));

        RoomModel room = new RoomModel();
        room.setId(roomCode);
        room.setAdmin(playerName);
        room.getMembers().add(playerName);

        roomRepository.save(room);

        return roomCode;

    }

    @PatchMapping("joinRoom/{roomId}/{playerName}")
    public ResponseEntity<String> putMethodName(@PathVariable String roomId,@PathVariable String playerName) {
        
        Optional<RoomModel> optionalRoom = roomRepository.findById(roomId);

        if (optionalRoom.isEmpty()) {
            return ResponseEntity.ok("{success : false, reason : room does not exist}");
        }

        RoomModel room = optionalRoom.get();
        room.getMembers().add(playerName);

        roomRepository.save(room);

        return ResponseEntity.ok("{success : false}");
        
    }
    
}
