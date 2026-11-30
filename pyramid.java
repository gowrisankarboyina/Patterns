import java.util.*;
//RadhaKrishna
import java.util.*;
void pyramid(int n){
    
    for( int i=1;i<=n;i++){
        for(int k=n-i;k>=0 && k<=n-1;k--){
        System.out.print(" ");
    }
        for(int j =1;j<=i;j++){
            System.out.print("* ");
        }
        System.out.println("");
    }
}
 public  void main(String [ ] args ){
    Scanner sc = new Scanner(System.in);
    int str = sc.nextInt();
    pyramid(str);
sc.close();
}
