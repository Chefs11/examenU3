package mx.edu.utez.catalogo_inventario.model;


import jakarta.persistence.*;

@Entity
@Table (name = "producto")

public class Producto {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)

    private Integer id;
    private String nombre;
    private Double precio;
    private String sku;
    private Integer stock;

    public Producto() {

    }
    //GETTER AND SETTER
    public Integer getId() {
        return id;}
    public void setId(Integer id) {
        this.id = id;}
    public String getNombre() {
        return nombre;}
    public void setNombre(String nombre) {
        this.nombre = nombre;}
    public Double getPrecio() {
        return precio;}
    public void setPrecio(Double precio) {
        this.precio = precio;}
    public String getSku() {
        return sku;}
    public void setSku(String sku) {
        this.sku = sku;}
    public Integer getStock() {
        return stock;}
    public void setStock(Integer stock) {
        this.stock = stock;}
}
