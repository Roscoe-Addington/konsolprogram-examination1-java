# Behandlingar – Examination 1, Grundläggande Java-programmering

## Hur kör man programmet
Man kör programmet med Main.java och med gröna pilen. Det går också att trycka F5 + Shift på mitt tangentbord.

Utskrift i Run-fönstret:
```
Behandlingar
P1 får KBT och har låg återfallsrisk, eftersom terapin lär ut strategier för att hantera besvären (behandlingstid: 8 veckor)
P2 får SSRI, som ger snabb effekt men har hög återfallsrisk när behandlingen avslutas (behandlingstid: 8 veckor)
P3 får KBT och SSRI och har lägst återfallsrisk, eftersom patienten lär sig strategier som skyddar mot återfall även när medicineringen avslutas (behandlingstid: 8 veckor)
Kan inte sätta behandlingstiden till 0 veckor.
P1 har fortfarande 8 veckors behandlingstid
Vecka 1: terapisession med P1
Vecka 2: terapisession med P1
Vecka 3: terapisession med P1
Antal behandlingar: 3

```

## Felsökning
Ett fel jag stötte på var i min första version av Lakemedelsbehandling.java i metoden ```aterfallsrisk()```. AI upptäckte felet i min kod vid granskning.


```
@Override
public String aterfallsrisk() {
    return "får " + lakemedel + "(SSRI)" + " snabb effekt men hög återfallsrisk när behandlingen avslutas."; 

}
```
I Main skapades objektet med "SSRI" som läkemedel:

```new Lakemedelsbehandling("P2", 8, "SSRI");```

Fältet `lakemedel`innehöll alltså redan "SSRI", och sedan lades "(SSRI)" till direkt efter, utan mellanslag, därav resultat:

```
P2 får SSRI(SSRI) snabb effekt men hög återfallsrisk när behandlingen avslutas.```

Jag tog bort "(SSRI)", så att bara fältet bestämmer läkemedelsnamnet. Jag lade också till "som ger" så att meningen belv komplett.
```

### Ett annat fel var på räknaren 

Räknaren visade rätt siffra av fel anledning. Utskriften visade "Antal behandlingar: 3", vilket såg rätt ut. AI  upptäckte detta när jag skulle granskade koden; jag testade med en fjärde behandling och räknaren visade fortfarande 3. 

Före:
```
private static int antalBehandlingar = 3;

 else {
    this.veckor = 1;
    antalBehandlingar++;
    System.out.println(...);
```
Orsaken var att två saker samverkade:
- räknaren startade på 3 i stället för 0
- antalBehandlingar++ låg i else, så den ökade bara när veckorna var felaktiga. Alla mina objekt hade giltiga veckor, så räknaren ändrades aldrig. 

Efter:
``` 
private static int antalBehandlingar = 0; 

    }
    antalBehandlingar++;
}
```
För att lösa detta ändrade jag startvärdet till 0, och satte ++ efter if/else, så att den körs för varje objekt som skapas.
Lärdomen är att en rätt utskrift inte betyder inte att koden är rätt. 


## Hjälpmedel
Jag använde mig av AI och studieguiden. 
Studieguiden hjälpte med strukturen och hade tydliga krav. AI var till stor hjälp med kodförslag och fungerade bra som bollplank.

Mina ändringar:
- skrev Lakemedelsbehandling själv
- rättade texten i aterfallsrisk()
- lade till kontroll av veckor i konstruktorn
- satte MAX_VECKOR till 12
- ändrade behandlingstiderna i Main och skrev om terapitexten 
## Ny sort
Jag lade till Kombinationsbehandling (läkemedel + terapi) som är en subklass till behandling.

Rader jag lade till i Main: 
```
Kombinationsbehandling kombination = new Kombinationsbehandling("P3", 8, "KBT", "SSRI");
presentera(kombination);
```
Varför behövde inget annat ändras?

Inget annat behöver förändras för att ```super(patientkod, veckor) ```  gör ett anrop till konstruktorn i superklassen, alltså konstruktorn i ```Behandling```.Det sker tre saker, ```patientkoden``` sparas, ```veckor``` kontrolleras mot regeln(1-12) och veckorna sparas.  Räknaren ```antalBehandlingar``` ökar med 1. Allt det gemensamma sker alltså i superklassen. Därav behöver ```Behandling```inte ändras, och räknaren visade 3 utan  att någon ny kod för det.

Varför fungerar presentera utan att ändras?

```public static void presentera(Behandling behandling)```

Att ```presentera``` fungerar utan att ändras beror på att parametern har typen, ```Behandling``` som är superklassen.Den tar emot alla objekt vars klass ärver från ```Behandling```, och ```Kombinationsbehandling``` är en ```Behandling```. När metoden anropar ```behandling.aterfallsrisk()```kör Java objektets egen version, alltså den med ```@Override```i ```Kombinationsbehandling```.Vidare finns```aterfallsrisk()``` som abstrakt metod i ```Behandling```. Det garanterar att alla sorter har den, så anropet är alltid tillåtet. 

Metoden behöver aldrig veta vilken sort den har fått. Varje sort bär själv på sin text i ```aterfallsrisk()```. Om ```presentera```hade frågat efter sorten, till exempel ```if (behandling instanceof Terapi)```, hade varje ny sort krävt en ny ```if```. Då hade metoden behövt ändras. Eftersom den abstrakta metoden gör jobbet räcker en ny klass och två rader i Main.