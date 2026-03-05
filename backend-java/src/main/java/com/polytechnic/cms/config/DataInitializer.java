package com.polytechnic.cms.config;

import com.polytechnic.cms.model.Role;
import com.polytechnic.cms.model.User;
import com.polytechnic.cms.repository.StudentRepository;
import com.polytechnic.cms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private com.polytechnic.cms.repository.FeeRepository feeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            // Admin
            userRepository.save(User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("1234"))
                    .role(Role.ADMIN)
                    .fullName("System Administrator")
                    .build());

            // Faculty
            String[] facultyNames = { "faculty_user", "manjusree", "ramesh", "wahida", "nasrin", "sunil", "shreedar",
                    "hasib", "supriya", "bindu", "rafiq" };
            for (String f : facultyNames) {
                userRepository.save(User.builder()
                        .username(f)
                        .password(passwordEncoder.encode("1234"))
                        .role(Role.FACULTY)
                        .fullName(f.toUpperCase())
                        .branch("CSE")
                        .build());
            }

            // HODs
            userRepository.save(User.builder().username("jaffer").password(passwordEncoder.encode("1234"))
                    .role(Role.HOD).fullName("JAFFER").branch("CSE").build());
            userRepository.save(User.builder().username("robert").password(passwordEncoder.encode("1234"))
                    .role(Role.HOD).fullName("ROBERT").branch("MECHANICAL").build());
            userRepository.save(User.builder().username("hod_user").password(passwordEncoder.encode("1234"))
                    .role(Role.HOD).fullName("HOD USER").build());

            // Sample Students
            String[][] studentData = {
                {"459CS25001", "A KAVITHA"}, {"459CS25002", "ABHISHEKA"}, {"459CS25003", "ADARSH REDDY G"},
                {"459CS25004", "AGASARA KEERTHANA"}, {"459CS25005", "AKHIL S"}, {"459CS25006", "AKULA SHASHI KUMAR"},
                {"459CS25007", "ANAPA LEELA LASYA LAHARI"}, {"459CS25008", "ANKITH C"}, {"459CS25009", "ANUSHA"},
                {"459CS25010", "B GURU SAI CHARAN"}, {"459CS25011", "B SREENATH"}, {"459CS25012", "B VAMSHI"},
                {"459CS25013", "BASAVARAJA"}, {"459CS25014", "BEBE KHUTEJA"}, {"459CS25015", "BHUMIKA K"},
                {"459CS25016", "C ABHINAV"}, {"459CS25017", "C D ANNAPOORNA"}, {"459CS25018", "C JEEVAN KUMAR"},
                {"459CS25019", "D LIKHITA"}, {"459CS25020", "D PREM KUMAR"}, {"459CS25021", "D S YASHODA"},
                {"459CS25022", "DARSHANI"}, {"459CS25023", "DARUR KAVYA"}, {"459CS25024", "DASHAVANTH"},
                {"459CS25025", "DHANESHWARI"}, {"459CS25026", "FIRDOUS D"}, {"459CS25027", "G ANUSRI"},
                {"459CS25028", "G M VISHWANATH"}, {"459CS25029", "GAGANA PATIL"}, {"459CS25030", "GANJALA KUSHAL SAI"},
                {"459CS25031", "GOUTHAM HEGADE K S"}, {"459CS25032", "GOUTHAMI"}, {"459CS25033", "GULAM MUSTAFA KHAN"},
                {"459CS25034", "H D NANDISH NAIK"}, {"459CS25035", "H VINAYA PATIL"}, {"459CS25036", "HALLI SIDDANA GOUDU"},
                {"459CS25037", "HANUMANTHA REDDY"}, {"459CS25038", "HARI CHARAN K"}, {"459CS25039", "HEMANT DWIVEDI"},
                {"459CS25040", "J SHIVASHANKAR"}, {"459CS25041", "K ABHILASH"}, {"459CS25042", "K ANANDA"},
                {"459CS25043", "K HARI PRASAD REDDY"}, {"459CS25044", "K JASHWANTH GOWDA"}, {"459CS25045", "K JEETHENDRA REDDY"},
                {"459CS25046", "K KAVYA"}, {"459CS25047", "K M MEGHA"}, {"459CS25048", "K MOUNIKA"},
                {"459CS25049", "K PRAVEEN KUMAR"}, {"459CS25050", "K THARUN"}, {"459CS25051", "K VINAY"},
                {"459CS25052", "KEERTHANA M"}, {"459CS25053", "KYADHARI KAVYASRI"}, {"459CS25054", "LAKSHA R"},
                {"459CS25055", "LAKSHMI S"}, {"459CS25056", "M AAMIR HAMZA"}, {"459CS25057", "M MAHESHA"},
                {"459CS25058", "M S MOHAMMAD ISMAIL"}, {"459CS25059", "M S POORVI"}, {"459CS25060", "MAHADEVI V"},
                {"459CS25061", "MANEESHA V M"}, {"459CS25062", "MARESHA Y"}, {"459CS25063", "MARUTHI H"}
            };

            for (String[] st : studentData) {
                userRepository.save(User.builder()
                        .username(st[0]) // Username is Reg No
                        .password(passwordEncoder.encode(st[0])) // Password is Reg No
                        .role(Role.STUDENT)
                        .regNumber(st[0])
                        .fullName(st[1])
                        .branch("CSE")
                        .section("A") // Assuming all are in section A for now, based on previous data
                        .build());
            }

            System.out.println("Database seeded with credentials from credential.md");

            seedStudents();
            seedFees();
        }
    }

    private void seedStudents() {
        if (studentRepository.count() == 0) {
            saveStudent(1, "459CS25001", "A KAVITHA", "9071407865", "19", "1", "20", "87", "15", "15", "62", "8", "22", "30", "81", "10", "0", "10", "96", "GOOD");
            saveStudent(2, "459CS25002", "ABHISHEKA", "8197870656", "8", "0", "8", "62", "2", "2", "18", "5", "6", "11", "53", "2", "0", "2", "86", "MEET HOD");
            saveStudent(3, "459CS25003", "ADARSH REDDY G", "9182990109", "8", "0", "8", "44", "10", "10", "27", "4", "6", "10", "43", "11", "0", "11", "40", "MEET HOD");
            saveStudent(4, "459CS25004", "AGASARA KEERTHANA", "9398963460", "34", "3", "37", "94", "33", "33", "83", "10", "38", "48", "100", "21", "21", "42", "96", "NEED IMPROVEMENT");
            saveStudent(5, "459CS25005", "AKHIL S", "8861821741", "35", "14", "49", "94", "40", "40", "89", "8", "36", "44", "100", "23", "19", "42", "96", "GOOD");
            saveStudent(6, "459CS25006", "AKULA SHASHI KUMAR", "7337826696", "35", "15", "50", "100", "32", "32", "77", "8", "37", "45", "91", "20", "25", "45", "100", "GOOD");
            saveStudent(7, "459CS25007", "ANAPA LEELA LASYA LAHARI", "9632215458", "35", "11", "46", "88", "48", "48", "71", "9", "30", "39", "96", "25", "23", "48", "96", "NEED IMPROVEMENT");
            saveStudent(8, "459CS25008", "ANKITH C", "9964641112", "10", "0", "10", "50", "21", "21", "33", "4", "8", "12", "57", "12", "14", "26", "67", "MEET HOD ");
            saveStudent(9, "459CS25009", "ANUSHA", "8105423714", "32", "15", "47", "100", "36", "36", "83", "6", "35", "41", "100", "25", "24", "49", "100", "GOOD");
            saveStudent(10, "459CS25010", "B GURU SAI CHARAN", "9964658745", "35", "15", "50", "94", "42", "42", "83", "5", "34", "39", "91", "23", "23", "46", "84", "NEED IMPROVEMENT");
            saveStudent(11, "459CS25011", "B SREENATH", "7411218677", "16", "0", "16", "69", "24", "24", "50", "6", "2", "8", "81", "7", "4", "11", "55", "MEET HOD");
            saveStudent(12, "459CS25012", "B VAMSHI", "6361456899", "34", "6", "40", "88", "21", "21", "71", "10", "12", "22", "81", "18", "12", "30", "56", "NEED IMPROVEMENT ");
            saveStudent(13, "459CS25013", "BASAVARAJA", "8749012076", "35", "4", "39", "75", "35", "35", "68", "9", "35", "44", "81", "16", "19", "35", "84", "NEED IMPROVEMENT ");
            saveStudent(14, "459CS25014", "BEBE KHUTEJA", "8050387857", "7", "0", "7", "75", "20", "20", "34", "5", "18", "23", "72", "14", "8", "22", "80", "NEED IMPROVEMENT");
            saveStudent(15, "459CS25015", "BHUMIKA K", "7619103210", "28", "11", "39", "69", "47", "47", "65", "8", "29", "37", "72", "25", "22", "47", "96", "NEED IMPROVEMENT ");
            saveStudent(16, "459CS25016", "C ABHINAV", "9886242695", "32", "11", "43", "81", "45", "45", "68", "5", "32", "37", "76", "20", "23", "43", "100", "MEET HOD");
            saveStudent(17, "459CS25017", "C D ANNAPOORNA", "9742185010", "16", "4", "20", "100", "26", "26", "86", "6", "36", "42", "91", "18", "20", "38", "100", "NEED IMPROVEMENT ");
            saveStudent(18, "459CS25018", "C JEEVAN KUMAR", "7204372409", "29", "0", "29", "100", "41", "41", "95", "10", "29", "39", "100", "19", "22", "41", "100", "NEED IMPROVEMENT");
            saveStudent(19, "459CS25019", "D LIKHITA", "9845869211", "35", "15", "50", "100", "45", "45", "89", "10", "39", "49", "100", "25", "25", "50", "100", "NEED IMPROVEMENT");
            saveStudent(20, "459CS25020", "D PREM KUMAR", "9164717674", "21", "0", "21", "88", "39", "39", "59", "8", "34", "42", "72", "14", "17", "31", "91", "MEET HOD");
            saveStudent(21, "459CS25021", "D S YASHODA", "8147405033", "28", "10", "38", "75", "38", "38", "77", "8", "23", "31", "81", "25", "23", "48", "100", "NEED IMPROVEMENT");
            saveStudent(22, "459CS25022", "DARSHANI", "9398467849", "34", "15", "49", "88", "35", "35", "77", "8", "36", "44", "100", "18", "19", "37", "96", "GOOD ");
            saveStudent(23, "459CS25023", "DARUR KAVYA", "9390132247", "34", "15", "49", "81", "28", "28", "56", "6", "35", "41", "81", "18", "21", "39", "80", "NEED IMPROVEMENT ");
            saveStudent(24, "459CS25024", "DASHAVANTH", "9986338788", "15", "0", "15", "81", "15", "15", "62", "6", "28", "34", "81", "11", "4", "15", "76", "MEET HOD");
            saveStudent(25, "459CS25025", "DHANESHWARI", "7996120040", "27", "4", "31", "94", "36", "36", "77", "5", "17", "22", "81", "15", "21", "36", "96", "NEED IMPROVEMENT ");
            saveStudent(26, "459CS25026", "FIRDOUS D", "6360127172", "35", "11", "46", "76", "48", "48", "48", "6", "39", "45", "62", "23", "23", "46", "96", "NEED IMPROVEMENT");
            saveStudent(27, "459CS25027", "G ANUSRI", "8105538270", "35", "15", "50", "94", "48", "48", "77", "9", "38", "47", "91", "25", "24", "49", "100", "NEED IMPROVEMENT ");
            saveStudent(28, "459CS25028", "G M VISHWANATH", "9986072933", "13", "0", "13", "81", "35", "35", "77", "5", "13", "18", "81", "12", "13", "25", "90", "NEED IMPROVEMENT ");
            saveStudent(29, "459CS25029", "GAGANA PATIL", "9703009416", "32", "15", "47", "88", "48", "48", "83", "9", "39", "48", "100", "20", "23", "43", "90", "NEED IMPROVEMENT");
            saveStudent(30, "459CS25030", "GANJALA KUSHAL SAI", "8861218835", "5", "0", "5", "81", "28", "28", "71", "5", "7", "12", "91", "11", "9", "20", "87", "NEED IMPROVEMENT");
            saveStudent(31, "459CS25031", "GOUTHAM HEGADE K S", "9731481118", "20", "0", "20", "81", "35", "35", "53", "0", "18", "18", "81", "21", "19", "40", "100", "NEED IMPROVEMENT");
            saveStudent(32, "459CS25032", "GOUTHAMI", "9901001777", "33", "15", "48", "100", "35", "35", "83", "9", "36", "45", "100", "25", "24", "49", "100", "NEED IMPROVEMENT");
            saveStudent(33, "459CS25033", "GULAM MUSTAFA KHAN", "9945242035", "A", "A", "A", "44", "A", "AB", "12", "AB", "AB", "AB", "0", "A", "A", "A", "35", "MEET HOD");
            saveStudent(34, "459CS25034", "H D NANDISH NAIK", "9168777525", "35", "14", "49", "88", "36", "36", "74", "8", "32", "40", "100", "23", "18", "41", "80", "NEED IMPROVEMENT");
            saveStudent(35, "459CS25035", "H VINAYA PATIL", "9342690869", "1", "0", "1", "100", "9", "9", "92", "4", "0", "4", "100", "7", "2", "9", "100", "NEED IMPROVEMENT");
            saveStudent(36, "459CS25036", "HALLI SIDDANA GOUDU", "6363619489", "34", "14", "48", "100", "29", "29", "92", "6", "38", "44", "100", "13", "19", "32", "100", "NEED IMPROVEMENT");
            saveStudent(37, "459CS25037", "HANUMANTHA REDDY", "9916739882", "26", "4", "30", "94", "26", "26", "89", "8", "24", "32", "100", "15", "16", "31", "100", "NEED IMPROVEMENT ");
            saveStudent(38, "459CS25038", "HARI CHARAN K", "9035144971", "10", "0", "10", "69", "28", "28", "50", "6", "14", "20", "71", "15", "16", "31", "80", "NEED IMPROVEMENT");
            saveStudent(39, "459CS25039", "HEMANT DWIVEDI", "8808788150", "2", "0", "2", "31", "18", "18", "18", "4", "0", "4", "24", "9", "6", "15", "30", "MEET HOD");
            saveStudent(40, "459CS25040", "J SHIVASHANKAR", "8867267769", "35", "14", "49", "100", "46", "46", "89", "6", "24", "30", "100", "20", "12", "32", "100", "NEED IMPROVEMENT");
            saveStudent(41, "459CS25041", "K ABHILASH", "6360877334", "30", "15", "45", "100", "29", "29", "83", "8", "37", "45", "100", "17", "21", "38", "100", "NEED IMPROVEMENT");
            saveStudent(42, "459CS25042", "K ANANDA", "9148495756", "5", "0", "5", "81", "20", "20", "53", "6", "24", "30", "91", "11", "10", "21", "72", "MEET HOD");
            saveStudent(43, "459CS25043", "K HARI PRASAD REDDY", "8546921855", "13", "0", "13", "50", "20", "20", "36", "2", "8", "10", "52", "16", "9", "25", "71", "MEET HOD");
            saveStudent(44, "459CS25044", "K JASHWANTH GOWDA", "8147438890", "35", "14", "49", "81", "41", "41", "83", "8", "35", "43", "91", "25", "20", "45", "100", "NEED IMPROVEMENT");
            saveStudent(45, "459CS25045", "K JEETHENDRA REDDY", "7676687662", "25", "6", "31", "94", "29", "29", "83", "6", "30", "36", "100", "16", "15", "31", "100", "GOOD");
            saveStudent(46, "459CS25046", "K KAVYA", "9743844937", "35", "14", "49", "94", "40", "40", "74", "8", "28", "36", "81", "23", "19", "42", "100", "MEET HOD");
            saveStudent(47, "459CS25047", "K M MEGHA", "8095370824", "A", "A", "A", "A", "A", "A", "AB", "AB", "AB", "AB", "0", "A", "A", "A", "0", "NEED IMPROVEMENT");
            saveStudent(48, "459CS25048", "K MOUNIKA", "8970247705", "15", "0", "15", "63", "9", "9", "56", "6", "27", "33", "57", "14", "0", "14", "76", "NEED IMPROVEMENT");
            saveStudent(49, "459CS25049", "K PRAVEEN KUMAR", "9035978727", "7", "0", "7", "63", "23", "23", "33", "5", "16", "21", "71", "13", "5", "18", "75", "NEED IMPROVEMENT");
            saveStudent(50, "459CS25050", "K THARUN", "9663589522", "6", "0", "6", "63", "15", "15", "59", "5", "16", "21", "62", "11", "3", "14", "76", "MEET HOD");
            saveStudent(51, "459CS25051", "K VINAY", "9886693299", "6", "0", "6", "69", "9", "9", "39", "6", "24", "30", "71", "12", "13", "25", "80", "MEET HOD");
            saveStudent(52, "459CS25052", "KEERTHANA M", "9663357475", "33", "4", "37", "81", "23", "23", "39", "8", "36", "44", "81", "16", "14", "30", "92", "NEED IMPROVEMENT");
            saveStudent(53, "459CS25053", "KYADHARI KAVYASRI", "6281695156", "34", "14", "48", "81", "35", "35", "74", "8", "33", "41", "71", "25", "24", "49", "80", "MEET HOD");
            saveStudent(54, "459CS25054", "LAKSHA R", "8050996617", "20", "0", "20", "69", "33", "33", "48", "6", "28", "34", "81", "14", "19", "33", "87", "NEED IMPROVEMENT");
            saveStudent(55, "459CS25055", "LAKSHMI S", "9008373394", "30", "0", "30", "81", "49", "49", "71", "6", "30", "36", "91", "19", "18", "37", "100", "NEED IMPROVEMENT");
            saveStudent(56, "459CS25056", "M AAMIR HAMZA", "7411875119", "35", "15", "50", "81", "35", "35", "95", "7", "24", "31", "86", "15", "15", "30", "100", "MEET HOD");
            saveStudent(57, "459CS25057", "M MAHESHA", "9603311547", "35", "13", "48", "100", "30", "30", "95", "0", "18", "18", "91", "15", "17", "32", "100", "NEED IMPROVEMENT");
            saveStudent(58, "459CS25058", "M S MOHAMMAD ISMAIL", "9141166696", "A", "A", "A", "44", "A", "AB", "18", "AB", "AB", "AB", "29", "A", "A", "A", "68", "MEET HOD");
            saveStudent(59, "459CS25059", "M S POORVI", "8904393994", "A", "A", "A", "A", "A", "AB", "AB", "AB", "AB", "AB", "0", "A", "A", "A", "0", "MEET HOD");
            saveStudent(60, "459CS25060", "MAHADEVI V", "7483506383", "31", "14", "45", "81", "23", "23", "89", "8", "36", "44", "91", "16", "14", "30", "100", "NEED IMPROVEMENT");
            saveStudent(61, "459CS25061", "MANEESHA V M", "7204425993", "33", "12", "45", "81", "42", "42", "71", "6", "32", "38", "91", "23", "21", "44", "87", "NEED IMPROVEMENT");
            saveStudent(62, "459CS25062", "MARESHA Y", "8431904049", "A", "A", "A", "A", "A", "AB", "12", "AB", "AB", "AB", "0", "A", "A", "A", "45", "MEET HOD");
            saveStudent(63, "459CS25063", "MARUTHI H", "9110646963", "10", "0", "10", "100", "21", "21", "65", "6", "18", "24", "100", "14", "9", "23", "100", "NEED IMPROVEMENT");

            System.out.println("Student database seeded with 63 records.");
        }
    }

    private void saveStudent(int sl, String reg, String name, String phone, 
                           String mCo1, String mCo2, String mTot, String mAtt,
                           String eCo1, String eTot, String eAtt,
                           String cCo1, String cCo2, String cTot, String cAtt,
                           String pCo1, String pCo2, String pTot, String pAtt, String rem) {
        studentRepository.save(com.polytechnic.cms.model.Student.builder()
                .slNo(sl).regNumber(reg).name(name).phoneNumber(phone)
                .mathsCo1(mCo1).mathsCo2(mCo2).mathsTotal(mTot).mathsAtt(mAtt)
                .englishCo1(eCo1).englishTotal(eTot).englishAtt(eAtt)
                .caegCo1(cCo1).caegCo2(cCo2).caegTotal(cTot).caegAtt(cAtt)
                .pythonCo1(pCo1).pythonCo2(pCo2).pythonTotal(pTot).pythonAtt(pAtt)
                .remarks(rem).build());
    }

    private void seedFees() {
        if (feeRepository.count() == 0) {
            String[] usns = {
                "459CS25001", "459CS25002", "459CS25003", "459CS25004", "459CS25005", "459CS25006",
                "459CS25007", "459CS25008", "459CS25009", "459CS25010"
            };
            String[] names = {
                "A KAVITHA", "ABHISHEKA", "ADARSH REDDY G", "AGASARA KEERTHANA", "AKHIL S",
                "AKULA SHASHI KUMAR", "ANAPA LEELA LASYA LAHARI", "ANKITH C", "ANUSHA", "B GURU SAI CHARAN"
            };

            for (int i = 0; i < usns.length; i++) {
                feeRepository.save(com.polytechnic.cms.model.Fee.builder()
                        .studentName(names[i])
                        .usn(usns[i])
                        .dept("CSE")
                        .section("A")
                        .year("1st Year")
                        .sem("2nd")
                        .amount(45000)
                        .dueDate("2026-06-30")
                        .status(i % 3 == 0 ? "Pending" : "Paid")
                        .build());
            }
            System.out.println("Fee records seeded.");
        }
    }
}
