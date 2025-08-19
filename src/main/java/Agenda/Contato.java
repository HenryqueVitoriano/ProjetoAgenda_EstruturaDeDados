/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Agenda;

/**
 *
 * @author henry
 */
public class Contato {
    private String nome;
    private String telefone;
    private String enredeco;
    private String email;
    
   public Contato(String nome, String telefone, String endereco, String email){
       this.nome = nome;
       this.telefone = telefone;
       this.enredeco = endereco;
       this.email = email;
   }

    String getnome() {
       return nome;
    }

    String getTelefone() {
        return telefone;
  }

   String getEndereco() {
        return enredeco;
    }

    String getEmail() {
        return email;
    }

    void setNome(String text) {
        nome = text;
    }

    void setTelefone(String text) {
        telefone = text;
            }

    void setEndereco(String text) {
        enredeco = text;
    }

    void setEmail(String text) {
        email = text;
    }
}
