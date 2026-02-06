class b6{
public static void main(String[] args){
int a=12,b=45;
int k=(a-b)>>31&1;
int max=a-k*(a-b);
System.out.println(max);
}}
