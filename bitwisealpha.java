import java.util.*;

public class bitwisealpha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input: number of integers
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        
        List<Integer> num = new ArrayList<>();
        int res = 0;

       
        System.out.println("Enter the elements: ");
        for (int i = 0; i < n; i++) {
            int n1 = sc.nextInt();
            num.add(n1);
            res = res ^ n1; // XOR operation
        }

        int shift = 0;
        
        while ((res & (1 << shift)) == 0) {
            shift++;
        }

       int zg=0,og=0;
       for(int i=0;i<n;i++)
       {
        if((num.get(i) & (1<<shift))!=0)
        {
            og=og^num.get(i);
        }
        else{
            zg=zg^num.get(i);
        }
       }
       System.out.print(og+" "+zg);
    }
}
