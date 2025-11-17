package co.edu.uceva.ovaservice.service;

import co.edu.uceva.ovaservice.model.BiseccionResponse;
import co.edu.uceva.ovaservice.model.IteracionBiseccion;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BiseccionService {

    public BiseccionResponse metodoBiseccion(String funcion, double a, double b,
                                             double tolerancia, int iteracionesMax) {
        List<IteracionBiseccion> iteraciones = new ArrayList<>();

        try {
            // Validación básica primero
            if (a >= b) {
                return new BiseccionResponse(
                        "Análisis Numérico", "Bisección", funcion, 0, iteraciones,
                        false, "Error: a debe ser menor que b"
                );
            }

            double fa = evaluarFuncion(funcion, a);
            double fb = evaluarFuncion(funcion, b);

            System.out.println("Evaluando función: " + funcion);
            System.out.println("f(" + a + ")=" + fa + ", f(" + b + ")=" + fb);

            if (fa * fb >= 0) {
                return new BiseccionResponse(
                        "Análisis Numérico", "Bisección", funcion, 0, iteraciones,
                        false, "Error: f(a) y f(b) deben tener signos opuestos. f(a)=" + fa + ", f(b)=" + fb
                );
            }

            // Si llegamos aquí, el método puede proceder
            double c = 0;
            double error = tolerancia + 1;
            int iteracion = 1;

            while (error > tolerancia && iteracion <= iteracionesMax) {
                c = (a + b) / 2;
                double fc = evaluarFuncion(funcion, c);
                error = Math.abs(b - a) / 2;

                iteraciones.add(new IteracionBiseccion(
                        iteracion, a, b, c,
                        evaluarFuncion(funcion, a), fc, error
                ));

                if (fa * fc < 0) {
                    b = c;
                    fb = fc;
                } else {
                    a = c;
                    fa = fc;
                }

                iteracion++;
            }

            boolean convergio = error <= tolerancia;
            String mensaje = convergio ?
                    "Convergencia exitosa" :
                    "Máximo de iteraciones alcanzado";

            return new BiseccionResponse(
                    "Análisis Numérico", "Bisección", funcion, c, iteraciones,
                    convergio, mensaje
            );

        } catch (Exception e) {
            return new BiseccionResponse(
                    "Análisis Numérico", "Bisección", funcion, 0, iteraciones,
                    false, "Error en el cálculo: " + e.getMessage()
            );
        }
    }

    private double evaluarFuncion(String funcion, double x) {
        try {
            // CONVERSIÓN CORRECTA PARA EXP4J
            String funcionLimpia = funcion
                    .replace("^", "**")           // Primero convertir ^ a **
                    .replace("**", "^")           // Luego ** a ^ (exp4j usa ^ para potencia)
                    .replace(" ", "")             // Eliminar espacios
                    .replace("sen", "sin")        // Trigonometría
                    .replace("π", "pi")           // Constantes
                    .replace("e", "2.718281828459045");

            // Agregar operadores de multiplicación implícitos
            funcionLimpia = agregarMultiplicacionesImplicitas(funcionLimpia);

            System.out.println("=== DEBUG EVALUACIÓN ===");
            System.out.println("Función original: '" + funcion + "'");
            System.out.println("Función limpia: '" + funcionLimpia + "'");
            System.out.println("Evaluando en x=" + x);

            Expression expression = new ExpressionBuilder(funcionLimpia)
                    .variables("x")
                    .build()
                    .setVariable("x", x);

            double resultado = expression.evaluate();
            System.out.println("Resultado: " + resultado);
            System.out.println("=== FIN DEBUG ===");

            return resultado;

        } catch (Exception e) {
            System.err.println("ERROR CRÍTICO en función '" + funcion + "' en x=" + x);
            System.err.println("Mensaje: " + e.getMessage());
            throw new RuntimeException("No se pudo evaluar la función: " + funcion + ". Error: " + e.getMessage());
        }
    }

    private String agregarMultiplicacionesImplicitas(String funcion) {
        return funcion
                .replaceAll("(\\d)([a-zA-Z(])", "$1*$2")  // 2x → 2*x, 2( → 2*(
                .replaceAll("([a-zA-Z)])(\\d)", "$1*$2")   // x2 → x*2, )2 → )*2
                .replaceAll("([a-zA-Z)])([a-zA-Z(])", "$1*$2"); // xy → x*y, )x → )*x
    }
}
