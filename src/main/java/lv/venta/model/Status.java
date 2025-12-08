package lv.venta.model;

public enum Status {
    SUBMITTED("Iesniegts"),
    PENDING_APPROVAL("Gaida apstiprinājumu"),
    APPROVED("Apstiprināts"),
    REJECTED("Noraidīts");

    private final String orderStatus;

    public String getStatus() {
        return orderStatus;
    }

    Status(String status) {
        this.orderStatus = status;
    }

}
