    import java.util.Scanner;
    import java.util.Arrays;
    
    public class Main{
        
        /*public static int squareuser(Scanner sc){
            System.out.println("Enter the number: ");
            String num = sc.nextLine();
            int numInt = Integer.parseInt(num);
            return (int) Math.pow(numInt,2);
            */
            
        public static int[] revArr(int[] arr){
            //System.out.println("[");
            int [] mod = new int[5];
            for(int i=0; i<arr.length;i++)
               mod[i] = arr[arr.length-1-i];
                
            return mod;
                
            
            //System.out.println("]");
        }
    
            
        
        public static void main (String[] args) {
            
            
            int[] myArray = {1,2,3,4,5};
            int[] revArray = revArr(myArray);
            
            System.out.println(Arrays.toString(revArray));
           /* Scanner sc = new Scanner(System.in);
            int sq = squareuser(sc);
            System.out.println(sq);
            */
            /*System.out.println("What is your name: ");
            String name =sc.nextLine();
            System.out.println("How old are you? ");
            String agestr = sc.nextLine();
            int age= Integer.parseInt(agestr);
            System.out.printf("Hello %s, you told me that you are %d years old %s %n",name,age,agestr);
            
            */
            
            //int a =sc.nextInt();
            //long b = sc.nextLong();
            //float c = sc.nextFloat();
            //double d = sc.nextDouble();
            //String e = sc.next();
            //String f= sc.nextLine();
            
            
            //System.out.println(a+b+c+d+e+f);
        }
    }
        
