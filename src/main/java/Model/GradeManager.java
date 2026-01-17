package Model;

/**
 * Clase que implementa la lógica de negocio para el cálculo de promedios
 * y determinación del estado académico.
 */
public class GradeManager implements ICalculable {

    @Override
    public double calculateAverage(double n1, double n2, double n3) {
        // Calcula el promedio de las tres calificaciones
        return (n1 + n2 + n3) / 3.0;
    }

    @Override
    public String determineStatus(double average) {
        // Determina si está aprobado o reprobado
        if (average >= 7.0) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

    @Override
    public boolean isValidGrade(double grade) {
        // Valida que la calificación esté entre 0 y 10
        return grade >= 0.0 && grade <= 10.0;
    }

    /**
     * Valida el nombre del estudiante (solo letras y espacios)
     * @param name nombre a validar
     * @return true si el nombre es válido
     */
    public boolean isValidName(String name) {
        return name != null && name.matches("[a-zA-Z ]+") && !name.trim().isEmpty();
    }
}