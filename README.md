# Modelagem e Diagramacao de um Componente iPhone

Projeto Java simples desenvolvido para o desafio da DIO, usando Programacao Orientada a Objetos para modelar um componente iPhone com tres funcionalidades principais.

## Diagrama UML

Coloque o arquivo PNG do seu diagrama neste caminho:

```text
![Uploading mermaid-diagram.png…]()

```

Depois que a imagem estiver no repositorio, ela aparecera aqui:

![Diagrama UML do iPhone](docs/diagrama-iphone.png)

## Funcionalidades

- Reprodutor Musical
- Aparelho Telefonico
- Navegador na Internet

## Estrutura do projeto

```text
src/
└── br/
    └── com/
        └── dio/
            └── iphone/
                ├── ReprodutorMusical.java
                ├── AparelhoTelefonico.java
                ├── NavegadorInternet.java
                ├── IPhone.java
                └── Main.java
```

## Como compilar e executar

No terminal, dentro da pasta do projeto:

```powershell
javac -d out src\br\com\dio\iphone\*.java
java -cp out br.com.dio.iphone.Main
```

## Sobre a implementacao

A classe `IPhone` implementa as interfaces `ReprodutorMusical`, `AparelhoTelefonico` e `NavegadorInternet`, sobrescrevendo todos os metodos definidos no desafio.
