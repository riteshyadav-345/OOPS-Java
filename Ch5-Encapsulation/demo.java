//JAVA ENCAPSULATION


class A{
      private int value;  //data hiding
      public void setValue(int x){  // data abstraction
                value =x;
      }

      public int getValue (){
            return value;
      }
}

class demo{
    public static void main(String[] args) {
        A obj = new A();
        //obj.value = 50; //error because value is private
        //System.out.println(obj.Value); //error because value is private
        obj.setValue(100);
        System.out.println(obj.getValue());
        

    }
}
