<%@ page import="java.sql.*" %>
<%@ page import="java.io.*" %>
<%
    String result = "Testing DB Connection...<br>";
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        result += "Driver found.<br>";
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/fashion_store", "root", "root123");
        result += "Connected.<br>";
        PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM products");
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            result += "Total products: " + rs.getInt(1) + "<br>";
        }
        
        ps = con.prepareStatement("SELECT id, is_active FROM products LIMIT 1");
        rs = ps.executeQuery();
        if (rs.next()) {
            result += "First product active status: " + rs.getBoolean("is_active") + "<br>";
        }

        con.close();
    } catch (Exception e) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        e.printStackTrace(pw);
        result += "Error: <pre>" + sw.toString() + "</pre>";
    }
    out.print(result);
%>
