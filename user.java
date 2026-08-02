import java.util.*;
class Login {
    public static void main(String args[]) {
        Scanner sc  = new Scanner(System.in);
        String username,password;
        System.out.println("Enter Username: ");
        username = sc.nextLine();
        System.out.println("Enter Password: ");
        password = sc.nextLine();
        if(username.equals("Mythu")) {
            if(password.equals("9876123")) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Wrong Password");
            } 
        } else {
            if(password.equals("9876123")) {
                System.out.println("Wrong Username");
            } else {
                 System.out.println("Both Username and Password are Wrong");
            }
        }
    }
}