package View;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    // Componentes de la interfaz
    private final JTextField nameField;
    private final JTextField grade1Field;
    private final JTextField grade2Field;
    private final JTextField grade3Field;
    private final JLabel resultLabel;
    private final JButton calculateButton;
    private final JButton clearButton;

    public MainFrame() {
        // Configurar la ventana principal
        setTitle("Calculadora de Promedio Académico - MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null); // Centrar la ventana

        // Crear el panel principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel para el título
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Calculadora de Promedio de Calificaciones");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titlePanel.add(titleLabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);

        // Panel para los campos de entrada
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(5, 2, 10, 10));

        // Etiquetas y campos de texto
        JLabel nameLabel = new JLabel("Nombre del estudiante:");
        nameField = new JTextField();

        JLabel grade1Label = new JLabel("Calificación 1 (0-10):");
        grade1Field = new JTextField();

        JLabel grade2Label = new JLabel("Calificación 2 (0-10):");
        grade2Field = new JTextField();

        JLabel grade3Label = new JLabel("Calificación 3 (0-10):");
        grade3Field = new JTextField();

        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(grade1Label);
        inputPanel.add(grade1Field);
        inputPanel.add(grade2Label);
        inputPanel.add(grade2Field);
        inputPanel.add(grade3Label);
        inputPanel.add(grade3Field);

        // Etiqueta para resultados
        JLabel resultTitleLabel = new JLabel("Resultado:");
        resultTitleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        resultLabel = new JLabel("Ingrese los datos y haga clic en Calcular");
        resultLabel.setForeground(Color.BLUE);

        inputPanel.add(resultTitleLabel);
        inputPanel.add(resultLabel);

        mainPanel.add(inputPanel, BorderLayout.CENTER);

        // Panel para los botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

        // Botón Calcular
        calculateButton = new JButton("Calcular");
        calculateButton.setFont(new Font("Arial", Font.BOLD, 14));
        calculateButton.setBackground(new Color(70, 130, 180));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setPreferredSize(new Dimension(120, 40));

        // Botón Borrar
        clearButton = new JButton("Borrar");
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.setBackground(new Color(220, 20, 60));
        clearButton.setForeground(Color.WHITE);
        clearButton.setPreferredSize(new Dimension(120, 40));

        buttonPanel.add(calculateButton);
        buttonPanel.add(clearButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Agregar el panel principal a la ventana
        add(mainPanel);
    }

    // ===== MÉTODOS GETTERS PARA EL CONTROLADOR =====

    public JButton getCalculateButton() {
        return calculateButton;
    }

    public JButton getClearButton() {
        return clearButton;
    }

    public String getStudentName() {
        return nameField.getText().trim();
    }

    public String getGrade1Text() {
        return grade1Field.getText().trim();
    }

    public String getGrade2Text() {
        return grade2Field.getText().trim();
    }

    public String getGrade3Text() {
        return grade3Field.getText().trim();
    }

    // ===== MÉTODOS SETTERS PARA MOSTRAR RESULTADOS =====

    public void setResult(String result, boolean isApproved) {
        resultLabel.setText(result);
        resultLabel.setForeground(isApproved ? new Color(0, 100, 0) : Color.RED);
    }

    public void clearFields() {
        nameField.setText("");
        grade1Field.setText("");
        grade2Field.setText("");
        grade3Field.setText("");
        resultLabel.setText("Ingrese los datos y haga clic en Calcular");
        resultLabel.setForeground(Color.BLUE);
        nameField.requestFocus();
    }

    public void showErrorMessage(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }

    public void showWarningMessage(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.WARNING_MESSAGE);
    }
}