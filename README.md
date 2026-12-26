# Software Quality Introduction

## Statička analiza projekta Calculator Java

### 1. Softverska metrika – LOC

Analizom izvornog koda dobijeni su sledeći rezultati:

| Fajl | Ukupan broj linija | LOC |
|---|---:|---:|
| Calculator.java | 188 | 129 |
| Start.java | 26 | 19 |
| Ukupno | 214 | 148 |

LOC je izračunat bez praznih linija i komentara.
LICENSE nije uključen jer ne predstavlja izvorni kod.

### 2. Statička analiza i pregled koda

| Fajl | Broj linije | Zapažanje |
|---|---|---|
| Calculator.java | 6 | Statička promenljiva finalResult predstavlja deljeno promenljivo stanje, što može izazvati probleme pri istovremenom izvršavanju. |
| Calculator.java | 18, 24, 74 | Nazivi metoda nisu usklađeni sa Java camelCase konvencijom. |
| Calculator.java | 32–33 | Nedostaje provera da li je ulazni izraz prazan ili null, što može izazvati izuzetak. |
| Calculator.java | 37–41 | Izrazi koji se završavaju operatorom, poput 2+, nisu pravilno validirani. |
| Calculator.java | 63 | Koristi se opšti Exception umesto konkretnog tipa izuzetka NumberFormatException. |
| Calculator.java | 74–186 | Metoda Calculate je preduga i složena, što otežava održavanje i testiranje. |
| Calculator.java | 98, 123 | Nedostaje eksplicitna obrada deljenja nulom, pa rezultat može biti Infinity ili NaN. |
| Calculator.java | 85–184 | Prisutno je ponavljanje sličnih blokova koda (Duplicated Code). |
| Start.java | 6 | Naziv promenljive Expression nije u skladu sa Java camelCase konvencijom. |
| Start.java | 12 | Novi Scanner objekat se nepotrebno kreira pri svakom prolasku kroz petlju. |
| Start.java | 13 | Nedostaje provera dostupnosti sledeće linije pomoću metode hasNextLine(). |

### 3. Zaključak

Statičkom analizom utvrđeni su potencijalni problemi
u validaciji ulaznih podataka, obradi izuzetaka,
imenovanju promenljivih i metoda, kao i ponavljanju
delova koda.

Preporučuje se refaktorisanje složenih metoda,
uklanjanje dupliranog koda i unapređenje validacije
ulaznih podataka radi poboljšanja pouzdanosti,
čitljivosti i održavanja softvera.

Analiza je obavljena pregledom izvornog koda,
bez pokretanja programa.
