public class books{          
    
    private int ISBN;
    public String title;
    public String author;
    public String pulisher;
    public String edition;
    public String size;
    private String language;
    public String year;
    public String pageNum;
    public String genre;
    private String status;

    //-----------------------------------------------------------//
    // class books constructor:
    public books(int ISBN, String title, String author, String publisher, String edition,
     String size, String language, String year,String pageNaum, String genre, String status){
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        this.pulisher = publisher;
        this.edition = edition;
        this.size = size;
        this.language = language;
        this.year = year;
        this.pageNum = pageNaum;
        this.genre = genre;
        this.status = status;
    }

    //-----------------------------------------------------------//
    // methods: checkout, return
    // checkout:
    public void checkoutBook() {
        if (this.status.equals("available")) {
            this.status = "checked out";
            System.out.println("Book with ISBN " + this.ISBN + " has been checked out.");
        } else {
            System.out.println("Book with ISBN " + this.ISBN + " is not available for checkout.");
        }
    }

    // return:
    public void returnBook() {
        if (this.status.equals("checked out")) {
            this.status = "available";
            System.out.println("Book with ISBN " + this.ISBN + " has been returned.");
        } else {
            System.out.println("Book with ISBN " + this.ISBN + " is not checked out.");
        }
    }

    //-----------------------------------------------------------//
    // setters & getters:
    //language setter & getter:
    public void setlanguage(String language){
        if (language == " English" || language=="Arabic"){
            this.language=language;
        }
        else{System.out.println("You need to select Arabic language or English language...");}
    }
    public String getlanguage(){
        return this.language; 
    }

    //status setter & getter:
    public void setstatus(String status){
        if (status == "available" || status=="checkout"){
            this.status=status;
        }
        else{System.out.println("You need to enter avilable or checkout...");}
    }
    public String getstatus(){
        return this.status; 
    }

    // ISBN setter & getter:
    public void setISBN(int ISBN){
        if (ISBN > 0){
            this.ISBN = ISBN;
        } else{
            System.out.println("Book ISBN has to be a positive number..");
        }
    }
    public int getISBN(){
        return this.ISBN;
    }
}

