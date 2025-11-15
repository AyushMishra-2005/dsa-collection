class myQueue2<t>{
    private Object[] arr;
    private int st;
    private int end;
    private int size;
    public myQueue2(){
        arr = new Object[10];
    }

    public void add(t element){ 
        int n = arr.length;
        if(size == 0){
            arr[end] = element;
            size ++;
        }
        else if(size == n){
            System.out.println("Queue is full");
        }
        else if(end < n-1){
            end++;
            arr[end] = element;
            size++;
        }else if(end == n-1){
            end = 0;
            arr[0] = element;
            size++;
        }
    }

    public t remove(){
        int n = arr.length;
        if(size == 0){
            return null;
        }
        else if(st < n - 1){
            t temp = (t)arr[st];
            st++;
            size--;
            return temp;
        }
        else if(st == n - 1){
            st = 0;
            size --;
            return (t)arr[st];
        }
        return null;
    }

    public t peek(){
        return (t)arr[st];
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        if(size == 0){
            return true;
        }
        return false;
    }

    public void display(){
        if(end < arr.length - 1 && end > st){
            for(int i = st ; i <= end; i++){
                System.out.println(arr[i]);
            }
        }
        else{
            for(int i = st; i<arr.length; i++){
                System.out.println(arr[i]);
            }
            for(int i = 0; i<=end ;i++){
                System.out.println(arr[i]);
            }
            
        }
    }
    public void display2(){
        
    }
}

public class CircularQueue {
    public static void main(String[] args) {
        myQueue2<Integer> obj = new myQueue2<>();
        obj.add(1);
        obj.add(2);
        obj.add(3);
        obj.add(4);
        obj.add(5);
        obj.add(6);
        obj.add(7);
        obj.add(8);
        obj.add(9);
        obj.add(10);

        obj.remove();
        obj.remove();
        obj.remove();
        obj.remove();
        obj.remove();
        
        obj.add(11);
        obj.add(12);
        obj.add(13);
        obj.add(14);
        obj.add(15);
       
        obj.display();
        System.out.println(obj.size());
        

    }
}






























































