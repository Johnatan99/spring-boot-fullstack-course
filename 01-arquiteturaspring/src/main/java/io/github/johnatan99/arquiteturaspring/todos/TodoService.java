package io.github.johnatan99.arquiteturaspring.todos;

import org.springframework.stereotype.Service;

@Service
public class TodoService {

    public TodoRepository repository;
    public TodoValidator validator;
    public MailSender mailSender;

    public TodoService(TodoRepository todoRepository,
                       TodoValidator validator,
                       MailSender mailSender){
        this.repository = todoRepository;
        this.validator = validator;
        this.mailSender = mailSender;
    }
    public TodoEntity salvar(TodoEntity novoTodo){
        validator.validar(novoTodo);
        return repository.save(novoTodo);
    }

    public void atualizarStatus(TodoEntity novoTodo){
        repository.save(novoTodo);
        String status = novoTodo.getConcluido() == Boolean.TRUE ? "Concluído." : "Não concluído!";
        mailSender.enviar("TODO "+novoTodo.getDescricao()+"foi atualizado para "+status);
    }

    public TodoEntity buscarPorId(Integer id){
        return repository.findById(id).orElse(null);
    }
}
