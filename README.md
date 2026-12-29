# Clinica veterinara

Aplicatie Java in consola pentru gestiunea unei clinici veterinare.

## Autor
Dumitrascu Andrei

## Functionalitati
- gestionare si cautare animale
- programari fara suprapuneri
- consultatii si vaccinari
- emitere facturi
- gestionare stoc medicamente

## Cerinte
JDK 11 sau mai nou

## Compilare si rulare
Din folderul proiectului:

```
javac -d out src/Main.java src/model/*.java src/service/*.java src/exceptii/*.java src/ui/*.java
java -cp out Main
```