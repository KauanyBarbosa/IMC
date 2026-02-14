<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Poppins&pause=1000&color=F7A8B8&center=true&vCenter=true&width=435&lines=Projeto+em+Java;Cálculo+de+IMC;Praticando+Lógica+de+Programação;Iniciando+na+linguagem+Java+☕" />
</p>

<h1 align="center">✧ Calculadora de IMC em Java ✧</h1>

<p align="center">
Aplicação console desenvolvida para calcular o <b>Índice de Massa Corporal (IMC)</b>,
praticando conceitos fundamentais de lógica de programação e estruturas condicionais.
</p>

---

## ✦ Sobre o Projeto

Este projeto solicita o **peso** e a **altura** do usuário através do terminal e realiza o cálculo do IMC utilizando a fórmula:

<p align="center">

**IMC = peso / altura²**

</p>

Após o cálculo, o programa classifica automaticamente o resultado em categorias como:

- Abaixo do peso  
- Peso normal  
- Sobrepeso  
- Obesidade  

A classificação é feita utilizando estruturas condicionais encadeadas (`if / else if / else`).

---

## ✦ Preview

```bash
Digite o seu peso: 70
Digite a sua altura: 1.75

IMC: 22.85
Classificação: Peso Normal
```
✦ Tecnologias Utilizadas
<p> <img align="left" alt="Java" width="30px" style="padding-right:10px;" src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/java/java-original.svg"/> </p> <br>

☕ Java
✦ Conceitos Praticados

🌸 Entrada de dados com Scanner
🌸 Tipagem double para cálculos decimais
🌸 Operadores aritméticos
🌸 Estruturas condicionais (if / else if / else)
🌸 Lógica de classificação por intervalos

---

## ✦ Fluxo do Programa

```mermaid
flowchart TD

A[Início] --> B[Solicitar peso]
B --> C[Solicitar altura]
C --> D[Calcular IMC]
D --> E{Classificar IMC}

E -->|< 18.5| F[Abaixo do peso]
E -->|18.5 - 24.9| G[Peso normal]
E -->|25 - 29.9| H[Sobrepeso]
E -->|30+| I[Obesidade]

F --> J[Fim]
G --> J
H --> J
I --> J
