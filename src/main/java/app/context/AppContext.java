package app.context;

import app.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppContext {

    private static final ApplicationContext appContext = new AnnotationConfigApplicationContext(AppConfig.class);

    private AppContext() {}

    public static ApplicationContext getAppContext() {
        return appContext;
    }
}
