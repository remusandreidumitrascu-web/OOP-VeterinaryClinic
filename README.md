# Clinica veterinara

Aplicatie Java cu interfata Swing (MVC) pentru gestiunea unei clinici veterinare.

## Autor
Dumitrașcu Andrei

## Functionalitati
- gestionare si cautare animale
- programari fara suprapuneri
- consultatii si vaccinari
- emitere facturi
- gestionare stoc medicamente

## Structura
- `model` - entitatile aplicatiei
- `service` - regulile clinicii
- `exceptii` - exceptii personalizate
- `ui` - ferestrele (view) si meniul de consola
- `controller` - tratarea actiunilor din interfata

## Cerinte
JDK 11 sau mai nou

## Compilare si rulare
```
javac -d out src/Main.java src/model/*.java src/service/*.java src/exceptii/*.java src/ui/*.java src/controller/*.java
java -cp out Main
```