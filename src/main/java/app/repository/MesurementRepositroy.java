package app.repository;

import app.entity.Mesurement;

import java.util.List;

public interface MesurementRepositroy {


    boolean exist(Mesurement mesurement);
    void save(Mesurement mesurement);
    Mesurement getMesurementById(int id);
    List<Mesurement> getAllMesurement();
    void delete(Mesurement mesurement);
    boolean existsTimeStamp(Mesurement mesurement);

}
