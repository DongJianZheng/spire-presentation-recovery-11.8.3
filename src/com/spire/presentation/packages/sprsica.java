package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import javax.imageio.IIOException;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;
import javax.swing.SwingUtilities;

public abstract class sprsica extends ImageReader {
   public ImageInputStream spr_u201D_;
   private static final Point spr_u2031_ = new Point(0, 0);

   public void spr_u2511__u2157_/* $VF was: spr┑⅗ */(int i) throws IOException {
      this.spr_u06E9__u2158_/* $VF was: spr۩⅘ */();
      if (i < this.getMinIndex()) {
         throw new IndexOutOfBoundsException(sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u001e7\u0015+PoP>\u0019=9=\u00146\b"));
      }

      int j;
      if ((j = this.getNumImages(false)) != -1 && i >= j) {
         throw new IndexOutOfBoundsException(
            new StringBuilder()
               .insert(0, sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n*\u0007!\u001bd]yC*\u0016)*)\u0002#\u00067Cl"))
               .append(i)
               .append(sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("sNnP"))
               .append(j)
               .append(")")
               .toString()
         );
      }
   }

   public static BufferedImage spr_u2554__u2157_/* $VF was: spr╔⅗ */(ImageReadParam imagereadparam, Iterator<ImageTypeSpecifier> iterator, int i, int j) throws IIOException {
      if (iterator != null && iterator.hasNext()) {
         ImageTypeSpecifier imagetypespecifier = null;
         if (imagereadparam != null) {
            BufferedImage bufferedimage;
            if ((bufferedimage = imagereadparam.getDestination()) != null) {
               boolean flag1 = false;

               boolean flag2;
               while (true) {
                  if (iterator.hasNext()) {
                     ImageTypeSpecifier imagetypespecifier1;
                     int k1;
                     if ((k1 = (imagetypespecifier1 = (ImageTypeSpecifier)iterator.next()).getBufferedImageType()) != 0 && k1 == bufferedimage.getType()) {
                        flag2 = flag1 = true;
                        break;
                     }

                     if (imagetypespecifier1.getSampleModel().getTransferType() != bufferedimage.getSampleModel().getTransferType()
                        || !Arrays.equals(imagetypespecifier1.getSampleModel().getSampleSize(), bufferedimage.getSampleModel().getSampleSize())
                        || imagetypespecifier1.getNumBands() > bufferedimage.getSampleModel().getNumBands()) {
                        continue;
                     }

                     flag2 = flag1 = true;
                     break;
                  }

                  flag2 = flag1;
                  break;
               }

               if (!flag2) {
                  String s2 = sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "46\u0003'\u0019=\u0011'\u0019<\u001es\u0019>\u00114\u0015s\u0016!\u001f>P\u001a\u001d2\u00176\"6\u00117 2\u00022\u001ds\u0014<\u0015 P=\u001f'P>\u0011'\u0013;P?\u00154\u0011?P:\u001d2\u00176$*\u00006\u0003s\u0016!\u001f>P!\u00152\u00146\u0002iPv\u0003"
                  );
                  Object[] aobject2 = new Object[1];
                  boolean flag5 = true;
                  aobject2[0] = bufferedimage;
                  throw new IIOException(String.format(s2, aobject2));
               }

               return bufferedimage;
            }

            imagetypespecifier = imagereadparam.getDestinationType();
         }

         if (imagetypespecifier == null) {
            imagetypespecifier = (ImageTypeSpecifier)iterator.next();
         } else {
            boolean flag = false;

            boolean flag6;
            while (true) {
               if (!iterator.hasNext()) {
                  flag6 = flag;
                  break;
               }

               if (((ImageTypeSpecifier)iterator.next()).equals(imagetypespecifier)) {
                  flag6 = flag = true;
                  break;
               }
            }

            if (!flag6) {
               String s1 = sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "'!\u00100\n*\u00020\n+\rd\u0017=\u0013!C\"\u0011+\u000ed*)\u0002#\u0006\u0016\u0006%\u0007\u0014\u00026\u0002)C \f!\u0010d\r+\u0017d\u000e%\u0017'\u000bd\u000f!\u0004%\u000fd\n)\u0002#\u0006\u0010\u001a4\u00067C\"\u0011+\u000ed\u0011!\u0002 \u00066YdF7"
               );
               Object[] aobject1 = new Object[1];
               boolean flag4 = true;
               aobject1[0] = imagetypespecifier;
               throw new IIOException(String.format(s1, aobject1));
            }
         }

         Rectangle rectangle1 = new Rectangle(0, 0, 0, 0);
         Rectangle rectangle;
         Rectangle rectangle2 = rectangle = new Rectangle(0, 0, 0, 0);
         computeRegions(imagereadparam, i, j, null, rectangle1, rectangle);
         int k = rectangle2.x + rectangle.width;
         int l = rectangle.y + rectangle.height;
         long i1;
         if ((i1 = (long)k * l) > 2147483647L) {
            String s = sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7\u0015 \u0004:\u001e2\u0004:\u001f=P$\u00197\u0004;PyP;\u0015:\u0017;\u0004sNs9=\u00046\u00176\u0002}=\u0012(\f&\u0012<\u00065iPv\u0014"
            );
            Object[] aobject = new Object[1];
            boolean flag3 = true;
            aobject[0] = i1;
            throw new IIOException(String.format(s, aobject));
         } else {
            long j1;
            if ((j1 = i1 * imagetypespecifier.getSampleModel().getNumDataElements()) > 2147483647L) {
               String s3 = sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0007!\u00100\n*\u00020\n+\rd\u0014-\u00070\u000bdId\u000b!\n#\u000b0CnC7\u0002)\u0013(\u000673!\u0011\u0014\n<\u0006(CzC\r\r0\u0006#\u00066M\t\"\u001c<\u0012\"\b6\u0001YdF "
               );
               Object[] aobject3 = new Object[1];
               boolean flag7 = true;
               aobject3[0] = j1;
               throw new IIOException(String.format(s3, aobject3));
            } else {
               return imagetypespecifier.createBufferedImage(k, l);
            }
         }
      } else {
         throw new IllegalArgumentException(sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u000e%\u0004!7=\u0013!\u0010d\r1\u000f(C+\u0011d\u0006)\u00130\u001ae"));
      }
   }

   @Override
   public void dispose() {
      this.spr_u2501__u2158_/* $VF was: spr━⅘ */();
      super.dispose();
   }

   @Override
   public IIOMetadata getStreamMetadata() throws IOException {
      return null;
   }

   public static boolean spr_u2449__u2158_/* $VF was: spr⑉⅘ */(ImageReadParam imagereadparam) {
      return imagereadparam != null
         && (imagereadparam.getDestination() != null || imagereadparam.getDestinationType() != null || !spr_u2031_.equals(imagereadparam.getDestinationOffset()));
   }

   @Override
   public void setInput(Object object, boolean i, boolean j) {
      this.spr_u2501__u2158_/* $VF was: spr━⅘ */();
      super.setInput(object, (boolean)i, (boolean)j);
      if (object instanceof ImageInputStream) {
         this.spr_u201D_ = (ImageInputStream)object;
      } else {
         this.spr_u201D_ = null;
      }
   }

   public abstract void spr_u2501__u2158_/* $VF was: spr━⅘ */();

   @Override
   public void reset() {
      this.spr_u2501__u2158_/* $VF was: spr━⅘ */();
      super.reset();
   }

   public sprsica(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
   }

   public void spr_u06E9__u2158_/* $VF was: spr۩⅘ */() {
      if (this.getInput() == null) {
         throw new IllegalStateException(sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0015'9=\u0000&\u0004{YsMnP=\u0005?\u001c"));
      }
   }

   @Override
   public int getNumImages(boolean i) throws IOException {
      this.spr_u06E9__u2158_/* $VF was: spr۩⅘ */();
      return 1;
   }

   public static void spr_u222F__u2158_/* $VF was: spr∯⅘ */(BufferedImage bufferedimage, String s) {
      try {
         SwingUtilities.invokeAndWait(new spryfea(s, bufferedimage));
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
      } catch (InvocationTargetException invocationtargetexception) {
         if (invocationtargetexception.getCause() instanceof RuntimeException) {
            throw (RuntimeException)invocationtargetexception.getCause();
         } else {
            throw new RuntimeException(invocationtargetexception);
         }
      }
   }

   @Override
   public IIOMetadata getImageMetadata(int i) throws IOException {
      return null;
   }
}
