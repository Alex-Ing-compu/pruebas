package pa_e_u1_jc;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {


        public static void main(String... args) {
            Quarkus.run(App.class,args);
        }

        public static class App implements QuarkusApplication{

        @Override
        public int run(String... args) throws Exception {
            
            @Inject
            private ProcesadorEventoService procesadorEventoService;
            
            Usuario usuario1 = new Usuario("Jhon ","Cordova");



            return 0;
        }

        }
}
