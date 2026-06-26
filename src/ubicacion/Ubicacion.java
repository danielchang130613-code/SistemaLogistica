package ubicacion;

public class Ubicacion implements Comparable<Ubicacion>{
    private String codigo;
    private String nombre;
    private String tipos;

    public Ubicacion(String codigo, String nombre, String tipos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipos = tipos;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipos() {
        return tipos;
    }

    public void setTipos(String tipos) {
        this.tipos = tipos;
    }


    @Override
    public int compareTo(Ubicacion otra) {
        return this.codigo.compareTo(otra.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if(this ==obj)
            return true;
        if(obj == null || getClass() != obj.getClass() )
            return false;
        Ubicacion otra = (Ubicacion) obj;

        return codigo.equals(otra.codigo);
    }

    @Override
    public String toString() {
        return nombre;
    }


}
