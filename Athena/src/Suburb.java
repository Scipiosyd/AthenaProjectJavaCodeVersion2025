import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Suburb {
    private StringProperty suburb;
    private StringProperty branchCode;
    private StringProperty region;
    private StringProperty speedDial;
    private StringProperty phone1;
    private StringProperty phone2;
    private StringProperty fax;
    private StringProperty email;
    private StringProperty manager;
    private StringProperty managerPhone;
    private StringProperty supervisor;
    private StringProperty supervisorPhone;
    private StringProperty supervisor2;
    private StringProperty supervisor2Phone;
    private StringProperty daysHomeVisit;
    private StringProperty hoursOpen;
    private StringProperty saturdayHoursOpen;
    private StringProperty dom1;
    private StringProperty dom2;
    private StringProperty dom3;
    private StringProperty dom4;

    public Suburb(String suburb, String branchCode, String region, String speedDial, String phone1, String phone2, 
                  String fax, String email, String manager, String managerPhone, String supervisor, String supervisorPhone, 
                  String supervisor2, String supervisor2Phone, String daysHomeVisit, String hoursOpen, String saturdayHoursOpen, String dom1 , String dom2 , String dom3 , String dom4) {
        this.suburb = new SimpleStringProperty(suburb);
        this.branchCode = new SimpleStringProperty(branchCode);
        this.region = new SimpleStringProperty(region);
        this.speedDial = new SimpleStringProperty(speedDial);
        this.phone1 = new SimpleStringProperty(phone1);
        this.phone2 = new SimpleStringProperty(phone2);
        this.fax = new SimpleStringProperty(fax);
        this.email = new SimpleStringProperty(email);
        this.manager = new SimpleStringProperty(manager);
        this.managerPhone = new SimpleStringProperty(managerPhone);
        this.supervisor = new SimpleStringProperty(supervisor);
        this.supervisorPhone = new SimpleStringProperty(supervisorPhone);
        this.supervisor2 = new SimpleStringProperty(supervisor2);
        this.supervisor2Phone = new SimpleStringProperty(supervisor2Phone);
        this.daysHomeVisit = new SimpleStringProperty(daysHomeVisit);
        this.hoursOpen = new SimpleStringProperty(hoursOpen);
        this.saturdayHoursOpen = new SimpleStringProperty(saturdayHoursOpen);
        this.dom1 = new SimpleStringProperty(dom1);
        this.dom2 = new SimpleStringProperty(dom2);
        this.dom3 = new SimpleStringProperty(dom3);
        this.dom4 = new SimpleStringProperty(dom4);

    }

    public String getSuburb() { return suburb.get(); }
    public StringProperty suburbProperty() { return suburb; }

    public String getBranchCode() { return branchCode.get(); }
    public StringProperty branchCodeProperty() { return branchCode; }

    public String getRegion() { return region.get(); }
    public StringProperty regionProperty() { return region; }

    public String getSpeedDial() { return speedDial.get(); }
    public StringProperty speedDialProperty() { return speedDial; }

    public String getPhone1() { return phone1.get(); }
    public StringProperty phone1Property() { return phone1; }

    public String getPhone2() { return phone2.get(); }
    public StringProperty phone2Property() { return phone2; }

    public String getFax() { return fax.get(); }
    public StringProperty faxProperty() { return fax; }

    public String getEmail() { return email.get(); }
    public StringProperty emailProperty() { return email; }

    public String getManager() { return manager.get(); }
    public StringProperty managerProperty() { return manager; }

    public String getManagerPhone() { return managerPhone.get(); }
    public StringProperty managerPhoneProperty() { return managerPhone; }

    public String getSupervisor() { return supervisor.get(); }
    public StringProperty supervisorProperty() { return supervisor; }

    public String getSupervisorPhone() { return supervisorPhone.get(); }
    public StringProperty supervisorPhoneProperty() { return supervisorPhone; }

    public String getSupervisor2() { return supervisor2.get(); }
    public StringProperty supervisor2Property() { return supervisor2; }

    public String getSupervisor2Phone() { return supervisor2Phone.get(); }
    public StringProperty supervisor2PhoneProperty() { return supervisor2Phone; }

    public String getDaysHomeVisit() { return daysHomeVisit.get(); }
    public StringProperty daysHomeVisitProperty() { return daysHomeVisit; }

    public String getHoursOpen() { return hoursOpen.get(); }
    public StringProperty hoursOpenProperty() { return hoursOpen; }

    public String getSaturdayHoursOpen() { return saturdayHoursOpen.get(); }
    public StringProperty saturdayHoursOpenProperty() { return saturdayHoursOpen; }

    public String getdom1(){return dom1.get();}
    public StringProperty dom1Property(){return dom1;}

    public String getdom2(){return dom2.get();}
    public StringProperty dom2Property(){return dom2;}

    public String getdom3(){return dom3.get();}
    public StringProperty dom3Property(){return dom3;}

    public String getdom4(){return dom4.get();}
    public StringProperty dom4Property(){return dom4;}




}
