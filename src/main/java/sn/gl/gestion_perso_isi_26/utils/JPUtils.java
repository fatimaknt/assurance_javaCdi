package sn.gl.gestion_perso_isi_26.utils;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

//classe de configuration
//usine qui permet de creer des entity managers
public class JPUtils {
    private static  final String PERSISTENCE_UNIT_NAME ="PERSISTENCE";
    private static EntityManagerFactory factory;

    public static EntityManagerFactory getFactoryEntityManagerFactory(){
        if (factory == null){
            factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
        }
        return factory;
    }

    public static void shutdown(){
        if (factory != null){
            factory.close();
        }
    }
}
