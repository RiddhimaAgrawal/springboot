/*package com.project.quizapp.messaging;

import com.aerospike.client.Host;
import com.project.quizapp.DAO.AeroRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.aerospike.config.AbstractAerospikeDataConfiguration;
import org.springframework.data.aerospike.repository.config.EnableAerospikeRepositories;
import java.util.Collection;
import java.util.Collections;

@Configuration
@EnableConfigurationProperties(AeroConfigProperties.class)
@EnableAerospikeRepositories(basePackageClasses =  AeroRepo.class)
public class AeroConfig extends AbstractAerospikeDataConfiguration {
    @Autowired
    private AeroConfigProperties aeroConfigProperties;

    @Override
    protected Collection<Host> getHosts(){
        return Collections.singleton(new Host(aeroConfigProperties.getHost(), aeroConfigProperties.getPort()));
    }
    @Override
    protected String nameSpace(){
        return aeroConfigProperties.getNamespace();
    }
}
*/