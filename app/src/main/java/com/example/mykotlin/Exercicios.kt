package com.example.mykotlin

import android.util.Log

// 1 Atividade
fun percorrerArray(numero: Int) {
    if (numero % 2 == 0) {
        Log.d("Atividades", "O número $numero é par")
    } else {
        Log.d("Atividades", "O número $numero é ímpar")
    }
}

// 2 Atividade
fun validacao(numero: Int) {
    if (numero > 0) {
        Log.d("Atividades", "O numero $numero é positivo")
    } else if (numero < 0) {
        Log.d("Atividades", "O numero $numero é negativo")
    } else {
        Log.d("Atividades", "O numero é Zero")
    }
}

// 3 Atividade
fun verificarIdade(idade: Int) {
    if (idade < 12) {
        Log.d("Atividades", "Idade $idade: Menor de Idade")
    } else if (idade in 12..17) {
        Log.d("Atividades", "Idade $idade: Adolescente")
    } else if (idade in 18..59) {
        Log.d("Atividades", "Idade $idade: Adulto")
    } else {
        Log.d("Atividades", "Idade $idade: Idoso")
    }
}

// 4 Atividade
fun exibirTabuada(numero: Int) {
    var i = 0
    while (i <= 10) {
        Log.d("Atividades", "$numero + $i = ${numero + i}")
        i++
    }
}

// 5 Atividade
fun somarArray(numeros: Array<Int>) {
    var i = 0
    var soma = 0
    while (i < numeros.size) {
        soma += numeros[i]
        i++
    }
    Log.d("Atividades", "Soma do Array: $soma")
}

// 6
fun maiorNumero(numeros: Array<Int>) {
    var maior = numeros[0]
    var i = 1
    while (i < numeros.size) {
        if (numeros[i] > maior) {
            maior = numeros[i]
        }
        i++
    }
    Log.d("Atividades", "Maior número: $maior")
}

// 7
fun menorNumero(numeros: Array<Int>) {
    var menor = numeros[0]
    var i = 1
    while (i < numeros.size) {
        if (numeros[i] < menor) {
            menor = numeros[i]
        }
        i++
    }
    Log.d("Atividades", "Menor número: $menor")
}

// 8
fun calculadoraPares(numeros: Array<Int>) {
    var i = 0
    var soma = 0
    while (i < numeros.size) {
        if (numeros[i] % 2 == 0) {
            soma += numeros[i]
        }
        i++
    }
    Log.d("Atividades", "Soma dos pares: $soma")
}

// 9
fun dobro(numero: Int): Int = numero * 2

// 10
fun media(nota1: Double, nota2: Double, nota3: Double): Double = (nota1 + nota2 + nota3) / 3

// 11
fun celsiusParaFahrenheit(celsius: Double): Double = celsius * 1.8 + 32

// --- Exercícios 12 a 20 ---

// 12
fun batataQuente() {
    for (i in 1..100) {
        if (i % 3 == 0 && i % 5 == 0) {
            Log.d("Atividades", "BatataQuente")
        } else if (i % 3 == 0) {
            Log.d("Atividades", "Batata")
        } else if (i % 5 == 0) {
            Log.d("Atividades", "Quente")
        } else {
            Log.d("Atividades", "$i")
        }
    }
}

// 13
fun filtrarImpares(lista: List<Int>): List<Int> = lista.filter { it % 2 != 0 }

// 14
fun calcularTotalCompra(precos: List<Double>): Double = precos.sum()

// 15
fun mediaMaioresIdade(idades: List<Int>): Double {
    val maiores = idades.filter { it >= 18 }
    return if (maiores.isNotEmpty()) maiores.average() else 0.0
}

// 16
fun calcularFatorial(numero: Int): Long {
    var resultado = 1L
    for (i in 1..numero) {
        resultado *= i
    }
    return resultado
}

// 17
class PessoaObjeto(val nome: String, val idade: Int, val cidade: String) {
    fun exibirFrase() {
        Log.d("Atividades", "$nome tem $idade anos e mora em $cidade.")
    }
}

// 18
class ProdutoSimples(val nome: String, val preco: Double)

fun mostrarProdutoMaisCaro(produtos: Array<ProdutoSimples>) {
    val maisCaro = produtos.maxByOrNull { it.preco }
    Log.d("Atividades", "Produto mais caro: ${maisCaro?.nome}")
}

// 19
class ContaBancariaSimples(val nomeTitular: String, private var saldo: Double) {
    fun depositar(valor: Double) {
        saldo += valor
    }
    fun sacar(valor: Double) {
        if (valor <= saldo) saldo -= valor else Log.d("Atividades", "Saldo insuficiente")
    }
    fun consultarSaldo(): Double = saldo
}

// 20
open class FuncionarioBase(val nome: String, val salario: Double) {
    open fun retornarSalario(): Double = salario
}

class GerenteComissao(nome: String, salario: Double) : FuncionarioBase(nome, salario) {
    override fun retornarSalario(): Double = salario * 1.20
}
