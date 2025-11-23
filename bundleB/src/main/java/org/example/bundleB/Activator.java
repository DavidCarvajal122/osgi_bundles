package org.example.bundleB;

import org.example.bundleA.service.HelloService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class Activator implements BundleActivator {

    @Override
    public void start(BundleContext context) {
        System.out.println(">>> Bundle B iniciando... buscando servicio HelloService");

        ServiceReference<HelloService> ref =
                (ServiceReference<HelloService>) context.getServiceReference(HelloService.class.getName());

        if (ref != null) {
            HelloService service = (HelloService) context.getService(ref);
            System.out.println(">>> Bundle B recibió mensaje del servicio: " + service.sayHello());
        } else {
            System.out.println(">>> Bundle B: Servicio HelloService NO encontrado");
        }
    }

    @Override
    public void stop(BundleContext context) {
        System.out.println(">>> Bundle B detenido");
    }
}
