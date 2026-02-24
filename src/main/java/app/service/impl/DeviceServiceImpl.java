package app.service.impl;

import app.entity.Device;
import app.entity.Mesurement;
import app.repository.DeviceRepository;
import app.service.DeviceService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DeviceServiceImpl implements DeviceService {

    private DeviceRepository deviceRepository;



    @Override
    public void saveDevice(Device device) {
        // NO SE HACEN VALIDACIONES PORQUE LO QUE IMPORTAN SON LAS MESUREMENTS
        deviceRepository.save(device);
    }

    @Override
    public Device getDevice(int id) {
        return null;
    }

    @Override
    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    @Override
    public void deleteDevice(int id) {
        Device device = deviceRepository.findById(id);
        deviceRepository.delete(device);
    }

    @Override
    public void addMesurementToDevice(Mesurement mesurement) {
        Device device = deviceRepository.findById(mesurement.getDeviceId());
        device.getMesurementList().add(mesurement);
    }
}
