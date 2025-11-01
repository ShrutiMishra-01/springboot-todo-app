import java.util.*;

public class url {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
           int size =sc.nextInt();
              int numbers[]= new int[size];
              // input
              for(i=0;i<size;i++){
                numbers[i]=sc.nextInt();
              }
                   int max=Integer.MIN_VALUE;
                   int min=Integer.MAX_VALUE;
                   for(inti=0;i<numbers.length;i++) {
                    if(numbers[i] < min ){
                        min = numbers[i];

                    }
                    if(numbers[i] > max ){
                        max = numbers[i];

                   }
                }
                System.out.println("largest number is :" + max );
                System.err.println("smallest number is :"+ min);
            }
        }
        