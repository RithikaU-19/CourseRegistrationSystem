import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class CourseRegistrationSystem extends JFrame {
    Connection conn;

    public CourseRegistrationSystem() {
        connectDatabase();
        setupHomePage();
    }

    private void connectDatabase() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/course_registration", "root", "root");
            System.out.println("✅ Connected to MySQL successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Connection Error: " + e.getMessage());
        }
    }

    // 🔹 Helper: reset layout properly
    private void resetLayout(int rows, int cols) {
        getContentPane().removeAll();
        getContentPane().setLayout(new GridLayout(rows, cols, 10, 10));
        getContentPane().setBackground(Color.WHITE);
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }

    private void setupHomePage() {
        resetLayout(4, 1);
        setTitle("University Course Registration System");

        JLabel title = new JLabel("Welcome to University Course Registration System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton studentBtn = new JButton("Student Login");
        JButton profBtn = new JButton("Professor Login");
        JButton adminBtn = new JButton("Admin Login");

        studentBtn.addActionListener(e -> loginPage("student"));
        profBtn.addActionListener(e -> loginPage("professor"));
        adminBtn.addActionListener(e -> adminLoginPage());

        add(title);
        add(studentBtn);
        add(profBtn);
        add(adminBtn);

        refreshUI();
    }

    private void loginPage(String userType) {
        resetLayout(4, 2);
        setTitle(userType.substring(0, 1).toUpperCase() + userType.substring(1) + " Login");

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back");

        add(new JLabel("Username:"));
        add(userField);
        add(new JLabel("Password:"));
        add(passField);
        add(loginBtn);
        add(registerBtn);
        add(backBtn);

        loginBtn.addActionListener(e -> handleLogin(userType, userField.getText(), new String(passField.getPassword())));
        registerBtn.addActionListener(e -> registerPage(userType));
        backBtn.addActionListener(e -> setupHomePage());

        refreshUI();
    }

    private void registerPage(String userType) {
        resetLayout(6, 2);
        setTitle("Register as " + userType);

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JTextField fnameField = new JTextField();
        JTextField lnameField = new JTextField();
        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back");

        add(new JLabel("Username:"));
        add(userField);
        add(new JLabel("Password:"));
        add(passField);
        add(new JLabel("First Name:"));
        add(fnameField);
        add(new JLabel("Last Name:"));
        add(lnameField);
        add(registerBtn);
        add(backBtn);

        registerBtn.addActionListener(e -> {
            try {
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO " + userType + "s(username, password, firstname, lastname) VALUES (?,?,?,?)");
                ps.setString(1, userField.getText());
                ps.setString(2, new String(passField.getPassword()));
                ps.setString(3, fnameField.getText());
                ps.setString(4, lnameField.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Registered successfully!");
                loginPage(userType);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Registration error: " + ex.getMessage());
            }
        });

        backBtn.addActionListener(e -> loginPage(userType));

        refreshUI();
    }

    private void handleLogin(String userType, String username, String password) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM " + userType + "s WHERE username=? AND password=?");
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                if (userType.equals("student")) studentDashboard(username);
                else professorDashboard(username);
            } else JOptionPane.showMessageDialog(this, "Invalid credentials!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Login error: " + ex.getMessage());
        }
    }

    private void adminLoginPage() {
        resetLayout(3, 2);
        setTitle("Admin Login");

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        JButton backBtn = new JButton("Back");

        add(new JLabel("Admin Username:"));
        add(userField);
        add(new JLabel("Password:"));
        add(passField);
        add(loginBtn);
        add(backBtn);

        loginBtn.addActionListener(e -> {
            if (userField.getText().equals("admin") && new String(passField.getPassword()).equals("admin123"))
                adminDashboard();
            else JOptionPane.showMessageDialog(this, "Invalid admin credentials!");
        });

        backBtn.addActionListener(e -> setupHomePage());
        refreshUI();
    }

    private void studentDashboard(String username) {
        resetLayout(5, 1);
        setTitle("Student Dashboard - " + username);

        JButton viewCoursesBtn = new JButton("View All Courses");
        JButton registerCourseBtn = new JButton("Add Course");
        JButton dropCourseBtn = new JButton("Drop Course");
        JButton myCoursesBtn = new JButton("View Registered Courses");
        JButton logoutBtn = new JButton("Logout");

        add(viewCoursesBtn);
        add(registerCourseBtn);
        add(dropCourseBtn);
        add(myCoursesBtn);
        add(logoutBtn);

        viewCoursesBtn.addActionListener(e -> showTable("SELECT * FROM courses"));
        registerCourseBtn.addActionListener(e -> registerForCourse(username));
        dropCourseBtn.addActionListener(e -> dropCourse(username));
        myCoursesBtn.addActionListener(e ->
                showTable("SELECT c.* FROM courses c JOIN registrations r ON c.id=r.course_id WHERE r.student_username='" + username + "'"));
        logoutBtn.addActionListener(e -> setupHomePage());

        refreshUI();
    }

    private void professorDashboard(String username) {
        resetLayout(4, 1);
        setTitle("Professor Dashboard - " + username);

        JButton viewCoursesBtn = new JButton("View All Courses");
        JButton teachBtn = new JButton("Select Course to Teach");
        JButton viewOfferingBtn = new JButton("View Course Offering Register");
        JButton logoutBtn = new JButton("Logout");

        add(viewCoursesBtn);
        add(teachBtn);
        add(viewOfferingBtn);
        add(logoutBtn);

        viewCoursesBtn.addActionListener(e -> showTable("SELECT * FROM courses"));
        teachBtn.addActionListener(e -> assignCourse(username));
        viewOfferingBtn.addActionListener(e ->
                showTable("SELECT c.id, c.name, r.student_username FROM courses c JOIN registrations r ON c.id=r.course_id JOIN teaches t ON c.id=t.course_id WHERE t.professor_username='" + username + "'"));
        logoutBtn.addActionListener(e -> setupHomePage());

        refreshUI();
    }

    private void adminDashboard() {
        resetLayout(5, 1);
        setTitle("Admin Dashboard");

        JButton addCourseBtn = new JButton("Create New Course");
        JButton modifyCourseBtn = new JButton("Modify Course");
        JButton removeCourseBtn = new JButton("Remove Course");
        JButton viewCoursesBtn = new JButton("View All Courses");
        JButton logoutBtn = new JButton("Logout");

        add(addCourseBtn);
        add(modifyCourseBtn);
        add(removeCourseBtn);
        add(viewCoursesBtn);
        add(logoutBtn);

        addCourseBtn.addActionListener(e -> createCourse());
        modifyCourseBtn.addActionListener(e -> modifyCourse());
        removeCourseBtn.addActionListener(e -> removeCourse());
        viewCoursesBtn.addActionListener(e -> showTable("SELECT * FROM courses"));
        logoutBtn.addActionListener(e -> setupHomePage());

        refreshUI();
    }

    private void showTable(String query) {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);
            JTable table = new JTable(buildTableModel(rs));
            JScrollPane scroll = new JScrollPane(table);
            scroll.setPreferredSize(new Dimension(500, 300));
            JOptionPane.showMessageDialog(this, scroll, "Table View", JOptionPane.PLAIN_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void registerForCourse(String username) {
        String courseId = JOptionPane.showInputDialog(this, "Enter Course ID to Register:");
        try {
            PreparedStatement check = conn.prepareStatement("SELECT * FROM courses WHERE id=?");
            check.setString(1, courseId);
            ResultSet rs = check.executeQuery();
            if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "Course does not exist!");
                return;
            }
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO registrations(student_username, course_id) VALUES (?, ?)");
            ps.setString(1, username);
            ps.setString(2, courseId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Course registered successfully!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Registration error: " + e.getMessage());
        }
    }

    private void dropCourse(String username) {
        String courseId = JOptionPane.showInputDialog(this, "Enter Course ID to Drop:");
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM registrations WHERE student_username=? AND course_id=?");
            ps.setString(1, username);
            ps.setString(2, courseId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Course dropped successfully!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void assignCourse(String username) {
        String courseId = JOptionPane.showInputDialog(this, "Enter Course ID to Teach:");
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO teaches(professor_username, course_id) VALUES (?, ?)");
            ps.setString(1, username);
            ps.setString(2, courseId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Course assigned successfully!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error assigning course: " + e.getMessage());
        }
    }

    private void createCourse() {
        String id = JOptionPane.showInputDialog(this, "Enter Course ID:");
        String name = JOptionPane.showInputDialog(this, "Enter Course Name:");
        String instructor = JOptionPane.showInputDialog(this, "Enter Instructor Name:");
        String capacity = JOptionPane.showInputDialog(this, "Enter Capacity:");
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO courses(id, name, instructor, capacity) VALUES (?, ?, ?, ?)");
            ps.setString(1, id);
            ps.setString(2, name);
            ps.setString(3, instructor);
            ps.setInt(4, Integer.parseInt(capacity));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Course added successfully!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void modifyCourse() {
        String id = JOptionPane.showInputDialog(this, "Enter Course ID to Modify:");
        String newName = JOptionPane.showInputDialog(this, "Enter New Course Name:");
        try {
            PreparedStatement ps = conn.prepareStatement("UPDATE courses SET name=? WHERE id=?");
            ps.setString(1, newName);
            ps.setString(2, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Course updated!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void removeCourse() {
        String id = JOptionPane.showInputDialog(this, "Enter Course ID to Remove:");
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM courses WHERE id=?");
            ps.setString(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Course removed!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private static javax.swing.table.TableModel buildTableModel(ResultSet rs) throws SQLException {
        java.sql.ResultSetMetaData metaData = rs.getMetaData();
        java.util.Vector<String> columnNames = new java.util.Vector<>();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            columnNames.add(metaData.getColumnName(column));
        }

        java.util.Vector<java.util.Vector<Object>> data = new java.util.Vector<>();
        while (rs.next()) {
            java.util.Vector<Object> vector = new java.util.Vector<>();
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                vector.add(rs.getObject(columnIndex));
            }
            data.add(vector);
        }

        return new javax.swing.table.DefaultTableModel(data, columnNames);
    }

    private void refreshUI() {
        revalidate();
        repaint();
        setSize(600, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CourseRegistrationSystem::new);
    }
}
