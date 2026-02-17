import javax.swing.JOptionPane;

public class ejemplo3 {
    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("Tamaño del arreglo de carros"));
        int[] carros = new int[n];
        int suma = 0;

        for (int i = 0; i < n; i++) {
            carros[i] = Integer.parseInt(JOptionPane.showInputDialog("Carro[" + i + "]"));
            suma += carros[i];
            System.out.println("Posición " + i + ": " + carros[i]);
        }

        System.out.println("Suma total de carros: " + suma);
    }
}