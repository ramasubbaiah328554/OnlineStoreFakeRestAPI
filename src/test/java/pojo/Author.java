package pojo;

public class Author {

	private int auth_id;
    private int idBook;
    private String firstName;
    private String lastName;

    // ✅ No-args constructor (REQUIRED for Jackson)
    public Author() {
    }

    // ✅ Parameterized constructor
    public Author(int auth_id, int idBook, String firstName, String lastName) {
        this.auth_id = auth_id;
        this.idBook = idBook;
        this.firstName = firstName;
        this.lastName = lastName;
    }


    // ✅ Getters and Setters
    public int getId() {
        return auth_id;
    }

    public void setId(int auth_id) {
        this.auth_id = auth_id;
    }

    public int getIdBook() {
        return idBook;
    }

    public void setIdBook(int idBook) {
        this.idBook = idBook;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

}
