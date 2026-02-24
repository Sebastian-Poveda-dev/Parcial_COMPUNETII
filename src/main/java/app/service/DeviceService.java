package app.service;

import app.entity.Device;
import app.entity.Mesurement;

import java.util.List;

public interface DeviceService {

    void saveDevice(Device device);
    Device getDevice(int id);
    List<Device> getAllDevices();
    void deleteDevice(int id);
    void addMesurementToDevice(Mesurement mesurement);


}
