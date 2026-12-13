package org.example.Interface;

import org.example.Model.Abstract.Device;

public interface IUser {
    void createOrder(int num);
    void addInOrder(int index, Device device);
    void payOrder(int index);
    void deleteFromOrder();

}
