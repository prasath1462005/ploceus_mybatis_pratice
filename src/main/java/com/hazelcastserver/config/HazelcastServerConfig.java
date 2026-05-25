package com.hazelcastserver.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.hazelcast.config.ClasspathXmlConfig;
import com.hazelcast.config.Config;
import com.hazelcast.config.ListConfig;
import com.hazelcast.config.MapConfig;
import com.hazelcast.config.MapStoreConfig;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcastserver.cache.LeaveBalanceMapLoader;


@Configuration
public class HazelcastServerConfig {
	
	private static final Logger log = LoggerFactory.getLogger(HazelcastServerConfig.class);
	
	@Autowired
    private LeaveBalanceMapLoader leaveBalanceMapLoader;

	@Bean
	public Config hazelcastConfig() {

		Config config = new ClasspathXmlConfig("hazelcast.xml");
		
		MapStoreConfig mapConfig = new MapStoreConfig();
		
		mapConfig.setEnabled(true);
		
		mapConfig.setImplementation(leaveBalanceMapLoader);
		
		MapConfig map = new MapConfig("LeaveBalance");
		
		map.setTimeToLiveSeconds(300);
		
		map.getMapStoreConfig().setEnabled(true);
		
		map.setMapStoreConfig(mapConfig);
		
		ListConfig list = new ListConfig("pendingLeaves");
		
		list.setMaxSize(100);
		
		list.setBackupCount(1);
		
		config.addMapConfig(map);
		
		config.addListConfig(list);
		
		return config;

	}

	@Bean
	public HazelcastInstance hazelcastInstance() {

		log.debug("it is hazel{}",hazelcastConfig());
		
		return Hazelcast.newHazelcastInstance(hazelcastConfig());
	}

}
