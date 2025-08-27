package com.Thilakesh.VaccineDistributionSystem.Controller;

import com.Thilakesh.VaccineDistributionSystem.DTO.Request.PatientLoginDTO;
import com.Thilakesh.VaccineDistributionSystem.DTO.Request.PatientSignupDTO;
import com.Thilakesh.VaccineDistributionSystem.DTO.Response.AppointmentDTO;
import com.Thilakesh.VaccineDistributionSystem.DTO.Response.GeneralMessageDTO;
import com.Thilakesh.VaccineDistributionSystem.Enums.VaccinationPreference;
import com.Thilakesh.VaccineDistributionSystem.Exceptions.PatientDoesNotExistException;
import com.Thilakesh.VaccineDistributionSystem.Exceptions.WrongCredentials;
import com.Thilakesh.VaccineDistributionSystem.Models.Patient;
import com.Thilakesh.VaccineDistributionSystem.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    // Add new Patient to the Database
    // http://localhost:8081/patient/signup
    @PostMapping("/signup")
    public ResponseEntity<Patient> signUp(@RequestBody PatientSignupDTO patientSignupDTO){
        Patient patient = patientService.signUp(patientSignupDTO);
        return new ResponseEntity<>(patient, HttpStatus.CREATED);
    }

    // LogIn Existing Patient with DTO(email, password)
    // http://localhost:8081/patient/login
    @PostMapping("/login")
    public ResponseEntity logIn(@RequestBody PatientLoginDTO patientLoginDTO){
        try{
            Patient patient = patientService.logIn(patientLoginDTO);
            return new ResponseEntity<>(patient, HttpStatus.OK);
        }
        catch (WrongCredentials wrongCredentials){
            return new ResponseEntity<>(new GeneralMessageDTO(wrongCredentials.getMessage()), HttpStatus.UNAUTHORIZED);
        }
        catch (PatientDoesNotExistException patientDoesNotExistException){
            return new ResponseEntity<>(new GeneralMessageDTO(patientDoesNotExistException.getMessage()), HttpStatus.NOT_FOUND);
        }
    }

    // Create an Appointment
    // http://localhost:8081/patient/create-appointment?email=vishnuthangaraj.al@gmail.com&vaccinationPreference=Sputnik
    @GetMapping("/create-appointment")
    public ResponseEntity<AppointmentDTO> createAppointment
    (@RequestParam String email, @RequestParam VaccinationPreference vaccinationPreference){
        AppointmentDTO appointment = patientService.createAppointment(email, vaccinationPreference.toString());
        return new ResponseEntity<>(appointment, HttpStatus.OK);
    }
}
