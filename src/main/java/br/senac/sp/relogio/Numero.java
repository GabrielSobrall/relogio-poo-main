package br.senac.sp.relogio;

public class Numero {
    private int valor;
    private int limite;

    public Numero(int valor, int limite) {
        this.valor = valor;
        this.limite = limite;
    }

    public void incrementar() {
        valor++;
        if (valor == limite) {
            valor = 0;
        }
    }

    public void decrementar() {
        valor--;
        if (valor < 0) {
            valor = limite - 1;
        }
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        if (valor >= 0 && valor < limite) {
            this.valor = valor;
        }
    }

    public int getlimite() {
        return limite;
    }
}
