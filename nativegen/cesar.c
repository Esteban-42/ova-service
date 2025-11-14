#include <jni.h>
#include <string.h>
#include <stdlib.h>
#include "co_edu_uceva_ovaservice_service_CesarService.h"

JNIEXPORT jstring JNICALL Java_co_edu_uceva_ovaservice_service_CesarService_cifrar
  (JNIEnv *env, jobject obj, jstring mensaje, jint clave) {

    const char *str = (*env)->GetStringUTFChars(env, mensaje, 0);
    int len = strlen(str);
    char *resultado = malloc(len + 1);

    for (int i = 0; i < len; i++) {
        char c = str[i];
        if (c >= 'a' && c <= 'z')
            resultado[i] = (c - 'a' + clave) % 26 + 'a';
        else if (c >= 'A' && c <= 'Z')
            resultado[i] = (c - 'A' + clave) % 26 + 'A';
        else
            resultado[i] = c;
    }
    resultado[len] = '\0';

    jstring salida = (*env)->NewStringUTF(env, resultado);
    free(resultado);
    (*env)->ReleaseStringUTFChars(env, mensaje, str);

    return salida;
}

JNIEXPORT jstring JNICALL Java_co_edu_uceva_ovaservice_service_CesarService_descifrar
  (JNIEnv *env, jobject obj, jstring mensaje, jint clave) {
    // Usar cifrar con clave inversa
    return Java_co_edu_uceva_ovaservice_service_CesarService_cifrar(env, obj, mensaje, 26 - (clave % 26));
}
