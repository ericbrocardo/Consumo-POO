import javax.swing.JOptionPane;
import modal.consumo;

public class principal {

    public static void main(String[] args) {
//Declara e instância o objeto
         consumo com1 = new consumo();
//Entrada
        com1.setLitros(Double.parseDouble(JOptionPane.showInputDialog("Digite a base do triângulo")));
        com1.setQuilômetros(Double.parseDouble(JOptionPane.showInputDialog("Digite a altura do triângulo")));
//Saída
        JOptionPane.showMessageDialog(null, "O consumo do seu veiculo foi de: " + com1.getConsumo());
    }
}
