package pe.edu.idat.app_demo_soap.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import pe.edu.idat.app_demo_soap.service.PromedioService;
import pe.edu.idat.ws.promedio.GetPromedioRequest;
import pe.edu.idat.ws.promedio.GetPromedioResponse;

@Endpoint
public class PromedioEndPoint {

    private static final String URI_NAMESPACE = "http://www.idat.edu.pe/ws/promedio";

    private final PromedioService promedioService;

    public PromedioEndPoint(PromedioService promedioService) {
        this.promedioService = promedioService;
    }

    @PayloadRoot(namespace = URI_NAMESPACE, localPart = "getPromedioRequest")
    @ResponsePayload
    public GetPromedioResponse getPromedio(@RequestPayload GetPromedioRequest request) {
        GetPromedioResponse response = new GetPromedioResponse();
        response.setResultado(
                promedioService.promedio(
                        request.getEc1(),
                        request.getEc2(),
                        request.getEc3(),
                        request.getEc4()
                )
        );
        return response;
    }
}
