/*
Si implementi una classe Targa che rappresenta la targa di un'automobile. 
Ciascuna targa è identificata da due lettere iniziali, da un numero di 3 cifre (da 000 a 999) 
e da due lettere finali. Le lettere devono essere maiuscole, 
dalla A alla Z. Il metodo toString deve restituire la targa nel formato AB123CD, 
con gli zeri iniziali del numero (ad esempio ZZ007AA).
fare l'override dei metodi equals della classe Object in maniera appropriata.
*/

package Esami;

import java.util.ArrayList;

public class Targa{
    private char c1;
    private char c2;
    private int num;
    private char c3;
    private char c4;

    private static boolean lettera(char c) {
        return c >= 'A' && c <= 'Z';
    }

    public Targa(char c1, char c2, int i, char c3, char c4)
    {
        if (!lettera(c1) || !lettera(c2) || !lettera(c3) || !lettera(c4))
            {throw new IllegalArgumentException("Le lettere devono essere maiuscole A-Z");}
        if (numero < 0 || numero > 999)
            {throw new IllegalArgumentException("Il numero deve essere tra 000 e 999");}

            this.c1=c1;
            this.c2=c2;
            this.c3=c3;
            this.c4=c4;

            this.num=i;

    }

    public char getC1() { return c1; }
    public char getC2() { return c2; }
    public int getNumero() { return num; }
    public char getC3() { return c3; }
    public char getC4() { return c4; }

    @Override
    public boolean equals(Targa t2)
    {
        if(this.c1== t2.c1 && this.c2== t2.c2 && this.c3== t2.c3 && this.c4== t2. && this.i1== t2.i1 && this.i2== t2.i2 && this.i3== t2.i3)
        {return true;}
        return false;
    }
    @Override
    public String toString() 
    {
        return String.format("%c%c%03d%c%c", c1, c2, numero, c3, c4);
    }
}