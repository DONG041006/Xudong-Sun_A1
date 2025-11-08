public class AssignmentOne {
    public static void main(String[] args) {
        // Part 3 – Using classes and objects
        // 1. 创建3个GeneralPractitioner对象
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Emily Davis", "Family Medicine", "123 Main St, Sydney");
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Michael Brown", "General Health", "456 Oak Ave, Melbourne");
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Sarah Wilson", "Primary Care", "789 Pine Rd, Brisbane");

        // 2. 创建2个Radiologist对象
        Radiologist rad1 = new Radiologist(201, "Dr. James Lee", "Diagnostic Radiology", "CT Scanner + MRI");
        Radiologist rad2 = new Radiologist(202, "Dr. Lisa Chen", "Interventional Radiology", "Ultrasound + X-Ray");

        // 3. 打印所有对象详情
        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        rad1.printDetails();
        rad2.printDetails();

        // 添加分割线
        System.out.println("------------------------------");
    }
}