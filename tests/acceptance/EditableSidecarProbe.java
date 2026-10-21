import com.spire.presentation.FileFormat;
import com.spire.presentation.IAutoShape;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.Presentation;
import java.nio.file.Files;
import java.nio.file.Path;

/** Verifies that each visual export can ship a reopenable, editable PPTX companion. */
public final class EditableSidecarProbe {
   private static final FileFormat[] FORMATS = {
      FileFormat.PDF,
      FileFormat.PPTX_2019,
      FileFormat.HTML,
      FileFormat.ODP,
      FileFormat.TIFF,
      FileFormat.XPS,
      FileFormat.PPT,
      FileFormat.PPS,
      FileFormat.OFD
   };

   private static final String[] NAMES = {
      "pdf", "pptx", "html", "odp", "tiff", "xps", "ppt", "pps", "ofd"
   };

   private static final String[] EXTENSIONS = {
      ".pdf", ".pptx", ".html", ".odp", ".tiff", ".xps", ".ppt", ".pps", ".ofd"
   };

   public static void main(String[] args) throws Exception {
      Path input = Path.of(args[0]);
      Path outputDirectory = Path.of(args[1]);
      Files.createDirectories(outputDirectory);

      Presentation source = new Presentation();
      source.loadFromFile(input.toString());
      int expectedSlides = source.getSlides().getCount();
      source.dispose();
      for (int i = 0; i < FORMATS.length; i++) {
         Presentation conversion = new Presentation();
         conversion.loadFromFile(input.toString());
         Path output = outputDirectory.resolve(NAMES[i] + EXTENSIONS[i]);
         String editablePath;
         try {
            editablePath = conversion.saveToFileWithEditableSource(output.toString(), FORMATS[i], input.toString());
         } finally {
            conversion.dispose();
         }
         Path editable = Path.of(editablePath);
         if (!Files.isRegularFile(output) || Files.size(output) == 0) {
            throw new AssertionError("missing visual export: " + output);
         }
         if (!editable.equals(outputDirectory.resolve(NAMES[i] + EXTENSIONS[i] + ".editable.pptx"))
               || !Files.isRegularFile(editable) || Files.size(editable) == 0) {
            throw new AssertionError("missing or misnamed editable companion: " + editable);
         }
         if (Files.mismatch(input, editable) != -1) {
            throw new AssertionError("editable companion differs from the source PPTX: " + NAMES[i]);
         }

         int[] textShapeLocation;
         Presentation reopened = new Presentation();
         try {
            reopened.loadFromFile(editable.toString());
            if (reopened.getSlides().getCount() != expectedSlides) {
               throw new AssertionError("slide count changed for " + NAMES[i]);
            }
            textShapeLocation = findFirstTextShape(reopened);
            IAutoShape editableShape = (IAutoShape)reopened.getSlides().get(textShapeLocation[0])
                  .getShapes().get(textShapeLocation[1]);
            editableShape.getTextFrame().setText("Editable sidecar round trip");
            Path roundTrip = outputDirectory.resolve(NAMES[i] + ".roundtrip.pptx");
            reopened.saveToFile(roundTrip.toString(), FileFormat.PPTX_2019);
         } finally {
            reopened.dispose();
         }

         Presentation roundTripped = new Presentation();
         try {
            roundTripped.loadFromFile(outputDirectory.resolve(NAMES[i] + ".roundtrip.pptx").toString());
            IAutoShape shape = (IAutoShape)roundTripped.getSlides().get(textShapeLocation[0])
                  .getShapes().get(textShapeLocation[1]);
            if (!"Editable sidecar round trip".equals(shape.getTextFrame().getText())) {
               throw new AssertionError("edited text did not survive save/reopen for " + NAMES[i]);
            }
         } finally {
            roundTripped.dispose();
         }

         System.out.println("PASS " + NAMES[i] + " -> editable PPTX; slides=" + expectedSlides
               + "; edited text saved and reopened");
      }
   }

   private static int[] findFirstTextShape(Presentation presentation) {
      for (int slideIndex = 0; slideIndex < presentation.getSlides().getCount(); slideIndex++) {
         for (int shapeIndex = 0; shapeIndex < presentation.getSlides().get(slideIndex).getShapes().getCount(); shapeIndex++) {
            Object shape = presentation.getSlides().get(slideIndex).getShapes().get(shapeIndex);
            if (shape instanceof IAutoShape) {
               ITextFrameProperties textFrame = ((IAutoShape)shape).getTextFrame();
               if (textFrame != null && textFrame.getText() != null && !textFrame.getText().isEmpty()) {
                  return new int[]{slideIndex, shapeIndex};
               }
            }
         }
      }
      throw new AssertionError("presentation contains no editable text shape");
   }
}
