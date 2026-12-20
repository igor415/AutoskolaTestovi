package com.varivoda.igor.autokola_testovi2019.ui.crossroads.rules

data class CrossroadsRule(
    val id: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val keyPoints: List<String>,
    val tip: String,
    val imageResource: String? = null
)

object CrossroadsRulesData {

    val rules = listOf(

        CrossroadsRule(
            id = 1,
            title = "Pravilo desne strane",
            subtitle = "Raskrižja cesta iste važnosti",
            description =
                "Na raskrižju cesta iste važnosti vozač je " +
                        "dužan propustiti vozilo koje mu dolazi " +
                        "s desne strane.",
            keyPoints = listOf(
                "Provjeri prometnu situaciju s desne strane.",
                "Utvrdi je li promet reguliran znakovima.",
                "Pripazi na posebna pravila za vozila na tračnicama."
            ),
            tip =
                "Pravilo desne strane nije univerzalno pravilo " +
                        "za svako raskrižje."
        ),

        CrossroadsRule(
            id = 2,
            title = "Skretanje ulijevo",
            subtitle = "Vozila iz suprotnog smjera",
            description =
                "Vozač koji skreće ulijevo dužan je propustiti " +
                        "vozila iz suprotnog smjera koja zadržavaju " +
                        "smjer kretanja ili skreću udesno, osim ako " +
                        "je promet drukčije reguliran.",
            keyPoints = listOf(
                "Provjeri vozila iz suprotnog smjera.",
                "Pravodobno uključi pokazivač smjera.",
                "Pripazi na pješake i bicikliste."
            ),
            tip =
                "Zeleno svjetlo ne znači nužno da možeš " +
                        "skrenuti ulijevo bez propuštanja drugih vozila."
        ),

        CrossroadsRule(
            id = 3,
            title = "Prometni znakovi",
            subtitle = "STOP i obvezno propuštanje vozila",
            description =
                "Prometni znakovi određuju obveze vozača " +
                        "i prednost prolaska na raskrižju.",
            keyPoints = listOf(
                "Kod znaka STOP obvezno se potpuno zaustavi.",
                "Kod znaka obveznog propuštanja propusti " +
                        "vozila koja imaju prednost.",
                "Obrati pozornost na dopunske ploče."
            ),
            tip =
                "Dopunska ploča može prikazivati smjer " +
                        "pružanja ceste s prednošću prolaska."
        ),

        CrossroadsRule(
            id = 4,
            title = "Semafori",
            subtitle = "Prometna svjetla i dopunske strelice",
            description =
                "Prometna svjetla reguliraju prolazak " +
                        "vozila i drugih sudionika kroz raskrižje.",
            keyPoints = listOf(
                "Crveno svjetlo označava zabranu prolaska.",
                "Žuto svjetlo označava zabranu prolaska, " +
                        "osim kada se vozilo ne može sigurno zaustaviti.",
                "Zeleno svjetlo dopušta prolazak.",
                "Ne ulazi u raskrižje ako ga ne možeš napustiti."
            ),
            tip =
                "Kod dopunske zelene strelice uz crveno " +
                        "svjetlo moraš propustiti sudionike " +
                        "koji imaju prednost."
        ),

        CrossroadsRule(
            id = 5,
            title = "Kružni tok",
            subtitle = "Pravila ulaska i izlaska",
            description =
                "Prednost prolaska u kružnom toku određena " +
                        "je prometnim znakovima i primjenjivim " +
                        "prometnim pravilima.",
            keyPoints = listOf(
                "Provjeri znakove prije ulaska.",
                "Odaberi odgovarajuću prometnu traku.",
                "Pri promjeni trake propusti vozila " +
                        "koja se već kreću tom trakom.",
                "Pravodobno najavi izlazak pokazivačem smjera."
            ),
            tip =
                "Vozilo u kružnom toku nema automatski " +
                        "prednost samo zato što je već u kružnom toku."
        ),

        CrossroadsRule(
            id = 6,
            title = "Prometni policajac",
            subtitle = "Znakovi i naredbe ovlaštenih osoba",
            description =
                "Sudionici u prometu dužni su postupati " +
                        "prema znakovima i naredbama ovlaštenih osoba, " +
                        "čak i kada se razlikuju od prometnih znakova " +
                        "ili svjetala.",
            keyPoints = listOf(
                "Prati znakove i položaj ovlaštene osobe.",
                "Postupaj prema izdanim naredbama.",
                "Ne oslanjaj se samo na semafor."
            ),
            tip =
                "Naredba ovlaštene osobe ima prednost " +
                        "pred ostalom prometnom signalizacijom."
        )
    )
}