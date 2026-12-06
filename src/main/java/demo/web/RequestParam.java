package demo.web;

import java.lang.annotation.*;

/** Stand-in for the Spring annotation of the same name, so this project builds with no framework. */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.PARAMETER})
public @interface RequestParam {
    String value() default "";
}
