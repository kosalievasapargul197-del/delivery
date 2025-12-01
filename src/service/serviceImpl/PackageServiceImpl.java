package service.serviceImpl;

import DataBaza.DataBaza;
import Models.Package;
import service.PackageService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;



public class PackageServiceImpl implements PackageService {
    @Override
    public String createPackage(Package aPackage) {
        DataBaza.packages.add(aPackage);
        return "Package created!";
    }

    @Override
    public List<Package> sortPackageByType() {
        List<Package> sortByType = new ArrayList<>(DataBaza.packages);
        sortByType.sort(Comparator.comparing(p->p.getPackageType().name()));
        return sortByType;
    }

    @Override
    public List<Package> sortPackageByWeight() {
        List<Package> sortByWeight = new ArrayList<>(DataBaza.packages);
        sortByWeight.sort(Comparator.comparingDouble(Package::getWeight));
        return sortByWeight;
    }
}
