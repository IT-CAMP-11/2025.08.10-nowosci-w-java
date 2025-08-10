package com.comarch.szkolenia.java13;

public class BlokiTekstowe {
    public static void main(String[] args) {
        String dane = """
<User>
    <Id>1</Id>
    <Imie>Jan</Imie>
    <Nazwisko>Kowalski</Nazwisko>
    <Email>jan.kowalski@example.com</Email>
    <Adres>
        <Ulica>Polna 12</Ulica>
        <Miasto>Kraków</Miasto>
        <KodPocztowy>30-001</KodPocztowy>
        <Kraj>Polska</Kraj>
    </Adres>
    <Telefon>123456789</Telefon>
    <DataUrodzenia>1990-01-01</DataUrodzenia>
    <Plec>Mężczyzna</Plec>
    <StanCywilny>Żonaty</StanCywilny>
    <Dzieci>
        <Dziecko>
            <Imie>Anna</Imie>
            <Wiek>5</Wiek>
        </Dziecko>
        <Dziecko>
            <Imie>Piotr</Imie>
            <Wiek>2</Wiek>
        </Dziecko>
    </Dzieci>
    <Zatrudnienie>
        <Firma>ABC Sp. z o.o.</Firma>
        <Stanowisko>Programista</Stanowisko>
        <DataZatrudnienia>2015-06-01</DataZatrudnienia>
        <Pensja>12000</Pensja>
        <AdresFirmy>
            <Ulica>Biznesowa 1</Ulica>
            <Miasto>Warszawa</Miasto>
            <KodPocztowy>00-001</KodPocztowy>
            <Kraj>Polska</Kraj>
        </AdresFirmy>
    </Zatrudnienie>
    <Hobby>
        <HobbyItem>Piłka nożna</HobbyItem>
        <HobbyItem>Szachy</HobbyItem>
        <HobbyItem>Fotografia</HobbyItem>
        <HobbyItem>Podróże</HobbyItem>
        <HobbyItem>Góry</HobbyItem>
    </Hobby>
    <KontaBankowe>
        <Konto>
            <Numer>PL12345678901234567890123456</Numer>
            <Bank>PKO BP</Bank>
        </Konto>
        <Konto>
            <Numer>PL98765432109876543210987654</Numer>
            <Bank>ING</Bank>
        </Konto>
    </KontaBankowe>
    <Znajomi>
        <Znajomy>
            <Imie>Marek</Imie>
            <Nazwisko>Nowak</Nazwisko>
        </Znajomy>
        <Znajomy>
            <Imie>Paweł</Imie>
            <Nazwisko>Wiśniewski</Nazwisko>
        </Znajomy>
    </Znajomi>
</User>""";

        System.out.println(dane);
    }
}
