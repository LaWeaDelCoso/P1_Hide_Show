import java.io.*;


public class BMPImage {

    private byte[] header;
    private byte[] pixelData;
    private int width;
    private int height;
    private int dataOffset;
    private int rowSize;

    public BMPImage(File file) throws IOException {
        load(file);
    }

    private void load(File file) throws IOException {

        try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {

            byte[] fileHeader = new byte[14];
            raf.readFully(fileHeader);

            byte[] infoHeader = new byte[40];
            raf.readFully(infoHeader);

            dataOffset = littleEndianToInt(fileHeader, 10);
            width = littleEndianToInt(infoHeader, 4);
            height = littleEndianToInt(infoHeader, 8);
            int bitsPerPixel = littleEndianToShort(infoHeader, 14);

            if (bitsPerPixel != 24)
                throw new IllegalArgumentException("Solo se permiten BMP de 24 bits");

            rowSize = (width * 3 + 3) & ~3; // padding a múltiplo de 4
            int imageSize = rowSize * Math.abs(height);

            header = new byte[dataOffset];
            raf.seek(0);
            raf.readFully(header);

            pixelData = new byte[imageSize];
            raf.seek(dataOffset);
            raf.readFully(pixelData);

        }

    }

    public byte[] getPixelData() {
        return pixelData;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getRowSize() {
        return rowSize;
    }

    public int getCapacityBits() {
        return width * Math.abs(height) * 3;
    }

    public void save(File outFile) throws IOException {

        try (FileOutputStream fos = new FileOutputStream(outFile)) {
            fos.write(header);
            fos.write(pixelData);
        }

    }

    private int littleEndianToInt(byte[] bytes, int offset) {

        return (bytes[offset] & 0xFF) |
                ((bytes[offset + 1] & 0xFF) << 8) |
                ((bytes[offset + 2] & 0xFF) << 16) |
                ((bytes[offset + 3] & 0xFF) << 24);
                
    }

    private int littleEndianToShort(byte[] bytes, int offset) {
        return (bytes[offset] & 0xFF) |
                ((bytes[offset + 1] & 0xFF) << 8);
    }
}