package com.animeorganizer.exception;

public class AnimeYaExistenteException extends ValidacionException {
    private static final long serialVersionUID = 1L;
    public AnimeYaExistenteException(String message) {
        super(message);
    }
}
