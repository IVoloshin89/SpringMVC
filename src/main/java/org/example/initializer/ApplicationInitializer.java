package org.example.initializer;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import javax.servlet.ServletContext;

/**
 * Класс инициализации веб-приложения Spring.
 * Реализует интерфейс WebApplicationInitializer для программной настройки ServletContext
 * без использования web.xml (подход Servlet 3.0+).
 *
 * Этот класс автоматически обнаруживается Spring при запуске приложения.
 */
public class ApplicationInitializer implements WebApplicationInitializer {
    /**
     * Метод инициализации веб-приложения.
     * Вызывается при старте сервлет-контейнера и выполняет настройку Spring MVC.
     *
     * @param servletContext контекст сервлета, предоставляемый сервлет-контейнером
     *                       (Tomcat, Jetty, etc.)
     * @throws Exception в случае ошибок инициализации
     */
    @Override
    public void onStartup(ServletContext servletContext) {
        // Создание аннотационного конфигурационного веб-контекста Spring
        // Этот контекст будет использовать аннотации для настройки бинов (@Configuration, @Component, etc.)
        final var context = new AnnotationConfigWebApplicationContext();

        // Сканирование указанного пакета и его подпакетов для поиска компонентов Spring
        // (@Component, @Service, @Repository, @Controller, @Configuration)
        context.scan("org.example");

        // Обновление контекста - инициализация всех бинов, завершение настройки контекста
        // На этом этапе создаются и настраиваются все бины, указанные в сканируемом пакете
        context.refresh();

        // Создание DispatcherServlet - центрального сервлета Spring MVC
        // DispatcherServlet обрабатывает все входящие HTTP-запросы и делегирует их контроллерам
        final var servlet = new DispatcherServlet(context);

        // Регистрация DispatcherServlet в сервлет-контейнере
        // "app" - имя сервлета (может быть любым)
        final var registration = servletContext.addServlet(
                "app", servlet
        );

        // Установка порядка загрузки сервлета при старте контейнера
        // 1 - означает, что сервлет будет загружен первым (приоритет высший)
        registration.setLoadOnStartup(1);

        // Назначение URL-шаблонов для сервлета
        // "/" - означает, что DispatcherServlet будет обрабатывать все входящие запросы
        // Можно указать более конкретные маппинги, например "/api/*", "*.html"
        registration.addMapping("/");
    }
}
