class Solution {
    public int trap(int[] height) {
        int len=height.length;
        int left[]=new int[len];
        int right[]=new int[len];
        int leftmost=height[0];
        int rightmost=height[len-1];
        left[0]=leftmost;
        right[len-1]=rightmost;
        for(int i=1;i<len;i++)
        {
            if(leftmost<height[i])
            {
                leftmost=height[i];
            }
            left[i]=leftmost;
        }
        for(int i=len-2;i>=0;i--)
        {
            if(rightmost<height[i])
            {
                rightmost=height[i];
            }
            right[i]=rightmost;
        }
        int sum=0;
        for(int i=0;i<len;i++)
        {
            int min=Math.min(left[i],right[i]);
            sum+=(min-height[i]);
       // System.out.println(right[i]+" hi");
        //System.out.println(left[i]);
        }

return sum;
    }
}

//type2
class Solution {
    public int trap(int[] height) {
        int len=height.length;
        int left=0;
        int right=len-1;
        int leftmost=height[0];
        int rightmost=height[len-1];
        int water=0;
       while(left<right)
       {
        if(leftmost<=rightmost)
        {
            water+=(leftmost-height[left++]);
            leftmost=Math.max(leftmost,height[left]);
        }
        else
        {
            water+=(rightmost-height[right--]);
            rightmost=Math.max(rightmost,height[right]);
        }
       }

return water;
    }
}