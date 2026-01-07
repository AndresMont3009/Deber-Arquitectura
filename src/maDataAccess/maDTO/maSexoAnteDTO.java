package maDataAccess.maDTO;

public class maSexoAnteDTO {
    private Integer idSexo;
    private String nombre;
    



    private String Descripcion;
    private String Estado;
    private String FechaCrea;
    private String FechaModifica;

 
    public maSexoAnteDTO() {
    }
    public maSexoAnteDTO(String nombre){
        this.nombre = nombre;
    }
   public maSexoAnteDTO(Integer idSexo, String nombre, String estado, String fechaCrea,
            String fechaModifica) {
        this.idSexo = idSexo;
        this.nombre = nombre;
       
        Estado = estado;
        FechaCrea = fechaCrea;
        FechaModifica = fechaModifica;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Integer getIdSexo() {
        return idSexo;
    }
    public void setIdSexo(Integer idSexo) {
        this.idSexo = idSexo;
    }
    public String getDescripcion() {
        return Descripcion;
    }
    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }
    public String getEstado() {
        return Estado;
    }
    public void setEstado(String estado) {
        Estado = estado;
    }
    public String getFechaCrea() {
        return FechaCrea;
    }
    public void setFechaCrea(String fechaCrea) {
        FechaCrea = fechaCrea;
    }
    public String getFechaModifica() {
        return FechaModifica;
    }
    public void setFechaModifica(String fechaModifica) {
        FechaModifica = fechaModifica;
    }

    

    @Override
    public String toString(){
        return getClass().getName()
            + "\n IdSexo: " + getIdSexo()
            + "\n Nombre: " + getNombre()
            + "\n Estado: " + getEstado()
            + "\n FechaCrea: " + getFechaCrea()
            + "\n FechaModifica: " + getFechaModifica();
    }
    
}
