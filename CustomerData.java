import java.util.List;

public class CustomerData {
    private String name;
    private String internetProvider;
    private String state;
    private String IPAddress;
    private String service;
    private List <CostumerData> List;

    public CustomerData() {

    }
    public CustomerData(String name, String internetProvider, String state, String IPAddress, String service) {
        this.setName(name);
        this.setInternetProvider(internetProvider);
        this.setState(state);
        this.setIPAddress(IPAddress);
        this.setService(service);
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public String getInternetProvider() {
        return internetProvider;
    }

    public void setInternetProvider(String internetProvider) {
        this.internetProvider = internetProvider;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getIPAddress() {
        return IPAddress;
    }

    public void setIPAddress(String IPAddress) {
        this.IPAddress = IPAddress;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }
    public List<CustomerData> getList() {
        return List;
    }
    public void setList(List<CustomerData> list) {
        this.List = list;
    }
}