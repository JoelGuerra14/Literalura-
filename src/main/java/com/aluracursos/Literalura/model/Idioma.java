package com.aluracursos.Literalura.model;

public enum Idioma {
    EN,
    ES,
    PT,
    FR;

    public static Idioma fromString(String text) {
        for (Idioma i : Idioma.values()) {
            if (i.name().equalsIgnoreCase(text)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Ninguna categoria encontrada: " + text);
    }

}
