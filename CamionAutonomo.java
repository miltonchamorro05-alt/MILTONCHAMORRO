public class CamionAutonomo extends Vehiculo implements IConectable{
    /*
    El atributo longitud verificara la cantidad de km que el vehiculo se separa de Encarnación,
    en Encarnación-> km=0.
     */
    private double longitud=0;

    @Override
    public void sincronizarGPS() {
        if (getId() != null && !getId().isEmpty()) {
            System.out.println("GPS Sincronizado correctamente para el vehículo: " + getId());
        } else {
            System.out.println("Error: No se pudo localizar el vehículo (ID ausente).");
        }
    }

    @Override
    public void patronMovimento() {
        this.longitud= (Math.random()*100)+1;
        System.out.println("El vehiculo identificado"+getId()+"se localizo a"+longitud+"km de Encarnación.");

    }
}
