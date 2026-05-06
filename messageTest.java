
public class messageTest {

    @Test
    public void testMessageLengthSuccess() {
        Message msg = new Message("+27718693002", "Hello", 0);
        assertTrue(msg!= null);
    }

    @Test
    public void testMessageLengthFailure() {
        String longMessage = "A".repeat(260);
        assertTrue(longMessage.length() > 250);
    }

    @Test
    public void testRecipientSuccess() {
        Message msg = new Message("+27718693002", "Hi", 0);
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    @Test
    public void testRecipientFailure() {
        Message msg = new Message("08575975889", "Hi", 0);
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code.", msg.checkRecipientCell());
    }

    @Test
    public void testMessageHash() {
        Message msg = new Message("+27718693002", "Hi tonight", 0);
        String hash = msg.createMessageHash();
        assertTrue(hash.contains("HI") && hash.contains("TONIGHT"));
    }

    @Test
    public void testMessageIDCreated() {
        Message msg = new Message("+27718693002", "Hello", 0);
        assertEquals(10, msg.getMessageID().length());
    }

    @Test
    public void testSendMessageOption() {
        Message msg = new Message("+27718693002", "Hello", 0);
        assertEquals("Message successfully sent.", msg.sentMessage());
    }

    private void assertTrue(boolean b) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private void assertEquals(@SuppressWarnings("unused") String cell_phone_number_successfully_captured, @SuppressWarnings("unused") String checkRecipientCell) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private void assertEquals(@SuppressWarnings("unused") int i, @SuppressWarnings("unused") int length) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}