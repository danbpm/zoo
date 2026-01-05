package animal;

public enum HealthStatus {
    PENDING("Не осмотрено"),
    HEALTHY("Здорово"),
    UNHEALTHY("Больно");

    private final String status;

    HealthStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }
}
