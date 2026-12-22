// 7. Compute the volume of Earth in cubic km and cubic miles
class EarthVolume {
    public static void main(String[] args) {
        double radiusInKm = 6378;
        double kmPerMile = 1.6;

        double volumeInCubicKm = (4.0 / 3.0) * Math.PI * Math.pow(radiusInKm, 3);
        double volumeInCubicMiles = volumeInCubicKm / Math.pow(kmPerMile, 3);

        System.out.println("The volume of earth in cubic kilometers is " + volumeInCubicKm
                + " and cubic miles is " + volumeInCubicMiles);
    }
}
