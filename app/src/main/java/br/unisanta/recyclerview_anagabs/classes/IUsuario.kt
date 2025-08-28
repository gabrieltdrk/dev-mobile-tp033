package br.unisanta.recyclerview_anagabs.classes

interface IUsuario {
    fun adicionarUsuario(usuario: Usuario)
    fun obterUsuarios(): List<Usuario>
}
