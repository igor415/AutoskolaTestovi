package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

enum class TrafficSignCategory(
    val prefix: String,
    val title: String,
    val description: String
) {

    DANGER(
        "A",
        "Znakovi opasnosti",
        "Upoznaj znakove koji upozoravaju na opasnosti u prometu."
    ),

    ORDERS(
        "B",
        "Znakovi izričitih naredbi",
        "Nauči znakove koji određuju zabrane, ograničenja i obveze."
    ),

    INFORMATION(
        "C",
        "Znakovi obavijesti",
        "Prepoznaj znakove koji pružaju važne informacije sudionicima u prometu."
    ),

    DIRECTION(
        "D",
        "Znakovi za vođenje prometa",
        "Nauči znakove koji pomažu pri odabiru smjera i snalaženju u prometu."
    ),

    ADDITIONAL(
        "E",
        "Dopunske ploče",
        "Upoznaj dodatne oznake koje pobliže određuju značenje prometnih znakova."
    );

    companion object {

        fun fromCode(code: String): TrafficSignCategory? {

            return entries.firstOrNull {
                code.startsWith(it.prefix)
            }
        }
    }
}