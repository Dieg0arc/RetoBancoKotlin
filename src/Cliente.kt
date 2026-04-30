//Propiedades, nombre monto
//Metodos, depositar extraer imprimir


class Cliente {

    var name:String = ""
    var monto: Float = 0F

    fun depositar(cantidad:Int) {
        if(cantidad>0){
            monto += cantidad.toFloat()
        }else{
            println("deposito nulo")
        }
    }
    fun extraer(cantidad: Int) {
        if (cantidad > 0) {
            if (monto >= cantidad) {
                monto -= cantidad
            } else {
                println("Fondos insuficientes")
            }
        } else {
            println("El monto debe ser positivo")
        }
    }
    fun imprimir() {
        println("El monto actual del cliente $name es de $monto")
    }
}