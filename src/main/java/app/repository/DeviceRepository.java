package app.repository;

import app.entity.Device;

import java.util.List;

public interface DeviceRepository {
    void save(Device device);
    Device findById(int id);
    List<Device> findAll();
    void delete(Device device);


}
