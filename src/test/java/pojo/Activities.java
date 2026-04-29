package pojo;

public class Activities {

	private Integer id;
	private String title;
	private String dueDate;
	private boolean status;
	
	//Constructor
	public Activities(Integer id, String title, String dueDate, boolean status) {
		super();
		this.id = id;
		this.title = title;
		this.dueDate = dueDate;
		this.status = status;
	}

	public Integer getId() {
		return id;
	}
	public void setid(Integer id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDueDate() {
		return dueDate;
	}
	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	
	
	
}

/*
[
 {
   "id": 0,
   "title": "string",
   "dueDate": "2026-04-27T06:47:33.363Z",
   "completed": true
 }
]*/