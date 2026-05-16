package in.sp.main.service;

import org.springframework.stereotype.Service;

import in.sp.main.dto.HourRequestDTO;
import in.sp.main.entity.Hour;

@Service
public interface HourService {
	public Hour createandUpdateHour(HourRequestDTO request);
	
	
	

}
