package org.example.Model;

import org.example.Interface.IOrder;
import org.example.Model.Abstract.Device;

import java.util.ArrayList;
import java.util.List;

public class Order implements IOrder {
    private int numOrder;
    private List orderList;
    boolean payOrder;

    public List getOrderList() {
        return orderList;
    }

    public Order(int  numOrder) {
        this.numOrder = numOrder;
        this.orderList = new ArrayList();
        this.payOrder = false;
    }

    @Override
    public void addInOrder(Device device) {
        orderList.add(device);
    }

    @Override
    public void removeInOrder(int index) {
        orderList.remove(index);
    }

    @Override
    public boolean checkPayOrder() {
        return payOrder;
    }

    @Override
    public void checkOrder() {
        for (int i = 0; i < orderList.size(); i++) {
            System.out.printf("Order %d: %s\n", i, orderList.get(i).toString());
            System.out.println();
        }
    }

    @Override
    public void payedOrder(){
        this.payOrder = true;
    }

}
