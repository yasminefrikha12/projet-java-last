Statement stmt = conn.createStatement();
stmt.executeUpdate("CREATE TABLE IF NOT EXISTS test(id INTEGER PRIMARY KEY, nom TEXT);");
stmt.executeUpdate("INSERT INTO test(nom) VALUES('Alice');");
ResultSet rs = stmt.executeQuery("SELECT * FROM test;");
while(rs.next()) {
    System.out.println(rs.getInt("id") + " : " + rs.getString("nom"));
}
rs.close();
stmt.close();