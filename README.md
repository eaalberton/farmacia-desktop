# Farmácia Desktop

Aplicação desktop para gerenciamento de produtos de uma farmácia, desenvolvida com Java e tecnologias do ecossistema Jakarta EE.

O projeto tem finalidade educacional e prática, com foco em arquitetura cliente-servidor, comunicação remota com EJB, persistência com JPA/Hibernate e interface gráfica Java Swing.

## Tecnologias utilizadas

| Tecnologia | Versão | Utilização |
|---|---|---|
| Java | 21 | Linguagem e plataforma |
| Jakarta EE | 11.0.0 | APIs corporativas |
| Jakarta EJB | 4.0.1 | Contratos de componentes remotos |
| WildFly | 42.0.1.Final | Servidor de aplicação |
| PostgreSQL | 18 | Banco de dados |
| PostgreSQL JDBC Driver | 42.7.11 | Conectividade com o banco |
| Maven | - | Build e gerenciamento de dependências |
| JUnit Jupiter | 5.12.2 | Testes automatizados |
| Mockito | 5.17.0 | Simulação de dependências |
| Maven Surefire | 3.5.2 | Execução dos testes |
| Maven EAR Plugin | 3.3.0 | Empacotamento da aplicação |

Outras tecnologias e recursos utilizados:

- Java Swing para interface gráfica.
- JPA/Hibernate para persistência.
- JNDI para localização dos EJBs remotos.
- Git para controle de versão.

## Arquitetura

A aplicação utiliza uma arquitetura cliente-servidor.

O cliente desktop, desenvolvido em Java Swing, comunica-se com o servidor de aplicação por meio de interfaces EJB remotas.

O cliente não acessa diretamente o banco de dados. As solicitações são encaminhadas ao servidor, onde são executadas as regras de negócio e as operações de persistência.

### Fluxo de comunicação

```text
┌─────────────────────────────┐
│       Cliente Desktop       │
│                             │
│         Java Swing          │
│        Controller           │
│     ProdutoFacadeClient     │
└──────────────┬──────────────┘
               │
               │ EJB remoto / JNDI
               ▼
┌─────────────────────────────┐
│       Servidor WildFly      │
│                             │
│        ProdutoFacade        │
│        ProdutoService       │
│      ProdutoRepository      │
│         ProdutoDAO          │
│       JPA / Hibernate       │
└──────────────┬──────────────┘
               │
               ▼
┌─────────────────────────────┐
│          PostgreSQL         │
│                             │
│         farmacia_db         │
└─────────────────────────────┘
```

### Organização dos módulos

O projeto é organizado como um projeto Maven multi-módulo.

```text
farmacia-desktop/
│
├── farmacia-api/
│   └── DTOs e interfaces remotas
│
├── farmacia-server/
│   └── Componentes EJB, serviços,
│       repositórios e entidades
│
├── farmacia-client/
│   └── Aplicação desktop Swing,
│       controllers e telas
│
├── farmacia-ear/
│   └── Empacotamento do servidor
│       e da API para implantação
│
├── pom.xml
└── README.md
```

### Responsabilidade dos módulos

**farmacia-api**

Contém os contratos compartilhados entre cliente e servidor:

- `ProdutoDTO`: objeto de transferência de dados.
- `ProdutoFacadeRemote`: interface remota para as operações de produtos.

**farmacia-server**

Implementa a lógica executada no servidor:

- `ProdutoFacade`: ponto de entrada remoto.
- `ProdutoService`: regras de negócio e validações.
- `ProdutoRepository`: abstração de acesso aos dados.
- `ProdutoDAO`: operações com EntityManager.
- `Produto`: entidade persistida no banco.

**farmacia-client**

Contém a aplicação desktop:

- `FarmaciaDesktop`: classe principal.
- `ProdutoFacadeClient`: localização e acesso ao EJB remoto.
- `ProdutoController`: coordenação das operações da interface.
- `ProdutoView`: tela principal.
- `ProdutoForm`: formulário de cadastro e edição.
- `ProdutoTableModel`: modelo da tabela de produtos.

**farmacia-ear**

Gera o pacote EAR utilizado para implantação no WildFly.

O EAR contém:

- `farmacia-server` como módulo EJB.
- `farmacia-api` como biblioteca compartilhada no diretório `lib`.

O cliente Swing é executado separadamente, não sendo incluído no EAR.

## Funcionalidades implementadas

### Gerenciamento de produtos

- Cadastro de produtos.
- Listagem de produtos.
- Seleção de produtos na tabela.
- Edição de produtos existentes.
- Atualização de produtos.
- Validação dos dados antes da persistência.

## Configuração do ambiente

### Pré-requisitos

- JDK 21.
- Apache Maven.
- PostgreSQL 18.
- WildFly 42.0.1.Final.
- NetBeans IDE.
- Driver JDBC do PostgreSQL 42.7.11.

As versões acima representam o ambiente utilizado no desenvolvimento. Outros ambientes podem exigir ajustes de compatibilidade.

### Banco de dados

O projeto utiliza o banco:

```text
farmacia_db
```

A conexão é gerenciada pelo WildFly por meio do datasource:

```text
java:/jdbc/FarmaciaDS
```

O datasource deve estar configurado no servidor com o endereço, a porta, o banco e as credenciais do ambiente local.

O driver JDBC PostgreSQL deve estar instalado e registrado no WildFly.

### Configuração JPA

Arquivo:

`farmacia-server/src/main/resources/META-INF/persistence.xml`

Configuração utilizada:

- Unidade de persistência: `farmaciaPU`.
- Tipo de transação: JTA.
- Datasource: `java:/jdbc/FarmaciaDS`.
- Entidade: `br.com.farmacia.entity.Produto`.

A persistência é gerenciada pelo servidor de aplicação.

### Configuração JNDI

Arquivo:

`farmacia-client/src/main/resources/jndi.properties`

Configuração utilizada:

```properties
java.naming.factory.initial=org.wildfly.naming.client.WildFlyInitialContextFactory
java.naming.provider.url=remote+http://localhost:8080
wildfly.naming.client.ejb.context=true
```

O endereço `localhost` pressupõe que o cliente e o servidor estejam sendo executados na mesma máquina. Em ambientes diferentes, o endereço deve ser ajustado.

## Compilação e execução

Os comandos abaixo consideram o ambiente Linux utilizado durante o desenvolvimento.

### 1. Obter o projeto

Clone o repositório:

```bash
git clone https://github.com/eaalberton/farmacia-desktop.git
```

Entre na pasta:

```bash
cd farmacia-desktop
```

### 2. Compilar e instalar os módulos

Na raiz do projeto, execute:

```bash
mvn clean install -DskipTests
```

Esse comando executa o ciclo de build até a fase `install`, incluindo:

- Limpeza dos diretórios de compilação.
- Compilação dos módulos.
- Empacotamento dos artefatos.
- Instalação dos artefatos no repositório Maven local.

O comando também mantém atualizadas as dependências entre os módulos para execução independente pelo NetBeans.

### 3. Inicializar o WildFly

No ambiente de desenvolvimento utilizado, o WildFly está instalado em `/opt/wildfly`.

Execute:

```bash
JAVA_OPTS="-Xms64m -Xmx384m" /opt/wildfly/bin/standalone.sh
```

Aguarde a inicialização completa do servidor.

### 4. Implantar o EAR

Abra outro terminal e conecte-se ao CLI do WildFly:

```bash
/opt/wildfly/bin/jboss-cli.sh --connect
```

Implante o EAR:

```text
deploy ~/NetBeansProjects/farmacia-desktop/farmacia-ear/target/farmacia-ear-1.0-SNAPSHOT.ear
```

Para verificar os deployments:

```text
:read-children-names(child-type=deployment)
```

Para verificar o estado da aplicação:

```text
/deployment=farmacia-ear-1.0-SNAPSHOT.ear:read-attribute(name=status)
```

O estado esperado é:

```text
"OK"
```

### 5. Executar o cliente Swing

Com o WildFly iniciado e o EAR implantado:

1. Abra o projeto no NetBeans.
2. Selecione o módulo `farmacia-client`.
3. Execute a classe principal:

```text
br.com.farmacia.FarmaciaDesktop
```

A aplicação desktop será iniciada e utilizará JNDI para localizar o EJB remoto no WildFly.

## Testes

O projeto possui dependências de JUnit Jupiter e Mockito para testes automatizados.

Para executar os testes Maven:

```bash
mvn test
```

## Segurança e configurações locais

- Não versionar senhas ou credenciais do banco de dados.
- Não armazenar informações sensíveis diretamente no código-fonte.
- Configurar credenciais e parâmetros de conexão no ambiente do servidor.
- Ajustar o endereço JNDI quando cliente e servidor estiverem em máquinas diferentes.

## Próximas evoluções

O projeto poderá evoluir com novas funcionalidades, como:

- Exclusão de produtos.
- Pesquisa e filtros.
- Gerenciamento de estoque.
- Testes automatizados das regras de negócio.
- Melhorias na interface gráfica.
- Novos módulos de negócio.

---

Projeto desenvolvido para estudo e prática de arquitetura cliente-servidor com Java, Swing, Jakarta EE, EJB, JPA e PostgreSQL.