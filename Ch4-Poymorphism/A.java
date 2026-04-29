//METHOD OVERLOADING
class A{
    int add(){
        int a=10,b=20,c;
        c=a+b;
        System.out.println(c);
        return c;
    }

     void add(int x,int y){
        int c;
        c=x+y;
        System.out.println(c);
    }

     void add(int x,double y){
        double c ;       
         c=x+y;
        System.out.println(c);
    }

    public static void main(String[] args) {
        A obj = new A();
        obj.add(100,200);
        obj.add(100,12.5);
        int add=obj.add();
        System.out.println(add);
        
    }
}  
