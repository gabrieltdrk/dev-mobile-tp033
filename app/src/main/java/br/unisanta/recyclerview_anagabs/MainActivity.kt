package br.unisanta.recyclerview_anagabs

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import br.unisanta.recyclerview_anagabs.classes.IUsuario_Implementation
import br.unisanta.recyclerview_anagabs.classes.Usuario

class MainActivity : AppCompatActivity() {
    private val iUsuario = IUsuario_Implementation()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val editTextNome = findViewById<EditText>(R.id.editText_nome)
        val buttonAdicionar = findViewById<Button>(R.id.button_adicionar)
        val buttonListarUsuarios = findViewById<Button>(R.id.button_listar_usuarios)
        buttonAdicionar.setOnClickListener {
            val nome = editTextNome.text.toString()
            val usuario = Usuario(nome)
            iUsuario.adicionarUsuario(usuario)
            editTextNome.text.clear()
        }
        buttonListarUsuarios.setOnClickListener {
            val intent = Intent(this, ListaUsuariosActivity::class.java)
            startActivity(intent)
        }
    }
}
