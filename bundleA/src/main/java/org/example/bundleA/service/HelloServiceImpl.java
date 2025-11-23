package org.example.bundleA.service;

public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello() {
        return "Hola desde el Bundle A (servicio OSGi)!";
    }
}
