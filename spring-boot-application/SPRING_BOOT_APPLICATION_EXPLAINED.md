# Spring Boot Application — Step-by-step Explanation

This document explains the `spring-boot-application` example found in `src/main/java/com/mbi/springboot/SpringBootApplicationMain.java`. It covers what the code does, which Spring concepts are demonstrated, example supporting files you need (`spring.xml`, `Student`), recommended improvements, and quick run instructions.

## Checklist
- [x] Describe the role of the main class and what it actually does
- [x] Walk through `SpringBootApplicationMain.java` line-by-line
- [x] Explain IoC container, bean configuration, bean scopes, bean retrieval and lifecycle
- [x] Provide example `spring.xml` and `Student` class
- [x] Show recommended improvements & idiomatic Spring Boot approach
- [x] Provide short commands to run the example locally (Windows PowerShell)

---

## 1. What the file is and what it actually does

File: `src/main/java/com/mbi/springboot/SpringBootApplicationMain.java`

Although the class is annotated with `@SpringBootApplication`, the `main` method does not use Spring Boot's `SpringApplication.run(...)`. Instead it manually creates a classic Spring XML application context:

- The application uses `ClassPathXmlApplicationContext` to load `spring.xml` from the classpath.
- It demonstrates bean retrieval and scopes (singleton vs prototype) by calling `getBean(...)` multiple times and comparing references.
- `@SpringBootApplication` is present but not used by the shown code — it is effectively inert in this example.

## 2. Line-by-line walkthrough of `main`

Key parts of the code flow:

- `ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");`
  - Creates the Spring IoC container configured from `spring.xml` on the classpath (usually `src/main/resources/spring.xml`).
- `Student s1 = (Student) context.getBean("student1");`
  - Retrieves the bean named `student1`. Default scope is singleton, so repeated `getBean("student1")` returns the same instance.
- `s1.display();`
  - Calls a method on the bean (expected to print student details).
- `System.out.println(s1 == s2);`
  - Prints `true` for singleton (same object) or `false` if configured otherwise.
- The code repeats the process for `student2` with `scope="prototype"` to show prototype scope behavior where each `getBean()` returns a new instance.
- `context.close();`
  - Closes the application context and triggers destroy callbacks for singleton beans.

## 3. Spring concepts demonstrated

- Inversion of Control (IoC) / Dependency Injection container:
  - `ClassPathXmlApplicationContext` is the IoC container that manages bean creation and lifecycle.
- Bean configuration from XML:
  - `spring.xml` contains the bean definitions (ids, classes, properties, scopes, init/destroy methods).
- Bean scopes:
  - Singleton (default): one shared instance per container. Demonstrated with `student1`.
  - Prototype: new instance on every `getBean()` call. Demonstrated with `student2`.
- Bean retrieval:
  - `context.getBean("beanName")` returns `Object`; the code casts to `Student`. Safer alternative: `context.getBean("beanName", Student.class)`.
- Bean lifecycle:
  - Initialization (init-method or `@PostConstruct`) and destruction (destroy-method or `@PreDestroy`) are supported for singletons; prototypes are not automatically destroyed by the container.
- Mixing styles:
  - The example mixes an XML-based Spring context with a class annotated for Spring Boot. This works but is not idiomatic Spring Boot.

## 4. Example supporting files

Place `spring.xml` under `src/main/resources/spring.xml`.

Example `spring.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="
         http://www.springframework.org/schema/beans
         http://www.springframework.org/schema/beans/spring-beans.xsd">

    <!-- singleton bean (default scope) -->
    <bean id="student1" class="com.mbi.springboot.Student">
        <property name="name" value="Alice"/>
        <property name="age" value="21"/>
    </bean>

    <!-- prototype bean -->
    <bean id="student2" class="com.mbi.springboot.Student" scope="prototype">
        <property name="name" value="Bob"/>
        <property name="age" value="22"/>
    </bean>

</beans>
```

Example `Student` class: `src/main/java/com/mbi/springboot/Student.java`

```java
package com.mbi.springboot;

public class Student {
    private String name;
    private int age;

    public Student() { }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }

    public void display() {
        System.out.println("Student{name='" + name + "', age=" + age + "}");
    }

    // optional lifecycle methods
    public void init() { System.out.println("Student init: " + name); }
    public void destroy() { System.out.println("Student destroy: " + name); }
}
```

Notes:
- If you declare `init-method="init"` and `destroy-method="destroy"` on the singleton bean definitions, those methods will be called at creation and close time respectively.
- `destroy()` is not invoked by the container for prototype-scoped beans.

## 5. Recommended improvements and idiomatic Spring Boot approach

- Use typed `getBean` to avoid casting:
  ```java
  Student s1 = context.getBean("student1", Student.class);
  ```
- Use try-with-resources for the XML context to ensure it is closed on exit:
  ```java
  try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("spring.xml")) {
      // use context
  }
  ```
- If you intend to use Spring Boot features, switch to the boot runner and annotation-based configuration:
  ```java
  public static void main(String[] args) {
      ConfigurableApplicationContext ctx = SpringApplication.run(SpringBootApplicationMain.class, args);
      Student s1 = ctx.getBean("student1", Student.class);
      ctx.close();
  }
  ```
  Or better: annotate `Student` with `@Component` and use `@Scope("prototype")` for prototype beans, then let component-scan pick them up.

- Register a shutdown hook to close the app context when JVM exits:
  ```java
  context.registerShutdownHook();
  ```

## 6. Why `s1 == s2` prints `true` and `p1 == p2` prints `false`

- For a singleton bean, both `getBean("student1")` calls return the same reference, so `s1 == s2` is `true`.
- For a prototype bean, each `getBean("student2")` call returns a new instance, so `p1 == p2` is `false`.

## 7. Quick run instructions (Windows PowerShell)

From the project root (`D:\JAVA_PRACTICSE\spring-boot-application`), build and run using Maven (if the project is a Maven project with a proper `pom.xml`):

```powershell
mvnw.cmd clean package; mvnw.cmd spring-boot:run
```

Or run the packaged jar (if produced by the build):

```powershell
mvnw.cmd clean package; java -jar target\your-artifact-id-version.jar
```

If you only want to run the main class from your IDE, ensure `spring.xml` is in `src/main/resources` and run `SpringBootApplicationMain`.

## 8. Optional follow-ups I can do for you

- Inspect your actual `spring.xml` and `Student` class in the project and update this doc to match the real files.
- Convert the example to an idiomatic Spring Boot application (annotation-based, `SpringApplication.run(...)`) and update code.
- Add init/destroy demonstrations and show expected console output.

If you want me to create or modify `spring.xml` or `Student.java` in your workspace or convert the example to Spring Boot style, tell me which change you'd like and I'll implement it.


## 9. Bean Lifecycle
1. Spring Container Starts
        ↓
2. Constructor Called
        ↓
3. Property Injection
        ↓
4. init() Method
        ↓
5. Bean Ready to Use
        ↓
6. context.close()
        ↓
7. destroy() Method


## 10. Complete execution
Application Starts
        │
        ▼
Read spring.xml
        │
        ▼
Create Singleton Bean
        │
        ▼
Call Constructor
        │
        ▼
Inject Property (setName())
        │
        ▼
Call init()
        │
        ▼
Bean Ready
        │
        ▼
getBean("student1")
        │
        ▼
Return Same Object
        │
        ▼
getBean("student2")
        │
        ▼
Create New Object
        │
        ▼
Application Ends
        │
        ▼
context.close()
        │
        ▼
Call destroy() (Singleton only)

