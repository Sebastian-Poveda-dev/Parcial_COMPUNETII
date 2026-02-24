package app.servlet;

import app.context.AppContext;
import app.entity.Mesurement;
import app.service.MesurementService;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.InputStream;

@WebServlet("/device")
public class DeviceServlet extends HttpServlet {


    MesurementService ms;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ms = (MesurementService) AppContext.getAppContext().getBean("mesurementServiceImpl");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        InputStream is = getClass().getClassLoader().getResourceAsStream("device.html");
        String content = new String(is.readAllBytes());

        StringBuilder deviceHtmlSb = new StringBuilder();
        for(Mesurement m : ms.getAllMesurement()){
            deviceHtmlSb.append("<li>" + m.toString() + "</li>");
        }

        content = content.replace("$measurement", deviceHtmlSb.toString());
        resp.getWriter().println(content);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Mesurement m = new Mesurement();

        resp.setContentType("text/html");
        m.setDeviceId(Integer.parseInt(req.getParameter("did")));
        m.setId(Integer.parseInt(req.getParameter("did")));
        m.setTimestamp(Long.parseLong(req.getParameter("timestamp")));
        m.setValue(Long.parseLong(req.getParameter("value")));

        ms.saveMesurement(m);

        //FALTANS LOS TRY CATCH PARA MOSTRAR MENSAJE ADECUADO
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doDelete(req, resp);
    }
}
