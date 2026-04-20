import java.util.ArrayList;

public class CentroControl {
    ArrayList<Vehiculo> vehiculos;
    public Vehiculo registrarUnidad(Vehiculo vehiculo){
        vehiculos.add(vehiculo);
        return vehiculo;
    }
    public void monitorearFlota(){
        for (int i=0; i< vehiculos.size();i++){
            vehiculos.get(i).patronMovimento();

        }
    }
}
