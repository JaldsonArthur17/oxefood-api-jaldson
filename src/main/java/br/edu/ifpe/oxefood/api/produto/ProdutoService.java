package br.edu.ifpe.oxefood.api.produto;


import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import br.edu.ifpe.oxefood.api.categoriaproduto.CategoriaProdutoRepository;
import br.edu.ifpe.oxefood.util.Util;
import jakarta.transaction.Transactional;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    private final CategoriaProdutoRepository categoriaProdutoRepository;


    public ProdutoService(ProdutoRepository repository, CategoriaProdutoRepository categoriaProdutoRepository) {
        this.repository = repository;
        this.categoriaProdutoRepository = categoriaProdutoRepository;
    }

    public Produto build(ProdutoDTO dto) {
        Produto produto = null;

      if (dto.getId() == null) { //Montado para o cadastro

         produto = new Produto();

      } else { //Consultado para a alteração

         produto = repository.findById(dto.getId()).get();
      }
        produto.setCategoria(categoriaProdutoRepository.findById(dto.getIdCategoria()).get());
        produto.setCodigo(dto.getCodigo());
        produto.setTitulo(dto.getTitulo());
        produto.setDescricao(dto.getDescricao());
        produto.setValorUnitario(dto.getValorUnitario());
        produto.setTempoEntregaMaximo(dto.getTempoEntregaMaximo());
        produto.setTempoEntregaMinimo(dto.getTempoEntregaMinimo());

        return produto;
    }

    @Transactional
    public Produto cadastrar(ProdutoDTO dto) {

        Produto produto = build(dto);
        produto.setHabilitado(true);
        return repository.save(produto);
    }

    public List<Produto> listar() {

        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {

        return repository.findById(id).get();
    }

    public List<Produto> filtrar(String codigo, String titulo, Long idCategoria) {

        List<Produto> listaProdutos = repository.findAll();

        if ((codigo != null && !"".equals(codigo)) &&
            (titulo == null || "".equals(titulo)) &&
            (idCategoria == null)) {
            listaProdutos = repository.consultarPorCodigo(codigo);

        } else if (
            (codigo == null || "".equals(codigo)) &&
            (titulo != null && !"".equals(titulo)) &&
            (idCategoria == null)) {
            listaProdutos = repository.findByTituloContainingIgnoreCaseOrderByTituloAsc(titulo);

        } else if (
            (codigo == null || "".equals(codigo)) &&
            (titulo == null || "".equals(titulo)) &&
            (idCategoria != null)) {
            listaProdutos = repository.consultarPorCategoria(idCategoria);

        } else if (
            (codigo == null || "".equals(codigo)) &&
            (titulo != null && !"".equals(titulo)) &&
            (idCategoria != null)) {
            listaProdutos = repository.consultarPorTituloECategoria(titulo, idCategoria);
        }

        return listaProdutos;
    }   

    @Transactional
    public Produto atualizar(ProdutoDTO dto) {

    Produto produto = build(dto);
    return repository.save(produto);
    }

    @Transactional
    public void remover(Long id) {

    Produto produto = repository.findById(id).get();
    produto.setHabilitado(false);

    repository.save(produto);
    }

    @Transactional
    public Produto saveImage(Long id, MultipartFile imagem) {
        Produto produto = buscarPorId(id);
        String imagemUpada = Util.fazerUploadImagem(imagem);
        if (imagemUpada != null) {
            produto.setImagem(imagemUpada);
        }
        return repository.save(produto);
    }
}
