//method 1 - Object creation  outside the main

class demo{
    int a=10;
    String name = "Ritesh Yadav";

    void Show(){
        System.out.println(a+" "+name);
    }

}
    class test{  //it is main function
        public static void main(String[] args) {
            
        
        demo r = new demo();
        r.Show();
    }
}