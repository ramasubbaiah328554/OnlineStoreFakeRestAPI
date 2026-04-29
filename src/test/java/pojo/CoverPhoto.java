package pojo;

public class CoverPhoto {

	 private int cp_id;
	 private int idBook;
	 private String url;
	 
	 public CoverPhoto(int cp_id, int idBook, String url) {
		//super();
		this.cp_id = cp_id;
		this.idBook = idBook;
		this.url = url;
	 }

	 public int getId() {
		 return cp_id;
	 }

	 public void setId(int cp_id) {
		 this.cp_id = cp_id;
	 }

	 public int getIdBook() {
		 return idBook;
	 }

	 public void setIdBook(int idBook) {
		 this.idBook = idBook;
	 }

	 public String getUrl() {
		 return url;
	 }

	 public void setUrl(String url) {
		 this.url = url;
	 }	    
}
