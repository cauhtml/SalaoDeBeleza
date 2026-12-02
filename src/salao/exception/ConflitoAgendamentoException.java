package salao.exception;

/** Lançada quando o profissional já possui outro atendimento no mesmo horário. */
public class ConflitoAgendamentoException extends ValidacaoException {
    public ConflitoAgendamentoException(String mensagem) {
        super(mensagem);
    }
}
