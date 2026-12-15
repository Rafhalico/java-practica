package Clases;

public class CocheElectrico extends Coche {
    private int batería;
    
    

public CocheElectrico(String marca, String modelo) {
    super(marca, modelo);
    this.batería = 100;
}

public void cargarBatería(int cantidad) {
    if (cantidad < 0) {
        return; 
    }
    batería += cantidad;
    if (batería > 100) {
        batería = 100;
    }
}

public int getBatería() {
    return batería;
}

@Override
public void mostrarInformacion() {
    super.mostrarInformacion();
    System.out.println("Batería: " + batería + "%");
}

@Override 
public void acelerar(int incremento) {
    if (incremento < 0) {
        return; 
    }
    if (batería <= 0 ) {
        return;
    }
    int gasto = incremento / 10;
    batería -= gasto;
    if (batería < 0) {
        batería = 0;
    }
    super.acelerar(incremento);
}
}
