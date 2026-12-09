import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
override fun onCreate(savedInstanceState: Bundle?) {
super.onCreate(savedInstanceState)
setContentView(R.layout.activity_main)
// 1) Pegar os itens da tela
val campo = findViewById<EditText>(R.id.etTarefa)
val caixaPrioridade = findViewById<CheckBox>(R.id.cbPrioridade)
val botao = findViewById<Button>(R.id.btnSalvar)
val lista = findViewById<ListView>(R.id.lvTarefas)
// 2) Abrir o "caderninho" do app
val caderno = getSharedPreferences("bloco", MODE_PRIVATE)
// 3) Criar a lista e colocar nela o que foi salvo antes
val tarefas = mutableListOf<String>()
val salvo = caderno.getString("tarefas", "") ?: ""
if (salvo.isNotEmpty()) {
tarefas.addAll(salvo.split("\n"))
}
// 4) Ligar a lista à tela
val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1,
tarefas)
lista.adapter = adapter
// 5) O que acontece ao clicar em Salvar
botao.setOnClickListener {
val texto = campo.text.toString().trim()
if (texto.isEmpty()) {
Toast.makeText(this, "Escreva uma tarefa",
Toast.LENGTH_SHORT).show()
} else {
if (caixaPrioridade.isChecked) {
tarefas.add(0, "⭐ " + texto)
} else {
tarefas.add(texto)
}
caderno.edit().putString("tarefas",
tarefas.joinToString("\n")).apply()
adapter.notifyDataSetChanged()
campo.text.clear()
caixaPrioridade.isChecked = false
}
}
}
}
