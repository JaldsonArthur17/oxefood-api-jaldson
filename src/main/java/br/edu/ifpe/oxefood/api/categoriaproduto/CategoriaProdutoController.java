package br.edu.ifpe.oxefood.api.categoriaproduto;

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
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/categoriaproduto")
@Tag(
    name = "API Categoria Produto",
    description = "API responsável pelos serviços de categoria de produto no sistema"
)
public class CategoriaProdutoController {

    private final CategoriaProdutoService categoriaProdutoService;

    public CategoriaProdutoController(CategoriaProdutoService service) {
        this.categoriaProdutoService = service;
    }

    @Operation(
        summary = "Serviço responsável por salvar uma categoria de produto no sistema.",
        description = "Endpoint responsável por cadastrar uma nova categoria de produto."
    )
    @PostMapping
    public ResponseEntity<CategoriaProduto> cadastrar(@RequestBody @Valid CategoriaProdutoDTO dto) {
        CategoriaProduto categoriaProdutoCadastrado = categoriaProdutoService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaProdutoCadastrado);
    }

    @Operation(
        summary = "Serviço responsável por listar todas as categorias de produto.",
        description = "Retorna uma lista contendo todas as categorias de produto cadastradas no sistema."
    )
    @GetMapping
    public ResponseEntity<List<CategoriaProduto>> listar() {
        return ResponseEntity.ok(categoriaProdutoService.listar());
    }

    @Operation(
        summary = "Serviço responsável por buscar uma categoria de produto por ID.",
        description = "Retorna os dados da categoria de produto correspondente ao ID informado."
    )
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaProduto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(categoriaProdutoService.buscarPorId(id));
    }

    @Operation(
        summary = "Serviço responsável por atualizar uma categoria de produto.",
        description = "Atualiza os dados de uma categoria de produto existente no sistema."
    )
    @PutMapping
    public ResponseEntity<CategoriaProduto> atualizar(@RequestBody CategoriaProdutoDTO dto) {
        CategoriaProduto categoriaProdutoAtualizado = categoriaProdutoService.atualizar(dto);
        return ResponseEntity.ok(categoriaProdutoAtualizado);
    }

    @Operation(
        summary = "Serviço responsável por remover uma categoria de produto.",
        description = "Realiza a remoção lógica de uma categoria de produto pelo seu ID."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        categoriaProdutoService.remover(id);
        return ResponseEntity.noContent().build();
    }
}