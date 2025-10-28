# Sistema Unificado de Postagens em Redes Sociais (Padrão Adapter – Java 21)

Este projeto demonstra como integrar diferentes redes sociais através de uma interface única utilizando o **padrão de projeto Adapter**.  
A aplicação permite **publicar conteúdos (texto e mídia)** e **consultar estatísticas** de forma padronizada, abstraindo as particularidades de cada API nativa.

---

## 📘 Propósito do Projeto

- **Meta:** disponibilizar uma camada unificada para postar e consultar métricas em diversas plataformas (como Twitter, Instagram e LinkedIn).  
- **Vantagem:** o código principal não precisa conhecer os detalhes internos de cada API; trocar de rede social não exige alterar o restante do sistema.  
- **Padrão aplicado:** uso do **Adapter**, com uma interface comum representando o cliente genérico de rede social e implementações específicas para cada serviço.

---

## 🧩 Estrutura e Componentes

- **Gerenciador:** componente central do sistema, responsável por coordenar postagens e consultas de estatísticas, obtendo o adaptador apropriado por meio da fábrica.  
- **SocialMediaFactory:** classe responsável por identificar e instanciar o adaptador correto com base na plataforma e nas configurações de acesso (como chaves de API).  
- **ISocialMediaClient (interface):** define as operações padrão para postar e consultar dados de desempenho.  
- **Adaptadores concretos:** implementam a interface comum e traduzem as chamadas para os métodos da API nativa (ex.: `TwitterAdapter`, `InstagramAdapter`, `LinkedInAdapter`).  
- **Modelos de domínio:**
  - **Conteudo:** texto e anexos multimídia.  
  - **Publicacao:** informações sobre o post (ID, plataforma, data/hora).  
  - **Estatistica:** dados numéricos como curtidas, comentários, compartilhamentos e visualizações.  
- **APIs simuladas:** classes que representam as integrações com as redes sociais reais (por exemplo, `TwitterAPI`).

---

## 🏗️ Decisões de Design e Padrões Utilizados

- **Adapter:** faz a conversão entre a interface genérica e os métodos específicos de cada API.  
- **Factory:** centraliza a criação e configuração dos adaptadores, mantendo o princípio da responsabilidade única.  
- **Models imutáveis:** uso de classes POJO simples para transferência de dados entre camadas.  
- **Extensibilidade:** novos adaptadores podem ser adicionados sem impacto no código principal.

---

## 🧭 Diagrama de Classes (UML)

### Estrutura Geral

```mermaid
classDiagram
  direction LR

  class Gerenciador {
    - factory: SocialMediaFactory
    + Gerenciador(factory: SocialMediaFactory)
    + publicar(rede: String, conteudo: Conteudo): Publicacao
    + consultarEstatisticas(rede: String, id: String): Estatistica
  }

  class SocialMediaFactory {
    - config: java.util.Properties
    + SocialMediaFactory(config: Properties)
    + criarCliente(nomeRede: String): ISocialMediaClient
  }

  class ISocialMediaClient {
    <<interface>>
    + postar(conteudo: Conteudo): Publicacao
    + obterEstatisticas(idPublicacao: String): Estatistica
  }

  class Conteudo {
    + texto: String
    + midias: java.util.List<byte[]>
  }

  class Publicacao {
    + idPublicacao: String
    + plataforma: String
    + dataHora: java.time.Instant
  }

  class Estatistica {
    + curtidas: int
    + comentarios: int
    + compartilhamentos: int
    + visualizacoes: int
    + toString(): String
  }

  class TwitterAdapter {
    - apiKey: String
    - api: apis.TwitterAPI
    + postar(conteudo: Conteudo): Publicacao
    + obterEstatisticas(id: String): Estatistica
  }

  class InstagramAdapter {
    - apiKey: String
    - api: apis.InstagramAPI
    + postar(conteudo: Conteudo): Publicacao
    + obterEstatisticas(id: String): Estatistica
  }

  class LinkedInAdapter {
    - apiKey: String
    - api: apis.LinkedInAPI
    + postar(conteudo: Conteudo): Publicacao
    + obterEstatisticas(id: String): Estatistica
  }

  class TwitterAPI {
    + tweet(apiKey: String, texto: String, arquivos: byte[]...): String
    + consultarStats(idPublicacao: String): int[]
  }

  Gerenciador --> SocialMediaFactory
  Gerenciador ..> ISocialMediaClient : usa
  SocialMediaFactory ..> ISocialMediaClient : cria
  ISocialMediaClient <|.. TwitterAdapter
  ISocialMediaClient <|.. InstagramAdapter
  ISocialMediaClient <|.. LinkedInAdapter

  TwitterAdapter ..> TwitterAPI
  ISocialMediaClient --> Conteudo
  ISocialMediaClient --> Publicacao
  ISocialMediaClient --> Estatistica
```
