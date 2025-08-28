package br.unisanta.recyclerview_anagabs.classes

class IUsuario_Implementation : IUsuario {
    companion object {
        private val usuarios = mutableListOf<Usuario>()
    }
    override fun adicionarUsuario(usuario: Usuario) {
        Companion.usuarios.add(usuario)
    }
    override fun obterUsuarios(): List<Usuario> {
        return Companion.usuarios
    }
}
