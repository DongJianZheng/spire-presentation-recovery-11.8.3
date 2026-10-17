package com.spire.presentation.packages;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import javax.swing.Icon;

public class sprhfea implements Icon {
   private final BufferedImage spr_u2026_;
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final boolean spr_u2031_;

   @Override
   public int getIconHeight() {
      return this.spr_u203C_;
   }

   public sprhfea(BufferedImage bufferedimage, int i, int j) {
      this(bufferedimage, i, j, bufferedimage.getWidth() == i && bufferedimage.getHeight() == j);
   }

   @Override
   public void paintIcon(Component component, Graphics graphics, int i, int j) {
      if (!this.spr_u2031_ && graphics instanceof Graphics2D) {
         Graphics2D graphics2d = (Graphics2D)graphics;
         AffineTransform affinetransform;
         (affinetransform = AffineTransform.getTranslateInstance(i, j))
            .scale((double)this.spr_u201D_ / this.spr_u2026_.getWidth(), (double)this.spr_u203C_ / this.spr_u2026_.getHeight());
         graphics2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
         graphics2d.drawImage(this.spr_u2026_, affinetransform, null);
      } else {
         graphics.drawImage(this.spr_u2026_, i, j, this.spr_u201D_, this.spr_u203C_, null);
      }
   }

   @Override
   public int getIconWidth() {
      return this.spr_u201D_;
   }

   public sprhfea(BufferedImage bufferedimage, int i, int j, boolean k) {
      this.spr_u2026_ = sprdhea.spr_u2042__u2121_/* $VF was: spr⁂℡ */(bufferedimage, "image");
      boolean flag;
      int l;
      if (i > 0) {
         flag = true;
         l = i;
      } else {
         flag = false;
         l = i;
      }

      this.spr_u201D_ = sprdhea.spr_u2031__u2121_/* $VF was: spr‱℡ */(flag, l, sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!/22>f;3%2v$3f&)%/\"/ #lfs\""));
      if (j > 0) {
         flag = true;
         l = j;
      } else {
         flag = false;
         l = j;
      }

      this.spr_u203C_ = sprdhea.spr_u2031__u2121_/* $VF was: spr‱℡ */(flag, l, sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("N1O3N \u00069S'RtD1\u0006$I'O O\"Cn\u0006qB"));
      this.spr_u2031_ = (boolean)k;
   }

   public sprhfea(BufferedImage bufferedimage) {
      this(bufferedimage, bufferedimage != null ? bufferedimage.getWidth() : 0, bufferedimage != null ? bufferedimage.getHeight() : 0);
   }
}
