import ServerException.InvalidInputException;
import ServerException.UserNotFoundException;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.util.*;

public class SocialServerTest {

    @BeforeAll
    static void setup() throws IOException {
        // Setup dummy data for testing
        try (PrintWriter pw = new PrintWriter("./Database/Data/userInfo.txt")) {
            pw.println("testUser | testPass | testProfile | testBio");
        }
        try (PrintWriter pw = new PrintWriter("./Database/Data/friends.txt")) {
            pw.println("testUser | friend1 | friend2");
        }
        try (PrintWriter pw = new PrintWriter("./Database/Data/blocked.txt")) {
            pw.println("testUser | blockedUser1");
        }
        try (PrintWriter pw = new PrintWriter("./Database/Data/msgs.txt")) {
            pw.println("testUser | friend1 ; Hello there!#S#");
        }
    }

    @AfterAll
    static void cleanup() {
        // Clean up dummy files after testing
        new File("./Database/Data/userInfo.txt").delete();
        new File("./Database/Data/friends.txt").delete();
        new File("./Database/Data/blocked.txt").delete();
        new File("./Database/Data/msgs.txt").delete();
    }

    @Test
    void testCheckUser() {
        assertTrue(SocialServer.checkUser("testUser"));
        assertFalse(SocialServer.checkUser("nonExistentUser"));
    }

    @Test
    void testGetUser() throws Exception {
        String expected = "testUser | testPass | testProfile | testBio";
        assertEquals(expected, SocialServer.getUser("testUser"));
        assertThrows(UserNotFoundException.class, () -> SocialServer.getUser("nonExistentUser"));
    }

    @Test
    void testLoginWithPassword() throws Exception {
        assertTrue(SocialServer.loginWithPassword("testUser", "testPass"));
        assertThrows(InvalidInputException.class, () -> SocialServer.loginWithPassword("testUser", "wrongPass"));
        assertThrows(UserNotFoundException.class, () -> SocialServer.loginWithPassword("nonExistentUser", "testPass"));
    }

    @Test
    void testCheckBlocked() {
        assertTrue(SocialServer.checkBlocked("testUser", "blockedUser1"));
        assertFalse(SocialServer.checkBlocked("testUser", "nonBlockedUser"));
    }

    @Test
    void testGetBlocked() throws Exception {
        List<String> expected = Arrays.asList("blockedUser1");
        assertEquals(expected, SocialServer.getBlocked("testUser"));
        assertThrows(InvalidInputException.class, () -> SocialServer.getBlocked("nonExistentUser"));
    }

    @Test
    void testBlockUser() throws Exception {
        SocialServer.blockUser("testUser", "newBlockedUser");
        assertTrue(SocialServer.checkBlocked("testUser", "newBlockedUser"));
        assertThrows(InvalidInputException.class, () -> SocialServer.blockUser("testUser", "testUser")); // Self-block
    }

    @Test
    void testUnblockUser() throws Exception {
        SocialServer.unblock("testUser", "blockedUser1");
        assertFalse(SocialServer.checkBlocked("testUser", "blockedUser1"));
        assertThrows(InvalidInputException.class, () -> SocialServer.unblock("testUser", "blockedUser1"));
    }

    @Test
    void testCheckFriend() {
        assertTrue(SocialServer.checkFriend("testUser", "friend1"));
        assertFalse(SocialServer.checkFriend("testUser", "nonFriend"));
    }

    @Test
    void testGetFriend() throws Exception {
        List<String> expected = Arrays.asList("friend1", "friend2");
        assertEquals(expected, SocialServer.getFriend("testUser"));
        assertThrows(InvalidInputException.class, () -> SocialServer.getFriend("nonExistentUser"));
    }

    @Test
    void testFriendUser() throws Exception {
        SocialServer.friendUser("testUser", "newFriend");
        assertTrue(SocialServer.checkFriend("testUser", "newFriend"));
        assertThrows(InvalidInputException.class, () -> SocialServer.friendUser("testUser", "testUser")); // Self-friend
    }

    @Test
    void testUnfriendUser() throws Exception {
        SocialServer.unfriend("testUser", "friend1");
        assertFalse(SocialServer.checkFriend("testUser", "friend1"));
        assertThrows(InvalidInputException.class, () -> SocialServer.unfriend("testUser", "friend1")); // Already unfriended
    }

    @Test
    void testCheckUserMessage() {
        assertTrue(SocialServer.checkUserMessage("testUser", "friend1"));
        assertFalse(SocialServer.checkUserMessage("testUser", "nonFriend"));
    }

    @Test
    void testGetMessage() throws Exception {
        String expected = "Hello there!";
        assertEquals(expected, SocialServer.getMessage("testUser", "friend1"));
        assertThrows(InvalidInputException.class, () -> SocialServer.getMessage("testUser", "nonFriend"));
    }

    @Test
    void testSendMessage() throws Exception {
        SocialServer.sendMessage("testUser", "friend2", "New message");
        assertTrue(SocialServer.checkUserMessage("testUser", "friend2"));
    }
}