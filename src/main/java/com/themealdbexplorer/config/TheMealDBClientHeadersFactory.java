package com.themealdbexplorer.config;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.ext.DefaultClientHeadersFactoryImpl;

@ApplicationScoped
public class TheMealDBClientHeadersFactory extends DefaultClientHeadersFactoryImpl {
    
    @Inject
    TheMealDBConfig config;
}

