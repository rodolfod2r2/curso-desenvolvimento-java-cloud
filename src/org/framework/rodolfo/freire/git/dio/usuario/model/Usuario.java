package org.framework.rodolfo.freire.git.dio.usuario.model;

public abstract class Usuario {

    protected String nome;
    protected String email;
    protected String senha;
    protected boolean administrador;
    protected boolean logado;

    public Usuario(String nome, String email, String senha, boolean administrador) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.administrador = administrador;
    }

    public void realizarLogin(String senha) {
        if (this.senha.equals(senha)) {
            logado = true;
        }
    }

    public void realizarLogoff() {
        logado = false;
    }

    public void alterarDados(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public void alterarSenha(String senha) {
        this.senha = senha;
    }

    public boolean isAdministrador() {
        return administrador;
    }
}

