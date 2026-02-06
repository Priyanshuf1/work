import java.util.*;
class seventh{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int r=0,s=0,c=0;
int t=n;
while(t!=0){
int d=t%10;
r=r*10+d;
s+=d;
c++;
t/=10;
}
System.out.println(r);
System.out.println(s);
System.out.println(c);
}}
