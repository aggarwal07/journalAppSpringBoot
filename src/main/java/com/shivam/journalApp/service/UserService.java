package com.shivam.journalApp.service;

import com.shivam.journalApp.entity.JournalEntry;
import com.shivam.journalApp.entity.UserEntry;
import com.shivam.journalApp.repository.JournalEntryRepository;
import com.shivam.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
//import org.springframework.stereotype.Service;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<UserEntry> getAllUsers(){
        return userRepository.findAll();
    }

    public void saveUser(UserEntry userEntry){
        userRepository.save(userEntry);
    }

    public UserEntry getUserByUsername(String userName){
        return userRepository.findByUserName(userName).orElse(null);
    }

}
