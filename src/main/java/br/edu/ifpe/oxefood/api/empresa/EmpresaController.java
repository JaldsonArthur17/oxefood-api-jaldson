package br.edu.ifpe.oxefood.api.empresa;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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

import br.edu.ifpe.oxefood.api.acesso.Usuario;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/empresa")
@Tag(
    name = "API Empresa",
    description = "API responsável pelos serviços de empresa no sistema"
)
public class EmpresaController {

    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService service) {
        this.empresaService = service;
    }

    @Operation(
        summary = "Serviço responsável por salvar uma empresa no sistema.",
        description = "Endpoint responsável por cadastrar uma nova empresa."
    )
    @PostMapping
    public ResponseEntity<Empresa> cadastrar(
        @RequestBody 
        @Valid EmpresaDTO dto,
        @AuthenticationPrincipal Usuario usuarioLogado
    ) {
        Empresa empresaCadastrada = empresaService.cadastrar(dto, usuarioLogado);
        return ResponseEntity.status(HttpStatus.CREATED).body(empresaCadastrada);
    }

    @Operation(
        summary = "Serviço responsável por listar todas as empresas.",
        description = "Retorna uma lista contendo todas as empresas cadastradas no sistema."
    )
    @GetMapping
    public ResponseEntity<List<Empresa>> listar() {
        return ResponseEntity.ok(empresaService.listar());
    }

    @Operation(
        summary = "Serviço responsável por buscar uma empresa por ID.",
        description = "Retorna os dados da empresa correspondente ao ID informado."
    )
    @GetMapping("/{id}")
    public ResponseEntity<Empresa> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(empresaService.buscarPorId(id));
    }

    @Operation(
        summary = "Serviço responsável por salvar a logo da empresa.",
        description = "Realiza o upload e salvamento da imagem da logo para a empresa informada."
    )
    @PostMapping("/logo/{id}")
    public ResponseEntity<Empresa> saveLogo(@PathVariable Long id,
        @RequestParam(value = "logo", required = true) MultipartFile logo) {
        Empresa empresa = empresaService.saveLogo(id, logo);
        return ResponseEntity.status(HttpStatus.CREATED).body(empresa);
    }

    @Operation(
        summary = "Serviço responsável por atualizar uma empresa.",
        description = "Atualiza os dados de uma empresa existente no sistema."
    )
    @PutMapping
    public ResponseEntity<Empresa> atualizar(@RequestBody EmpresaDTO dto) {
        Empresa empresaAtualizada = empresaService.atualizar(dto);
        return ResponseEntity.ok(empresaAtualizada);
    }

    @Operation(
        summary = "Serviço responsável por remover uma empresa.",
        description = "Realiza a remoção lógica de uma empresa pelo seu ID."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        empresaService.remover(id);
        return ResponseEntity.noContent().build();
    }
}