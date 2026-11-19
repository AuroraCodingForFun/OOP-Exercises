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

public class Pannello 
{
    private double lunghezza;
    private double larghezza;
    private double rendimento;

    public Pannello( double l, double la, double r)
    {
      if(r < 0 || r > 1)
      {
        System.throw.exception("Rendimento deve essere compreso tra 1 e 0");
      }
      this.lunghezza=l;
      this.larghezza=lu;
      this.rendimento=r;
    }

    public double getSuperfice()
    {
      return this.lunghezza*this.superficie;
    }

    public double potenza()
    {
      return this.rendimento*1000*this.getSuperfice();
    }
}