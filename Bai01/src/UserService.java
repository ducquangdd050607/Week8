/* 
public class UserService {
    public User findById(int id) {
        return null; 
    }

    public void sendWelcomeEmail(User user) { }

    public void sendPasswordResetEmail(User user) { }

    public void renderUserProfile(User user) { }

    public String exportUserToCsv(User user) {
        return null; 
    }
    
}
    
1 class làm quá nhiều việc => 1 việc (phương thức) gặp lỗi là crash cả class
=> Viết lại: tách từng chức năng (phương thức) thành từng class chuyên biệt 
*/
class UserRepository {
    public User findById(int id) {
        return null;  }
}
class UserEmailService {
    public void sendWelcomeEmail(User user) {  }
    public void sendPasswordResetEmail(User user) {  }
}
class UserView {
    public void renderUserProfile(User user) {  }
}
class UserExportService {
    public String exportUserToCsv(User user) {
        return null;  }
}