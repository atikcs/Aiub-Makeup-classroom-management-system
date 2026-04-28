import java.lang.*;
import javax.swing.*;

public interface MessageBox {
    public static void getInsertMsg(){
        JOptionPane.showMessageDialog(null, "Classroom Reserved successfully");
    }
    public static void getDeleteMsg(){
        JOptionPane.showMessageDialog(null,"Reservation deleted successfully");
    }
    public static void getUpdateMsg(){
        JOptionPane.showMessageDialog(null,"Reservation updated successfully");
    }
    public static void getErrorMsg(){
        JOptionPane.showMessageDialog(null, "Something went wrong");
    }
	public static void getValidInfo(){
        JOptionPane.showMessageDialog(null, "Please enter all information");
    }
}
