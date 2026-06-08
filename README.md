# SpaceAlert — Monitor de Desastres

> **FIAP — Global Solution 2026.1 | Space Connect — Indústria Espacial**  
> Disciplina: Android Kotlin Developer | Professor: Ewerton Luiz de Lima Carreira  
> Turma: 3º ano — Sistemas de Informação (Turmas de Fevereiro)

---

## Sobre o Projeto

O **SpaceAlert** é um aplicativo Android de monitoramento de desastres naturais em tempo real, desenvolvido com **Kotlin** e **Jetpack Compose**. A solução conecta a tecnologia da economia espacial à proteção de comunidades vulneráveis na Terra, utilizando dados de satélites das principais agências espaciais do mundo.

### Problema que resolve

Desastres naturais como incêndios florestais, enchentes, deslizamentos e secas afetam milhões de pessoas anualmente. A detecção precoce via satélite permite alertas mais rápidos e respostas mais eficazes pelas autoridades e pela população.

### Solução proposta

Um app mobile que centraliza alertas de desastres detectados por satélites (NASA, ESA, INPE, NOAA), exibindo gravidade, localização, área afetada e recomendações de ação para cada evento.

---

##  Satélites utilizados (dados mockados)

| Satélite | Agência | Uso |
|---|---|---|
| GOES-16 | NASA / NOAA | Monitoramento climático e tempestades |
| Aqua / Terra | NASA | Vegetação, seca e temperatura |
| Sentinel-2 | ESA | Incêndios e desmatamento |
| CBERS-4A | INPE | Deslizamentos e movimentação de solo |

---

## Fluxo de Telas

```
TelaPrincipal
    ├──> TelaListaAlertas
    │        └──> TelaDetalheAlerta
    └──> TelaSobre
```

### Tela 1 — Principal (`TelaPrincipal`)

Tela inicial do app. Exibe:
- Nome e identidade visual do SpaceAlert
- Cards com estatísticas rápidas (alertas ativos, satélites, críticos)
- Botão para acessar a lista de alertas
- Botão para a tela "Sobre o Projeto"

![Tela Principal](app/images/Screenshot_20260527_183633.png)

### Tela 2 — Lista de Alertas (`TelaListaAlertas`)

Lista todos os alertas ativos. Permite:
- Filtrar por gravidade: **Todos / CRÍTICO / ALTO / MÉDIO**
- Ver tipo, título, região e satélite de cada alerta
- Clicar em um alerta para ver os detalhes

  ![Tela Principal](app/images/Screenshot_20260527_183658.png)

### Tela 3 — Detalhe do Alerta (`TelaDetalheAlerta`)

Exibe as informações completas de um alerta selecionado:
- Tipo e título do evento
- Nível de gravidade com cor indicativa
- Localização (região, país, data de detecção)
- Satélite responsável pela detecção
- Área afetada
- Descrição técnica do evento
- Recomendações de ação

  ![Tela Principal](app/images/Screenshot_20260527_183712.png)

### Tela 4 — Sobre (`TelaSobre`)

Informações sobre o projeto:
- Descrição da solução
- Satélites monitorados
- ODS da ONU relacionados (ODS 9, 11 e 13)
- Créditos da Global Solution

  ![Tela Principal](app/images/Screenshot_20260527_183747.png)

---


##  Estrutura do Projeto

```
spacealert/
├── data/
│   └── AlertRepository.kt       # Repositório com os alertas mockados
├── model/
│   └── AlertaDesastre.kt        # Data class do modelo de alerta
├── screens/
│   ├── TelaPrincipal.kt         # Tela inicial
│   ├── TelaListaAlertas.kt      # Lista com filtros
│   ├── TelaDetalheAlerta.kt     # Detalhes de um alerta
│   └── TelaSobre.kt             # Informações sobre o projeto
├── ui/theme/
│   ├── Color.kt                 # Paleta de cores espaciais
│   ├── Theme.kt                 # Tema Material3 dark
│   └── Typography.kt            # Tipografia
└── MainActivity.kt              # NavHost e configuração da navegação
```

---

## 👥 Equipe

| Nome       | RM     |
|------------|--------|
| João Hotz  | 556402 |
| Yasmin Vaz |556763  |



---

*FIAP — Global Solution 2026.1 · Space Connect · Indústria Espacial*
