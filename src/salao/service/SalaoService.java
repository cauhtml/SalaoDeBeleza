package salao.service;

import java.time.LocalDateTime;
import salao.exception.ConflitoAgendamentoException;
import salao.exception.ValidacaoException;
import salao.model.*;
import salao.repository.Repositorio;
import salao.repository.RepositorioMemoria;

/** Reúne os repositórios e as regras de negócio do salão. */
public class SalaoService {
    private final Repositorio<Cliente> clientes = new RepositorioMemoria<>();
    private final Repositorio<Profissional> profissionais = new RepositorioMemoria<>();
    private final Repositorio<Servico> servicos = new RepositorioMemoria<>();
    private final Repositorio<Agendamento> agendamentos = new RepositorioMemoria<>();

    public Repositorio<Cliente> getClientes() { return clientes; }
    public Repositorio<Profissional> getProfissionais() { return profissionais; }
    public Repositorio<Servico> getServicos() { return servicos; }
    public Repositorio<Agendamento> getAgendamentos() { return agendamentos; }

    /**
     * Valida um agendamento: o profissional precisa atender a categoria do serviço
     * e não pode ter outro atendimento no mesmo horário.
     * O parâmetro "ignorar" é o próprio agendamento, quando está sendo editado.
     */
    public void validarAgendamento(Agendamento novo, Agendamento ignorar) throws ValidacaoException {
        if (novo.getProfissional().getCategoria() != novo.getServico().getCategoria()) {
            throw new ValidacaoException(novo.getProfissional().getNome() + " (" + novo.getProfissional().getEspecialidade()
                    + ") não realiza o serviço \"" + novo.getServico().getNome() + "\".");
        }
        for (Agendamento existente : agendamentos.listar()) {
            if (existente != ignorar && novo.conflitaCom(existente)) {
                throw new ConflitoAgendamentoException("Conflito de horário: " + novo.getProfissional().getNome()
                        + " já tem um atendimento de "
                        + existente.getInicio().format(salao.util.Validador.FORMATO_DATA_HORA) + " até "
                        + existente.getFim().format(salao.util.Validador.FORMATO_DATA_HORA) + ".");
            }
        }
    }

    public boolean clienteTemAgendamentos(Cliente cliente) {
        return agendamentos.listar().stream().anyMatch(a -> a.getCliente() == cliente);
    }

    public boolean profissionalTemAgendamentos(Profissional profissional) {
        return agendamentos.listar().stream().anyMatch(a -> a.getProfissional() == profissional);
    }

    public boolean servicoTemAgendamentos(Servico servico) {
        return agendamentos.listar().stream().anyMatch(a -> a.getServico() == servico);
    }

    /** Dados de exemplo para facilitar os testes e a apresentação. */
    public void carregarExemplos() {
        Cliente maria = new Cliente("Maria Souza", "35999990001", "39053344705");
        Cliente joana = new Cliente("Joana Lima", "35999990002", "12345678909");
        clientes.adicionar(maria);
        clientes.adicionar(joana);

        Profissional ana = new Cabeleireiro("Ana Paula", "35988880001", "15350946056");
        Profissional bia = new Manicure("Beatriz Alves", "35988880002", "74692063025");
        Profissional carla = new Esteticista("Carla Dias", "35988880003", "98765432100");
        profissionais.adicionar(ana);
        profissionais.adicionar(bia);
        profissionais.adicionar(carla);

        Servico corte = new Servico("Corte feminino", Categoria.CABELO, 80.0, 60);
        servicos.adicionar(corte);
        servicos.adicionar(new Servico("Escova", Categoria.CABELO, 60.0, 45));
        servicos.adicionar(new Servico("Manicure", Categoria.UNHAS, 35.0, 40));
        servicos.adicionar(new Servico("Limpeza de pele", Categoria.ESTETICA, 120.0, 75));

        LocalDateTime amanha = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
        agendamentos.adicionar(new Agendamento(maria, ana, corte, amanha, StatusAgendamento.AGENDADO));
    }
}
