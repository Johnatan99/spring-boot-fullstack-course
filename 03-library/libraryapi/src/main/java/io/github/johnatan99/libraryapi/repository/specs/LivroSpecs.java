package io.github.johnatan99.libraryapi.repository.specs;

import io.github.johnatan99.libraryapi.model.GeneroLivro;
import io.github.johnatan99.libraryapi.model.Livro;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class LivroSpecs {

    public static Specification<Livro> isbnEqual(String isbn){
        return (root, query, cb) -> cb.equal(root.get("isbn"), isbn);
    }

    public static Specification<Livro> tituloLike(String titulo){
        // upper(livro.titulo like (%:param%
        return (root, query, cb) -> cb.like(cb.upper(root.get("titulo")), "%"+titulo.toUpperCase()+"%");
    }

    public static Specification<Livro> generoEqual(GeneroLivro genero){
        return (root, query, cb) -> cb.equal(root.get("genero"), genero);
    }

    // select extract (year from data_publicacao from livro;
    // select to_char(data_publicacao, 'YYYY') from livro;
    public static Specification<Livro> anoPublicacaoEqual(Integer anoPublicacao){
        // select to_char(data_publicacao, 'YYYY') from livro;
        return (root, query, cb) ->
                cb.equal(
                        cb.function(
                                "to_char",String.class,
                                root.get("dataPublicacao"),
                                cb.literal("YYYY")),
                                anoPublicacao.toString());
    }

    // select *
    // from livro as l
    // join autor as a on a.id = l.id_autor
    // where upper(a.name like upper('%nome-pesquisado%')
    public static Specification<Livro> nomeAutorLike(String nome){
        return (root, query, cb) -> {
            Join<Object, Object> joinAutor = root.join("autor", JoinType.INNER);
            return cb.like (cb.upper(root.get("nome")), "%"+nome.toUpperCase()+"%");

            //return cb.like(cb.upper(root.get("autor").get("nome")), "%"+nome.toUpperCase()+"%");
        };
    }
}
