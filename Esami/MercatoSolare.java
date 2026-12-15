/*
Si implementi una classe MercatoSolare che contiene una collezione di impianti inizialmente vuota. 
Tale classe deve fornire:
• un metodo che permette di aggiungere un Impianto al mercato: 
    ritorna true se l’impianto viene aggiunto, 
    oppure false senza modificare nulla se lo stesso oggetto è già presente (confronto per identità, 
    non per contenuto);
• un metodo che, dato un Impianto, ritorna il suo prezzo stimato. 
    Tale valore deve essere calcolato moltiplicando la potenza dell’impianto 
    per il costo medio per watt degli impianti presenti nel mercato, dove il costo per watt di un impianto è il 
    rapporto tra il suo costo e la sua potenza (si usi la media di questi rapporti, non il rapporto delle somme).
Ad esempio, se nel mercato c’è un impianto di costo 1000 e potenza 500 watt, e un impianto di costo 1500 e potenza 1000 watt, 
il costo medio per watt sarà 1,75 (ovvero la media tra 2, costo per watt del primo impianto, 
e 1,5, costo per watt del secondo). Passando quindi un impianto di potenza 400 watt, il metodo deve ritornare 700.
*/

package Esami;

import java.util.ArrayList;

public class MercatoSolare{
    private ArrayList<Impianto> impianti;

    public MercatoSolare()
    {
        this.impianti=new ArrayList<>();
    }

    public boolean addImpianto(Impianto i)
    {
        for(Impianto x: impianti)
        {
            if(x == i)
            {return false;}
        }
        impianti.add(i);
        return true;
    }

    private double getPrezzomedio()
    {
        double tot=0;
        for(Impianto i: impianti)
        {
            tot+= i.getCosto()/i.getPowTot();
        }
        return tot/impianti.size();
    }

    public double getPrezzoStimato(Impianto i)
    {
        return i.getPowTot()* (getPrezzomedio());
    }
}
