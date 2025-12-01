package Models;

import Enums.PackageType;

public class Package {
    private Long id;
    private double weight;
    private PackageType packageType;

    public Package() {
    }

    public Package(Long id, double weight, PackageType packageType) {
        this.id = id;
        this.weight = weight;
        this.packageType = packageType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public PackageType getPackageType() {
        return packageType;
    }

    public void setPackageType(PackageType packageType) {
        this.packageType = packageType;
    }

    @Override
    public String toString() {
        return "Package{" +
                "id=" + id +
                ", weight=" + weight +
                ", packageType=" + packageType +
                '}';
    }
}
