package pa_e_u1_jc;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

@Evento
@ApplicationScoped
public class InterceptorAuditoria {

    @AroundInvoke
    public Object validar(InvocationContext context)throws Exception{

        Object[] obj = context.getParameters();
        for(int i=0; i<=obj.length; i++){

            Object resultado = obj[i];
       
        }
        Object resul = context.proceed();

        return resul;
    }
}
