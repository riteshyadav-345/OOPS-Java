//Method OVERRIDIG

class shape {
    void draw(){
        System.out.println("Can't say shape type");
    }
}


class square extends shape  {
    
    @Override  //iska matlab ye hai ki ye method parent class me hona chahiye
    void draw(){
        super.draw();  //parent class ka method call karne ke liye
        System.out.println("Square shape");
    }
}

    class A1 {
        public static void main(String[] args) {
        
            shape obj = new square();
            obj.draw();
    
        }
    }

