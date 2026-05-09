package pa_e_u1_jc;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class AuditoriaMemorando implements TipoAuditoria{

    @Override
    public void imprimir(Usuario usuario) {
        System.out.println("Imprimiendo auditoria memorando.. ");
        
    }

}
