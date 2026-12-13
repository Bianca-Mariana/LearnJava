package logistica;
import java.time.LocalDate;

public class Pachet {
    private String locatie;
    private int distanta;
    private int valoare;
    private LocalDate data;

    public Pachet(String locatie, int distanta, int valoare, LocalDate data) {
        this.locatie = locatie;
        this.distanta = distanta;
        this.valoare = valoare;
        this.data = data;
    }

    public String getLocatie() {
        return locatie;
    }

    public int getDistanta() {
        return distanta;
    }

    public int getValoare() {
        return valoare;
    }

    public LocalDate getData() {
        return data;
    }
    @Override
    public String toString() {
        return locatie + ", " + distanta + " km, " + valoare + " lei, " + data;
    }
}
