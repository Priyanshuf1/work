import java.util.*;
class sixth{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
double bal=sc.nextDouble();
double w=sc.nextDouble();
if(w%100==0 && bal-w>=1000)System.out.println("Success");
else System.out.println("Failure");
}}
