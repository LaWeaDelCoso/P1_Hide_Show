import java.io.*;
import java.nio.charset.StandardCharsets;

public class Service {

    private static final String MARK = "♣♣";
    private static final byte[] MARK_BYTES = MARK.getBytes(StandardCharsets.UTF_8);

    public void hide(BMPImage image, String message) throws Exception {

        String full = MARK + message + MARK;
        byte[] data = full.getBytes(StandardCharsets.UTF_8);
        byte[] pixels = image.getPixelData();

        int neededBits = data.length * 8;
        if (neededBits > image.getCapacityBits())
            throw new Exception("La imagen no tiene suficiente capacidad.");

        int bitIndex = 0;
        int width = image.getWidth();
        int height = Math.abs(image.getHeight());
        int rowSize = image.getRowSize();

        for (int row = 0; row < height && bitIndex < neededBits; row++) {

            int rowStart = row * rowSize;

            for (int col = 0; col < width * 3 && bitIndex < neededBits; col++) {

                int byteIndex = rowStart + col;

                int bytePos = bitIndex / 8;
                int bitPos = 7 - (bitIndex % 8);
                int bit = (data[bytePos] >> bitPos) & 1;

                pixels[byteIndex] = (byte) ((pixels[byteIndex] & 0xFE) | bit);

                bitIndex++;
            }
        }
    }

    public String show(BMPImage image) throws Exception {

        byte[] pixels = image.getPixelData();
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        int width = image.getWidth();
        int height = Math.abs(image.getHeight());
        int rowSize = image.getRowSize();

        int currentByte = 0;
        int bitCount = 0;

        boolean startFound = false;

        for (int row = 0; row < height; row++) {

            int rowStart = row * rowSize;

            for (int col = 0; col < width * 3; col++) {

                int byteIndex = rowStart + col;
                int bit = pixels[byteIndex] & 1;

                currentByte = (currentByte << 1) | bit;
                bitCount++;

                if (bitCount == 8) {
                    buffer.write(currentByte);
                    byte[] currentData = buffer.toByteArray();

                    if (!startFound) {
                        if (endsWith(currentData, MARK_BYTES)) {
                            startFound = true;
                            buffer.reset();
                        }
                    } else {
                        if (endsWith(currentData, MARK_BYTES)) {
                            byte[] messageBytes = removeTrailingMark(currentData);
                            return new String(messageBytes, StandardCharsets.UTF_8);
                        }
                    }

                    currentByte = 0;
                    bitCount = 0;
                }
            }
        }

        throw new Exception("No se encontró mensaje oculto.");
    }

    private boolean endsWith(byte[] data, byte[] suffix) {
        if (data.length < suffix.length) return false;
        for (int i = 0; i < suffix.length; i++) {
            if (data[data.length - suffix.length + i] != suffix[i])
                return false;
        }
        return true;
    }

    private byte[] removeTrailingMark(byte[] data) {
        byte[] result = new byte[data.length - MARK_BYTES.length];
        System.arraycopy(data, 0, result, 0, result.length);
        return result;
    }
}