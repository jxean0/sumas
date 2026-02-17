import javax.swing.JOptionPane;

public class ejemplo1 {
    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("Tamaño del arreglo de placas"));
        int[] placas = new int[n];
        int suma = 0;

        for (int i = 0; i < n; i++) {
            placas[i] = Integer.parseInt(JOptionPane.showInputDialog("Placa[" + i + "]"));
            suma += placas[i];
            System.out.println("Posición " + i + ": " + placas[i]);
        }

        System.out.println("Suma total de placas: " + suma);
    }
}