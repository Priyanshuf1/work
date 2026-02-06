import java.util.*;
class Maino{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
double p=sc.nextDouble();
int q=sc.nextInt();
double t=p*q;
double d=0;
if(t>=5000)d=0.10*t;
else if(t>=2000)d=0.05*t;
double a=t-d;
double gst=0.18*a;
double f=a+gst;
System.out.println(f);
}}
