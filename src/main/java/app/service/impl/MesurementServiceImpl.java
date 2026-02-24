package app.service.impl;

import app.entity.Device;
import app.entity.Mesurement;
import app.repository.DeviceRepository;
import app.repository.MesurementRepositroy;
import app.repository.impl.DeviceRepositoryImpl;
import app.service.MesurementService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesurementServiceImpl implements MesurementService {

    private MesurementRepositroy mesurementRepositroy;

    private DeviceRepository deviceRepository = new DeviceRepositoryImpl();

    public MesurementServiceImpl(@Qualifier("mesurementRepositoryImpl") MesurementRepositroy mesurementRepositroy) {
        this.mesurementRepositroy = mesurementRepositroy;
    }

    @Override
    public void saveMesurement(Mesurement mesurement) {
        Device device = deviceRepository.findById(1);
        Mesurement lm = device.getMesurementList().get(device.getMesurementList().size() - 1);
        if (mesurement.getValue() < device.getMinValue() || mesurement.getValue() > device.getMaxValue()) {
            throw new IllegalArgumentException("Value out of range");
        }

        if (mesurementRepositroy.existsTimeStamp(mesurement)) {
            throw new IllegalArgumentException("Time stamp already exists");
        }

        long nextMin = device.getSamplingPeriod() + lm.getTimestamp() - device.getTimeTolerance();
        long nextMax = device.getSamplingPeriod() + lm.getTimestamp() + device.getTimeTolerance();

        if (mesurement.getTimestamp() == lm.getTimestamp() || mesurement.getTimestamp() < nextMin ||
                mesurement.getTimestamp() < nextMax) {
            throw new IllegalArgumentException("Timestamp out of expected range");
        }

        mesurementRepositroy.save(mesurement);
        device.addMeasurement(mesurement);


    }


    @Override
    public void deleteMesurement(Mesurement mesurement) {

    }

    @Override
    public List<Mesurement> getAllMesurement() {
        return List.of();
    }
}
