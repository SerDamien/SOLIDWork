package org.example.Interface;

import org.example.Model.Abstract.Device;

public interface IOrder {
    void addInOrder(Device device);
    void removeInOrder(int  index);
    boolean checkPayOrder();
    void checkOrder();
    void payedOrder();
}
