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
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/empresa")
public class EmpresaController {

    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService service) {
        this.empresaService = service;
    }

    @PostMapping
    public ResponseEntity<Empresa> cadastrar(
        @RequestBody 
        @Valid EmpresaDTO dto,
        @AuthenticationPrincipal Usuario usuarioLogado
    ) {
        Empresa empresaCadastrada = empresaService.cadastrar(dto, usuarioLogado);
        return ResponseEntity.status(HttpStatus.CREATED).body(empresaCadastrada);
        
    }

    @GetMapping
    public ResponseEntity<List<Empresa>> listar() {

        return ResponseEntity.ok(empresaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empresa> buscarPorId(@PathVariable Long id) {

        return ResponseEntity.ok(empresaService.buscarPorId(id));
    }

    @PostMapping("/logo/{id}")
    public ResponseEntity<Empresa> saveLogo(@PathVariable Long id,
        @RequestParam(value = "logo", required = true) MultipartFile logo) {
    Empresa empresa = empresaService.saveLogo(id, logo);
    return ResponseEntity.status(HttpStatus.CREATED).body(empresa);
}

    @PutMapping
    public ResponseEntity<Empresa> atualizar(@RequestBody EmpresaDTO dto) {

	    Empresa empresaAtualizada = empresaService.atualizar(dto);
	    return ResponseEntity.ok(empresaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {

        empresaService.remover(id);
        return ResponseEntity.noContent().build();
    }
}