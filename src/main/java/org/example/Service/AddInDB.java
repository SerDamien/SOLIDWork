package org.example.Service;

import org.example.Interface.IAdInDB;

public class AddInDB implements IAdInDB {
    @Override
    public void insertInToDB(String database) {
        String insertSql = "INSERT INTO ? (?, ?, ?) VALUES (?)";
    }
}
