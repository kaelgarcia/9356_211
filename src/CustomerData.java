/**
 * The reference class
 * Algorithm:
 *  1. Declare all the elements of the object (name, internetServiceProvider, state, ipAddress ,service)
 *  2. Declare a list to store the object in order to be accessed by other class
 *  3. Create a constructore for the object
 *  4. Declare the set & get methood of each element
 */

import java.util.List;

public class CustomerData {
    private String name;
    private String internetServiceProvider;
    private String state;
    private String ipAddress;
    private String service;
    private List <CustomerData> list;

    public CustomerData() {
        name = null;
        internetServiceProvider = null;
        state = null;
        ipAddress = null;
        service = null;
    }
    public CustomerData(String n, String isp, String st, String ip, String se) {
        this.setName(n);
        this.setInternetServiceProvider(isp);
        this.setState(st);
        this.setIpAddress(ip);
        this.setService(se);
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setInternetServiceProvider(String internetServiceProvider) {
        this.internetServiceProvider = internetServiceProvider;
    }
    public String getInternetServiceProvider() {
        return internetServiceProvider;
    }
    public void setState(String state) {
        this.state = state;
    }
    public String getState() {
        return state;
    }
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    public String getIpAddress() {
        return ipAddress;
    }
    public void setService(String service) {
        this.service = service;
    }
    public String getService() {
        return service;
    }
    public void setList(List<CustomerData> list) {
        this.list = list;
    }
    public List<CustomerData> getList() {
        return list;
    }
}