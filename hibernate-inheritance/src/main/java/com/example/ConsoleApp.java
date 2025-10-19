package com.example;

import com.example.model.joined.Developpeur;
import com.example.model.joined.Employe;
import com.example.model.joined.Manager;
import com.example.model.singletable.Moto;
import com.example.model.singletable.Vehicule;
import com.example.model.singletable.Voiture;
import com.example.model.tableperclass.Electronique;
import com.example.model.tableperclass.Livre;
import com.example.model.tableperclass.Produit;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.util.List;

public class ConsoleApp {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-inheritance");

        try {
            System.out.println("\n=== SINGLE_TABLE ===");
            testSingleTable(emf);

            System.out.println("\n=== JOINED ===");
            testJoined(emf);

            System.out.println("\n=== TABLE_PER_CLASS ===");
            testTablePerClass(emf);

        } finally {
            emf.close();
        }
    }

    // ================= SINGLE_TABLE =================
    private static void testSingleTable(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Voiture voiture = new Voiture("Renault", "Clio", LocalDate.of(2020, 5, 15), 15000.0, 5, true, "Essence");
            Moto moto = new Moto("Honda", "CBR", LocalDate.of(2021, 7, 20), 12000.0, 600, "Manuelle");
            em.persist(voiture);
            em.persist(moto);
            em.getTransaction().commit();

            em.clear();

            // --- findById ---
            Vehicule v1 = em.find(Vehicule.class, voiture.getId());
            Vehicule v2 = em.find(Vehicule.class, moto.getId());
            System.out.println("findById Voiture: " + v1);
            System.out.println("findById Moto: " + v2);

            // --- update ---
            em.getTransaction().begin();
            v1.setPrix(14000.0);
            em.merge(v1);
            v2.setPrix(11000.0);
            em.merge(v2);
            em.getTransaction().commit();
            System.out.println("Véhicules mis à jour :");
            System.out.println(v1);
            System.out.println(v2);

            // --- findAll ---
            List<Vehicule> vehicules = em.createQuery("SELECT v FROM Vehicule v", Vehicule.class).getResultList();
            System.out.println("findAll Véhicules:");
            vehicules.forEach(System.out::println);

            // --- findByPrixBetween ---
            List<Vehicule> prixVehicules = em.createQuery(
                            "SELECT v FROM Vehicule v WHERE v.prix BETWEEN :min AND :max", Vehicule.class)
                    .setParameter("min", 10000.0)
                    .setParameter("max", 15000.0)
                    .getResultList();
            System.out.println("Véhicules entre 10k et 15k:");
            prixVehicules.forEach(System.out::println);

            // --- delete ---
            em.getTransaction().begin();
            em.remove(em.find(Vehicule.class, v1.getId()));
            em.remove(em.find(Vehicule.class, v2.getId()));
            em.getTransaction().commit();
            System.out.println("Véhicules supprimés.");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ================= JOINED =================
    private static void testJoined(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Developpeur dev = new Developpeur("Dupont", "Jean", "jean@example.com", LocalDate.of(2019, 5, 15),
                    "Java", "Backend", 5);
            Manager manager = new Manager("Dubois", "Pierre", "pierre@example.com", LocalDate.of(2018, 7, 20),
                    "IT", 10, 5000.0);
            em.persist(dev);
            em.persist(manager);
            em.getTransaction().commit();

            em.clear();

            // --- findById ---
            Employe eDev = em.find(Employe.class, dev.getId());
            Employe eManager = em.find(Employe.class, manager.getId());
            System.out.println("findById Developpeur: " + eDev);
            System.out.println("findById Manager: " + eManager);

            // --- update ---
            em.getTransaction().begin();
            dev.setAnneeExperience(6);
            manager.setBonus(6000.0);
            em.merge(dev);
            em.merge(manager);
            em.getTransaction().commit();
            System.out.println("Employés mis à jour:");
            System.out.println(dev);
            System.out.println(manager);

            // --- findAll ---
            List<Employe> employes = em.createQuery("SELECT e FROM Employe e", Employe.class).getResultList();
            System.out.println("findAll Employés:");
            employes.forEach(System.out::println);

            // --- findByService (Manager)
            List<Manager> itManagers = em.createQuery("SELECT m FROM Manager m WHERE m.service = :service", Manager.class)
                    .setParameter("service", "IT")
                    .getResultList();
            System.out.println("Managers du service IT:");
            itManagers.forEach(System.out::println);

            // --- delete ---
            em.getTransaction().begin();
            em.remove(em.find(Employe.class, dev.getId()));
            em.remove(em.find(Employe.class, manager.getId()));
            em.getTransaction().commit();
            System.out.println("Employés supprimés.");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ================= TABLE_PER_CLASS =================
    private static void testTablePerClass(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Livre livre = new Livre("Harry Potter", 19.99, "Fantastique", "J.K. Rowling", "978-2070643028", 800, "Gallimard");
            Electronique elec = new Electronique("iPhone 14", 1099.0, "Smartphone", "Apple", "14", 24, "256Go");
            em.persist(livre);
            em.persist(elec);
            em.getTransaction().commit();

            em.clear();

            // --- findById ---
            Produit pLivre = em.find(Produit.class, livre.getId());
            Produit pElec = em.find(Produit.class, elec.getId());
            System.out.println("findById Livre: " + pLivre);
            System.out.println("findById Electronique: " + pElec);

            // --- update ---
            em.getTransaction().begin();
            livre.setPrix(25.0);
            elec.setPrix(999.0);
            em.merge(livre);
            em.merge(elec);
            em.getTransaction().commit();
            System.out.println("Produits mis à jour:");
            System.out.println(livre);
            System.out.println(elec);

            // --- findAll ---
            List<Produit> produits = em.createQuery("SELECT p FROM Produit p", Produit.class).getResultList();
            System.out.println("findAll Produits:");
            produits.forEach(System.out::println);

            // --- findByPrixBetween ---
            List<Produit> produitsPrix = em.createQuery("SELECT p FROM Produit p WHERE p.prix BETWEEN :min AND :max", Produit.class)
                    .setParameter("min", 20.0)
                    .setParameter("max", 1100.0)
                    .getResultList();
            System.out.println("Produits entre 20 et 1100:");
            produitsPrix.forEach(System.out::println);

            // --- delete ---
            em.getTransaction().begin();
            em.remove(em.find(Produit.class, livre.getId()));
            em.remove(em.find(Produit.class, elec.getId()));
            em.getTransaction().commit();
            System.out.println("Produits supprimés.");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
