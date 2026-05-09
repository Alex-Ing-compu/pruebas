package pa_e_u1_jc;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(1)
public class AuditoriaSMS implements TipoAuditoria{

    @Override
    public void imprimir(Usuario usuario) {
        System.out.println("Imprimiendo auditoria SMS.. ");
    }

}
