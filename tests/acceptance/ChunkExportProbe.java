import java.nio.file.Files;
import java.nio.file.Path;
import java.lang.reflect.Method;

/** Export a consecutive slide range through the public Presentation API. */
public final class ChunkExportProbe {
    public static void main(String[] args) throws Exception {
        if (args.length != 5) {
            throw new IllegalArgumentException(
                    "usage: input.pptx output.pdf firstZeroBased count fileFormatOrdinal");
        }

        int first = Integer.parseInt(args[2]);
        int count = Integer.parseInt(args[3]);
        int formatOrdinal = Integer.parseInt(args[4]);
        Class<?> presentationType = Class.forName("com.spire.presentation.Presentation");
        Class<?> formatType = Class.forName("com.spire.presentation.FileFormat");
        Object presentation = presentationType.getConstructor().newInstance();
        try {
            presentationType.getMethod("loadFromFile", String.class).invoke(presentation, args[0]);
            Object slides = presentationType.getMethod("getSlides").invoke(presentation);
            Class<?> slidesType = slides.getClass();
            int total = (int) slidesType.getMethod("getCount").invoke(slides);
            if (first < 0 || count < 1 || first + count > total) {
                throw new IllegalArgumentException("invalid slide range for " + total + " slides");
            }

            Method removeAt = slidesType.getMethod("removeAt", int.class);
            for (int index = total - 1; index >= first + count; index--) {
                removeAt.invoke(slides, index);
            }
            for (int index = first - 1; index >= 0; index--) {
                removeAt.invoke(slides, index);
            }
            int remaining = (int) slidesType.getMethod("getCount").invoke(slides);
            if (remaining != count) {
                throw new AssertionError("remaining slides: " + remaining);
            }

            Object format = ((Object[]) formatType.getMethod("values").invoke(null))[formatOrdinal];
            presentationType.getMethod("saveToFile", String.class, formatType)
                    .invoke(presentation, args[1], format);
            long bytes = Files.size(Path.of(args[1]));
            if (bytes <= 22) {
                throw new AssertionError("invalid or empty export: " + bytes + " bytes");
            }
            System.out.println("input=" + total + " first=" + first + " count=" + remaining
                    + " format=" + format + " bytes=" + bytes);
        } finally {
            presentationType.getMethod("dispose").invoke(presentation);
        }
    }
}
