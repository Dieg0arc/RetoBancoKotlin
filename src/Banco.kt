//propiedades, 3 clientes (3 objetos de la clase cliente)
//metodos, operar depositosTotales

class Banco {
    var cliente1:Cliente = Cliente()
    var cliente2:Cliente = Cliente()
    var cliente3:Cliente = Cliente()

    fun operar(){
        cliente1.depositar(1000)
        cliente2.depositar(1000)
        cliente3.depositar(1000)

        cliente1.extraer(500)
        cliente2.extraer(500)
        cliente3.extraer(500)
    }

    fun depositosTotales(): Float {
        return cliente1.monto + cliente2.monto + cliente3.monto
    }

    fun imprimir() {
        cliente1.imprimir()
        cliente2.imprimir()
        cliente3.imprimir()

        println("Total en el banco: ${depositosTotales()}")
    }
}
