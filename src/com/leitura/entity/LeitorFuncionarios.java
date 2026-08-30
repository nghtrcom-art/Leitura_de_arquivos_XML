package com.leitura.entity;

import com.funcionarios.entity.Funcionario;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LeitorFuncionarios {

    public static void main(String[] args) {
        String caminhoArquivo = "src/com/funcionarios/entity/funcionarios.txt";
        List<Funcionario> funcionarios = lerArquivo(caminhoArquivo);

        System.out.println("=== Funcionários em XML ===\n");
        for (Funcionario f : funcionarios) {
            System.out.println(f.toXML());
            System.out.println(); // deixa uma linha em branco entre os registros
        }
    }

    // lê o arquivo aplicando a regra de separação por ponto e vírgula
    public static List<Funcionario> lerArquivo(String caminho) {
        List<Funcionario> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) continue; // ignora linhas vazias

                String[] campos = linha.split(";");

                int matricula = Integer.parseInt(campos[0].trim());
                String nome = campos[1].trim();
                String cargo = campos[2].trim();
                double salario = Double.parseDouble(campos[3].trim());

                lista.add(new Funcionario(cargo, matricula, nome, salario));
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Erro ao converter dados numéricos: " + e.getMessage());
        }

        return lista;
    }
}