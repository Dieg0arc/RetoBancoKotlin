fun main() {
    val banco = Banco()

    banco.cliente1.name = "Diego"
    banco.cliente2.name = "Arley"
    banco.cliente3.name = "Esteban"

    banco.operar()
    banco.depositosTotales()
    banco.imprimir()
}