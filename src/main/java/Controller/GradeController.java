package Controller;

import Model.ICalculable;
import View.MainFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GradeController implements ActionListener {

    private final ICalculable model;
    private final MainFrame view;

    public GradeController(ICalculable model, MainFrame view) {
        this.model = model;
        this.view = view;

        // Registrar este controlador como listener de los botones de la vista
        this.view.getCalculateButton().addActionListener(this);
        this.view.getClearButton().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == view.getCalculateButton()) {
            handleCalculate();
        } else if (e.getSource() == view.getClearButton()) {
            handleClear();
        }
    }

    private void handleCalculate() {
        try {
            // Obtener datos de la vista
            String studentName = view.getStudentName();
            String grade1Text = view.getGrade1Text();
            String grade2Text = view.getGrade2Text();
            String grade3Text = view.getGrade3Text();

            // Validar nombre usando el modelo
            if (studentName.isEmpty()) {
                view.showWarningMessage("Error de entrada",
                        "Por favor, ingrese el nombre del estudiante.");
                return;
            }

            // Convertir y validar calificaciones
            double grade1 = parseAndValidateGrade(grade1Text, "Calificación 1");
            double grade2 = parseAndValidateGrade(grade2Text, "Calificación 2");
            double grade3 = parseAndValidateGrade(grade3Text, "Calificación 3");

            if (grade1 < 0 || grade2 < 0 || grade3 < 0) {
                return; // Ya se mostró un mensaje de error
            }

            // Usar el modelo para calcular
            double average = model.calculateAverage(grade1, grade2, grade3);
            String status = model.determineStatus(average);

            // Formatear resultado
            String result = String.format(
                    "<html><div style='text-align: center;'>" +
                            "<b>%s</b><br>" +
                            "Promedio: <b>%.2f</b><br>" +
                            "Estado: <b>%s</b>" +
                            "</div></html>",
                    studentName, average, status
            );

            // Mostrar resultado en la vista
            view.setResult(result, status.equals("Aprobado"));

        } catch (NumberFormatException ex) {
            view.showErrorMessage("Error de formato",
                    "Por favor, ingrese valores numéricos válidos para las calificaciones.");
        }
    }

    private double parseAndValidateGrade(String text, String fieldName) {
        if (text.isEmpty()) {
            view.showWarningMessage("Error de entrada",
                    "Por favor, ingrese un valor para " + fieldName + ".");
            return -1;
        }

        try {
            double grade = Double.parseDouble(text);

            if (!model.isValidGrade(grade)) {
                view.showWarningMessage("Error de validación",
                        fieldName + " debe estar entre 0 y 10.");
                return -1;
            }

            return grade;
        } catch (NumberFormatException e) {
            throw e;
        }
    }

    private void handleClear() {
        view.clearFields();
    }
}