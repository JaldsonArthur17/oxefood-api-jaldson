package br.edu.ifpe.oxefood.api.empresa;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import br.edu.ifpe.oxefood.api.acesso.Perfil;
import br.edu.ifpe.oxefood.api.acesso.PerfilRepository;
import br.edu.ifpe.oxefood.api.acesso.Usuario;
import br.edu.ifpe.oxefood.api.acesso.UsuarioService;
import br.edu.ifpe.oxefood.util.EmailSender;
import br.edu.ifpe.oxefood.util.Util;
import jakarta.transaction.Transactional;

@Service
public class EmpresaService {

    private final EmpresaRepository repository;
    private final UsuarioService usuarioService;
    private final PerfilRepository perfilRepository;
    private final EmailSender emailSender;

    public EmpresaService(EmpresaRepository repository, UsuarioService usuarioService, PerfilRepository perfilRepository, EmailSender emailSender) {
        this.repository = repository;
        this.usuarioService = usuarioService;
        this.perfilRepository = perfilRepository;
        this.emailSender = emailSender;
    }

    public Empresa build(EmpresaDTO dto) {
        Empresa empresa = null;

        if (dto.getId() == null) { // Montado para o cadastro
            empresa = new Empresa();
            Usuario usuario = new Usuario();
            usuario.setUsername(dto.getEmail());
            usuario.setPassword(dto.getPassword());
            usuario.getRoles().add(new Perfil(Perfil.ROLE_FUNCIONARIO_ADMIN));
            empresa.setUsuario(usuario);

        } else { // Consultado para a alteração
            empresa = repository.findById(dto.getId()).get();
        }

        empresa.setSite(dto.getSite());
        empresa.setCnpj(dto.getCnpj());
        empresa.setInscricaoEstadual(dto.getInscricaoEstadual());
        empresa.setNomeEmpresarial(dto.getNomeEmpresarial());
        empresa.setNomeFantasia(dto.getNomeFantasia());
        empresa.setFone(dto.getFone());
        empresa.setFoneAlternativo(dto.getFoneAlternativo());

        return empresa;
    }

    @Transactional
    public Empresa cadastrar(EmpresaDTO dto, Usuario usuarioLogado) {
        Empresa empresa = build(dto);

        usuarioService.save(empresa.getUsuario());

        for (Perfil perfil : empresa.getUsuario().getRoles()) {
            perfil.setHabilitado(Boolean.TRUE);
            perfilRepository.save(perfil);
        }

        empresa.setCriadoPor(usuarioLogado);
        empresa.setHabilitado(true);
        Empresa empresaSalva = repository.save(empresa);

        emailSender.enviarEmailConfirmacaoCadastroEmpresa(empresaSalva);

        return empresaSalva;
    }

    public List<Empresa> listar() {
        return repository.findAll();
    }

    public Empresa buscarPorId(Long id) {
        return repository.findById(id).get();
    }

    @Transactional
    public Empresa atualizar(EmpresaDTO dto) {
        Empresa empresa = build(dto);
        return repository.save(empresa);
    }

    @Transactional
    public void remover(Long id) {
        Empresa empresa = repository.findById(id).get();
        empresa.setHabilitado(false);

        repository.save(empresa);
    }

    @Transactional
    public Empresa saveLogo(Long id, MultipartFile logo) {
    Empresa empresa = buscarPorId(id);
    String logoUpada = Util.fazerUploadImagem(logo);
    if (logoUpada != null) {
        empresa.setLogo(logoUpada);
    }
    return repository.save(empresa);
    }
}