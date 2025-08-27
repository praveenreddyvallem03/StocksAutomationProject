package utilities;

import java.io.*;
import java.nio.charset.StandardCharsets;

public final class ConsoleCapture {
    private static PrintStream originalOut;
    private static PrintStream originalErr;
    private static PrintStream teeStream;
    private static FileOutputStream fileOut;

    private ConsoleCapture() {}

    public static synchronized void start(String logPath) {
        if (teeStream != null) return;
        try {
            originalOut = System.out;
            originalErr = System.err;
            fileOut = new FileOutputStream(logPath, false);

            OutputStream tee = new OutputStream() {
                @Override public void write(int b) throws IOException { originalOut.write(b); fileOut.write(b); }
                @Override public void write(byte[] b) throws IOException { originalOut.write(b); fileOut.write(b); }
                @Override public void write(byte[] b, int off, int len) throws IOException {
                    originalOut.write(b, off, len);
                    fileOut.write(b, off, len);
                }
                @Override public void flush() throws IOException { originalOut.flush(); fileOut.flush(); }
                @Override public void close() throws IOException { fileOut.close(); }
            };

            teeStream = new PrintStream(tee, true, StandardCharsets.UTF_8);
            System.setOut(teeStream);
            System.setErr(teeStream);
            System.out.println("[ConsoleCapture] Started. Logging to: " + logPath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to start console capture", e);
        }
    }

    public static synchronized void stop() {
        if (teeStream == null) return;
        try {
            System.setOut(originalOut);
            System.setErr(originalErr);
            teeStream.flush();
            teeStream.close();
        } catch (Exception ignored) {
        } finally {
            teeStream = null;
            fileOut = null;
        }
    }
}