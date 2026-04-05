import javax.swing.JOptionPane;
public class Main {

    public static void main(String[] args) {
       int numero;
       numero = Integer.parseInt(JOptionPane.showInputDialog(" Digite o numero"));
       
       if (numero % 10 == 0 ){
           JOptionPane.showMessageDialog(null," Numero divisivel por 10 ");
       }else
       if ( numero % 5 == 0 ){
           JOptionPane.showMessageDialog(null," Numero divisivel por 5");
       }else
       if ( numero % 2 == 0 ){
           JOptionPane.showMessageDialog(null," Numero divisivel por 2 ");
       }else
            JOptionPane.showMessageDialog(null," Numero nao é divisivel por 10, 5 ou 2 ");
    
    }
}
