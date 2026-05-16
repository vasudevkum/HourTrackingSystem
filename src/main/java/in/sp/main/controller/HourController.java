package in.sp.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.dto.HourRequestDTO;
import in.sp.main.entity.Hour;
import in.sp.main.service.HourService;

@RestController
@RequestMapping("/Hour")
public class HourController {
	@Autowired
	private HourService service;
	
	@PostMapping
public Hour createHour(@RequestBody HourRequestDTO h)
{
	return service.createandUpdateHour(h);
}

}
