package com.circle.controller;

public abstract class BaseController {
    
    protected BaseController() {
        super();
    }
    
    public abstract void initialize();
    
    public void cleanup() {
    }
}
