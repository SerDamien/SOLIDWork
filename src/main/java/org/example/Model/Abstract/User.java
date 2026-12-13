package org.example.Model.Abstract;

import org.example.Interface.IUser;
import org.example.Model.Order;

import java.util.List;
import java.util.Scanner;

public abstract class User implements IUser {
    String name;
    int age;
    List<Order> orders;

    @Override
    public void createOrder(int num) {
        Order order = new Order(num);
        orders.add(order);
        System.out.println("Order created");
    }

    @Override
    public void addInOrder(int index, Device device) {
        Order order = orders.get(index);
        order.addInOrder(device);
        System.out.printf("Device %s added at index %d\n",device.getName(), index);
    }

    @Override
    public void payOrder(int index) {
        orders.get(index).payedOrder();
    }

    @Override
    public void deleteFromOrder() {
        for (int i = 0; i < orders.size(); i++) {
            System.out.printf("Oder number %d:\n ", i);
            for (int j = 0; j < orders.get(i).getOrderList().size(); j++) {
                System.out.printf("number %d Device %s \n", j, orders.get(i).getOrderList().get(j).toString());
            }
        }

    }
}
