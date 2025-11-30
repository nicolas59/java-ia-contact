package fr.epsi.demo.contact.repository;

import fr.epsi.demo.contact.dto.Contact;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Exemple simple d'un repository.
 *
 *
 * Optimisation :
 *  - s'assurer des acces concurrents
 *
 */
@Repository
public class ContactRepository implements IContactRepository<Contact>{

    private Set<Contact> contacts; ;

    public ContactRepository() {
        /*
        this.contacts = new HashSet<>();
        this.contacts.add(new Contact(1L, "Nicolas", "Rousseau","062222222", "nicolas.rousseau@gmail.com"));
        this.contacts.add(new Contact(2L, "Benedicte", "Rousseau","062222222", "nicolas.rousseau@gmail.com"));
        this.contacts.add(new Contact(3L, "Mathilde", "Rousseau","062222222", "nicolas.rousseau@gmail.com"));
         */

    }

    /**
     * Methode appelée apres l'appel du constructeur.
     *
     * @throws IOException
     * @throws URISyntaxException
     */
    @PostConstruct
    public void init() throws IOException, URISyntaxException {
        this.contacts = Files.readAllLines(Paths.get(ContactRepository.class.getResource("/MOCK_DATA.csv").toURI()))
                .stream()
                .map(line -> line.split(","))
                .map(cols -> new Contact(Long.parseLong(cols[0]), cols[2], cols[1], cols[3], cols[4]))
                .collect(Collectors.toSet());

    }

    public Optional<Contact> findById(Long id){
        return this.contacts.stream().filter(contact -> contact.getId().equals(id)).findFirst();
    }

    public List<Contact> findAll(){
        return new ArrayList<>(contacts);
    }

    public List<Contact> findContactByNom(String nom){
        return this.contacts.stream()
                .filter(contact -> nom.equals(contact.getNom()))
                .toList();
    }

    /**
     * Sauvergarde un contact ( gére la création et la mise à jour)
     * @param contact
     */
    public void saveAndFlush(Contact contact){
        if(contact.getId() == null){
            var max = this.contacts.stream().map(Contact::getId).max(null).orElse(1L);
            contact.setId(max);
        }

        this.contacts.add(contact);
    }

    public boolean deleteContact(Contact contact){
        return contacts.remove(contact);
    }



}
