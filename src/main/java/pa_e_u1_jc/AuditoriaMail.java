package pa_e_u1_jc;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class AuditoriaMail implements TipoAuditoria{

    @Override
    public void imprimir(Usuario usuario) {
        System.out.println("Imprimiendo auditoria mail.. ");
        
    }

}
