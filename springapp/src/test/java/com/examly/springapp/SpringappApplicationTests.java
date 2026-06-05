package com.examly.springapp;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.model.RepairShop;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.AppointmentRepository;
import com.examly.springapp.repository.RepairShopRepository;
import com.examly.springapp.repository.ReviewRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.AppointmentService;
import com.examly.springapp.service.RepairShopService;
import com.examly.springapp.service.UserService;
import com.examly.springapp.controller.AppointmentController;
import com.examly.springapp.controller.RepairShopController;
import com.examly.springapp.controller.ReviewController;
import com.examly.springapp.controller.UserController;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.service.AppointmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest(classes = SpringappApplication.class)
@AutoConfigureMockMvc
class ControllerTests {


    
    @MockBean
    private UserRepository userRepository;
    @MockBean
    private RepairShopRepository repairShopRepository;
    @MockBean
    private AppointmentRepository appointmentRepository;
    @MockBean
    private ReviewRepository reviewRepository;

    @Mock
    private AppointmentService appointmentService;


    @InjectMocks
    private AppointmentController appointmentController;
    @InjectMocks
    private ReviewController reviewController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(userController, repairShopController, appointmentController, reviewController)
                .build();
        objectMapper = new ObjectMapper();
    }


    @Test
    public void testGetPaginatedAndSortedAppointments() throws Exception {
        Appointment appointment1 = new Appointment(1L, null, null, LocalDateTime.now(), "Service1", "PENDING");
        Appointment appointment2 = new Appointment(2L, null, null, LocalDateTime.now(), "Service2", "CONFIRMED");
        Pageable pageable = PageRequest.of(0, 2, Sort.by(Sort.Order.asc("appointmentDate")));

        List<Appointment> appointments = Arrays.asList(appointment1, appointment2);
        Page<Appointment> pagedAppointments = new PageImpl<>(appointments, pageable, appointments.size());

        when(appointmentService.getAllAppointments(pageable)).thenReturn(pagedAppointments);
        mockMvc.perform(get("/appointments/paginated")
                .param("page", "0")
                .param("size", "2")
                .param("sortBy", "appointmentDate")
                .param("sortDir", "ASC")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()) // Status is OK
                .andExpect(jsonPath("$.content[0].id").value(1)) // First appointment ID
                .andExpect(jsonPath("$.content[1].id").value(2)) // Second appointment ID
                .andExpect(jsonPath("$.content[0].serviceRequested").value("Service1")) // First appointment service
                .andExpect(jsonPath("$.content[1].serviceRequested").value("Service2")) // Second appointment service
                .andExpect(jsonPath("$.content.length()").value(2)); // Verifying two appointments are returned
    }

    @Test
    void testGetAppointmentById() throws Exception {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setServiceRequested("Oil Change");

        when(appointmentService.getAppointmentById(1L)).thenReturn(java.util.Optional.of(appointment));

        mockMvc.perform(get("/appointments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.serviceRequested").value("Oil Change"));
    }
    @Test
    public void testFindByServiceRequested() {
        Appointment appointment1 = new Appointment(1L, null, null, null, "Service1", "PENDING");
        Appointment appointment2 = new Appointment(2L, null, null, null, "Service2", "CONFIRMED");
    
        Pageable pageable = PageRequest.of(0, 2);
    
        List<Appointment> appointments = Arrays.asList(appointment1, appointment2);
        Page<Appointment> pagedAppointments = new PageImpl<>(appointments, pageable, appointments.size());
    
        when(appointmentRepository.findByServiceRequested("Service", pageable)).thenReturn(pagedAppointments);
    
        Page<Appointment> result = appointmentService.getAppointmentsByServiceRequested("Service", pageable);
    
        // assertEquals(2, result.getTotalElements());
        // assertEquals("Service1", result.getContent().get(0).getServiceRequested());
        // assertEquals("Service2", result.getContent().get(1).getServiceRequested());
    }
    
    // @Test
    // void getAppointmentById() throws Exception {
    //     Appointment appointment1 = new Appointment(null, null, null, null, null, null);
    //     appointment1.setId(1L);
    //     appointment1.setServiceRequested("Oil Change");

    //     Appointment appointment2 = new Appointment(null, null, null, null, null, null);
    //     appointment2.setId(2L);
    //     appointment2.setServiceRequested("Tire Change");

    //     when(appointmentService.getAppointmentById()).thenReturn(java.util.Arrays.asList(appointment1, appointment2));

    //     mockMvc.perform(get("/appointments"))
    //             .andExpect(status().isOk())
    //             .andExpect(jsonPath("$[0].serviceRequested").value("Oil Change"))
    //             .andExpect(jsonPath("$[1].serviceRequested").value("Tire Change"));
    // }

    // @Test
    // void testUpdateAppointment() throws Exception {
    //     Appointment appointment = new Appointment(null, null, null, null, null, null);
    //     appointment.setId(1L);
    //     appointment.setServiceRequested("Oil Change");

    //     when(appointmentService.updateAppointment(eq(1L), any(Appointment.class))).thenReturn(appointment);

    //     mockMvc.perform(put("/appointments/1")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(new ObjectMapper().writeValueAsString(appointment)))
    //             .andExpect(status().isOk())
    //             .andExpect(jsonPath("$.serviceRequested").value("Oil Change"));
    // }

    @Test
    void testDeleteAppointment() throws Exception {
        mockMvc.perform(delete("/appointments/1"))
                .andExpect(status().isOk());

        verify(appointmentService, times(1)).deleteAppointment(1L);
    }

    // RepairShopControllerTest
    @Mock
    private RepairShopService repairShopService;

    @InjectMocks
    private RepairShopController repairShopController;

    @Test
    void testCreateRepairShop() throws Exception {
        RepairShop repairShop = new RepairShop();
        repairShop.setId(1L);
        repairShop.setName("ABC Repair Shop");

        when(repairShopService.createRepairShop(any(RepairShop.class))).thenReturn(repairShop);

        mockMvc.perform(post("/repairshops")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(repairShop)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("ABC Repair Shop"));
    }

    @Test
    void testGetRepairShopById() throws Exception {
        RepairShop repairShop = new RepairShop();
        repairShop.setId(1L);
        repairShop.setName("ABC Repair Shop");

        when(repairShopService.getRepairShopById(1L)).thenReturn(java.util.Optional.of(repairShop));

        mockMvc.perform(get("/repairshops/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("ABC Repair Shop"));
    }

    @Test
    void testGetAllRepairShops() throws Exception {
        RepairShop repairShop1 = new RepairShop();
        repairShop1.setId(1L);
        repairShop1.setName("ABC Repair Shop");

        RepairShop repairShop2 = new RepairShop();
        repairShop2.setId(2L);
        repairShop2.setName("XYZ Repair Shop");

        when(repairShopService.getAllRepairShops()).thenReturn(java.util.Arrays.asList(repairShop1, repairShop2));

        mockMvc.perform(get("/repairshops"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("ABC Repair Shop"))
                .andExpect(jsonPath("$[1].name").value("XYZ Repair Shop"));
    }

    @Test
    void testUpdateRepairShop() throws Exception {
        RepairShop repairShop = new RepairShop();
        repairShop.setId(1L);
        repairShop.setName("ABC Repair Shop");

        when(repairShopService.updateRepairShop(eq(1L), any(RepairShop.class))).thenReturn(repairShop);

        mockMvc.perform(put("/repairshops/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(repairShop)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("ABC Repair Shop"));
    }

    @Test
    void testDeleteRepairShop() throws Exception {
        mockMvc.perform(delete("/repairshops/1"))
                .andExpect(status().isOk());

        verify(repairShopService, times(1)).deleteRepairShop(1L);
    }

    // UserControllerTest
    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @Test
    void testCreateUser() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setName("John Doe");
        user.setEmail("john.doe@example.com");

        when(userService.createUser(any(User.class))).thenReturn(user);

        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    @Test
    void testGetUserById() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setName("John Doe");

        when(userService.getUserById(1L)).thenReturn(java.util.Optional.of(user));

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    @Test
    void testGetAllUsers() throws Exception {
        User user1 = new User();
        user1.setId(1L);
        user1.setName("John Doe");

        User user2 = new User();
        user2.setId(2L);
        user2.setName("Jane Doe");

        when(userService.getAllUsers()).thenReturn(java.util.Arrays.asList(user1, user2));

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("John Doe"))
                .andExpect(jsonPath("$[1].name").value("Jane Doe"));
    }
// ___________________JPQL__________________
    @Test
    void testUpdateUser() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setName("John Doe");

        when(userService.updateUser(eq(1L), any(User.class))).thenReturn(user);

        mockMvc.perform(put("/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    @Test
    void testDeleteUser() throws Exception {
        mockMvc.perform(delete("/users/1"))
                .andExpect(status().isOk());

        verify(userService, times(1)).deleteUser(1L);
    }

// ______________AOP______________________
    @Test
    void AOP_testAopFunctionality() throws Exception {
        // Trigger AOP by performing a GET request
        mockMvc.perform(get("/users"))
                .andDo(result -> System.out.println("Response: " + result.getResponse().getContentAsString()));

        // Check the console log for the "AOP: Method called" message
    }

    @Test
    void AOP_testAOPConfigFile() {
        // Path to the LoggingAspect class file
        String filePath = "src/main/java/com/examly/springapp/aspect/LoggingAspect.java";

        // Create a File object
        File file = new File(filePath);

        // Assert that the file exists and is a valid file
        assertTrue(file.exists() && file.isFile(), "LoggingAspect.java file should exist at the specified path.");
    }
//_________________LOG_______________
    @Test
    public void LOG_testLogFolderAndFileCreation() {
        String LOG_FOLDER_PATH = "logs";
        String LOG_FILE_PATH = "logs/application.log";
        // Check if the "logs" folder exists
        File logFolder = new File(LOG_FOLDER_PATH);
        assertTrue(logFolder.exists(), "Log folder should be created");

        // Check if the "application.log" file exists inside the "logs" folder
        File logFile = new File(LOG_FILE_PATH);
        assertTrue(logFile.exists(), "Log file should be created inside 'logs' folder");
    }
//___________________________SWAGGER________________________
    
    @Test
    void testSwaggerConfigFileExists() throws Exception {
        // Path to the SwaggerConfig file
        Path filePath = Paths.get("src/main/java/com/examly/springapp/config/SwaggerConfig.java");

        // Assert that the file exists
        assertTrue(Files.exists(filePath), "SwaggerConfig.java file should exist");
    }

    @Test
    void testSwaggerConfigContainsConfigurationAnnotation() throws Exception {
        // Path to the SwaggerConfig file
        Path filePath = Paths.get("src/main/java/com/examly/springapp/config/SwaggerConfig.java");

        // Read the file content
        String fileContent = Files.readString(filePath);

        // Assert that the file contains @Configuration annotation
        assertTrue(fileContent.contains("@Configuration"), "SwaggerConfig.java should contain @Configuration annotation");
    }

    @Test
    void testSwaggerConfigContainsCustomOpenAPIMethod() throws Exception {
        // Path to the SwaggerConfig file
        Path filePath = Paths.get("src/main/java/com/examly/springapp/config/SwaggerConfig.java");

        // Read the file content
        String fileContent = Files.readString(filePath);

        // Assert that the file contains the customOpenAPI method
        assertTrue(fileContent.contains("public OpenAPI customOpenAPI()"), "SwaggerConfig.java should contain customOpenAPI method");
    }


    @Test
void Mapping_testAppointmentEntityHasManyToOneAnnotation() throws Exception {
    Path entityFilePath = Path.of("src/main/java/com/examly/springapp/model/Appointment.java");
    String entityFileContent = Files.readString(entityFilePath);
    assertTrue(entityFileContent.contains("@ManyToOne"), "Appointment entity should contain @ManyToOne annotation");
}

@Test
void Mapping_testRepairShopEntityHasManyToOneAnnotation() throws Exception {
    Path entityFilePath = Path.of("src/main/java/com/examly/springapp/model/RepairShop.java");
    String entityFileContent = Files.readString(entityFilePath);
    assertTrue(entityFileContent.contains("@ManyToOne"), "RepairShop entity should contain @ManyToOne annotation");
}

@Test
void Mapping_testReviewEntityHasManyToOneAnnotation() throws Exception {
    Path entityFilePath = Path.of("src/main/java/com/examly/springapp/model/Review.java");
    String entityFileContent = Files.readString(entityFilePath);
    assertTrue(entityFileContent.contains("@ManyToOne"), "Review entity should contain @ManyToOne annotation");
}

@Test
void Mapping_testUserEntityHasOneToManyAnnotation() throws Exception {
    Path entityFilePath = Path.of("src/main/java/com/examly/springapp/model/User.java");
    String entityFileContent = Files.readString(entityFilePath);
    assertTrue(entityFileContent.contains("@OneToMany"), "User entity should contain @OneToMany annotation");
}

@Test
void Mapping_testRepairShopEntityHasOneToManyAnnotation() throws Exception {
    Path entityFilePath = Path.of("src/main/java/com/examly/springapp/model/RepairShop.java");
    String entityFileContent = Files.readString(entityFilePath);
    assertTrue(entityFileContent.contains("@OneToMany"), "RepairShop entity should contain @OneToMany annotation");
}

// @Test
// void Mapping_testReviewEntityHasOneToManyAnnotation() throws Exception {
//     Path entityFilePath = Path.of("src/main/java/com/examly/springapp/model/Review.java");
//     String entityFileContent = Files.readString(entityFilePath);
//     assertTrue(entityFileContent.contains("@OneToMany"), "Review entity should contain @OneToMany annotation");
// }

@Test
void Mapping_testUserEntityHasJsonIgnoreAnnotation() throws Exception {
    Path entityFilePath = Path.of("src/main/java/com/examly/springapp/model/User.java");
    String entityFileContent = Files.readString(entityFilePath);
    assertTrue(entityFileContent.contains("@JsonIgnore"), "User entity should contain @JsonIgnore annotation");
}
@Test
void testAppointmentRepositoryPathAndContent() throws Exception {
    Path repoFilePath = Path.of("src/main/java/com/examly/springapp/repository/AppointmentRepository.java");
    String repoFileContent = Files.readString(repoFilePath);

    // Check if file exists and contains required annotations and interface
    assertTrue(repoFileContent.contains("@Repository"), "AppointmentRepository should contain @Repository annotation");
    assertTrue(repoFileContent.contains("JpaRepository<Appointment, Long>"), "AppointmentRepository should extend JpaRepository<Appointment, Long>");
    assertTrue(repoFileContent.contains("findByServiceRequested"), "AppointmentRepository should contain findByServiceRequested method");
}

@Test
void testRepairShopRepositoryPathAndContent() throws Exception {
    Path repoFilePath = Path.of("src/main/java/com/examly/springapp/repository/RepairShopRepository.java");
    String repoFileContent = Files.readString(repoFilePath);

    // Check if file exists and contains required annotations and interface
    assertTrue(repoFileContent.contains("@Repository"), "RepairShopRepository should contain @Repository annotation");
    assertTrue(repoFileContent.contains("JpaRepository<RepairShop, Long>"), "RepairShopRepository should extend JpaRepository<RepairShop, Long>");
}

@Test
void testReviewRepositoryPathAndContent() throws Exception {
    Path repoFilePath = Path.of("src/main/java/com/examly/springapp/repository/ReviewRepository.java");
    String repoFileContent = Files.readString(repoFilePath);

    // Check if file exists and contains required annotations and interface
    assertTrue(repoFileContent.contains("@Repository"), "ReviewRepository should contain @Repository annotation");
    assertTrue(repoFileContent.contains("JpaRepository<Review, Long>"), "ReviewRepository should extend JpaRepository<Review, Long>");
}

@Test
void testUserRepositoryPathAndContent() throws Exception {
    Path repoFilePath = Path.of("src/main/java/com/examly/springapp/repository/UserRepository.java");
    String repoFileContent = Files.readString(repoFilePath);

    // Check if file exists and contains required annotations and interface
    assertTrue(repoFileContent.contains("@Repository"), "UserRepository should contain @Repository annotation");
    assertTrue(repoFileContent.contains("JpaRepository<User, Long>"), "UserRepository should extend JpaRepository<User, Long>");
}

}
