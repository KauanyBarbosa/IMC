<h1>✧ Calculadora de IMC em Java ✧</h1>

<p>
Aplicação console desenvolvida para calcular o <b>Índice de Massa Corporal (IMC)</b>,
praticando conceitos fundamentais de lógica de programação e estruturas condicionais.
</p>

Este projeto solicita o **peso** e a **altura** do usuário através do terminal e realiza o cálculo do IMC utilizando a fórmula:

$$IMC = \frac{peso}{altura^{2}}$$


Após o cálculo, o programa classifica automaticamente o resultado em categorias como:

- Abaixo do peso  
- Peso normal  
- Sobrepeso  
- Obesidade  

A classificação é feita utilizando estruturas condicionais encadeadas (`if / else if / else`).


## ✦ Preview

```bash
Digite o seu peso: 70
Digite a sua altura: 1.75

IMC: 22.85
Classificação: Peso Normal
```

✦ Conceitos Praticados <br>

- Entrada de dados com Scanner<br>
- Tipagem double para cálculos decimais<br>
- Operadores aritméticos<br>
- Estruturas condicionais (if / else if / else)<br>
- Lógica de classificação por intervalos<br>

---


<h4 align="center">✦ Fluxo do Programa ✦</h4>

```mermaid
flowchart TD

%% estilos aesthetic
classDef inicio fill:#be99ff,stroke:#ffffff,color:#ffffff,stroke-width:2px;
classDef processo fill:#e39cff,stroke:#ffffff,color:#ffffff,stroke-width:1px;
classDef decisao fill:#e39cff,stroke:#ffffff,color:#ffffff,stroke-width:1px;
classDef fimNode fill:#be99ff,stroke:#ffffff,color:#ffffff,stroke-width:2px;

A([Início]) --> B[Solicitar peso]
B --> C[Solicitar altura]
C --> D[Calcular IMC]
D --> E{Classificar IMC}

E -->|< 18.5| F[Abaixo do peso]
E -->|18.5 - 24.9| G[Peso normal]
E -->|25 - 29.9| H[Sobrepeso]
E -->|30+| I[Obesidade]

F --> J([Fim])
G --> J
H --> J
I --> J

%% aplicar estilos
class A inicio;
class B,C,D processo;
class E decisao;
class F,G,H,I processo;
class J fimNode;
```
---

<p align="center">
  <b>By Kauany Barbosa</b> 🌸
  <br>
  <sub> Iniciante em Desenvolvimento • Java </sub>
</p>

