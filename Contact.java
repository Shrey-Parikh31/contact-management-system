public class Contact {
    String name;
    String phone;
    String email;
    Contact left, right;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.left = null;
        this.right = null;
    }
}