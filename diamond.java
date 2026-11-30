import java.util.*;
void diamond(int n)
{
    int eq = (n+1)/2;
    int spc=eq-1;
    for( int i=1;i<=n;i++)
    {
        if(i <= eq)
        {
            for(int k=spc;   k>0;    k--)
            {
                System.out.print(" ");
            }
            spc--;
            for(int j =1;j<=i;j++)
            {
                System.out.print("* ");
            }
        }else if (i>eq){
           for(int p =1;p<=(i-eq);p++)
            {           
                System.out.print(" ");
            }
            for(int r=(n+1)-i;   r>0;    r--)
            {
                System.out.print("* ");
            } 
        }
    System.out.println("");
    }
}
 public  void main(String [ ] args ){
    Scanner sc = new Scanner(System.in);
    int str = sc.nextInt();
    //int eq = str/2;
    diamond(str);
sc.close();
}