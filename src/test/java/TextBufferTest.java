import fr.einfolearning.tp2.metiers.TextBuffer;
import org.junit.Assert;
import org.junit.Test;

public class TextBufferTest {

    @Test
    public void should_return_correct_to_string(){
        // Arrange
        TextBuffer myBuffer = new TextBuffer("Hello world");
        String expected = "Hello world";

        // Act
        String actual = myBuffer.toString();

        // Assert
        Assert.assertEquals(expected,actual);
    }


}
