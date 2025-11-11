package Inheritance;

//parent class
public class Book {
    //Basic information about a book
    private String BookName;
    private String BookAuthor;
    private Double ISBN;

//constructor to intialize the the above details 
public Book( String BookName, String BookAuthor,Double ISBN){
    this.BookName=BookName;
    this.BookAuthor=BookAuthor;
    this.ISBN=ISBN;
}
//displaying book details using the below method
public void displaybookdetails(){
    System.out.println("Book Name :"+BookName);
    System.out.println("Book Author :"+BookAuthor);
    System.out.println("Book ISBN :"+ISBN);
}
}
//child class to add extra features to book
