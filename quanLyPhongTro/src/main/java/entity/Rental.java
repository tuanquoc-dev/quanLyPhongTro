package entity;

import java.sql.Date;

public class Rental {
    private int id;
    private String roomCode;
    private String tenantName;
    private String phone;
    private Date startDate;
    private int paymentMethodId;
    private String note;
    private String paymentMethodName;

    public Rental(int id, String roomCode, String tenantName, String phone, Date startDate, int paymentMethodId, String note, String paymentMethodName) {
        this.id = id;
        this.roomCode = roomCode;
        this.tenantName = tenantName;
        this.phone = phone;
        this.startDate = startDate;
        this.paymentMethodId = paymentMethodId;
        this.note = note;
        this.paymentMethodName = paymentMethodName;
    }

    public Rental() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public String getTenantName() {
        return tenantName;
    }

    public void setTenantName(String tenantName) {
        this.tenantName = tenantName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public int getPaymentMethodId() {
        return paymentMethodId;
    }

    public void setPaymentMethodId(int paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public void setPaymentMethodName(String paymentMethodName) {
        this.paymentMethodName = paymentMethodName;
    }
}
