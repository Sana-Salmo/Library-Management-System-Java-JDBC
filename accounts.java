public class accounts {
    public int account_id;
    public String name;
    public String email;
    private int age;
    private char gender;
    private String phoneNumber;
    protected String password;
    public books checkouts;
    public int num_books_checkedOut = 0;

    public accounts(int account_id, String name, String email, int age, 
    char gender, String phoneNumber, int num_books_checkedOut){
        this.account_id = account_id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.num_books_checkedOut = num_books_checkedOut;
    }

    public void check(int bID){
        this.checkouts = new books(12345678, " ", " ", " ", " ", " ", " ", " ", " ", " ", "checked");
        this.num_books_checkedOut =+ 1;
    }

    public void getCheckedItems(){
        //shows everything the person checked out
    }

    public void getCheckedBooks(){
        //shows books the person checked out
    }

    public void getCheckedDevices(){
        //shows books the person checked out
    }
     public void getNumBooksChecked(){
        //shows books the person checked out
    }
    public void getNumdevicesChecked(){
        //shows books the person checked out
    }



    // function:
   /*  public void setcheckoutsB(int checkoutsB) {
        if (checkoutsB < 5) {
            this.checkoutsB = this.checkoutsB + 1;
        } else {
            System.out.println("you reached the mamximum capacity of checked-out books...");
        }
    }*/

   /* public int getcheckousB() {
        return this.checkoutsB;
    }*/

    // getter & setter for age:
    public void setage(int age) {
        if (age >= 12 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("invalid age...");
        }
    }

    public int getage() {
        return this.age;
    }

    // getter & setter for gender:
    public void setGender(char gender) {
        if (gender == 'M' || gender == 'F') {
            this.gender = gender;
        } else {
            System.out.println("You need to enter 'M' or 'F'...");
        }
    }

    public int getGender() {
        return this.gender;
    }

    // getter & setter for phoneNumber:
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.length() == 10) {
            this.phoneNumber = phoneNumber;
        } else {
            System.out.println("wrong phoneNumber");
        }
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }
}

// college-> undergrad, grad
/*class students extends accounts { // composision
    public String institution; 
    private String level; // school, college

    // getter & setter for student.level
    public void setlevel(String level) {
        if (level == "Middle School" || level == "High School" || level == "college") {
            this.level = level;
            System.out.println("level correct");
        } else {
            System.out.println("Enter a valid level");
        }public class accounts {
    public int account_id;
    public String name;
    public String email;
    private int age;
    private char gender;
    private String phoneNumber;
    protected String password;
    public books checkouts;
    public int num_books_checkedOut = 0;

    public accounts(int account_id, String name, String email, int age, 
    char gender, String phoneNumber, int num_books_checkedOut){
        this.account_id = account_id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.num_books_checkedOut = num_books_checkedOut;
    }

    //public void check(int bID){
    //    bID = this.checkouts.ISBN;
    //    this.checkouts = new books(bID, " ", " ", " ", " ", " ", " ", " ", " ", " ", "checked out");
    //    this.num_books_checkedOut =+ 1;
    //    
    //}

    public void getCheckedItems(){
        //shows everything the person checked out
    }

    public void getCheckedBooks(){
        //shows books the person checked out
    }

    public void getCheckedDevices(){
        //shows books the person checked out
    }
     public void getNumBooksChecked(){
        //shows books the person checked out
    }
    public void getNumdevicesChecked(){
        //shows books the person checked out
    }

    //-----------------------------------------------------------//
    // getter & setter for age:
    public void setage(int age) {
        if (age >= 12 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("invalid age...");
        }
    }

    public int getage() {
        return this.age;
    }

    // getter & setter for gender:
    public void setGender(char gender) {
        if (gender == 'M' || gender == 'F') {
            this.gender = gender;
        } else {
            System.out.println("You need to enter 'M' or 'F'...");
        }
    }

    public int getGender() {
        return this.gender;
    }

    // getter & setter for phoneNumber:
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.length() == 10) {
            this.phoneNumber = phoneNumber;
        } else {
            System.out.println("wrong phoneNumber");
        }
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }
}

// college-> undergrad, grad
class students extends accounts { 
    public String institution; 
    private String level;

    // getter & setter for student.level
    public void setlevel(String level) {
        if (level == "Middle School" || level == "High School" || level == "college") {
            this.level = level;
            System.out.println("level correct");
        } else {
            System.out.println("Enter a valid level");
        }
    }
     public String getlevel() {
        return this.level;
    }
}

class faculty extends accounts {
    public double salary;
    private String shift;
    public String position;

    // getter & setter for faculty.shift
     public void setshift(String shift) {
        if (shift == "Morning" || shift == "Afternoon") {
            this.shift = shift;
        } else {
            System.out.println("You need to spesify Morning or Afternoon shift...");
        }
    }

    public String getshift() {
        return this.shift;
    }
}


    }
     public String getlevel() {
        return this.level;
    }
}

class faculty extends accounts {
    public double salary;
    private String shift;
    public String position;

    // getter & setter for faculty.shift
     public void setshift(String shift) {
        if (shift == "Morning" || shift == "Afternoon") {
            this.shift = shift;
        } else {
            System.out.println("You need to spesify Morning or Afternoon shift...");
        }
    }

    public String getshift() {
        return this.shift;
    }
}

class visitors extends accounts {
}*/
