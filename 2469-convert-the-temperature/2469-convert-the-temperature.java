class Solution {
    public double[] convertTemperature(double celsius) {
        double[] res = new double[2];
        double kelvin = celsius + 273.15;
        double fah = celsius*(1.80)+32;
        res[0] = kelvin;res[1]=fah;
        return res;
    }
}