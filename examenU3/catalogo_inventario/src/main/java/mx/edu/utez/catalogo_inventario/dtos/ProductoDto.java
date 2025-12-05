package mx.edu.utez.catalogo_inventario.dtos;

public class ProductoDto {
    private Integer id;
    private String nombre;
    private Double precio;
    private String sku;
    private Integer stock;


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
    public Integer getStock() {
        return stock;}
    public void setStock(Integer stock) {
        this.stock = stock;}
    public String getSku() {
        return sku;}
    public void setSku(String sku) {
        this.sku = sku;
    }
}
