package pojo;

public class User {

	private int usr_id;
    private String userName;
    private String password;

    // ✅ No-argument constructor (required for Jackson / Gson)
    public User() {
    }

    // ✅ Parameterized constructor
    public User(int usr_id, String userName, String password) 
    {
        this.usr_id = usr_id;
        this.userName = userName;
        this.password = password;
    }

	public int getId() {
		return usr_id;
	}

	public void setId(int usr_id) {
		this.usr_id = usr_id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
/*

[
 {
   "id": 0,
   "userName": "string",
   "password": "string"
 }
]*/