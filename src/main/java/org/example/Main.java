package org.example;


import org.apache.catalina.LifecycleException;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Tomcat;

import java.io.IOException;
import java.nio.file.Files;

public class Main {
    public static void main(String[] args) throws IOException, LifecycleException {
        final var tomcat = new Tomcat();

        final var baseDir = Files.createTempDirectory("tomcat");
        baseDir.toFile().deleteOnExit();
        tomcat.setBaseDir(baseDir.toAbsolutePath().toString());

        final var connector = new Connector();
        connector.setPort(9999);
        tomcat.setConnector(connector);

        tomcat.getHost().setAppBase(".");

        // 6. Добавление веб-приложения
        // "" - означает корневой контекст (доступ по http://localhost:9999/)
        // "." - указывает, что веб-приложение находится в текущей директории
        // Tomcat будет искать WEB-INF/web.xml и другие ресурсы в текущей папке
        tomcat.addWebapp("", ".");

        tomcat.start();

        // 8. Ожидание остановки сервера
        // Блокирует главный поток, пока сервер работает
        // await() предотвращает завершение main метода и выключение сервера
        // Сервер будет работать до принудительного завершения процесса (Ctrl+C)
        tomcat.getServer().await();

    }
}