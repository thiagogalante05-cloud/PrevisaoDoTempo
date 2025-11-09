# Previsão do Tempo

## Descrição
Aplicativo de previsão do tempo desenvolvido em Android Studio utilizando **Java**.  
O app exibe informações do clima atual, temperatura máxima e mínima, além de permitir a visualização em **lista** e em **mapa**, com a possibilidade de trocar a cidade através de **QR Code**.  

## Funcionalidades
- **Splash Screen**: Tela inicial com o logo do app, exibida por 3 segundos.  
- **Lista de previsão do tempo**: Utiliza RecyclerView e CardView para exibir os dados da API.  
- **Mapa da cidade**: Mostra marcador fixo da cidade consultada utilizando Google Maps.  
- **QR Code**: Permite alterar a cidade da previsão via leitura de código QR (biblioteca ZXing).  
- **Tela “Sobre”**: Exibe informações pessoais do aluno, como nome, RA, curso e foto.  
- **Material Design**: Aplicação de cores, botões e componentes seguindo padrões de UI/UX.  

## Tecnologias Utilizadas
- Java  
- Android Studio  
- Google Maps API  
- ZXing (QR Code)  
- API HG Brasil Weather  

## Estrutura do Projeto
- **SplashActivity**: Tela de abertura com logo do app.  
- **MainActivity**: Contém TabBar com duas abas (Lista e Mapa).  
- **RecyclerView + CardView**: Lista de previsão do tempo.  
- **MapFragment**: Exibe mapa com marcador da cidade.  
- **QrCodeActivity**: Lê QR Codes para trocar cidade.  
- **SobreActivity**: Informações pessoais do aluno.  

## Como Executar
1. Clone o repositório:  
   ```bash
   git clone https://github.com/thiagogalante05/PrevisaoDoTempo.git
