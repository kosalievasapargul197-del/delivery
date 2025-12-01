package service;

import java.util.List;
import Models.Package;


public interface PackageService {
    String createPackage(Package aPackage);
    List<Package> sortPackageByType();
    List<Package> sortPackageByWeight();
}
