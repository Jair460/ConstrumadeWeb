package com.construmade.accesos;

import java.util.ArrayList;
import java.util.List;

public class AccesosDAO {

    private static final List<Acceso> accesos = new ArrayList<>();

    static {
        accesos.add(new Acceso(1, "123456789", "Ana Torres", "Administrador"));
        accesos.add(new Acceso(2, "987654321", "Carlos Ruiz", "Operador"));
    }

    public List<Acceso> listar() {
        return accesos;
    }

    public void agregar(Acceso acceso) {
        accesos.add(acceso);
    }

    public Acceso buscarPorId(int id) {
        return accesos.stream().filter(a -> a.getId() == id).findFirst().orElse(null);
    }

    public void eliminar(int id) {
        accesos.removeIf(a -> a.getId() == id);
    }

    public void actualizar(Acceso acceso) {
        for (int i = 0; i < accesos.size(); i++) {
            if (accesos.get(i).getId() == acceso.getId()) {
                accesos.set(i, acceso);
                break;
            }
        }
    }
}


