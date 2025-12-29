package com.shivam.journalApp.controller;

import com.shivam.journalApp.entity.JournalEntry;
import com.shivam.journalApp.entity.UserEntry;
import com.shivam.journalApp.repository.UserRepository;
import com.shivam.journalApp.service.JournalEntryService;
import com.shivam.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<UserEntry>> getAll() {
        List<UserEntry> all = userService.getAllUsers();
        if (all !=null && !all.isEmpty() ){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<UserEntry> createEntry(@RequestBody UserEntry myEntry) {
        try {
            userService.saveUser(myEntry);
            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
//
//    @GetMapping("id/{myId}")
//    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId myId) {
//        Optional<JournalEntry> journalEntry = journalEntryService.getById(myId);
//        if (journalEntry.isPresent()) {
//            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
//        }
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//
//    @DeleteMapping("id/{myId}")
//    public ResponseEntity<?> deleteEntry(@PathVariable ObjectId myId) {
//        journalEntryService.deleteEntry(myId);
//        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//    }
//
    @PutMapping("/{userName}")
    public ResponseEntity<?> updateUser(@RequestBody UserEntry newEntry , @PathVariable String userName) {
        UserEntry old = userRepository.findByUserName(userName).orElse(null);
        if (old != null) {
            old.setUserName(newEntry.getUserName());
            old.setPassword(newEntry.getPassword());
            userService.saveUser(old);
            return new ResponseEntity<>(old, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
