package fr.epsi.demo.contact.controller;

import fr.epsi.demo.contact.dto.Contact;
import fr.epsi.demo.contact.dto.ContactRecord;
import fr.epsi.demo.contact.exception.ItemNotFoundException;
import fr.epsi.demo.contact.service.ContactService;
import jakarta.websocket.server.PathParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controleur permettant de gérer les endpoints pour la classe contact.
 */
@RestController
@RequestMapping("/api/v1/contacts")
public class ContactController {

    private ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    /**
     * Methode permettant :
     * - sans le paramétre search recuperation de tous les contacts
     * - avec le paramétre search recherche par rapport au nom. Ex : http://localhost:8090/api/v1/contacts?search=nom:Forbear
     *
     * @param search
     * @return
     */
    @GetMapping
    List<Contact> findContacts(@RequestParam(name="search", required = false) String search){
        if(search == null){
            return this.contactService.findAll();
        }else{
            var queryArgs = Arrays.stream(search.split("&"))
                    .map(arg -> arg.split(":"))
                    .collect(Collectors.toMap(it -> it[0], it -> it.length>1?it[1]: ""));
            return this.contactService.findContactByNom(queryArgs.get("nom"));
        }
    }

    /**
     * Permet de rechercher une contact
     *
     * @param id identifiant du contact
     * @return
     * @throws ItemNotFoundException
     */
    @GetMapping("/{id}")
    Contact findContactByid(@PathVariable("id")  Long id)
    throws ItemNotFoundException{
        return this.contactService.findContactById(id)
                .orElseThrow(()->new ItemNotFoundException(id));
    }

    @PostMapping
    ResponseEntity<Void> save(@RequestBody  Contact contact){
        this.contactService.saveContact(contact);
        return ResponseEntity.ok().build();
    }


    /**
     * Suppression du contact à partir de son identifiant.
     *
     * @param id Identifiant à supprimer
     * @return
     * @throws ItemNotFoundException
     */
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable("id") Long id)
    throws ItemNotFoundException
    {
        this.contactService.deleteContact(id);
        return ResponseEntity.ok().build();
    }

}
