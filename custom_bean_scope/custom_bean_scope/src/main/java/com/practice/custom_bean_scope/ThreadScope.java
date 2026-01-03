package com.practice.custom_bean_scope;

import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.config.Scope;
import java.util.HashMap;
import java.util.Map;

public class ThreadScope implements Scope {
    // Stores beans per thread
    private ThreadLocal<Map<String, Object>> threadLocal =
            ThreadLocal.withInitial(HashMap::new);
    // Get bean from scope
    @Override
    public Object get(String name, ObjectFactory<?> objectFactory) {
        Map<String, Object> scopeMap = threadLocal.get();
        if (!scopeMap.containsKey(name)) {
            scopeMap.put(name, objectFactory.getObject());
        }
        return scopeMap.get(name);
    }
    // Remove bean
    @Override
    public Object remove(String name) {
        return threadLocal.get().remove(name);
    }
    // Not used here
    @Override
    public void registerDestructionCallback(String name, Runnable callback) {
    }
    @Override
    public Object resolveContextualObject(String key) {
        return null;
    }
    @Override
    public String getConversationId() {
        return Thread.currentThread().getName();
    }
}