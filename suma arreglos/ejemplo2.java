import javax.swing.JOptionPane;

public class ejemplo2 {
    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("Tamaño del arreglo de repuestos"));
        int[] repuestos = new int[n];
        int suma = 0;

        for (int i = 0; i < n; i++) {
            repuestos[i] = Integer.parseInt(JOptionPane.showInputDialog("Repuesto[" + i + "]"));
            suma += repuestos[i];
            System.out.println("Posición " + i + ": " + repuestos[i]);
        }

        System.out.println("Suma total de repuestos: " + suma);
    }
}