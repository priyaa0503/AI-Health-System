package com.health.ai.health_ai_system.service.impl;

import com.health.ai.health_ai_system.model.Appointment;
import com.health.ai.health_ai_system.model.Patient;
import com.health.ai.health_ai_system.repository.AppointmentRepository;
import com.health.ai.health_ai_system.repository.PatientRepository;
import com.health.ai.health_ai_system.service.AppointmentService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public Appointment bookAppointment(Appointment appointment) {
        // ✅ If using JWT, uncomment below
        /*
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email;

        if (principal instanceof UserDetails) {
            email = ((UserDetails) principal).getUsername();
        } else {
            email = principal.toString();
        }

        Patient patient = patientRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        appointment.setPatientId(patient.getId());
        */

        // ✅ Convert date string to LocalDate if needed
        if (appointment.getAppointmentDate() != null) {
            LocalDate date = appointment.getAppointmentDate();
            appointment.setAppointmentDate(date);
        }

        // ✅ Save to MongoDB
        return appointmentRepository.save(appointment);
    }

	public Appointment bookAppointment(String patientId, String doctorName, LocalDate appointmentDate) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'bookAppointment'");
	}
}
