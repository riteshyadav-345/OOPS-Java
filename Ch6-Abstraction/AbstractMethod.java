abstract class Programming {
    public abstract void Developer();
    public abstract void Rank();
}

abstract class Python extends Programming {
    @Override
    public void Developer() {
        System.out.println("Python Developer");
    }
}
 class Java extends Python {
    @Override
    public void Rank() {
        System.out.println("2nd");
    }
}

public class AbstractMethod {
    public static void main(String[] args) {
         Programming obj = new Java();
        obj.Developer();
        obj.Rank();
    }
}