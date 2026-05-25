package com.hazelcastserver.cache;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.common.dto.EmployeeWithLeaveBalanceDto;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcastserver.dao.ServerDao;
import jakarta.annotation.PostConstruct;

@Component
public class LeaveRequestWithEmployee{
	
	@Autowired
	private HazelcastInstance hazelcastInstance;
	
	@Autowired
	private ServerDao dao;
	
	@PostConstruct
	public void loadAll() {
		
		List<EmployeeWithLeaveBalanceDto> list = dao.employeeWithLeavebalance();
		
		hazelcastInstance.getList("pendingLeaves").addAll(list);
		
	}

}
