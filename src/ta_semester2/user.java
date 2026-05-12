package ta_semester2;


// Modul 6 Abstract 
public abstract class user {
    protected String username;
    protected String role;
    protected String id_user;

    public user(String username, String role, String id_user) {
        this.username = username;
        this.role = role;
        this.id_user = id_user;
    }

    public abstract void aksesMenu();
    
    // Modul 4 Enkapsulasi
    public String getRole() {
        return role;
    }

    public String getIdUser() {
        return id_user;
    }
}

//Modul 3 Inheritance ke halaman login
class admin extends user {

    public admin(String username, String role, String id_user) {
        super(username, role, id_user);
    }
    // Modul 5 Polymorphism
    @Override
    public void aksesMenu() {
        System.out.println("Akses menu admin");
    }
}

//Modul 3 Inheritance  ke halaman login
class kasir extends user {

    public kasir(String username, String role, String id_user) {
        super(username, role, id_user);
    }

    @Override
    public void aksesMenu() {
        System.out.println("Akses menu kasir");
    }
}