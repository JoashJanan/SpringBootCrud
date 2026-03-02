package com.RegisterCrudApp.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.RegisterCrudApp.DTO.RequestDTO;
import com.RegisterCrudApp.DTO.ResponseDTO;
import com.RegisterCrudApp.Service.RegisterService;

@RestController
@RequestMapping("api/register")
@CrossOrigin(origins = "*")
public class RegisterController {

	private final RegisterService service;
	
	public RegisterController(RegisterService service)
	{
		this.service=service;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseDTO create(@RequestBody RequestDTO dto)
	{
		return service.create(dto);
	}
	
	@GetMapping
	public ResponseEntity<?> getAll()
	{
		 List<ResponseDTO> list = service.getAll();

		    if (list.isEmpty()) {
		        return ResponseEntity.ok("No Data Available");
		    }

		    return ResponseEntity.ok(list);
	}
	
	@GetMapping("/{id}")
	public ResponseDTO getById(@PathVariable("id") Long id)
	{
		return service.getById(id);
	}
	
	@PutMapping("/{id}")
	public ResponseDTO update(@PathVariable("id") Long id, @RequestBody RequestDTO dto)
	{
		return service.Update(id, dto);
	}
	
	@PatchMapping("/{id}")
	public ResponseDTO PartialUpdate(@PathVariable("id") Long id,@RequestBody RequestDTO dto)
	{
		
		return service.partialUpdate(id, dto);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id)
	{
		 service.Delete(id);
		 return ResponseEntity.ok("Record Deleted Successfully");
	}
	
	
}
