# Simulador de Lançador Balístico

Aplicação de console em Java para simular lançamentos horizontais a partir de uma plataforma elevada, calculando parâmetros físicos fundamentais do projétil.

## Funcionalidades
O sistema recebe os dados de entrada via terminal e gera um relatório balístico contendo:
- **Tempo de queda (t):** Calculado com base na altura da plataforma e na aceleração da gravidade (g = 9,81 m/s²).
- **Alcance horizontal (A):** Distância percorrida no eixo horizontal até atingir o solo.
- **Energia cinética inicial (Ec):** Energia associada ao movimento no instante do lançamento (considerando massa padrão de 2,0 kg).

## Tecnologias Utilizadas
- **Java**
- **Maven** (Gerenciamento de projeto e build)
- **Scanner (`java.util.Scanner`)** para entrada de dados no console

## Exemplo de Uso

**Entrada (via console):**
```text
TESTE-01
20.0
15.0
```
*(Onde os valores representam: Código do Teste, Altura da Plataforma em metros e Velocidade Inicial em m/s)*

**Saída:**
```text
Relatório Balístico [TESTE-01]
Tempo de queda: 2,02 s
Alcance horizontal: 30,29 m
Energia cinética inicial: 225,00 J
```

## Como Executar
1. Clone este repositório:
   ```bash
   git clone https://github.com/Adanson2022/simulador_lancador_balistico.git
   ```
2. Abra o projeto no **IntelliJ IDEA** (ou outra IDE Java de sua preferência).
3. Navegue até `src/main/java/br/gov/estudos/simulador_lancador_balistico/SimuladorLancadorBalisticoApplication.java`.
4. Execute o método `main` e insira os valores solicitados no console.

## Autor
Desenvolvido por **Ádanson Fernando** — [GitHub](https://github.com/Adanson2022)
