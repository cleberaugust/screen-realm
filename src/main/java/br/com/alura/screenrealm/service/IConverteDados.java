package br.com.alura.screenrealm.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
