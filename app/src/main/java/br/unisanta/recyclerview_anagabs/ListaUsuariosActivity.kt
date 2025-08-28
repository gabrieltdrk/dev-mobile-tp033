package br.unisanta.recyclerview_anagabs

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.recyclerview_anagabs.classes.IUsuario_Implementation
import br.unisanta.recyclerview_anagabs.classes.UsuarioAdapter

class ListaUsuariosActivity : AppCompatActivity() {
    private val iUsuario = IUsuario_Implementation()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_usuarios)
        val recyclerViewUsuarios = findViewById<RecyclerView>(R.id.recyclerView_usuarios)
        val usuarios = iUsuario.obterUsuarios()
        recyclerViewUsuarios.layoutManager = LinearLayoutManager(this)
        recyclerViewUsuarios.adapter = UsuarioAdapter(usuarios)
    }
}