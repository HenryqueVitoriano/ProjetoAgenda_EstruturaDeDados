/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Agenda;

import java.util.ArrayList;
import java.util.List;

public class Compromisso {
    private String descricao;
    private String data;
    private String local;
    
    public List<Contato> contatosVinculados;
    
    
    public Compromisso(String descricao, String data, String Local){
        this.descricao = descricao;
        this.data = data;
        this.local = Local;
        contatosVinculados = new ArrayList();
    }
    
    public void adicionarContato(Contato contato){
        contatosVinculados.add(contato);
    }

    Object getDescricao() {
        return descricao;
    }

    Object getData() {
        return data;
    }
    Object getLocal() {
        return local;
    }
    
    Object getQuantidadeContatos(){
        return contatosVinculados.size();
    }
    
    Object getContatosVinculados(){
        return contatosVinculados;
    }

    void setDescricao(String text) {
       descricao = text;
    }

    void setData(String text) {
        data = text;
    }

    void setLocal(String text) {
        local = text;
    }
}
