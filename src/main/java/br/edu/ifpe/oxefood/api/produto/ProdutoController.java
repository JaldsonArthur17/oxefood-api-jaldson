package br.edu.ifpe.oxefood.api.produto;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/produto")
@Tag(
    name = "API Produto",
    description = "API responsável pelos serviços de produto no sistema"
)
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService service) {
        this.produtoService = service;
    }   

    @Operation(
        summary = "Serviço responsável por salvar um produto no sistema.",
        description = "Endpoint responsável por cadastrar um novo produto."
    )
    @PostMapping
    public ResponseEntity<Produto> cadastrar(@RequestBody @Valid ProdutoDTO dto) {
        Produto produtoCadastrado = produtoService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoCadastrado);
    }

    @Operation(
        summary = "Serviço responsável por filtrar produtos.",
        description = "Realiza a busca de produtos filtrando por código, título e/ou ID da categoria."
    )
    @PostMapping("/filtrar")
    public List<Produto> filtrar(
            @RequestParam(value = "codigo", required = false) String codigo,
            @RequestParam(value = "titulo", required = false) String titulo,
            @RequestParam(value = "idCategoria", required = false) Long idCategoria) {
        return produtoService.filtrar(codigo, titulo, idCategoria);
    }
    
    @Operation(
        summary = "Serviço responsável por listar todos os produtos.",
        description = "Retorna uma lista contendo todos os produtos cadastrados no sistema."
    )
    @GetMapping
    public ResponseEntity<List<Produto>> listar() {
        return ResponseEntity.ok(produtoService.listar());
    }

    @Operation(
        summary = "Serviço responsável por buscar um produto por ID.",
        description = "Retorna os dados do produto correspondente ao ID informado."
    )
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }

    @Operation(
        summary = "Serviço responsável por salvar a imagem do produto.",
        description = "Realiza o upload e salvamento da imagem para o produto informado pelo ID."
    )
    @PostMapping("/{id}")
    public ResponseEntity<Produto> saveImage(@PathVariable Long id,
        @RequestParam(value = "imagem", required = true) MultipartFile imagem) {
        Produto produto = produtoService.saveImage(id, imagem);
        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    @Operation(
        summary = "Serviço responsável por atualizar um produto.",
        description = "Atualiza os dados de um produto existente no sistema."
    )
    @PutMapping
    public ResponseEntity<Produto> atualizar(@RequestBody ProdutoDTO dto) {
        Produto produtoAtualizado = produtoService.atualizar(dto);
        return ResponseEntity.ok(produtoAtualizado);
    }

    @Operation(
        summary = "Serviço responsável por remover um produto.",
        description = "Realiza a remoção lógica de um produto pelo seu ID."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        produtoService.remover(id);
        return ResponseEntity.noContent().build();
    }
}