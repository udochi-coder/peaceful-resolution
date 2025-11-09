import java.util.Scanner;
public class Login{
public static void main(String[]args){
Scanner input=new Scanner(System.in);
String username="Udochi";
int pincode=123456;
System.out.print("Enter username: ");
String enteredusername=input.nextLine();
System.out.print("Enter pincode: ");
int enteredpincode=input.nextInt();
if(enteredusername.equals(username) && enteredpincode ==pincode){
System.out.println("Login Successful");
}
else{
System.out.println("Login Failed");
}
}
}

