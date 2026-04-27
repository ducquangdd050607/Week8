/* 
public class Report {
    private String title;
    private String content;
    private String authorEmail;
    private String authorName;
    private String authorPhone;
    private String authorAddress;
}
    
1 class chứa quá nhiều thuộc tính không liên quan, cụ thể các thuộc tính của Author trong khi đây là Report
=> Viết lại: Tách các thuộc tính Author thành 1 class riêng biệt 
*/
class Author {
    private String name;
    private String email;
    private String phone;
    private String address;
    
    // Nên có các getters (và nếu cần thì setters) ở đây
}

class Report {
    private String title;
    private String content;
    
    // Cần các thuộc tính Author thì gọi hẳn 1 Object ra là xong
    private Author author; 
}