/*
Si implementi poi una classe TargaRegistrata, sottotipo di Targa, che oltre all'informazione contenuta in Targa 
contiene anche il nome del proprietario, rappresentato da una stringa non vuota, 
e la data di immatricolazione (java.time.LocalDate), che non può essere successiva alla data odierna.
Entrambe le classi devono fare l'override dei metodi equals della classe Object in maniera appropriata. 
Tutti i dati devono essere inizializzati tramite il costruttore e sono accessibili esternamente in sola lettura. 
Nel caso in cui i dati passati al costruttore non siano validi, deve essere lanciata un'eccezione 
unchecked IllegalArgumentException.
*/
package Esami;

import java.util.ArrayList;
import java.time.LocalDate;

public class TargaRegistrata extends Targa
{
    private String proprietario;
    private LocalDate immatricolazione;
}