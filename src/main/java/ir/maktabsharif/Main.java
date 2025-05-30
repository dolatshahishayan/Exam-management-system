package ir.maktabsharif;


import ir.maktabsharif.utility.AppMenu;
import ir.maktabsharif.utility.UserMenu;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    void main() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");
        UserMenu userMenu = new UserMenu();
        AppMenu appMenu=new AppMenu(userMenu);
        appMenu.menu();
    }
}