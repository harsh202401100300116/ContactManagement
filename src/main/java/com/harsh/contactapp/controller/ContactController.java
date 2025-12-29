package com.harsh.contactapp.controller;

import com.harsh.contactapp.entity.Contact;
import com.harsh.contactapp.repository.ContactRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactRepository repo;

    public ContactController(ContactRepository repo) {
        this.repo = repo;
    }

    // GET /contacts
    @GetMapping
    public List<Contact> getAll() {
        return repo.findAll();
    }

    // POST /contacts
    @PostMapping
    public Contact add(@RequestBody Contact contact) {
        return repo.save(contact);
    }

    // PUT /contacts/{id}
    @PutMapping("/{id}")
    public Contact update(@PathVariable int id,
                          @RequestBody Contact newContact) {

        Contact existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found"));

        existing.setName(newContact.getName());
        existing.setPhone(newContact.getPhone());
        existing.setEmail(newContact.getEmail());

        return repo.save(existing);
    }

    // DELETE /contacts/{id}
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        repo.deleteById(id);
        return "Deleted contact with id " + id;
    }
}

