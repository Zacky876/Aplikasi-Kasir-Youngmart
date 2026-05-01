package ta_semester2;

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

    public String getRole() {
        return role;
    }

    public String getIdUser() {
        return id_user;
    }
}

class admin extends user {

    public admin(String username, String role, String id_user) {
        super(username, role, id_user);
    }

    @Override
    public void aksesMenu() {
        System.out.println("Akses menu admin");
    }
}

class kasir extends user {

    public kasir(String username, String role, String id_user) {
        super(username, role, id_user);
    }

    @Override
    public void aksesMenu() {
        System.out.println("Akses menu kasir");
    }
}