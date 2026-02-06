class b1{
public static void main(String[] args){
int a=5,b=7;
while(b!=0){
int c=a&b;
a=a^b;
b=c<<1;
}
System.out.println(a);
}}
