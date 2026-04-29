class This{
    This(){  
        System.out.println("Learn Coding");
    }
    This(int a){
        this();
        System.out.println(a);
    }

    public static void main(String[] args) {
        This obj = new This(100);
    }
}



