package ma.projet1;


import ma.projet.bean.Profile;
import ma.projet.bean.Utilisateur;
import ma.projet.service.ProfileService;
import ma.projet.service.UserService;

import java.util.List;

public class TestApp {
    public static void main(String[] args) {
        ProfileService ps = new ProfileService();
        UserService us = new UserService();

        Profile mn = ps.create("MN", "Manager");
        Profile cp = ps.create("CP", "Chef de projet");

        us.create("youssef", "pwd1", mn);
        us.create("fatima",  "pwd2", cp);
        us.create("omar",    "pwd3", mn);

        System.out.println("=== LISTE DES PROFILS ===");
        ps.findAll().forEach(System.out::println);

        System.out.println("\n=== LISTE DES UTILISATEURS ===");
        us.findAll().forEach(System.out::println);

        mn.setDescription("Manager confirmé");
        ps.update(mn);

        Utilisateur u2 = us.findById(2);  // récupérer Fatima
        if (u2 != null) {
            u2.setPassword("newPwd");
            us.update(u2);
        }

        System.out.println("\n=== APRÈS MODIFICATIONS ===");
        ps.findAll().forEach(System.out::println);
        us.findAll().forEach(System.out::println);

        us.delete(1);            // supprime Youssef
        ps.delete(cp.getId());   // supprime Chef de projet

        System.out.println("\n=== APRÈS SUPPRESSION ===");
        ps.findAll().forEach(System.out::println);
        us.findAll().forEach(System.out::println);

        System.out.println("\n=== UTILISATEURS AVEC PROFIL MANAGER ===");
        List<Utilisateur> managers = us.findByProfile(mn);
        managers.forEach(System.out::println);
    }
}
