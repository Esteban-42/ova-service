#include <jni.h>
#include <string.h>
#include <stdlib.h>
#include "co_edu_uceva_ovaservice_service_EscitalaService.h"

JNIEXPORT jstring JNICALL Java_co_edu_uceva_ovaservice_service_EscitalaService_cifrar
  (JNIEnv *env, jobject obj, jstring mensaje, jint filas) {

    const char *msg = (*env)->GetStringUTFChars(env, mensaje, 0);
    int len = strlen(msg);
    int nFilas = filas;
    int columnas = (len + nFilas - 1) / nFilas;

    char *resultado = (char *)malloc(len + nFilas); // espacio adicional
    int k = 0;

    // Leer por columnas
    for (int j = 0; j < columnas; j++) {
        for (int i = 0; i < nFilas; i++) {
            int index = i * columnas + j;
            if (index < len)
                resultado[k++] = msg[index];
            else
                resultado[k++] = 'X';
        }
    }
    resultado[k] = '\0';

    (*env)->ReleaseStringUTFChars(env, mensaje, msg);
    jstring salida = (*env)->NewStringUTF(env, resultado);
    free(resultado);
    return salida;
}

JNIEXPORT jstring JNICALL Java_co_edu_uceva_ovaservice_service_EscitalaService_descifrar
  (JNIEnv *env, jobject obj, jstring mensaje, jint filas) {

    const char *msg = (*env)->GetStringUTFChars(env, mensaje, 0);
    int len = strlen(msg);
    int nFilas = filas;
    int columnas = (len + nFilas - 1) / nFilas;

    char *resultado = (char *)malloc(len + 1);
    int k = 0;

    // Leer por filas (inverso)
    for (int i = 0; i < nFilas; i++) {
        for (int j = 0; j < columnas; j++) {
            int index = j * nFilas + i;
            if (index < len)
                resultado[k++] = msg[index];
        }
    }
    resultado[k] = '\0';

    (*env)->ReleaseStringUTFChars(env, mensaje, msg);
    jstring salida = (*env)->NewStringUTF(env, resultado);
    free(resultado);
    return salida;
}
