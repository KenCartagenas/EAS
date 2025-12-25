package com.myapp;

public class LogsList {
    Log head;

    void addLog(String id, String name, String department, String timeIn, String timeOut, String status) {
        Log newLog = new Log(id, name, department, timeIn, timeOut, status);
        if (head == null) {
            head = newLog;
        } else {
            if (timeOut.equals("")) {
                Log curr = head;
                while (curr.nextLog != null) {
                    curr = curr.nextLog;
                }
                curr.nextLog = newLog;
            } else {
                Log curr = head;
                while (curr.id != id) {
                    curr = curr.nextLog;
                }
                newLog.nextLog = curr.nextLog;
                curr.nextLog = newLog;
            }
        }
    }

    int size() {
        int count = 0;
        Log curr = head;
        while(curr != null) {
            count++;
            curr = curr.nextLog;
        }
        return count;
    }

    void addLog(Log newLog) {
        if (head == null) {
            head = newLog;
        } else {
            if (newLog.timeOut.equals("")) {
                Log curr = head;
                while (curr.nextLog != null) {
                    curr = curr.nextLog;
                }
                curr.nextLog = newLog;
            } else {
                Log curr = head;
                while (curr.id != newLog.id) {
                    curr = curr.nextLog;
                }
                newLog.nextLog = curr.nextLog;
                curr.nextLog = newLog;
            }
        }
    }

    Log getAt(int index) {
        if (index < 0)
            return null;

        Log curr = head;
        int i = 0;

        while (curr != null && i < index) {
            curr = curr.nextLog;
            i++;
        }

        return curr;
    }

    int searchLog(String id) {
        Log curr = head;
        int index = 0;

        while (curr != null) {
            if (curr.id.equals(id)) {
                return index;
            }
            curr = curr.nextLog;
            index++;
        }
        return -1;
    }

}

class Log {
    String id;
    String name;
    String department;
    String timeIn;
    String timeOut;
    String status;
    Log nextLog;

    Log(String id, String name, String department, String timeIn, String timeOut, String status) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
        this.status = status;
        nextLog = null;
    }
}