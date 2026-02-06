import java.util.*;
class tenth{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
String u="admin";
String p="1234";
int t=0;
while(t<3){
String iu=sc.next();
String ip=sc.next();
if(iu.equals(u)&&ip.equals(p)){
System.out.println("Login Success");
return;
}else{
t++;
System.out.println("Wrong");
}
}
System.out.println("Locked");
}}
