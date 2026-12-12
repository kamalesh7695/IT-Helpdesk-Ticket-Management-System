
package com.kamalesh.helpdesk.model;

import java.sql.Timestamp;

public class TicketHistory {

    private int historyId;
    private int ticketId;
    private Integer changedByEmployeeId;
    private Integer changedByAdminId;
    private String oldStatus;
    private String newStatus;
    private Integer oldAssignedAdminId;
    private Integer newAssignedAdminId;
    private String changeNote;
    private Timestamp changedAt;

    public TicketHistory() {
    }

    public int getHistoryId() {
        return historyId;
    }

    public void setHistoryId(int historyId) {
        this.historyId = historyId;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public Integer getChangedByEmployeeId() {
        return changedByEmployeeId;
    }

    public void setChangedByEmployeeId(Integer changedByEmployeeId) {
        this.changedByEmployeeId = changedByEmployeeId;
    }

    public Integer getChangedByAdminId() {
        return changedByAdminId;
    }

    public void setChangedByAdminId(Integer changedByAdminId) {
        this.changedByAdminId = changedByAdminId;
    }

    public String getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(String oldStatus) {
        this.oldStatus = oldStatus;
    }

    public String getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(String newStatus) {
        this.newStatus = newStatus;
    }

    public Integer getOldAssignedAdminId() {
        return oldAssignedAdminId;
    }

    public void setOldAssignedAdminId(Integer oldAssignedAdminId) {
        this.oldAssignedAdminId = oldAssignedAdminId;
    }

    public Integer getNewAssignedAdminId() {
        return newAssignedAdminId;
    }

    public void setNewAssignedAdminId(Integer newAssignedAdminId) {
        this.newAssignedAdminId = newAssignedAdminId;
    }

    public String getChangeNote() {
        return changeNote;
    }

    public void setChangeNote(String changeNote) {
        this.changeNote = changeNote;
    }

    public Timestamp getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(Timestamp changedAt) {
        this.changedAt = changedAt;
    }
}
