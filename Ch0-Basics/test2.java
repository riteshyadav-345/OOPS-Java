//method 2 - Object creation inside the main

class demo{
    int a=10;
    String name = "Ritesh Yadav";

    void Show(){
        System.out.println(a+" "+name);
    }

}
    class test2{  //it is main function
        public static void main(String[] args) {
            
        
        demo r;
        r = new demo();
        r.Show();
    }
}