package Esami;

import java.time.LocalDate;

public class TargaRegistrata extends Targa
{
    private final String proprietario;
    private final LocalDate immatricolazione;

    public TargaRegistrata(Targa t, String p, LocalDate d)
    {
        super(t.getC1(), t.getC2(), t.getNumero(), t.getC3(), t.getC4());
        if (p == null || p.trim().isEmpty())
            {throw new IllegalArgumentException("Il proprietario non puo' essere vuoto");}
        if (d == null || d.isAfter(LocalDate.now()))
            {throw new IllegalArgumentException("Data nulla o successiva a oggi");}
        this.proprietario = p;
        this.immatricolazione = d;
    }

    public String getProprietario() { return proprietario; }
    public LocalDate getImmatricolazione() { return immatricolazione; }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;   // controlla gia' null, classe e targa
        TargaRegistrata r = (TargaRegistrata) o;
        return proprietario.equals(r.proprietario)
            && immatricolazione.equals(r.immatricolazione);
    }

    @Override
    public int hashCode() {
        int h = super.hashCode();
        h = 31 * h + proprietario.hashCode();
        h = 31 * h + immatricolazione.hashCode();
        return h;
    }
}