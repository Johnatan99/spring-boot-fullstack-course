package io.github.johnatan99.libraryapi.repository;

import io.github.johnatan99.libraryapi.model.Autor;
import io.github.johnatan99.libraryapi.model.GeneroLivro;
import io.github.johnatan99.libraryapi.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LivroRepositoryTest {

    @Autowired
    LivroRepository repository;

    @Autowired
    AutorRepository autorRepository;
//    @Test
//    void salvarTest(){
//        Livro livro = new Livro();
//        livro.setIsbn("6999-6266");
//        livro.setPreco(BigDecimal.valueOf(300));
//        livro.setGenero(GeneroLivro.CINCIA);
//        livro.setTitulo("Seres vivos");
//        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));
//
//        Autor autor = autorRepository
//                .findById(UUID.fromString("e82e4628-1b4f-4abb-beb8-1f9ca0175646"))
//                .orElse(null);
//
//        livro.setAutor(autor);
//
//        repository.save(livro);
//
//    }
//
//      @Test
//      void pesquisaPorISBNTest(){
//          Optional<Livro> livro = repository.findByIsbn("20055-55025");
//          livro.ifPresent(System.out::println);
//      }
//    @Test
//    void salvarAutorELivroTest(){
//        Livro livro = new Livro();
//        livro.setIsbn("9088-5595");
//        livro.setPreco(BigDecimal.valueOf(100));
//        livro.setGenero(GeneroLivro.FICCAO);
//        livro.setTitulo("Livro 2");
//        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));
//
//        Autor autor = new Autor();
//        autor.setNome("José");
//        autor.setNacionalidade("Brasileira");
//        autor.setDataNascimento(LocalDate.of(1970, 3, 25));
//
//        autorRepository.save(autor);
//
//        livro.setAutor(autor);
//
//        repository.save(livro);
//    }
//
//    @Test
//    void atualizarTest(){
//        UUID id = UUID.fromString("016c2454-886b-4fad-b380-eea4edad4e70");
//       var livroParaAtualizar = repository.findById(id).orElse(null);
//
//       UUID idAutor = UUID.fromString("6661300f-63ea-4d61-90f0-1b3cf31d953f");
//       Autor autor = autorRepository.findById(idAutor).orElse(null);
//       livroParaAtualizar.setAutor(autor);
//       livroParaAtualizar.setTitulo("Pornozin");
//
//       repository.save(livroParaAtualizar);
//    }
//
//    @Test
//    void deletar(){
//        UUID id = UUID.fromString("016c2454-886b-4fad-b380-eea4edad4e70");
//        repository.deleteById(id);
//    }
//
//    @Test
//    void deletarTudo(){
//        repository.deleteAll();
//    }
//
//    @Test
//    void buscarLivroTest(){
//        UUID id = UUID.fromString("448f6737-edc7-46e6-b22b-1734693598d3");
//        Livro livro = repository.findById(id).orElse(null);
//        System.out.println("Livro: ");
//        System.out.println(livro.getTitulo());
//        System.out.println("Autor: ");
//        System.out.println(livro.getAutor().getNome());
//    }
//
//    @Test
//    void pesquisaPorTitulo(){
//        List<Livro> lista = repository.findByTitulo("O roubo da casa assombrada");
//        lista.forEach(System.out::println);
//    }
//
//    @Test
//    void pesquisaPorTituloEPreco(){
//        var titulo = "O roubo da casa assombrada";
//        var preco = BigDecimal.valueOf(204.00);
//        List<Livro> lista = repository.findByTituloAndPreco(titulo, preco);
//        lista.forEach(System.out::println);
//    }
//
//    @Test
//    void listarLivrosComQueryJPQL(){
//        var resultado = repository.listarTodosOrdenadoPorTituloAndPreco();
//        resultado.forEach(System.out::println);
//    }
//
//    @Test
//    void listarAutoresDosLivros(){
//        var resultado = repository.listarAutoresDosLivros();
//        resultado.forEach(System.out::println);
//    }
//    @Test
//    void listarTitulosNaoRepetidosDosLivros(){
//        var resultado = repository.listarNomesDiferentesLivros();
//        resultado.forEach(System.out::println);
//    }
//
//    @Test
//    void listarGenerosDeLivrosAutoresBrasileiros(){
//        var resultado = repository.listarGenerosAutoresBrasileiros();
//        resultado.forEach(System.out::println);
//    }
//
//    @Test
//    void listarPorGeneroQueryParamTest(){
//        var resultado = repository.findByGenero(GeneroLivro.FICCAO, "dataPublicacao");
//        resultado.forEach(System.out::println);
//    }
//
////    @Test
////    void listarPorGeneroPositionalParamTest(){
////        var resultado = repository.findByGeneroPositionalParameters(GeneroLivro.FICCAO, "genero");
////        resultado.forEach(System.out::println);
////    }
//
//    @Test
//    void deletarPorGeneroTest(){
//        repository.deleteByGenero(GeneroLivro.CINCIA);
//    }
//
//    @Test
//    void updateDataPublicacaoTest(){
//        repository.updateDataPublicacao(LocalDate.of(1995, 12, 2));
//    }
}