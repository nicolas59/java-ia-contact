package fr.epsi.demo.contact.repository;

import fr.epsi.demo.contact.entity.ContactEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaContactRepository extends JpaRepository<ContactEntity, Long>, IContactRepository<ContactEntity> {
}
