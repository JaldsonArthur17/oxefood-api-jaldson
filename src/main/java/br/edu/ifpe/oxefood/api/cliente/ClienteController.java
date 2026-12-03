package br.edu.ifpe.oxefood.api.cliente;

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

import br.edu.ifpe.oxefood.api.acesso.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cliente")
@Tag(
    name = "API Cliente",
    description = "API responsável pelos serviços de cliente no sistema"
)
public class ClienteController {

    private final ClienteService clienteService;
    private final UsuarioService usuarioService;

    public ClienteController(ClienteService service, UsuarioService usuarioService) {
        this.clienteService = service;
        this.usuarioService = usuarioService;
    }

    @Operation(
        summary = "Serviço responsável por salvar um cliente no sistema.",
        description = "Endpoint responsável por cadastrar um novo cliente."
    )
    @PostMapping
    public ResponseEntity<Cliente> cadastrar(@RequestBody @Valid ClienteDTO dto, HttpServletRequest request) {
        Cliente clienteCadastrado = clienteService.cadastrar(dto, usuarioService.obterUsuarioLogado(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteCadastrado);
    }

    @Operation(
        summary = "Serviço responsável por listar todos os clientes.",
        description = "Retorna uma lista contendo todos os clientes cadastrados no sistema."
    )
    @GetMapping
    public ResponseEntity<List<Cliente>> listar() {
        return ResponseEntity.ok(clienteService.listar());
    }

    @Operation(
        summary = "Serviço responsável por buscar um cliente por ID.",
        description = "Retorna os dados do cliente correspondente ao ID informado."
    )
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }

    @Operation(
        summary = "Serviço responsável por filtrar clientes.",
        description = "Realiza a busca de clientes filtrando por nome e/ou CPF."
    )
    @PostMapping("/filtrar")
    public List<Cliente> filtrar(@RequestParam(value = "nome", required = false) String nome,
                                 @RequestParam(value = "cpf", required = false) String cpf) {
        return clienteService.filtrar(nome, cpf);
    }

    @Operation(
        summary = "Serviço responsável por atualizar um cliente.",
        description = "Atualiza as informações de um cliente existente."
    )
    @PutMapping
    public ResponseEntity<Cliente> atualizar(@RequestBody @Valid ClienteDTO dto, HttpServletRequest request) {
        Cliente clienteAtualizado = clienteService.atualizar(dto, usuarioService.obterUsuarioLogado(request));
        return ResponseEntity.ok(clienteAtualizado);
    }

    @Operation(
        summary = "Serviço responsável por remover um cliente.",
        description = "Realiza a remoção lógica de um cliente pelo ID."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        clienteService.remover(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Serviço responsável por adicionar um endereço ao cliente.",
        description = "Cadastra e vincula um novo endereço ao cliente informado."
    )
    @PostMapping("/endereco/{clienteId}")
    public ResponseEntity<EnderecoCliente> adicionarEnderecoCliente(@PathVariable("clienteId") Long clienteId, 
                                                                    @RequestBody @Valid EnderecoClienteDTO dto) {
        EnderecoCliente endereco = clienteService.adicionarEnderecoCliente(clienteId, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(endereco);
    }

    @Operation(
        summary = "Serviço responsável por atualizar o endereço de um cliente.",
        description = "Atualiza os dados de um endereço existente."
    )
    @PutMapping("/endereco/{enderecoId}")
    public ResponseEntity<EnderecoCliente> atualizarEnderecoCliente(@PathVariable("enderecoId") Long enderecoId, 
                                                                    @RequestBody EnderecoClienteDTO dto) {
        EnderecoCliente endereco = clienteService.atualizarEnderecoCliente(enderecoId, dto);
        return ResponseEntity.ok(endereco);
    }

    @Operation(
        summary = "Serviço responsável por remover o endereço de um cliente.",
        description = "Realiza a remoção lógica do endereço pelo seu ID."
    )
    @DeleteMapping("/endereco/{enderecoId}")
    public ResponseEntity<Void> removerEnderecoCliente(@PathVariable("enderecoId") Long enderecoId) {
        clienteService.removerEnderecoCliente(enderecoId);
        return ResponseEntity.noContent().build();
    }
}