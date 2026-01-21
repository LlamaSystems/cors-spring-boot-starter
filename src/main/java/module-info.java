module io.github.aliabbosashurov.cors {
    requires org.jspecify;
    requires spring.boot.autoconfigure;
    requires spring.boot;
    requires spring.context;
    requires spring.web;
    requires spring.beans;

    requires org.slf4j;

    exports io.github.aliabbosashurov.cors;
    exports io.github.aliabbosashurov.cors.autoconfigure;
}
