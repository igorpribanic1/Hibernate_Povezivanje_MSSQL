package org.example;

import org.example.model.Drzava;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            Drzava drzava = new Drzava("Pakistan");
            session.save(drzava);
            transaction.commit();
            System.out.println("Država uspješno dodana u bazu!");
        } catch (Exception e) {
            System.err.println("Država NIJE dodana u bazu!");
            throw new RuntimeException(e);
        }

    }
}