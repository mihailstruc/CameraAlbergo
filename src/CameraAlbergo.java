public class CameraAlbergo {
    private int numeroCamera;
    private double costoSingola;
    private double costoDoppia;
    private double costoTripla;

    public CameraAlbergo(int nC, double cS, double cD, double cT){
        numeroCamera = nC;
        costoSingola = cS;
        costoDoppia = cD;
        costoTripla = cT;
    }
    public int getnumeroCamera(){
        return  numeroCamera;
    }

    public double getCostoSingola() {
        return costoSingola;
    }

    public double getCostoDoppia() {
        return costoDoppia;
    }

    public double getCostoTripla() {
        return costoTripla;
    }

    public double calcCosto(int nG, char tC) {
        double costoTotale = 0.0;

        if (nG <= 0) {
            costoTotale = -1.0;
        } else {
            if (tC == 'S') {
                costoTotale = costoSingola * nG;
            }else if (tC == 'D') {
                costoTotale = costoDoppia * nG;
            } else if (tC == 'T') {
            }else {
                costoTotale = -1.0;
            }
        }
        if (costoTotale != -1.0) {
            if (nG < 4) {
                costoTotale = costoTotale + (costoTotale * 5/100);
            } else if (nG > 10) {
                costoTotale = costoTotale - (costoTotale *10/100);
            }
        }
        return costoTotale;
    }
    public String display(){
        String txt = "Numero camera: " + numeroCamera + " costo singola: " + costoSingola + " costo doppia: " + costoDoppia + " costo tripla; " + costoTripla;
        return txt;
    }
}
