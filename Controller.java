import java.io.*;
import java.nio.charset.StandardCharsets;


public class Controller {

    private final Service service = new Service();

    public void hide(File bmpFile, File txtFile) throws Exception {

        if (bmpFile == null || txtFile == null)
            throw new Exception("Debe seleccionar imagen y archivo TXT.");

        BMPImage image = new BMPImage(bmpFile);
        String message = new String(java.nio.file.Files.readAllBytes(txtFile.toPath()), StandardCharsets.UTF_8);

        service.hide(image, message);

        File out = new File(bmpFile.getParent(), removeExt(bmpFile.getName()) + "_h.bmp");
        image.save(out);

    }

    public void show(File bmpFile) throws Exception {

        if (bmpFile == null)
            throw new Exception("Debe seleccionar imagen.");

        BMPImage image = new BMPImage(bmpFile);
        String message = service.show(image);

        File out = new File(bmpFile.getParent(), removeExt(bmpFile.getName()) + "_s.txt");
        try (FileWriter fw = new FileWriter(out)) {
            fw.write(message);
        }
        
    }

    private String removeExt(String name) {
        int i = name.lastIndexOf('.');
        return (i > 0) ? name.substring(0, i) : name;
    }
}