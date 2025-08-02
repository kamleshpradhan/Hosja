package com.example.services;
import com.example.exception.ResourceNotFoundException;
import com.example.models.Appointment;
import com.example.models.AppointmentStatus;
import com.example.models.Doctor;
import com.example.models.Patient;
import com.example.payload.request.AppointmentRequest;
import com.example.payload.response.GenericResponse;
import com.example.repository.AppointmentRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;
import java.util.UUID;


@Service
public class AppointmentService {

    @Autowired
    AppointmentRepository appointmentRepository;

    @Autowired
    RestTemplate restTemplate;

    @Value("${doctor.service.url}")
    private String doctorServiceUrl;

    @Value("${patient.service.url}")
    private String patientServiceUrl;

    @Value("${app.environment}")
    private String environment;

    public static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    public String bookAppointment(AppointmentRequest appointmentRequest) throws ResourceNotFoundException{
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());

             Doctor doctor = fetchDoctorDetails(String.valueOf(appointmentRequest.getDoctorId()));
             Patient patient = fetchPatientDetails(String.valueOf(appointmentRequest.getPatientId()));

            logger.info("Fetched patient details inside book appointment: {}", objectMapper.writeValueAsString(appointmentRequest.getPatientId()));
            Appointment newAppointment = new Appointment();
            newAppointment.setDoctor(doctor);
            newAppointment.setPatient(patient);
            newAppointment.setAppointmentTime(appointmentRequest.getAppointmentTime());
            newAppointment.setDoctorComments(appointmentRequest.getDoctorComments());
            newAppointment.setNotes(appointmentRequest.getNotes());
            newAppointment.setAppointmentStatus(AppointmentStatus.PENDING);

            appointmentRepository.save(newAppointment);
            return "Added";

        }catch (Exception exception) {
            throw new ResourceNotFoundException("Error booking appointment " + exception.getMessage());
        }
    }

    public List<Appointment> getByDoctorId(String doctorId){
        String doctor_Id = doctorId;
       return appointmentRepository.findByDoctor_Id(doctor_Id, Sort.by(Sort.Direction.ASC, "appointment_time"));

    }

    public List<Appointment> getByPatientId(String patientId){
        String patient_Id = patientId;
        return appointmentRepository.findByPatient_Id(patient_Id,Sort.by(Sort.Direction.ASC, "appointment_time"));
    }

    public List<Appointment> getAllAppointments(){
        return appointmentRepository.findAllByOrderByAppointmentTimeAsc();
    }


    public String updateAppointment(AppointmentRequest appointmentRequest) throws ResourceNotFoundException{
        try{
            Appointment exsistingAppointment = appointmentRepository.findById(UUID.fromString(appointmentRequest.getId()))
                    .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with Id: " + appointmentRequest.getDoctorId()));

            Map<String, Object> doctor = restTemplate.getForObject(doctorServiceUrl + "/" + appointmentRequest.getDoctorId(), Map.class);
            if(doctor == null || doctor.isEmpty()){
                throw new ResourceNotFoundException("Doctor not found with ID: " + appointmentRequest.getDoctorId());
            }

            Map<String, Object> patient = restTemplate.getForObject(patientServiceUrl + "/" + appointmentRequest.getPatientId(), Map.class);
            if(patient == null || patient.isEmpty()){
                throw new ResourceNotFoundException("Patient with ID: not found");
            }

            Doctor doctor1 = new Doctor();
            doctor1.setFirstName((String) doctor.get("firstName"));
            doctor1.setLastName((String) doctor.get("lastName"));
            doctor1.setEmail((String) doctor.get("email"));
            doctor1.setPhone((String) doctor.get("phone"));
            doctor1.setSpeciality((String) doctor.get("speciality"));
            doctor1.setExperience((Integer) doctor.get("experience"));
            doctor1.setStatus((String) doctor.get("status"));


            Map<String,Object> patientData = (Map<String,Object>) patient.get("data");
            Patient patient1 = new Patient();
            patient1.setName((String) patientData.get("name"));
            patient1.setAge((Integer) patientData.get("age"));
            patient1.setEmail((String) patientData.get("email"));
            patient1.setPhoneNo((String) patientData.get("phone"));
            patient1.setAge((Integer) patientData.get("age"));


            exsistingAppointment.setDoctor(doctor1);
            exsistingAppointment.setPatient(patient1);
            exsistingAppointment.setAppointmentTime(appointmentRequest.getAppointmentTime());
            exsistingAppointment.setNotes(appointmentRequest.getNotes());
            exsistingAppointment.setDoctorComments(appointmentRequest.getDoctorComments());
            exsistingAppointment.setAppointmentStatus(AppointmentStatus.fromValue(appointmentRequest.getStatus()));

            String idResponse = String.valueOf(appointmentRepository.save(exsistingAppointment).getId());
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());
            String appointmentJson = objectMapper.writeValueAsString(exsistingAppointment);
            return idResponse;
        }catch (Exception exception){
            throw new ResourceNotFoundException("Error while updating appointment: " +  exception.getMessage());
        }
    }

//    private void sendEventToKafka(String appointmentJson){
//        CompletableFuture<SendResult<String,String>> completableFuture = ;
//    }

    public Doctor fetchDoctorDetails(String doctorId) throws ResourceNotFoundException{
        if(isDevelopmentEnvironment()){
            return new Doctor("Dr.Jack",
                    "Miller",
                    "jmiller@mail.com",
                    "1234456789",
                    "Cardiology",
                    10,
                    "Active"
                    );
        }
        ResponseEntity<GenericResponse<Doctor>> responseEntity = restTemplate.exchange(
                doctorServiceUrl + "/" + doctorId,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<GenericResponse<Doctor>>() {}
        );
        System.out.println("In appointment service: " + responseEntity.getBody());
        GenericResponse<Doctor> getDoctorResponse = responseEntity.getBody();
        if(getDoctorResponse != null && getDoctorResponse.getData()!=null){
            return  getDoctorResponse.getData();
        }
        throw new ResourceNotFoundException("Doctor not found with Id");
    }


    private Patient fetchPatientDetails(String patientId) throws ResourceNotFoundException {
        if(isDevelopmentEnvironment()){
            return new Patient("Sam","Jack","sam@mail.com",12,"MALE","1234342332");
        }

            System.out.println(patientServiceUrl + "/" + patientId);
            ResponseEntity<GenericResponse<Patient>> responseEntity = restTemplate.exchange(
                    patientServiceUrl + "/" + patientId,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<GenericResponse<Patient>>() {
                    }
            );
            System.out.println(responseEntity.getBody());


        GenericResponse<Patient> getDoctorResponse = responseEntity.getBody();
        if(getDoctorResponse != null && getDoctorResponse.getData() != null){
            return getDoctorResponse.getData();
        }
        throw new ResourceNotFoundException("Doctor not found with Id");
    }
    private boolean isDevelopmentEnvironment() {
        return "dev".equalsIgnoreCase(environment);
    }
}
