package fr.epsi.demo.contact.service;

import fr.epsi.demo.contact.dto.Contact;
import fr.epsi.demo.contact.exception.ItemNotFoundException;
import fr.epsi.demo.contact.repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service permeyyant de gérer les contacts
 */
@Service
public class ContactService {

    private ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public List<Contact> findAll() {
        return this.repository.findAll();
    }

    public Optional<Contact> findContactById(Long id) {
        return this.repository.findById(id);
    }

    public List<Contact> findContactByNom(String nom) {
        return this.getContactByNom(nom);
    }

    private List<Contact> getContactByNom(String nom) {
        return this.repository.findContactByNom(nom);
    }

    /**
     * Sauvergarde un contact ( gére la création et la mise à jour)
     *
     * @param contact
     */
    public void saveContact(Contact contact) {
        this.repository.saveAndFlush(contact);
    }

    public void deleteContact(Long id)
            throws ItemNotFoundException {
        var contact = this.repository.findContactById(id);
        contact.map(value -> this.repository.deleteContact(value))
                .orElseThrow(() -> new ItemNotFoundException(id));
    }
}
