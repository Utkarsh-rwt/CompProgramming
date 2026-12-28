import java.util.Scanner;


public class B1474 {


    public static  boolean valid(int n,int d){
         
         int prev = 1 ;
         int count = 1 ;
        
         for(int i = 2 ;  i<= n ; i++){
            if(n%i==0) {
                if(Math.abs(i-prev)<d) return false ;
               
                prev  = i;
                count ++;

            }
                
         }

         if(count < 4 ) return false ;

        return true ;
    }
    
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t>0){

            int d = sc.nextInt();

           int low = 6;
           int high = Integer.MAX_VALUE;

           while(low<=high){
            int mid = (high - low)/2 + low;
            if(valid(mid,d)) high = mid-1;
            else low = mid + 1 ;
            }


            System.out.println(low);

            t--;

        }
        sc.close();

        

    }


}
