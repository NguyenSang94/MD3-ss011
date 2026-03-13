package ra.ss11.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.ss11.model.Patient;
@Service
@Slf4j
public class PatientService {
    public void addPatient(Patient patient){

        log.info("Đã nhận bệnh nhân: {}", patient.getName());

        if(patient.getAge() > 120){
            log.warn("Tuổi bệnh nhân sai rồi: {}", patient.getAge());
        }

    }
}
