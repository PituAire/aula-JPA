package org.example;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        //Pessoa pessoa1 = new Pessoa(null, "Lucas", "lucas@gmail.com");
        //Pessoa pessoa2 = new Pessoa(null, "Keila", "keila@gmail.com");
        //Pessoa pessoa3 = new Pessoa(null, "wallace", "wallace@gmail.com");

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager(); //inicia a conexão

        //em.getTransaction().begin(); //inicia uma transação

        //em.persist(pessoa1);
        //em.persist(pessoa2);
        //em.persist(pessoa3);



        //em.getTransaction().commit();//para finalizar a transação

        Pessoa p = em.find(Pessoa.class, 1);

        em.getTransaction().begin();
        em.remove(p);

        System.out.println(p);
    }
}