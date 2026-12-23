//  Definition of Stream
// A Stream in Java is a sequence of data that flows from a source to a destination.
// A stream provides a common way to read or write data.
// For example:
// •	When we read a file, data flows from the file to the Java program.
// •	When we write to a file, data flows from the Java program to the file.
// Basic Stream Structure



//              INPUT STREAM
//                   |
//        Source (Keyboard / File)
//                   |
//              Java Program
                   



//              OUTPUT STREAM
//                    |
//              Java Program
//                   |
//        Destination (Console / File)






// 3. Types of Streams in Java
// Java I/O streams are mainly divided into two categories:
// 1.	Byte Streams
// 2.	Character Streams
// Classification of Java I/O Streams
//                                        Java I/O Streams
//                                              |
//                 +----------------------------+---------------------+
//                 |                                                  |
//           Byte Streams                                       Character Streams
//                 |                                                  |
//      +-----+----------+                                      +-----+--------+
//      |                |                                      |              |
//    Input              Output                                Reader        Writer
//   Stream            Stream  	                                 |               |
//      |                 |                                      |               |
//  InputStream    OutputStream                                  Reader         Writer
//    Classes           Classes                                   Classes      Classes




// No.	Class	                  |      Type	                    |      Purpose
// 1	File	                  |      File utility               |    Represents file and directory paths and supports file operations.
// 2	FileInputStream	          |     Byte Input	                |    Reads bytes from a file.
// 3	FileOutputStream	      |     Byte Output	                |    Writes bytes to a file.
// 4	FileReader                |     Character Input             |    Reads characters from a file.
// 5	FileWriter	              |     Character Output	        |    Writes characters to a file.
// 6	BufferedInputStream	      |    Buffered Byte Input	        |    Improves byte input efficiency using a buffer.
// 7	BufferedOutputStream	  |    Buffered Byte Output      	|    Improves byte output efficiency using a buffer.
// 8	BufferedReader	          |    Buffered Character Input	    |    Reads text efficiently and provides readLine().
// 9	BufferedWriter	          |    Buffered Character Output	|    Writes text efficiently using a buffer.
// 10	PrintStream               |  	Output	                    |    Prints formatted representations of values.
// 11	PrintWriter	Character     |      Output                   	|    Writes formatted text.
// 12	DataInputStream	          |     Data Input	                |    Reads Java primitive data types from a stream.
// 13	DataOutputStream	      |     Data Output	                |    Writes Java primitive data types to a stream.
// 14	ObjectInputStream	      |     Object Input              	|    Reads serialized objects.
// 15	ObjectOutputStream	      |     Object Output	            |    Writes serialized objects.
// 16	ByteArrayInputStream	  |     Byte Input	                |    Reads bytes from an in-memory byte array.
// 17	ByteArrayOutputStream	  |     Byte Output	                |    Writes bytes into an in-memory byte array.


// A. FileInputStream & FileOutputStream (Direct Byte File I/O)
// Used for reading and writing raw bytes directly to/from binary files.



// import java.io.FileInputStream;
// import java.io.FileOutputStream;
// import java.io.IOException;

// public class FileByteExample {
//     public static void main(String[] args) {
//         try (FileInputStream fis = new FileInputStream("logo.png");
// FileOutputStream fos = new FileOutputStream                ("logo_copy.png")) {
            
//             int byteData;
//             while ((byteData = fis.read()) != -1) {
//                 fos.write(byteData);   }
//             System.out.println("Binary file copied byte-by-byte.");
//         } catch (IOException e) {
//             e.printStackTrace();   }  }  }


//--------------------------------------------------------------------------


// B. BufferedInputStream & BufferedOutputStream (High-Speed Buffered Byte I/O)

// Wraps file streams to read and write chunks in memory, avoiding slow disk reads on every single byte.

// import java.io.BufferedInputStream;
// import java.io.BufferedOutputStream;
// import java.io.FileInputStream;
// import java.io.FileOutputStream;
// import java.io.IOException;

// public class BufferedByteExample {
//     public static void main(String[] args) {
// try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream("video.mp4"));
// BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("video_backup.mp4"))) {
            
//             byte[] buffer = new byte[8192]; // 8 KB buffer
//             int bytesRead;
//             while ((bytesRead = bis.read(buffer)) != -1) {
//                 bos.write(buffer, 0, bytesRead);
//             }
//             System.out.println("Large binary file copied efficiently.");
//         } catch (IOException e) {
//             e.printStackTrace();
//         }    }  }


//--------------------------------------------------------------------------
// C. ByteArrayInputStream & ByteArrayOutputStream (In-Memory Byte Operations)

// Used when manipulating binary data directly in RAM without creating temporary files on disk.

// import java.io.ByteArrayInputStream;
// import java.io.ByteArrayOutputStream;
// import java.io.IOException;

// public class ByteArrayExample {
//     public static void main(String[] args) throws IOException {
// // Writing bytes to an in-memory buffer
//         ByteArrayOutputStream baos = new ByteArrayOutputStream();
//         baos.write("Hello Memory!".getBytes());
//         byte[] memoryBytes = baos.toByteArray();
// // Reading bytes back from memory
//         ByteArrayInputStream bais = new ByteArrayInputStream(memoryBytes);
//         int b;
//         while ((b = bais.read()) != -1) {
//             System.out.print((char) b);   }   }   }


//--------------------------------------------------------------------------

// 	Most Used Character Streams (Reader & Writer)

// A. FileReader & FileWriter (Basic Text File I/O)

// Used for simple character-by-character reading and writing of plain text files.

// import java.io.FileReader;
// import java.io.FileWriter;
// import java.io.IOException;

// public class FileCharExample {
//     public static void main(String[] args) {
//         try (FileWriter writer = new FileWriter("notes.txt")) {
//             writer.write("Java Character Streams handle text cleanly.");
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//         try (FileReader reader = new FileReader("notes.txt")) {
//             int ch;
//             while ((ch = reader.read()) != -1) {
//                 System.out.print((char) ch);
//             }
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }
// }



//--------------------------------------------------------------------------
// B. BufferedReader & BufferedWriter (Line-by-Line Text Processing)

// The standard way to read and write text files efficiently using .readLine() and .newLine().

// import java.io.BufferedReader;
// import java.io.BufferedWriter;
// import java.io.FileReader;
// import java.io.FileWriter;
// import java.io.IOException;

// public class BufferedCharExample {
//     public static void main(String[] args) {
//         try (BufferedReader br = new BufferedReader(new FileReader("input.txt"));
//              BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"))) {
            
//             String line;
//             while ((line = br.readLine()) != null) {
//          bw.write(line.toUpperCase());
//          bw.newLine(); // Writes platform-independent line break
//             }
//             System.out.println("Text processed line-by-line.");
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }  }



//--------------------------------------------------------------------------
// C. PrintWriter (Formatted Text Output)
// Used when you want familiar println() and printf() methods to write formatted text into a file.
// Java
// import java.io.FileWriter;
// import java.io.IOException;
// import java.io.PrintWriter;

// public class PrintWriterExample {
//     public static void main(String[] args) {
//         try (PrintWriter pw = new PrintWriter(new FileWriter("report.txt"))) {
//             pw.println("=== Student Report ===");
//             pw.printf("Name: %s | Score: %d%%%n", "Shreyash", 95);
//             System.out.println("Formatted report written.");
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }
// }




//--------------------------------------------------------------------------
// D. InputStreamReader & OutputStreamWriter (Byte-to-Character Bridge with Encoding)

// Bridges byte streams (like System.in or file byte streams) with character streams while enforcing a specific character encoding like UTF-8.

// import java.io.BufferedReader;
// import java.io.FileOutputStream;
// import java.io.IOException;
// import java.io.InputStreamReader;
// import java.io.OutputStreamWriter;
// import java.nio.charset.StandardCharsets;

// public class StreamBridgeExample {
//     public static void main(String[] args) throws IOException {
//  // Bridge byte-based System.in to a character-based BufferedReader
//   BufferedReader consoleReader = new BufferedReader(
//          new InputStreamReader(System.in, StandardCharsets.UTF_8));
        
//         System.out.print("Enter a message: ");
//         String msg = consoleReader.readLine();

//         // Bridge character output to a UTF-8 encoded FileOutputStream
//    try (OutputStreamWriter osw = new OutputStreamWriter(
//    new FileOutputStream("utf8_log.txt"), StandardCharsets.UTF_8)) {
//             osw.write("Saved with UTF-8: " + msg);
//         }    }    }


