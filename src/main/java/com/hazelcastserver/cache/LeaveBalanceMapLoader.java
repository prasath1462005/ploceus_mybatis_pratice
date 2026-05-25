package com.hazelcastserver.cache;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.common.model.LeaveBalance;
import com.hazelcast.map.MapLoader;
import com.hazelcastserver.dao.ServerDao;

@Component
public class LeaveBalanceMapLoader implements MapLoader<Integer, LeaveBalance> {
	
	@Autowired
	private ServerDao serverdao;

	@Override
	public LeaveBalance load(Integer key) {
		return serverdao.getLeaveBalance(key);
	}

	@Override
	public Map<Integer, LeaveBalance> loadAll(Collection<Integer> keys) {
		
		Map<Integer, LeaveBalance> map = new HashMap<>();

        for (Integer key : keys) {
            LeaveBalance lb = serverdao.getLeaveBalance(key);
            if (lb != null) {
                map.put(key, lb);
            }
        }
		return map;
	}

	@Override
	public Iterable<Integer> loadAllKeys() {
		List<Integer> ids = serverdao.leaveBalanceId();
		return ids;
	}

}
