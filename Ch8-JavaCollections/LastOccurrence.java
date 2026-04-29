import java.util.*;

public class LastOccurrence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         
        ArrayList<String> strings = new ArrayList<>();
        
        while (scanner.hasNext()) {
            String input = scanner.next();
           
            if (input.matches("[a-zA-Z]+")) {
                strings.add(input);
            } else {
                break;
            }
        }
        
        String elementToFind = scanner.next(); 
        int lastIndex = strings.lastIndexOf(elementToFind);
        
        if (lastIndex != -1) {
            System.out.println(lastIndex);
        } else {
            System.out.println("Element not found");
        }
        
        scanner.close();
    }
}


//output
// apple banana cherry banana orange banana $
// banana 
// 5

//more output
// apple banana cherry banana orange banana $
// grape    
// Element not found

//more output
// apple banana cherry banana orange banana $   
// apple
// 0

//more output
// apple banana cherry banana orange banana $   
// orange       
// 4

