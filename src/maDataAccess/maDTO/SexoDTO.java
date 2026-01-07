package maDataAccess.maDTO;

public class SexoDTO {
	private String idCatalogo;
	private String idCatalogoTipo;
	private String nombre;
	private String descripcion;
	private String estado;
	private String fechaCreacion;
	private String fechaModifica;

    public SexoDTO() {
    }

    @Override
    public String toString(){
        return getClass().getName()
            + "\n idCatalogo: " + getIdCatalogo()
            + "\n idCatalogoTipo: " + getIdCatalogoTipo()
            + "\n nombre: " + getNombre()
            + "\n descripcion: " + getDescripcion()
            + "\n estado: " + getEstado()
            + "\n fechaCreacion: " + getFechaCreacion()
            + "\n fechaModifica: " + getFechaModifica();
    }

    public SexoDTO(String idCatalogo, String idCatalogoTipo, String nombre, String descripcion, String estado,
            String fechaCreacion, String fechaModifica) {
        this.idCatalogo = idCatalogo;
        this.idCatalogoTipo = idCatalogoTipo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.fechaModifica = fechaModifica;
    }


   
    

    public String getIdCatalogo() {
        return idCatalogo;
    }
    public void setIdCatalogo(String idCatalogo) {
        this.idCatalogo = idCatalogo;
    }
    public String getIdCatalogoTipo() {
        return idCatalogoTipo;
    }
    public void setIdCatalogoTipo(String idCatalogoTipo) {
        this.idCatalogoTipo = idCatalogoTipo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public String getFechaCreacion() {
        return fechaCreacion;
    }
    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    public String getFechaModifica() {
        return fechaModifica;
    }
    public void setFechaModifica(String fechaModifica) {
        this.fechaModifica = fechaModifica;
    }

    
    
}
