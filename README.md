# JPA User Project

**Wat heb ik gedaan?**

**Projectstructuur opgezet**

Een Maven-project gemaakt met een duidelijke gelaagde architectuur:

Entity-laag: User en Message klassen met JPA-annotaties en relaties.  
Repository-laag: CRUD-operaties en extra query’s.  
Service-laag: Businesslogica en beheer van EntityManager.  
Controller/Menu-laag: Voor interactie (optioneel).  
Config-laag: JPA-configuratie via JpaConfig.

---

**JPA-configuratie toegevoegd**

persistence.xml gemaakt in META-INF voor database-instellingen.  
JpaConfig geïmplementeerd om een EntityManager op te halen.

---

**Entities geïmplementeerd**

User: velden zoals id, firstName, lastName, address, city en relaties naar berichten.  
Message: velden zoals messageId, subject, content en relaties naar gebruikers.

---

**Repositories ontwikkeld**

CRUD-methoden voor User en Message.  
Extra query om het aantal berichten per gebruiker op te halen.

---

**Services gebouwd**

Methoden die repositories aanroepen.  
Correct afsluiten van EntityManager na elke operatie.

---

**Unit tests geschreven**

JUnit 5 gebruikt voor het testen van alle CRUD-operaties.  
Testklassen: MessageServiceTest en UserServiceTest.  
Helpermethodes toegevoegd om duplicatie te vermijden.  
@BeforeAll gebruikt om vaste testdata (gebruikers) één keer aan te maken.

---

**Project getest en werkend gemaakt**

Database interacties gecontroleerd.  
Relaties tussen User en Message gevalideerd.  
Statistieken-query getest (aantal berichten per gebruiker).
