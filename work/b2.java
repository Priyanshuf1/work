class b2{
public static void main(String[] args){
int a=15,b=5;
b=~b+1;
while(b!=0){
int c=a&b;
a=a^b;
b=c<<1;
}
System.out.println(a);
}}
