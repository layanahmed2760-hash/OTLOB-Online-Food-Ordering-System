/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package users;

import java.io.Serializable;
import java.util.ArrayList;
import storage.BinaryFileManager;

/**
 *
 * @author judy
 */

public class Address implements Serializable {

    private int addressId;
    private String street;
    private String city;
    private int buildingNumber;

    private static BinaryFileManager MyFileManager =
            new BinaryFileManager();

    private static String FilePath =
        "BinaryFiles/addresses.dat";

    public Address() {
        addressId = 0;
        street = "";
        city = "";
        buildingNumber = 0;
    }

    public Address(int addressId, String street, String city,
            int buildingNumber) {

        this.addressId = addressId;
        this.street = street;
        this.city = city;
        this.buildingNumber = buildingNumber;
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getBuildingNumber() {
        return buildingNumber;
    }

    public void setBuildingNumber(int buildingNumber) {
        this.buildingNumber = buildingNumber;
    }

    public boolean validateAddress() {

        if (addressId <= 0
                || street == null || street.isEmpty()
                || city == null || city.isEmpty()
                || buildingNumber <= 0) {

            return false;
        }

        return true;
    }

    // Read all addresses from binary file
    public static ArrayList<Address> ReadAllAddresses() {

        ArrayList<Address> Addresses =
            (ArrayList<Address>) MyFileManager.readListFromBinaryFile(FilePath);

        return Addresses;
}

    // Create a new address
    public boolean CreateAddress() {

        if (!validateAddress()) {
            return false;
        }

        ArrayList<Address> Addresses = ReadAllAddresses();

        for (int i = 0; i < Addresses.size(); i++) {

            if (Addresses.get(i).getAddressId() == addressId) {
                return false;
            }
        }

        Addresses.add(this);

        return MyFileManager.saveListToBinaryFile(
                FilePath, Addresses);
    }

    // Read addresses as an array
    public Object[] ReadAddresses() {

        ArrayList<Address> Addresses = ReadAllAddresses();

        return Addresses.toArray();
    }

    // Update an existing address
    public boolean UpdateAddress(String street, String city,
            int buildingNumber) {

        if (street == null || street.isEmpty()
                || city == null || city.isEmpty()
                || buildingNumber <= 0) {

            return false;
        }

        ArrayList<Address> Addresses = ReadAllAddresses();

        for (int i = 0; i < Addresses.size(); i++) {

            Address A = Addresses.get(i);

            if (A.getAddressId() == addressId) {

                A.setStreet(street);
                A.setCity(city);
                A.setBuildingNumber(buildingNumber);

                if (MyFileManager.saveListToBinaryFile(
                        FilePath, Addresses)) {

                    this.street = street;
                    this.city = city;
                    this.buildingNumber = buildingNumber;

                    return true;
                }

                return false;
            }
        }

        return false;
    }

    // Delete an address
    public boolean DeleteAddress() {

        ArrayList<Address> Addresses = ReadAllAddresses();

        for (int i = 0; i < Addresses.size(); i++) {

            if (Addresses.get(i).getAddressId() == addressId) {

                Addresses.remove(i);

                return MyFileManager.saveListToBinaryFile(
                        FilePath, Addresses);
            }
        }

        return false;
    }
}
