class Demo{
    private int [] array;
    private int size;
    private int capacity;

    public Demo(){
        array=new int[5];
        this.size=0;
        this.capacity=5;
    }

    // get size
    public int size(){
        return size;
    }

    // get element
    public int get(int index){
        if(index<0 || index>capacity){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return array[index];
    }


    // set Element
    public void set(int index,int value){
        if(index<0 || index<capacity){
            System.out.println("Invalid Index");
        }else{
            array[index]=value;
            System.out.println("Value Added!");
            size++;
        }

    }

    // add element

    public void add(int value){
        if(size==0){
            array[size]=value;
            size++;
        }else if(size>=capacity){
            reSize();
            array[size+1]=value;
            size++;
        }else{
            array[size]=value;
            size++;
        }
    }

    // insert element
    public void insert(int index,int value){
        if(index<0){
            System.out.println("Invalid index");
        }else{
            reSize();
            int newArray[]=new int[array.length];
            for(int j=0, i=0; i<array.length && j<newArray.length;i++,j++){
                if(j==index){
                    newArray[j]=value;
                    i--;
                }else{
                    newArray[j]=array[i];
                }
            }
            size++;
            capacity++;
            array=newArray;
        }
    }

    // remove element
    public void remove(int index){
        if(index<0 || index>capacity){
            System.out.println("Invalid Index");
        }else{
            int newArray[]=new int[array.length];
            for(int j=0,i=0; i<array.length && j<newArray.length;i++){
                if(i==index){
                    continue;
                }else{
                    newArray[j]=array[i];
                    j++;
                }
            }
            array=newArray;
            size--;
        }
    }

    // find element
    public boolean find(int value){
        for(int i=0; i<array.length;i++){
            if(array[i]==value){
                return true;
            }
        }

        return false;
    }


    // resize array
    public void reSize(){
        int newArray[]=new int[array.length+5];
        for(int i=0; i<array.length;i++){
            newArray[i]=array[i];
        }
        array=newArray;
        capacity=array.length*2;
    }

    // print array
    public void print(){
        System.out.print("[");
        for(int i=0; i<array.length;i++){
            System.out.print(array[i]+", ");
        }
        System.out.print("\b\b]");
        System.out.println();
    }



    public static void main(String args[]){
        Demo arr=new Demo();

        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.print();


        arr.insert(1,20);
        System.out.println(arr.get(1));

        arr.set(8,100);
        arr.print();


        arr.remove(2);
        arr.print();

        arr.find(200);

    }
}