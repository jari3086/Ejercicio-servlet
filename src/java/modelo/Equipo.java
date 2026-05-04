package modelo;

public class Equipo {
    private String idEquipo;
    private String nombre;
    private String descripcion;
    private String ubicacion;
    private String numInventario;
    private String serie;
    private String modelo;
    private String estado;
    private int clienteId;
    
    // Constructor vacío
    public Equipo() {}
    
    // Constructor con parámetros
    public Equipo(String idEquipo, String nombre, String descripcion, 
                  String ubicacion, String numInventario, String serie, 
                  String modelo, String estado, int clienteId) {
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.ubicacion = ubicacion;
        this.numInventario = numInventario;
        this.serie = serie;
        this.modelo = modelo;
        this.estado = estado;
        this.clienteId = clienteId;
    }
    
    // Getters y Setters
    public String getIdEquipo() { return idEquipo; }
    public void setIdEquipo(String idEquipo) { this.idEquipo = idEquipo; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    
    public String getNumInventario() { return numInventario; }
    public void setNumInventario(String numInventario) { this.numInventario = numInventario; }
    
    public String getSerie() { return serie; }
    public void setSerie(String serie) { this.serie = serie; }
    
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
}