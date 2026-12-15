/*
  Si implementi una classe Pannello che rappresenta un pannello solare rettangolare, 
  e che memorizza la lunghezza e la larghezza in metri e il rendimento (un numero reale compreso tra 0 e 1). 
  Esternamente devono essere accessibili solo la superficie del pannello in metri quadri e la sua potenza in watt, 
  calcolata come superficie × 1000 × rendimento. Tutti i dati devono essere inizializzabili tramite costruttore.
  Si implementi poi una classe Impianto che contiene una collezione di pannelli e il costo di installazione in euro,
  inizializzati tramite costruttore. Oltre al costo, 
  questa classe deve esporre esternamente solo la superficie totale e la potenza totale dell’impianto.
*/

package Esami;

import java.util.ArrayList;
import java.util.List;

public class Impianto{
    private List<Pannello> pannelli;
    private double costoInstallazione;

    public Impianto (Pannello p, double c)
    {
        this.pannelli= new ArrayList<>(pannelli);
        this.costoInstallazione=c;
    }

    public double getCosto()
    {
        return this.costoInstallazione;
    }
    public double getSupTot()
    {
        double tot=0;
        for(Pannello p: pannelli)
        {
            tot+=p.getSuperfice();
        }
        return tot;
    }

    public double getPowTot()
    {
        double tot=0;
        for(Pannello p: pannelli)
        {
            tot+=p.potenza();
        }
        return tot;
    }
}