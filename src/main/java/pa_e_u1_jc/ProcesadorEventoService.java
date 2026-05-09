package pa_e_u1_jc;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.interceptor.AroundInvoke;

@ApplicationScoped
public class ProcesadorEventoService {

    @AroundInvoke
    public void procesar(){
        
    }
}
