package com.ejerciciosena;

public class Hamburguesa {

    // 1. ATRIBUTOS (Encapsulamiento)
    private String nombre;
    private String pan;
    private String tipoCarne;
    private boolean lechuga;
    private boolean tomate;
    private boolean cebolla;
    private boolean queso;
    private boolean tocineta;
    private String salsa;
    private double precio;

    // 2. CONSTRUCTOR VACIO
    public Hamburguesa() {
    }

    // 3. CONSTRUCTOR CON PARAMETROS
    public Hamburguesa(String nombre, String pan, String tipoCarne, boolean lechuga, boolean tomate,
                       boolean cebolla, boolean queso, boolean tocineta, String salsa, double precio) {

        this.nombre = nombre;
        this.pan = pan;
        this.tipoCarne = tipoCarne;
        this.lechuga = lechuga;
        this.tomate = tomate;
        this.cebolla = cebolla;
        this.queso = queso;
        this.tocineta = tocineta;
        this.salsa = salsa;
        setPrecio(precio);
    }

    // 4. GETTERS
    public String getNombre() {
        return nombre;
    }

    public String getPan() {
        return pan;
    }

    public String getTipoCarne() {
        return tipoCarne;
    }

    public boolean isLechuga() {
        return lechuga;
    }

    public boolean isTomate() {
        return tomate;
    }

    public boolean isCebolla() {
        return cebolla;
    }

    public boolean isQueso() {
        return queso;
    }

    public boolean isTocineta() {
        return tocineta;
    }

    public String getSalsa() {
        return salsa;
    }

    public double getPrecio() {
        return precio;
    }

    // 5. SETTERS
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public void setTipoCarne(String tipoCarne) {
        this.tipoCarne = tipoCarne;
    }

    public void setLechuga(boolean lechuga) {
        this.lechuga = lechuga;
    }

    public void setTomate(boolean tomate) {
        this.tomate = tomate;
    }

    public void setCebolla(boolean cebolla) {
        this.cebolla = cebolla;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
    }

    public void setTocineta(boolean tocineta) {
        this.tocineta = tocineta;
    }

    public void setSalsa(String salsa) {
        this.salsa = salsa;
    }

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            throw new IllegalArgumentException("Precio inválido");
        }
    }

    // 6. METODO PARA MOSTRAR LA INFORMACION
    public String describirHamburguesa() {

        String ingredientes = "";

        if (lechuga) ingredientes += "Lechuga, ";
        if (tomate) ingredientes += "Tomate, ";
        if (cebolla) ingredientes += "Cebolla, ";
        if (queso) ingredientes += "Queso, ";
        if (tocineta) ingredientes += "Tocineta, ";

        return "Hamburguesa: " + nombre +
                "\nPan: " + pan +
                "\nCarne: " + tipoCarne +
                "\nIngredientes: " + ingredientes +
                "\nSalsa: " + salsa +
                "\nPrecio: $" + precio;
    }
}