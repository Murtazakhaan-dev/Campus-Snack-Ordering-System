package OriginalSourceCode;
import java.util.*;
public class CampusCrate {
    



String n,p,a;
double price;
String item;
int quantity;
double total;
String status="Pending";

ArrayList<String> orders=new ArrayList<>();

// Student information
void addStudent(String x,String y,String z){
n=x;p=y;a=z;
System.out.println(n+" "+p+" "+a);
}

// Food item information
void addSnack(String x,double y){
item=x;price=y;
System.out.println(item+" "+price);
}

void placeOrder(String student,String phone,String address,
String snack,double cost,int qty,String payment,
String discountCode,int day){

double bill=0;
double tax=0;
double discount=0;

// Calculate order bill
for(int i=0;i<qty;i++){
bill=bill+cost;
}

tax=bill*0.05;
bill=bill+tax;

if(bill>1000 && discountCode.equals("STUDENT"))
discount=bill*0.10;
else if(bill>500 && discountCode.equals("STUDENT"))
discount=bill*0.05;
else if(bill<0 || qty<=0 || cost<=0)
System.out.println("Invalid order");
else
discount=0;

bill=bill-discount;

if(payment.equals("Cash")){
System.out.println("Cash payment: "+bill);
}
else if(payment.equals("Card")){
System.out.println("Card payment: "+bill);
}
else{
System.out.println("Invalid payment");
}

if(day==6 || day==7)
System.out.println("Weekend order");

System.out.println("Student: "+student);
System.out.println("Phone: "+phone);
System.out.println("Address: "+address);
System.out.println("Snack: "+snack);
System.out.println("Quantity: "+qty);
System.out.println("Total: "+bill);

orders.add(student+" "+snack+" "+bill);
status="Completed";

}

// Calculate another bill
void calculateStudentBill(double amount){
double tax=amount*0.05;
double finalAmount=amount+tax;
System.out.println("Bill: "+finalAmount);
}

// Calculate another bill
void calculateGuestBill(double amount){
double tax=amount*0.05;
double finalAmount=amount+tax;
System.out.println("Bill: "+finalAmount);
}

// Old unused method
void oldOrderMethod(){
System.out.println("Old order system");
}

// This is a method
void show(){
System.out.println("Showing orders");
}

// Cash payment
void cashPayment(double amount){
System.out.println("Cash received: "+amount);
}

// Card payment
void cardPayment(double amount){
System.out.println("Card charged: "+amount);
}

// Print receipt
void printReceipt(String name,String phone,
String address,String snack,int qty,
double price,double tax,double discount,
double total,String payment){
System.out.println(name+" "+phone+" "+address);
System.out.println(snack+" "+qty+" "+price);
System.out.println(tax+" "+discount+" "+total);
System.out.println(payment);
}

// Legal: All rights reserved.
// TODO: Add online payment later.
// WARNING: Do not process an order without checking payment.
// This method handles everything in the system.
// The value 0.05 is used for tax.
// This class contains all the important things.


 public static void main(String[] args) {

        CampusCrate app = new CampusCrate();

        app.addStudent("Ali", "03001234567", "Hostel A");

        app.addSnack("Burger", 350);

        app.placeOrder(
            "Ali",
            "03001234567",
            "Hostel A",
            "Burger",
            350,
            2,
            "Cash",
            "STUDENT",
            6
        );
    }
}

