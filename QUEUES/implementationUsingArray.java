class myQueue<t>{
    private Object[] arr;
    private int st;
    private int end;
    private int size;
    public myQueue(){
        arr = new Object[10];
    }

    public void add(t element){
        if(end < arr.length){
            arr[end] = element;
            size++;
            end++;
        }else{
            System.out.println("Element can not be added Queue is full. ");
        }
    }

    public t remove(){
        if(size == 0){
            return null;
        }
        if(end > st){
            st++;
            size--;
            return (t)arr[st-1];
        }else{
            end++;
            st++;
            size--;
            return (t)arr[st-1];
        }
    }

    public t peek(){
        return (t)arr[size];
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
        for(int i = st; i<end; i++){
            System.out.println(arr[i]);
        }
    }
}
public class implementationUsingArray {
    public static void main(String[] args) {
        myQueue<Integer> obj = new myQueue<>();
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
        obj.add(11);


        // System.out.println(obj.size());
        // obj.display();

        System.out.println(obj.size());
        obj.display();

        myQueue<String> obj1 = new myQueue<>();
        obj1.add("Ayush");
        obj1.add("Pratyush");
        obj1.display();

    }
}














