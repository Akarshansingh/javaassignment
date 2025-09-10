

public class Newpat{
    public static void main(String[] args) {
        int n=5;
        /* 
        
        for(int i=1;i<=n;i++){                         12345
                                                       1234
            for(int j=1;j<=n-i+1;j++){                 123
                System.out.print(j);                   12
            }                                          1
            System.out.println();
        } /* */
         /* 
         for(int i=1;i<=n;i++){                   1
            for(int j=1;j<=i;j++){                0 1
                if((i+j)%2==0)                    1 0 1
                System.out.print("1");            0 1 0 1
                    else{                         1 0 1 0 1
                    System.out.print("0");
                }
            }
            System.out.println();
         }/* */
         /* 
         int num=0;
         for(int i=1;i<=n;i++){                          1
            for(int j=1;j<=i;j++){                       2 3
                System.out.print(" "+num);               4 5 6
                                                         7 8 9 10                                        
                num++;                                   11 12 13 14 15
                
            }
            System.out.println();
         } /* */
          /* 

         for(int i=1;i<=n;i++){                1           
            for(int j=1;j<=i;j++){             1 2
                System.out.print(j);           1 2 3
            }                                  1 2 3 4
            System.out.println();              1 2 3 4 5
          }/* */
          
         
   
    }
}


