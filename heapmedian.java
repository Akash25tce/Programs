class MedianFinder {
    PriorityQueue<Integer> left,right;
    public MedianFinder() {
        left=new PriorityQueue<>(Collections.reverseOrder());
        right=new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(left.size()==right.size())
        {
            left.add(num);
            right.add(left.poll()); 
        }
        else
        {
            right.add(num);
            left.add(right.poll());
        }
    }
    
    public double findMedian() {
        if(left.size()==right.size())
        {
            double res=(double)(left.peek()+right.peek())/2;
            return res;
        }
        else
        return right.peek();


    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */