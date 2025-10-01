package pe.edu.idat.app_demo_soap.service;

import org.springframework.stereotype.Service;

@Service
public class PromedioService {

    public String promedio(int ec1, int ec2, int ec3, int ec4) {
        double promedio = (ec1 + ec2 + ec3 + ec4) / 4.0; // división en double
        return "El promedio es: " + promedio;
    }
}


