/**
 * Shows how try/catch/finally handles common runtime errors.
 * The finally block always runs, whether an error happened or not.
 */
public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        try {
            // Division by zero
            int i = 10/0 ;
        } catch (ArithmeticException e){
            System.out.println("Error 1");
        } finally {
            System.out.println("تنفيذ هذا السطر دائما(1)");
        }

        try {
            // Calling a method on null
            String y = null ;
            System.out.println(y.length());
        } catch (NullPointerException e){
            System.out.println("Error 2");
        } finally {
            System.out.println("تنفيذ هذا السطر دائما(2)");
        }

        try {
            // Index outside the array
            int[] x = {1, 2, 3} ;
            System.out.println(x[4]);
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Error 3");
        } finally {
            System.out.println("تنفيذ هذا السطر دائما(3)");
        }

        try {
            // Throwing our own exception for invalid data
            int age = -5;
            if (age < 0) {
                throw new IllegalArgumentException("العمر لا يمكن أن يكون أقل من صفر");
            }
            System.out.println("عمرك هو: " + age);
        } catch (IllegalArgumentException e) {
            System.out.println("Error 4 " + e.getMessage());
        } finally {
            System.out.println("انتهى فحص البيانات(4)");
        }
    }
}
