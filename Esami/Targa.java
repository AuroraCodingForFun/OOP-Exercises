/*
Si implementi una classe Targa che rappresenta la targa di un'automobile. 
Ciascuna targa è identificata da due lettere iniziali, da un numero di 3 cifre (da 000 a 999) 
e da due lettere finali. Le lettere devono essere maiuscole, 
dalla A alla Z. Il metodo toString deve restituire la targa nel formato AB123CD, 
con gli zeri iniziali del numero (ad esempio ZZ007AA).
*/

package Esami;

import java.util.ArrayList;

public class Targa{
    private char c1;
    private char c2;
    private int i1;
    private int i2;
    private int i3;
    private char c3;
    private char c4;

    public Targa(char c1, char c2, int i, char c3, char c4)
    {
        if('A'<= c1 <= 'Z' && 'A'<= c2 <= 'Z'&& 'A'<= c3 <= 'Z' && 'A'<= c4 <= 'Z')
        {
            this.c1=c1;
            this.c2=c2;
            this.c3=c3;
            this.c4=c4;
        }
        if(i >=0 || i<=999)
        {
            this.i1= i%10;
            this.i2= (i/10) %10;
            this.i3= ((i/10) )/10 %10;
        }
        else
        {
            throw new IllegalArgumentException("Targa non valida");
        }
    }

    @Override
    public String toString() 
    {
        return String.format("%c%c%03d%c%c", c1, c2, numero, c3, c4);
    }
}