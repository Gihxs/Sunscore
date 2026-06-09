# ☀️ SunScore — App Android

Protótipo funcional desenvolvido em **Kotlin + Jetpack Compose** para a Global Solution FIAP,
tema **Indústria Espacial**.

---

## O que é o SunScore?

O SunScore é um app mobile de **viabilidade energética solar** que utiliza dados de satélites orbitais para calcular o retorno real de um investimento em painéis fotovoltaicos.
O usuário informa o endereço e a área do telhado, e o app gera um relatório com  Payback, TIR, economia mensal e alertas climáticos baseados em dados espaciais.

---

## API Pública Utilizada

O app consome a **NASA POWER API** (Prediction Of Worldwide Energy Resources):

- **URL base:** `https://power.larc.nasa.gov/`
- **Endpoint:** `/api/temporal/climatology/point`
- **Dado consultado:** `ALLSKY_SFC_SW_DWN` — radiação solar média na superfície (kWh/m²/dia)
- **Acesso:** completamente gratuito e público, sem necessidade de chave de API
- **Documentação:** https://power.larc.nasa.gov/docs/

### Como o dado é usado no app:

A radiação solar retornada pela NASA para as coordenadas do endereço informado é usada para calcular a geração estimada de energia do sistema fotovoltaico, multiplicada pela área do telhado, eficiência dos painéis (20%) e fator de performance (80%).
Em caso de falha na API ou ausência de internet, o app usa dados mockados baseados em médias reais da região Sudeste do Brasil para garantir o funcionamento na demo.

---

##  Arquitetura — MVVM

```
app/src/main/java/com/github/gihxs/sunscore/
├── model/           - Data classes (SolarReport, SolarAlert, SolarApiResponse...)
├── service/         - Interface Retrofit (NasaPowerService) + Factory
├── viewmodel/       - SunScoreViewModel + SunScoreUiState (sealed class)
├── ui/theme/        - Cores e MaterialTheme
│   └── screens/     - HomeScreen, SimulationScreen e DashboardScreen
├── navigation/      - AppNavigation (Navigation Compose)
└── MainActivity.kt
```

Segue o padrão **MVVM** com `StateFlow` para gerenciamento de estado reativo.

---
## Limitações conhecidas

- As coordenadas geográficas estão fixas em São Paulo (lat -23.5505, lon -46.6333) independente do endereço digitado. A conversão de endereço em coordenadas reais requer integração com uma API de geocoding, não implementada nesta versão.
- Os dados de aerossóis (Sentinel-5P), clima espacial (NOAA SWPC), temperatura de superfície (MODIS/Terra) e cobertura de nuvens (GOES-16) mencionados nos alertas são simulados. Apenas a NASA POWER API é consumida de fato.

---

##  Fluxo do App
**HomeScreen** Tela inicial com logo, nome e descrição do app

<img src="screenshots/HomeScreen.png" width="300"/>

**SimulationScreen** Usuário preenche endereço, área e tipo de instalação com seleção por FilterChip (Residencial / Comercial / Industrial)

<img src="screenshots/SimulationScreen.png" width="300"/>

Ao confirmar, `viewModel.generateReport()` é chamado e consome a NASA POWER API.

**DashboardScreen** Loading → consulta satélites

<img src="screenshots/DashboardScreenLoading.png" width="300"/>

Sucesso: exibe SunScore (0–100), Payback, TIR, Economia/mês, Geração/mês, alertas orbitais e fontes de dados utilizadas.

<img src="screenshots/DashboardScreen.png" width="300"/>

Em caso de erro, exibe mensagem e botão para voltar. Fallback automático com dados mockados caso a API esteja indisponível.

## Integrantes

| Nome | RM |
|------|----|
| Giovana Santos Silva | 558873 |
| Arthur Brugnerotto Cerqueira| 558836 |
| Gabriel Araújo Da Silva Brito | 558802 |

---

## Vídeo de apresentação

[Assistir no YouTube](https://youtu.be/s--syaArucU?si=b6L3vyLDDJXWWZPr)
