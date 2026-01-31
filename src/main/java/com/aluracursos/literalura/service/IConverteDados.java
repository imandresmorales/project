package com.aluracursos.literalura.service;

public interface IConverteDados {
    <T> T obtenerDatos(String json, Class<T> clase);
}
