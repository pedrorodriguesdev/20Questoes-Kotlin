package com.example.mykotlin

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mykotlin.ui.theme.MyKotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        Log.d("Atividades", "--- INÍCIO DOS EXERCÍCIOS (1 a 20) ---")
        
        // Exercícios 1 a 11
        percorrerArray(10)
        validacao(-90)
        verificarIdade(48)
        exibirTabuada(10)
        somarArray(arrayOf(1, 2, 3, 4))
        maiorNumero(arrayOf(1, 2, 3, 4, 5, 20))
        menorNumero(arrayOf(10, 9, 8, 7, 1))
        calculadoraPares(arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10))
        Log.d("Atividades", "9. dobro(5): ${dobro(5)}")
        Log.d("Atividades", "10. media(7, 8, 9): ${media(7.0, 8.0, 9.0)}")
        Log.d("Atividades", "11. Fahrenheit(30°C): ${celsiusParaFahrenheit(30.0)}")

        // Exercícios 12 a 20
        Log.d("Atividades", "12. Batata Quente:")
        batataQuente()
        
        val listaInt = listOf(1, 2, 3, 4, 5)
        Log.d("Atividades", "13. Ímpares: ${filtrarImpares(listaInt)}")
        
        val precos = listOf(15.0, 30.5, 10.0)
        Log.d("Atividades", "14. Total Compra: ${calcularTotalCompra(precos)}")
        
        val idades = listOf(12, 18, 25, 10)
        Log.d("Atividades", "15. Média Maiores: ${mediaMaioresIdade(idades)}")
        
        Log.d("Atividades", "16. Fatorial de 5: ${calcularFatorial(5)}")
        
        val pessoa = PessoaObjeto("Maria", 25, "São Paulo")
        pessoa.exibirFrase()
        
        val produtos = arrayOf(
            ProdutoSimples("Mouse", 50.0),
            ProdutoSimples("Monitor", 900.0)
        )
        mostrarProdutoMaisCaro(produtos)
        
        val conta = ContaBancariaSimples("João", 1000.0)
        conta.depositar(500.0)
        conta.sacar(200.0)
        Log.d("Atividades", "19. Saldo final de ${conta.nomeTitular}: ${conta.consultarSaldo()}")
        
        val gerente = GerenteComissao("Carlos", 5000.0)
        Log.d("Atividades", "20. Salário Gerente ${gerente.nome}: ${gerente.retornarSalario()}")
        
        Log.d("Atividades", "--- FIM DOS EXERCÍCIOS ---")

        enableEdgeToEdge()
        setContent {
            MyKotlinTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
                        Greeting(name = "Aluno")
                        Text(text = "\nTodos os exercícios foram executados!")
                        Text(text = "Veja os resultados no Logcat filtrando por 'Atividades'.")
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Olá $name!", modifier = modifier)
}
