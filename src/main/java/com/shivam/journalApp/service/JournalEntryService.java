package com.shivam.journalApp.service;

import com.shivam.journalApp.entity.JournalEntry;
import com.shivam.journalApp.entity.UserEntry;
import com.shivam.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
//import org.springframework.stereotype.Service;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired UserService userService;

    public void saveEntry(JournalEntry journalEntry, String userName){
        UserEntry user = userService.getUserByUsername(userName);
        journalEntry.setDate(LocalDateTime.now());
        JournalEntry saved = journalEntryRepository.save(journalEntry);
        user.getJournalEntries().add(saved);
        userService.saveUser(user);
    }
    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepository.save(journalEntry);
    }
    public List<JournalEntry> getAll(){
       return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getById(ObjectId myId){
        return journalEntryRepository.findById(myId);
    }

    public void deleteEntry(ObjectId myId, String userName){
        UserEntry user = userService.getUserByUsername(userName);
        user.getJournalEntries().removeIf(x->x.getId().equals(myId));
        userService.saveUser(user);
        journalEntryRepository.deleteById(myId);
    }

}
