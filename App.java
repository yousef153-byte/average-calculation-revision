 import java.util.Scanner;

 public class App {
    public static void main (String []args)
{
Scanner input = new Scanner (System.in) ; 
int m,n,b,total ;
double averag ;
System.out.println("enter 3 numbers");
m = input.nextInt() ;
n = input.nextInt() ;
b = input.nextInt() ;
 total = sum ( m  , b  , n) ; 
averag = average (m , b, n ) ;
display ( total ,  averag ) ;

}

//sumation function with 3 numbers input 
public static int sum (int a  , int b  , int c) {

return a + b + c ;
}
// average function with 3 numbers 
public static double average ( int a , int b , int c )
{

return sum(a, b, c)/3 ;
}
public static void display ( int s , double a )
{
System.out.println("the sum of the 3 numbers "+ s );
System.out.println("the average of the 3 numbers"+ a );
}}
