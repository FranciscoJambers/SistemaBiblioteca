# Sistema de Controle de Biblioteca Escolar

## Descrição
Projeto desenvolvido para simular o controle de empréstimos de livros em uma biblioteca escolar.

O sistema permite:
- cadastrar livros
- cadastrar alunos
- registrar empréstimos
- registrar devoluções
- impedir empréstimo quando não houver quantidade disponível
- consultar livros emprestados no momento
- consultar alunos com empréstimos em aberto

## Tabelas identificadas

### Livro
- id
- titulo
- autor
- quantidadeDisponivel

### Aluno
- id
- nome
- turma

### Emprestimo
- id
- livro_id
- aluno_id
- dataEmprestimo
- devolvido
- dataDevolucao

## Regras de negócio identificadas
- Não permitir cadastrar livro com título vazio
- Não permitir cadastrar livro com quantidade negativa
- Não permitir emprestar livro sem quantidade disponível
- Registrar empréstimo relacionando um livro a um aluno
- Registrar devolução de um empréstimo
- Permitir consultar quais livros estão emprestados no momento
- Permitir consultar quais alunos estão com livros em aberto

## Estrutura do projeto
Versão com classes e relacionamentos básicos, sem separação em MVC.

## Simulação na classe Main
A classe Main simula:
- cadastro de livros
- cadastro de alunos
- empréstimo de livros
- devolução de livro
- consulta de livros emprestados
- consulta de alunos com livros em aberto
