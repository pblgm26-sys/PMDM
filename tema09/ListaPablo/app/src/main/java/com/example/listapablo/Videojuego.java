package com.example.listapablo;

public class Videojuego {

    private String titulo;
    private String plataforma;
    private String imagen;
    private int id;

    public Videojuego(int id, String titulo, String plataforma, String imagen) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.imagen = imagen;
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }
    public int getId() { return id; }

    public String getPlataforma() {
        return plataforma;
    }

    public String getImagen() {
        return imagen;
    }
}
