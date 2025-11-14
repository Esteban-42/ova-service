#include <jni.h>
#include <math.h>
#include <string.h>
#include <stdio.h>
#include "co_edu_uceva_ovaservice_service_BiseccionService.h"

double f(const char* funcion, double x) {
    // Por simplicidad, manejaremos manualmente algunos casos comunes.
    // Puedes ampliar esto si quieres un parser más avanzado.
    if (strcmp(funcion, "x^3 - x - 2") == 0)
        return pow(x, 3) - x - 2;
    if (strcmp(funcion, "x^2 - 4") == 0)
        return x * x - 4;
    // Valor por defecto
    return 0.0;
}

JNIEXPORT jdouble JNICALL Java_co_edu_uceva_ovaservice_service_BiseccionService_metodoBiseccion
  (JNIEnv *env, jobject obj, jstring jfuncion, jdouble a, jdouble b, jdouble tolerancia, jint iterMax) {

    const char *funcion = (*env)->GetStringUTFChars(env, jfuncion, 0);

    double fa = f(funcion, a);
    double fb = f(funcion, b);

    if (fa * fb > 0) {
        (*env)->ReleaseStringUTFChars(env, jfuncion, funcion);
        return NAN; // No hay raíz en el intervalo
    }

    double c;
    int iter = 0;

    while (iter < iterMax) {
        c = (a + b) / 2;
        double fc = f(funcion, c);

        if (fabs(fc) < tolerancia || fabs(b - a) / 2 < tolerancia) {
            break;
        }

        if (fa * fc < 0) {
            b = c;
            fb = fc;
        } else {
            a = c;
            fa = fc;
        }

        iter++;
    }

    (*env)->ReleaseStringUTFChars(env, jfuncion, funcion);
    return c;
}
