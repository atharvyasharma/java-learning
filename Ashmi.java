//package sample;
 class Author {
	int id;
	String name;
	int age;
	public Author(int id , String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	public void printAddress() {
		System.out.println("author id: "+ id);
		System.out.println("Name: "+ name);
		System.out.println("Age: "+ age);
	}
}

 class Book {
	int price;
	String title;
	
	Author author;	//Aggregation: Class having entity reference of another class
	
	public Book() {
		
	}

	public Book(int price, String title, Author author) {
		super();
		this.price = price;
		this.title = title;
		this.author = author;
	}
	
	public void printBookInfo() {
		System.out.println(" Book Title: "+ title);
		System.out.println(" Book Price: "+ price);
		System.out.println("Author: "+ author);
		
	}
}

 public class Ashmi {

	public static void main(String[] args) 
	{
		Author a1 = new Author(123,"Stephan",49);
		
		Book e1 = new Book (500, "Treasure Island", a1);
		e1.printBookInfo();
		
		Book e2 = new Book();
		e2.title = "The Alchemist";
		e2.price = 700;
		e2.printBookInfo();

	}

}
