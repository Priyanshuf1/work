import java.util.*;
class ninth{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int a=sc.nextInt();
int b=sc.nextInt();
for(int i=a;i<=b;i++){
if(i<2)continue;
int f=0;
for(int j=2;j*j<=i;j++){
if(i%j==0){f=1;break;}
}
if(f==0)System.out.print(i+" ");
}
}}
