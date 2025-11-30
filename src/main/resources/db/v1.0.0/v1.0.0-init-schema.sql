create table if not exists contact (
    id serial primary key,
    nom varchar(50),
    prenom varchar(50),
    num_tel varchar(20),
    mail varchar(255)
)
