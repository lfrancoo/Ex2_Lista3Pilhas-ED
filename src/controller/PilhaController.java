package controller;

import model.PilhaString;

public class PilhaController {

    public void operacoes() {

        PilhaString pilha = new PilhaString();
        PilhaString aux = new PilhaString();

        try {
            // Montando pilha inicial
            pilha.push("W");
            pilha.push("L");
            pilha.push("H");
            pilha.push("B");
            pilha.push("R");
            pilha.push("G");
            pilha.push("J");

            aux.push(pilha.pop()); // J
            aux.push(pilha.pop()); // G

            String r = pilha.pop(); // R
            System.out.println(r);

            aux.push(pilha.pop()); // B
            aux.push(pilha.pop()); // H
            aux.push(pilha.pop()); // L

            String w = pilha.pop(); // W
            System.out.println(w);

            // Montando pilha final
            pilha.push("L");
            pilha.push("B");
            pilha.push("M");
            pilha.push("G");
            pilha.push("K");

        } catch (Exception e) {
            System.out.println("Erro na pilha");
        }
    }
}