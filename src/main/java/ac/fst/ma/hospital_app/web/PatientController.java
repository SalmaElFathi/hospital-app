package ac.fst.ma.hospital_app.web;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ac.fst.ma.hospital_app.entities.Patient;
import ac.fst.ma.hospital_app.repository.PatientRepository;
import jakarta.persistence.*;
import jakarta.validation.Valid;

@Controller
public class PatientController {
	@Autowired
	private PatientRepository patientRepository;
	
	
	@GetMapping("/user/index")
	public String index(Model model,
			@RequestParam(name="page",defaultValue="0") int page,
			@RequestParam(name="size",defaultValue="5") int size,
			@RequestParam(name="keyword",defaultValue="") String keyword
			) {
		
		Page<Patient> pagePatients=patientRepository.findByNomContainsIgnoreCaseOrPrenomContainsIgnoreCase(keyword,keyword,PageRequest.of(page, size));
		model.addAttribute("listPatients",pagePatients.getContent());
		model.addAttribute("pages",new int[pagePatients.getTotalPages()]);
		model.addAttribute("currentPage",page);
		model.addAttribute("keyword",keyword);
		return "patients" ;  //retourne la vue 
	}
	@GetMapping("/admin/deletePatient")
	public String delete(@RequestParam(name="id") Long id,@RequestParam(name="page",defaultValue="0") int page,@RequestParam(name="keyword",defaultValue="") String keyword) {
		patientRepository.deleteById(id);
		return "redirect:/user/index?page="+page+"&keyword="+keyword;
	}
	
	@GetMapping("/")
	public String home() {
		return "redirect:/user/index";
	}
	@GetMapping("/admin/formPatients")
	public String formPatients(Model model) {
		model.addAttribute("patient",new Patient());
		return "formPatients";
	}
	
	@PostMapping("/admin/save")
	public String save(Model model,@Valid Patient patient,BindingResult bindingResult) {
		//une fois les donnees sont stockes dans patient la validation est faite par spring mvc si il y a des erreurs ils seront stockes dasn binding result 
		if(bindingResult.hasErrors()) return "formPatients";
		patientRepository.save(patient);
		return "redirect:/user/index";
	}
	
	@GetMapping("/admin/editPatient")
	public String editPatient(Model model,@RequestParam(name="id") Long id){
		Patient patient=patientRepository.findById(id).orElse(null);
		if(patient==null) throw new RuntimeException("patient introuvable");
		model.addAttribute("patient",patient);
		return "editPatient";
		
	}
	@GetMapping("/login")
	public String login() {
		return "login";
	}
	
	
}
