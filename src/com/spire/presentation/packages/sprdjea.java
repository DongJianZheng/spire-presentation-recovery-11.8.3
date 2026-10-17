package com.spire.presentation.packages;

import java.util.TreeSet;

import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.InputStream;
import javax.imageio.IIOParam;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;

public final class sprdjea {
   public static String[] spr_u215F__u2121_/* $VF was: spr⅟℡ */() {
      return spr_u2013__u2120_/* $VF was: spr–℠ */(ImageIO.getReaderFormatNames());
   }

   public static Image spr_u25D0__u2121_/* $VF was: spr◐℡ */(Image image, IIOParam iioparam) {
      if (image == null) {
         return null;
      }

      if (iioparam != null) {
         int i = iioparam.getSourceXSubsampling();
         int j = iioparam.getSourceYSubsampling();
         if (i > 1 || j > 1) {
            int k = (sprcjea.spr_u2540__u2120_/* $VF was: spr╀℠ */(image) + i - 1) / i;
            int l = (sprcjea.spr_u2476__u2120_/* $VF was: spr⑶℠ */(image) + j - 1) / j;
            return image.getScaledInstance(k, l, 2);
         }
      }

      return image;
   }

   public static BufferedImage spr_u2595__u2121_/* $VF was: spr▕℡ */(BufferedImage bufferedimage, Rectangle rectangle) {
      if (bufferedimage == null) {
         return null;
      } else {
         return rectangle == null
               || rectangle.x == 0 && rectangle.y == 0 && rectangle.width == bufferedimage.getWidth() && rectangle.height == bufferedimage.getHeight()
            ? bufferedimage
            : bufferedimage.getSubimage(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
      }
   }

   public static InputStream spr_u215C__u2121_/* $VF was: spr⅜℡ */(ImageInputStream imageinputstream, long i) {
      return new BufferedInputStream(new sprfjea(imageinputstream, i));
   }


    private static  String[] spr_u2013__u2120_(String[] arg0) {
        int n;
        TreeSet<String> treeSet = new TreeSet<String>();
        String[] stringArray = arg0;
        int n2 = arg0.length;
        int n3 = n = 0;
        while (n3 < n2) {
            String string = stringArray[n];
            treeSet.add(string.toUpperCase());
            n3 = ++n;
        }
        return treeSet.toArray(new String[0]);
    }
}
