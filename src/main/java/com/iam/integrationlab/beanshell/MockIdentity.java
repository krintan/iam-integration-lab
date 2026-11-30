package com.iam.integrationlab.beanshell;

import java.util.Map;

public class MockIdentity {

    private final Map<String, Object> attributes;

    public MockIdentity(Map<String, Object> attributes){
        this.attributes=attributes;
    }

    public Object getAttribute(String name){
        return attributes.get(name);
    }
}
