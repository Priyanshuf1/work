class b3{
public static void main(String[] args){
int a=43,b=8,q=0;
boolean neg=(a<0)^(b<0);
a=Math.abs(a); b=Math.abs(b);
for(int i=31;i>=0;i--){
if((a>>i)>=b){
a-=b<<i;
q+=1<<i;
}
}
if(neg)q=~q+1;
System.out.println(q);
}}
