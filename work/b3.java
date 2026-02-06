class b3{
public static void main(String[] args){
int a=6,b=4,res=0;
boolean neg=(a<0)^(b<0);
a=Math.abs(a); b=Math.abs(b);
while(b!=0){
if((b&1)==1)res+=a;
a<<=1;
b>>=1;
}
if(neg)res=~res+1;
System.out.println(res);
}}
