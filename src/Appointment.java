public class Appointment {
    // 实例变量
    private String patientName;
    private String patientMobile;
    private String preferredTimeSlot;
    private HealthProfessional selectedDoctor; // 兼容所有HealthProfessional子类

    // 1. 默认构造器
    public Appointment() {
        this.patientName = "Unknown Patient";
        this.patientMobile = "Unknown Mobile";
        this.preferredTimeSlot = "Unknown Time";
        this.selectedDoctor = new HealthProfessional(); // 默认基类对象
    }

    // 2. 带参构造器（初始化所有实例变量）
    public Appointment(String patientName, String patientMobile, String preferredTimeSlot, HealthProfessional selectedDoctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.preferredTimeSlot = preferredTimeSlot;
        this.selectedDoctor = selectedDoctor;
    }

    // 3. 打印所有预约信息的方法
    public void printAppointmentDetails() {
        System.out.println("=== Appointment Details ===");
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Preferred Time Slot: " + preferredTimeSlot);
        System.out.println("Selected Doctor Information:");
        selectedDoctor.printDetails(); // 调用医生的打印方法
        System.out.println(); // 空行，优化输出格式
    }

    // Getter（后续取消预约需通过手机号查找，必须包含patientMobile的Getter）
    public String getPatientMobile() {
        return patientMobile;
    }
}
