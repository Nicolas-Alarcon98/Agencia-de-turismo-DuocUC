package model;

import util.Validador;

public class ColaboradorExterno implements Registrable {
    private String nombre;
    private String empresa;
    private String servicio;

    public ColaboradorExterno(String nombre, String empresa, String servicio) {
        setNombre(nombre);
        setEmpresa(empresa);
        setServicio(servicio);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = Validador.texto(nombre, "nombre");
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = Validador.texto(empresa, "empresa");
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = Validador.texto(servicio, "servicio");
    }

    @Override
    public String mostrarResumen() {
        return "Colaborador externo: " + toString();
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Empresa: " + empresa + " | Servicio: " + servicio;
    }
}