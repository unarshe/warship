
import com.example.lab.SafeMessage;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class CreateMessage {
  public static void main(String[] args) throws Exception {
    SafeMessage message =
      new SafeMessage("\033[2J");

    try (ObjectOutputStream out =
        new ObjectOutputStream(
          new FileOutputStream("message.bin")
          )
        ) {
      out.writeObject(message);
        }
    System.out.println("Done");
  }
}
