package com.hazelcastserver.dao;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.common.dto.EmployeeWithLeaveBalanceDto;
import com.common.model.LeaveBalance;

@Mapper
public interface ServerDao {
	
	LeaveBalance getLeaveBalance(int id);
	
	List<EmployeeWithLeaveBalanceDto> employeeWithLeavebalance();
	
	List<Integer> leaveBalanceId();
}
