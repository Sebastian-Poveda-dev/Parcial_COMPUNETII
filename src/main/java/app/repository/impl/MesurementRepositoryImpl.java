package app.repository.impl;

import app.entity.Mesurement;
import app.repository.MesurementRepositroy;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MesurementRepositoryImpl implements MesurementRepositroy {

    private List<Mesurement> mesurements = new ArrayList<>();

    @Override
    public boolean exist(Mesurement mesurement) {
        for (Mesurement m : mesurements) {
            if (mesurement.getId() == m.getId()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void save(Mesurement mesurement) {
        mesurements.add(mesurement);
    }

    @Override
    public Mesurement getMesurementById(int id) {
        for (Mesurement mesurement : mesurements) {
            if (mesurement.getId() == id) {
                return mesurement;
            }
        }
        return null;
    }

    @Override
    public List<Mesurement> getAllMesurement() {
        return mesurements;
    }


    // TAL VEZ NECESARIO QUE RETORNE BOOL PARA SABER SI BORRA O NO
    @Override
    public void delete(Mesurement mesurement) {
        for (Mesurement m : mesurements) {
            if (mesurement.getId() == m.getId()) {
                mesurements.remove(m);
            }
        }
    }

    @Override
    public boolean existsTimeStamp(Mesurement mesurement) {
        for (Mesurement m: mesurements) {
            if (mesurement.getId() == m.getId()) {
                return true;
            }
        }
        return false;
    }
}
