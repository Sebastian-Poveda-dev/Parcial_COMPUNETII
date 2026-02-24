package app.repository.impl;

import app.entity.Device;
import app.repository.DeviceRepository;

import java.util.ArrayList;
import java.util.List;

public class DeviceRepositoryImpl implements DeviceRepository {

    private List<Device> devices = new ArrayList<>();

    // SE OBVIAN MÉTODOS COMO EXIST PUES NO SON NECESARIOS PARA LO QUE SE PIDE


    @Override
    public void save(Device device) {
        devices.add(device);
    }

    @Override
    public Device findById(int id) {
        for (Device device : devices) {
            if (device.getId() == id) {
                return device;
            }
        }
        return null;
    }

    @Override
    public List<Device> findAll() {
        return devices;
    }

    @Override
    public void delete(Device device) {
        for (Device device1 : devices) {
            if (device1.getId() == device.getId()) {
                devices.remove(device1);
            }
        }
    }


}
