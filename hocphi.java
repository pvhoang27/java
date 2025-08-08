// public class hocphi {
  
// }
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Lớp Student để lưu thông tin sinh viên
class Student {
    private String id;
    private String name;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

// Lớp Subject để lưu thông tin môn học
class Subject {
    private String subjectName;
    private int credits;

    public Subject(String subjectName, int credits) {
        this.subjectName = subjectName;
        this.credits = credits;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getCredits() {
        return credits;
    }
}

// Lớp Rule để lưu thông tin quy định học phí
class Rule {
    private String decisionCode;
    private String decisionName;
    private double pricePerCredit;

    public Rule(String decisionCode, String decisionName, double pricePerCredit) {
        this.decisionCode = decisionCode;
        this.decisionName = decisionName;
        this.pricePerCredit = pricePerCredit;
    }

    public String getDecisionName() {
        return decisionName;
    }

    public double getPricePerCredit() {
        return pricePerCredit;
    }
}

// Lớp Invoice để tạo hóa đơn, chứa tất cả thông tin
class Invoice {
    private Student student;
    private List<Subject> subjects;
    private Rule rule;
    private double amount;

    public Invoice(Student student, List<Subject> subjects, Rule rule) {
        this.student = student;
        this.subjects = subjects;
        this.rule = rule;
        this.calculateAmount();
    }

    // Phương thức tính tổng học phí
    private void calculateAmount() {
        int totalCredits = 0;
        for (Subject subject : subjects) {
            totalCredits += subject.getCredits();
        }
        this.amount = totalCredits * rule.getPricePerCredit();
    }

    public Student getStudent() {
        return student;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public Rule getRule() {
        return rule;
    }

    public double getAmount() {
        return amount;
    }
}

// Lớp PaymentController chịu trách nhiệm đọc dữ liệu và tạo Invoice
class PaymentController {
    public Invoice getInvoice() {
        Scanner sc = new Scanner(System.in);

        // Đọc thông tin sinh viên
        String studentId = sc.nextLine();
        String studentName = sc.nextLine();
        Student student = new Student(studentId, studentName);

        // Đọc thông tin các môn học
        int numSubjects = Integer.parseInt(sc.nextLine());
        List<Subject> subjectList = new ArrayList<>();
        for (int i = 0; i < numSubjects; i++) {
            // Bỏ qua mã môn học vì không cần dùng để hiển thị
            sc.nextLine(); 
            String subjectName = sc.nextLine();
            int credits = Integer.parseInt(sc.nextLine());
            subjectList.add(new Subject(subjectName, credits));
        }

        // Đọc thông tin quy định
        String decisionCode = sc.nextLine();
        String decisionName = sc.nextLine();
        double pricePerCredit = Double.parseDouble(sc.nextLine());
        Rule rule = new Rule(decisionCode, decisionName, pricePerCredit);

        // Tạo và trả về đối tượng Invoice
        return new Invoice(student, subjectList, rule);
    }
}

// Lớp InvoiceView chịu trách nhiệm hiển thị hóa đơn
class InvoiceView {
    public static void show(Invoice invoice) {
        System.out.println("Mã sinh viên: " + invoice.getStudent().getId());
        System.out.println("Họ tên: " + invoice.getStudent().getName());
        System.out.println("Các môn học:");
        for (Subject s : invoice.getSubjects()) {
            System.out.println(s.getSubjectName());
        }
        System.out.printf("Học phí phải nộp là: %.1f\n", invoice.getAmount());
        System.out.println("Theo QĐ: " + invoice.getRule().getDecisionName());
    }
}


// Lớp Main chứa hàm main được cho sẵn
public class hocphi {
    public static void main(String[] args) {
        PaymentController pc = new PaymentController();
        //Output for test
        Invoice invoice = pc.getInvoice();
        InvoiceView.show(invoice);
    }
}
