package ra.ss11.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.ss11.model.Patient;
import ra.ss11.service.PatientService;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
@Slf4j
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    public String addPatient(@RequestBody Patient patient){

        log.info("API /patients được gọi");

        patientService.addPatient(patient);

        return "Thêm bệnh nhân thành công";

    }
}
