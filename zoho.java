import java.util.*;
class zoho
{
    public static void main(String args[])
    {
        int max=0,sec=0,count=0;
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
       // System.out.println(str.length());
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=' '){

                count++;
            }
            else{
               System.out.println(count);
            //count=0
            if(max<count){
                sec=max;
                max=count;
            }
            else{
                if(count<sec)
                {
                    sec=count;
                }
            }
            count=0;
            }
            }
            System.out.println(max+" "+sec);
        
        }



    }
