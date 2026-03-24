package io.github.johnatan99.libraryapi.repository;

import io.github.johnatan99.libraryapi.model.Autor;
import io.github.johnatan99.libraryapi.model.GeneroLivro;
import io.github.johnatan99.libraryapi.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AutorRepositoryTest {

    @Autowired
    AutorRepository repository;

    @Autowired
    LivroRepository livroRepository;

//    @Test
//    public void salvarTest(){
//        Autor autor = new Autor();
//        autor.setNome("Hemoroida");
//        autor.setNacionalidade("Brasileira");
//        autor.setDataNascimento(LocalDate.of(1980, 1, 10));
//        var autorSalvo = repository.save(autor);
//        System.out.println("Autor salvo: "+autorSalvo);
//    }
//    @Test
//    public void atualizarTest(){
//        var id = UUID.fromString("02000003-7a10-4963-984f-b14db1c85238");
//
//        Optional<Autor> possivelAutor = repository.findById(id);
//
//        if(possivelAutor.isPresent()){
//            Autor autorEncontrado = possivelAutor.get();
//            System.out.println("Dados do Autor : ");
//            System.out.println(autorEncontrado);
//
//            autorEncontrado.setDataNascimento(LocalDate.of(1930, 1, 30));
//            autorEncontrado.setNome("Meladinho");
//            repository.save(autorEncontrado);
//            System.out.println("Dados alterados: "+autorEncontrado);
//        } else{
//            System.out.println("Nada encontrado");
//        }
//    }
//
//    @Test
//    public void listarTest(){
//        List<Autor> lista = repository.findAll();
//        lista.forEach(System.out::println);
//    }
//
//    @Test
//    public void countTest(){
//        System.out.println("Contagem de autores : "+repository.count());
//    }
//
//    @Test
//    public void deleteTest(){
//        var id = UUID.fromString("02000003-7a10-4963-984f-b14db1c85238");
//        repository.deleteById(id);
//    }
//
//    @Test
//    void salvarAutorComLivrosTest(){
//        Autor autor = new Autor();
//        autor.setNome("Antonio");
//        autor.setNacionalidade("Americana");
//        autor.setDataNascimento(LocalDate.of(1970, 8, 5));
//
//        Livro livro = new Livro();
//        livro.setIsbn("9088-5595");
//        livro.setPreco(BigDecimal.valueOf(204));
//        livro.setGenero(GeneroLivro.MISTERIO);
//        livro.setTitulo("O roubo da casa assombrada");
//        livro.setDataPublicacao(LocalDate.of(1999, 1, 2));
//        livro.setAutor(autor);
//
//        Livro livro2 = new Livro();
//        livro2.setIsbn("9088-5595");
//        livro2.setPreco(BigDecimal.valueOf(205));
//        livro2.setGenero(GeneroLivro.MISTERIO);
//        livro2.setTitulo("O roubo de outra casa assombrada");
//        livro2.setDataPublicacao(LocalDate.of(2005, 1, 2));
//        livro2.setAutor(autor);
//
//        autor.setLivros(new ArrayList<>());
//        autor.getLivros().add(livro);
//        autor.getLivros().add(livro2);
//
//        repository.save(autor);
//
//        livroRepository.saveAll(autor.getLivros());
//
//    }
//
//    @Test
//    void listarLivrosAutor(){
//        var id = UUID.fromString("058fa0f7-73f9-42e3-8b83-2ba3f244de8c");
//        var autor = repository.findById(id).get();
//
//        //Busca livros autor
//        List<Livro> livroLista = livroRepository.findByAutor(autor);
//        autor.setLivros(livroLista);
//        autor.getLivros().forEach(System.out::println);
//    }
}
