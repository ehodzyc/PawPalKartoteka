
# PawPal Kartoteka

Projekat 1 iz predmeta Programiranje u Javi.

## O projektu

PawPal Kartoteka je aplikacija za evidenciju pasa u sklonistu.
Projekat je radjen u IntelliJ IDEA koristeci Java Swing i
MongoDB bazu podataka.

Kao osnovu za izradu projekta koristio sam FinanceApp
primjer koji smo radili na laboratorijskim vjezbama.

## Funkcionalnosti

- Prikaz svih pasa
- Upis novog psa
- Azuriranje podataka
- Brisanje psa
- Udomljavanje psa
- Export izvjestaja u txt fajl
- Dnevnik aktivnosti

## Pokretanje projekta

Za pokretanje projekta potrebno je imati:

- IntelliJ IDEA
- Java JDK 11
- MongoDB Community Server
- Swing UI Designer
- MongoDB Driver 4.11.0

Ukoliko MongoDB biblioteka nije dodana, potrebno je otici
na File > Project Structure > Libraries > From Maven
i dodati:

org.mongodb:mongodb-driver-sync:4.11.0

Nakon toga pokrenuti MongoDB i Main.java.

Baza podataka se zove pawpalDB, a kolekcija dogs.
Konekcija se vrsi preko localhost:27017.

## Koristenje aplikacije

Za upis novog psa potrebno je unijeti ime, dob i pasminu,
odabrati status i velicinu i kliknuti na Upisi psa.

Za azuriranje, brisanje i udomljavanje potrebno je prvo
odabrati psa iz tabele.

Klikom na Export kreira se izvjestaj.txt koji sadrzi
podatke i statistiku o psima.

U fajlu aktivnosti.log se biljeze akcije nad bazom
zajedno sa datumom i vremenom.

## Student

Emin Hodzic
