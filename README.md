# Cadastro de Compromissos

Projeto desenvolvido em Java com interface gráfica Swing.

## Funcionalidades
- Cadastro de contatos (nome e telefone).
- Cadastro de locais (nome e endereço).
- Cadastro de compromissos, relacionando um contato e um local.
- Registro de data, hora e observação.
- Listagem dos registros em tabelas.

## Requisitos
- JDK 17 ou superior.
- Visual Studio Code com o Extension Pack for Java.

## Como executar no VS Code
1. Extraia a pasta do projeto.
2. Abra a pasta `CadastroCompromissos` no VS Code.
3. Instale o Extension Pack for Java, caso ainda não esteja instalado.
4. Abra `src/Main.java`.
5. Clique em **Run** acima do método `main`.

## Como testar
1. Na aba **Contatos**, cadastre um contato.
2. Na aba **Locais**, cadastre um local.
3. Na aba **Compromissos**, selecione os dois cadastros.
4. Informe a data no formato `dd/MM/aaaa`, a hora no formato `HH:mm` e uma observação.
5. Clique em **Salvar compromisso**.

## Observação
Esta versão mantém os dados em memória durante a execução. Ao fechar o programa, os registros são apagados. O enunciado fornecido não especifica integração com banco de dados.
