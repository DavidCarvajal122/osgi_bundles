package org.example.bundleA;

import org.example.bundleA.service.HelloService;
import org.example.bundleA.service.HelloServiceImpl;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {

    private ServiceRegistration<HelloService> registration;

    @Override
    public void start(BundleContext context) {
        HelloService service = new HelloServiceImpl();
        registration = context.registerService(HelloService.class, service, null);
        System.out.println(">>> Bundle A iniciado y servicio registrado");
    }

    @Override
    public void stop(BundleContext context) {
        if (registration != null) {
            registration.unregister();
        }
        System.out.println(">>> Bundle A detenido");
    }
}
