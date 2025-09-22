# PF4J Spring Boot Student Management System

This is a complete Spring Boot application demonstrating how to use PF4J (Plugin Framework for Java) with Spring Boot to create a pluggable student management system.

## Project Structure

```
pf4j-spring-student/
├── pom.xml                          # Root aggregator POM
├── plugin-api/                      # Shared API for plugins
│   ├── pom.xml
│   └── src/main/java/com/example/plugins/api/
│       ├── PluginEndpoint.java      # Extension point interface
│       └── PluginInfoDTO.java       # Plugin information DTO
├── core-app/                        # Main Spring Boot application
│   ├── pom.xml
│   ├── src/main/resources/
│   │   └── application.yml          # Application configuration
│   └── src/main/java/com/example/core/
│       ├── CoreApplication.java     # Main application class
│       ├── config/
│       │   └── Pf4jConfig.java      # PF4J configuration
│       ├── domain/
│       │   └── Student.java         # Student entity
│       ├── dto/
│       │   ├── StudentRequest.java  # Request DTO
│       │   └── StudentResponse.java # Response DTO
│       ├── repository/
│       │   └── StudentRepository.java
│       ├── service/
│       │   ├── StudentService.java
│       │   └── PluginRuntimeService.java
│       ├── web/
│       │   ├── StudentController.java
│       │   └── PluginAdminController.java
│       └── web/plugin/
│           └── PluginEndpointRegistrar.java
├── leads-plugin/                    # Sample plugin for leads management
├── reports-plugin/                  # Sample plugin for reports
├── emails-plugin/                   # Sample plugin for email management
└── plugins/                         # Runtime directory for plugin JARs
```

## Features

### Core Application
- **Student CRUD Operations**: Complete REST API for student management
- **Plugin Management**: Dynamic loading/unloading of plugins via REST API
- **H2 Database**: In-memory database for easy testing
- **Spring Boot Integration**: Full integration with Spring ecosystem

### Plugin System
- **Dynamic Plugin Loading**: Load plugins at runtime without restart
- **Extension Points**: Well-defined interfaces for plugin integration
- **Spring Integration**: Plugins can use Spring features
- **REST Endpoint Registration**: Plugins automatically register REST endpoints

## REST API Endpoints

### Core Student Management
- `GET /api/students` - List all students
- `GET /api/students/{id}` - Get student by ID
- `POST /api/students` - Create new student
- `PUT /api/students/{id}` - Update student
- `DELETE /api/students/{id}` - Delete student

### Plugin Management
- `GET /plugins/list` - List all loaded plugins
- `POST /plugins/load?path=/path/to/plugin.jar` - Load a plugin
- `POST /plugins/unload?pluginId=plugin-id` - Unload a plugin

### Plugin Endpoints (Auto-registered when plugins are loaded)
- `/leads/*` - Leads management endpoints (from leads-plugin)
- `/reports/*` - Reports management endpoints (from reports-plugin)
- `/emails/*` - Email management endpoints (from emails-plugin)

## How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Build and Run
1. **Build the project**:
   ```bash
   mvn clean install
   ```

2. **Run the core application**:
   ```bash
   cd core-app
   mvn spring-boot:run
   ```

3. **The application will start on port 8080**

### Testing Plugin Loading

1. **Check available plugins**:
   ```bash
   curl http://localhost:8080/plugins/list
   ```

2. **Load a plugin** (first build and copy plugin JAR to accessible location):
   ```bash
   # Copy plugin JAR to a location
   cp leads-plugin/target/leads-plugin-1.0.0.jar /tmp/

   # Load the plugin
   curl -X POST "http://localhost:8080/plugins/load?path=/tmp/leads-plugin-1.0.0.jar"
   ```

3. **Test plugin endpoint**:
   ```bash
   curl http://localhost:8080/leads
   ```

## Plugin Development

### Creating a New Plugin

1. **Create plugin module** following the same structure as existing plugins
2. **Add plugin dependencies** (plugin-api, pf4j, pf4j-spring)
3. **Configure manifest entries** in pom.xml
4. **Create plugin main class** extending SpringPlugin
5. **Create extension class** implementing PluginEndpoint
6. **Create controllers** and other Spring components

### Example Plugin Structure
```java
// Plugin main class
public class MyPlugin extends SpringPlugin {
    public MyPlugin(PluginWrapper wrapper) { super(wrapper); }
}

// Extension point implementation
@Extension
public class MyEndpoint implements PluginEndpoint {
    @Override
    public List<Object> mvcControllers() {
        return List.of(new MyController());
    }
}

// REST Controller
@RestController
@RequestMapping("/myplugin")
public class MyController {
    @GetMapping
    public String hello() { return "Hello from my plugin!"; }
}
```

## Configuration

### Application Properties
- `pf4j.pluginsDir`: Directory to scan for plugins (default: `./plugins`)
- `server.port`: Application port (default: 8080)
- Database configuration for H2

### Plugin Configuration
Each plugin must have proper manifest entries in pom.xml:
- `Plugin-Id`: Unique plugin identifier
- `Plugin-Version`: Plugin version
- `Plugin-Class`: Main plugin class
- `Plugin-Provider`: Plugin provider/author

## Architecture Notes

### Plugin Loading Flow
1. **Plugin Discovery**: PF4J scans the plugins directory
2. **Plugin Loading**: Plugin JAR is loaded and validated
3. **Extension Discovery**: @Extension classes are found and registered
4. **Controller Registration**: Plugin controllers are registered with Spring MVC
5. **Endpoint Availability**: Plugin endpoints become available immediately

### Extension Points
- **PluginEndpoint**: Main extension point for registering MVC controllers
- **Future Extensions**: Can be extended for other plugin capabilities

### Spring Integration
- **SpringPluginManager**: Manages plugin lifecycle with Spring integration
- **Bean Registration**: Plugin controllers are registered as Spring beans
- **Request Mapping**: Spring MVC automatically maps plugin endpoints

## Troubleshooting

### Common Issues
1. **Plugin not loading**: Check plugin JAR contains proper manifest entries
2. **Extensions not found**: Ensure annotation processing is enabled
3. **Endpoints not registered**: Check PluginEndpointRegistrar logs

### Logging
Enable debug logging for PF4J and plugin system:
```yaml
logging:
  level:
    com.example: DEBUG
    org.pf4j: DEBUG
```

## License
This project is for educational purposes demonstrating PF4J integration with Spring Boot.
