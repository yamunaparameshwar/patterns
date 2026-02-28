public class Inequ {
    
    public static void main(String[] args) {
        int i,j,k;
        int n=10;
        for(i=n;i>=n;i--)
        {
            for(j=0;j<=n-i;j++)
            {

                
            System.out.print(" ");

            }
            for(k=0;k<=i;k++){
                System.out.print("*"+" ");

            }
            System.out.println(" ");

        }
        for(i=0;i<=n;i++){


            for(j=0;j<=n-i;j++)
            {

                
            System.out.print("");

            }
            for(k=0;k<=i;k++){
                System.out.print("*");

            }
            System.out.println("");
        }
    }
}

