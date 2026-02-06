import java.util.*;
class second{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
double b=sc.nextDouble();
double hra,da;
if(b>=30000){
hra=0.20*b;
da=0.15*b;
}else{
hra=0.10*b;
da=0.08*b;
}
double pf=0.12*b;
double net=b+hra+da-pf;
System.out.println(net);
}}
