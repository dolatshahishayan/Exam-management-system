package ir.maktabsharif.utility;

import ir.maktabsharif.model.User;
import lombok.Getter;

public class Session {
    @Getter
    private static User currentUser;

    public static void setCurrentUser(User currentUser) {
        Session.currentUser = currentUser;
    }
}
