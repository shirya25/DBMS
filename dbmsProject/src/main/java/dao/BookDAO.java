package dao;


import model.Book;
import util.DBConnection;
import java.sql.*;
import java.util.*;


public class BookDAO {
public void addBook(Book b) throws SQLException {
String sql = "INSERT INTO books (title, author, publisher_id, copies) VALUES (?, ?, ?, ?)";
try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
ps.setString(1, b.getTitle());
ps.setString(2, b.getAuthor());
if (b.getPublisherId() == 0) ps.setNull(3, Types.INTEGER); else ps.setInt(3, b.getPublisherId());
ps.setInt(4, b.getCopies());
ps.executeUpdate();
}
}


public List<Book> getAll() throws SQLException {
List<Book> list = new ArrayList<>();
String sql = "SELECT * FROM books";
try (Connection c = DBConnection.getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
while (rs.next()) {
Book b = new Book();
b.setBookId(rs.getInt("book_id"));
b.setTitle(rs.getString("title"));
b.setAuthor(rs.getString("author"));
b.setPublisherId(rs.getInt("publisher_id"));
b.setCopies(rs.getInt("copies"));
list.add(b);
}
}
return list;
}


public Book findById(int id) throws SQLException {
String sql = "SELECT * FROM books WHERE book_id=?";
try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
ps.setInt(1, id);
try (ResultSet rs = ps.executeQuery()) {
if (rs.next()) {
Book b = new Book();
b.setBookId(rs.getInt("book_id"));
b.setTitle(rs.getString("title"));
b.setAuthor(rs.getString("author"));
b.setPublisherId(rs.getInt("publisher_id"));
b.setCopies(rs.getInt("copies"));
return b;
}
}
}
return null;
}


public void updateCopies(int bookId, int delta) throws SQLException {
String sql = "UPDATE books SET copies = copies + ? WHERE book_id = ?";
try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)){
ps.setInt(1, delta);
ps.setInt(2, bookId);
ps.executeUpdate();
}
}
}