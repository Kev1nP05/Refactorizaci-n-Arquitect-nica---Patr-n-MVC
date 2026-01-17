package Model;

/**
 * Interfaz que define las operaciones para calcular el promedio
 * y determinar el estado académico de un estudiante.
 */
public interface ICalculable {

    /**
     * Calcula el promedio de tres calificaciones.
     * @param n1 primera calificación
     * @param n2 segunda calificación
     * @param n3 tercera calificación
     * @return el promedio de las tres calificaciones
     */
    double calculateAverage(double n1, double n2, double n3);

    /**
     * Determina el estado académico basado en el promedio.
     * @param average el promedio calculado
     * @return "Aprobado" si el promedio es >= 7.0, "Reprobado" en caso contrario
     */
    String determineStatus(double average);

    /**
     * Valida si una calificación está dentro del rango permitido.
     * @param grade la calificación a validar
     * @return true si la calificación está entre 0 y 10
     */
    boolean isValidGrade(double grade);
}