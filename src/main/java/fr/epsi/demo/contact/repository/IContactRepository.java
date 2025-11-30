package fr.epsi.demo.contact.repository;

public interface IContactRepository <T>{

    <S extends T> S saveAndFlush(S entity);
}
