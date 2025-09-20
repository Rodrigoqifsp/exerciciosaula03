package br.ifsp.contacts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.ifsp.contacts.exception.ResourceNotFoundException;
import br.ifsp.contacts.model.Address;
import br.ifsp.contacts.model.Contact;
import br.ifsp.contacts.repository.AddressRepository;
import br.ifsp.contacts.repository.ContactRepository;

@RestController
@RequestMapping("/api")
public class AddressController {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private ContactRepository contactRepository;

    @GetMapping("/contacts/{contactId}/addresses")
    public List<Address> getAddressesByContact(@PathVariable Long contactId) {
        return addressRepository.findByContactId(contactId);
    }

    @PostMapping("/contacts/{contactId}/addresses")
    @ResponseStatus(HttpStatus.CREATED)
    public Address addAddressToContact(@PathVariable Long contactId, @RequestBody Address address) {
        Contact contact = contactRepository.findById(contactId).orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + contactId));

        address.setContact(contact);
        return addressRepository.save(address);
    }
}