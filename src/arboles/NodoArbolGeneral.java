package arboles;

import java.util.ArrayList;
import java.util.List;
import ubicacion.Ubicacion;

public class NodoArbolGeneral{
    private Ubicacion info;
    private List<NodoArbolGeneral> hijos;
    private NodoArbolGeneral padre;

    public NodoArbolGeneral(Ubicacion info) {
        this.info = info;
        this.hijos = new ArrayList<>();
        this.padre =null;
    }

    public Ubicacion getInfo() {
        return info;
    }

    public void setInfo(Ubicacion info) {
        this.info = info;
    }

    public List<NodoArbolGeneral> getHijos() {
        return hijos;
    }

    public void setHijos(List<NodoArbolGeneral> hijos) {
        this.hijos = hijos;
    }

    public NodoArbolGeneral getPadre() {
        return padre;
    }

    public void setPadre(NodoArbolGeneral padre) {
        this.padre = padre;
    }


public void agregarHijo (NodoArbolGeneral hijo){
    hijo.setPadre(this);
    this.hijos.add(hijo);
}
public int obtenerGrado(){
    return hijos.size();
}

public boolean esHoja(){
    return hijos.isEmpty();
}

public String getCodigo() {
    return info.getCodigo();
}
    public String getNombre() {
        return info.getNombre();
    }

}





