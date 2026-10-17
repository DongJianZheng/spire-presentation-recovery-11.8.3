package com.spire.presentation.packages;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.io.InputStream;
import java.net.URL;
import javax.imageio.ImageIO;

public class sprcufa implements Printable {
   public BufferedImage spr_u2031_;

   public sprcufa(InputStream inputstream) {
      try {
         this.spr_u2031_ = ImageIO.read(inputstream);
      } catch (Exception exception) {
      }
   }

   @Override
   public int print(Graphics graphics, PageFormat pageformat, int i) {
      if (i <= 0 && this.spr_u2031_ != null) {
         ((Graphics2D)graphics).translate(pageformat.getImageableX(), pageformat.getImageableY());
         int j = this.spr_u2031_.getWidth(null);
         int k = this.spr_u2031_.getHeight(null);
         int l = (int)pageformat.getImageableWidth();
         int i1 = (int)pageformat.getImageableHeight();
         int j1 = j;
         int k1 = k;
         if (j1 > l) {
            k1 = (int)(k1 * ((float)l / j1));
            j1 = l;
         }

         if (k1 > i1) {
            j1 = (int)(j1 * ((float)i1 / k1));
            k1 = i1;
         }

         int l1 = (l - j1) / 2;
         int i2 = (i1 - k1) / 2;
         graphics.drawImage(this.spr_u2031_, l1, i2, l1 + j1, i2 + k1, 0, 0, j, k, null);
         return 0;
      } else {
         return 1;
      }
   }

   public sprcufa(URL url) {
      try {
         this.spr_u2031_ = ImageIO.read(url);
      } catch (Exception exception) {
      }
   }
}
