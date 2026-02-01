@Service
public class ClienteService {
    @Autowired private ClienteRepository clienteRepository;
    @Autowired private EnderecoRepository enderecoRepository;
    @Autowired private ViaCepService viaCepService;

    public Iterable<Cliente> buscarTodos() { return clienteRepository.findAll(); }

    public Cliente buscarPorId(Long id) { return clienteRepository.findById(id).get(); }

    public void inserir(Cliente cliente) { salvarClienteComCep(cliente); }

    public void atualizar(Long id, Cliente cliente) {
        if (clienteRepository.existsById(id)) { salvarClienteComCep(cliente); }
    }

    public void deletar(Long id) { clienteRepository.deleteById(id); }

    private void salvarClienteComCep(Cliente cliente) {
        String cep = cliente.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });
        cliente.setEndereco(endereco);
        clienteRepository.save(cliente);
    }
}