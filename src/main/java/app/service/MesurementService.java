package app.service;

import app.entity.Mesurement;

import java.util.List;

public interface MesurementService {

    void saveMesurement(Mesurement mesurement);
    void deleteMesurement(Mesurement mesurement);
    List<Mesurement> getAllMesurement();



}
