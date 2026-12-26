\# TEST-RESULTS



\## Testiranje aplikacije Calculator Java



Datum testiranja: 26.12.2026.



\## 1. Sistemsko testiranje – Black Box



Cilj testiranja je provera funkcionalnosti kalkulatora,

prioriteta računskih operacija i ponašanja programa

prilikom ispravnih, neispravnih i graničnih unosa.



| ID | Unos | Očekivani rezultat | Dobijeni rezultat | Status |

|---|---|---|---|---|

| TC01 | 4+5 | 9.0 | 9.0 | PASS |

| TC02 | 10-3 | 7.0 | 7.0 | PASS |

| TC03 | 6\*7 | 42.0 | 42.0 | PASS |

| TC04 | 20/4 | 5.0 | 5.0 | PASS |

| TC05 | 10+5\*4+3 | 33.0 | 33.0 | PASS |

| TC06 | 2.5+1.5 | 4.0 | 4.0 | PASS |

| TC07 | -5+3 | -2.0 | -2.0 | PASS |

| TC08 | 2+3\*4 | 14.0 | 14.0 | PASS |

| TC09 | 5/0 | ERROR | Infinity | FAIL |

| TC10 | 0/0 | ERROR | NaN | FAIL |

| TC11 | 2+ | ERROR | 2.0 | FAIL |

| TC12 | 2++3 | ERROR | ERROR | PASS |

| TC13 | 5\*-2 | -10.0 | ERROR | FAIL |

| TC14 | abc | ERROR | ERROR | PASS |

| TC15 | 0.1+0.2 | 0.3 | 0.3 | PASS |

| TC16 | 8/2\*3 | 12.0 | 12.0 | PASS |

| TC17 | Prazan unos | ERROR | Pad programa | FAIL |



\### Rezultati



\- Ukupan broj testova: 17

\- Uspešni testovi: 12

\- Neuspešni testovi: 5

\- Procenat uspešnosti: 70.59%



Za neispravne unose pretpostavljeno je da program

treba da prikaže poruku o grešci bez prekida rada.

Pretpostavljena je i podrška negativnim operandima.



\## 2. Detektovani nedostaci



| ID | Opis nedostatka | Ozbiljnost |

|---|---|---|

| BUG-01 | Deljenje broja nulom vraća Infinity. | Medium |

| BUG-02 | Deljenje nule nulom vraća NaN. | Medium |

| BUG-03 | Nepotpun izraz 2+ prihvata se kao ispravan. | High |

| BUG-04 | Množenje negativnim brojem 5\*-2 vraća ERROR. | Medium |

| BUG-05 | Prazan unos izaziva StringIndexOutOfBoundsException i prekid rada programa. | High |



\## 3. Jedinično testiranje – Unit Testing



Kreiran je fajl CalculatorTest.java kojim se

testira metoda Calculate.



Metoda je privatna, pa je testirana korišćenjem

Java Reflection mehanizma, bez izmene izvornog koda.



\- Testni izraz: 2+3\*4

\- Cilj: Provera prioriteta računskih operacija

\- Očekivani rezultat: 14.0

\- Dobijeni rezultat: 14.0

\- Status: PASS



Komande za pokretanje testa:



&#x20;   javac Calculator.java CalculatorTest.java

&#x20;   java CalculatorTest



\## 4. Zaključak



Kalkulator pravilno izvršava osnovne aritmetičke

operacije i poštuje njihov prioritet.



Sistemskim testiranjem identifikovano je pet

potencijalnih funkcionalnih nedostataka.



Preporučuje se unapređenje validacije ulaznih

podataka, obrade deljenja nulom i podrške

negativnim operandima.



Jedinični test metode Calculate uspešno je prošao.

