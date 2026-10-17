package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.transition.OptionalBlackTransition;
import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class sprahr extends sprorr {
   private OptionalBlackTransition spr_u2031_;

   @Override
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() {
      this.spr_u2031_ = (OptionalBlackTransition)this.spr_u201D_.spr_u2021_;
   }

   @Override
   public float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i) {
      float[] afloat = new float[0];
      boolean flag = true;
      return afloat;
   }

   @Override
   public void spr_u2501__u2541_/* $VF was: spr━╁ */(sprjjr sprjjr, BufferedImage bufferedimage, sprmrz sprmrz, int[] aint) {
      BufferedImage bufferedimage1 = sprjjr.spr_u215F__u2540_/* $VF was: spr⅟╀ */();
      int i = (int)(sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */() * this.spr_u203C_ / 1000L);

      int a;
      for (int k = a = 0; k <= i; k = ++a) {
         float f = (float)a / i;
         BufferedImage ax;
         Graphics2D graphics2d = (ax = new BufferedImage(bufferedimage1.getWidth(), bufferedimage1.getHeight(), 1)).createGraphics();
         if (!this.spr_u2031_.getFromBlack()) {
            graphics2d.drawImage(bufferedimage, 0, 0, null);
         }

         graphics2d.setComposite(AlphaComposite.getInstance(3, f));
         graphics2d.drawImage(bufferedimage1, 0, 0, null);
         graphics2d.dispose();

         try {
            String s1 = new StringBuilder().insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */()).append("slide_%03d_frame_%05d.png").toString();
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = aint[0];
            aobject[1] = Integer.valueOf((int)(aint[1]++));
            String s = String.format(s1, aobject);
            ImageIO.write(ax, "png", new File(s));
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }
      }
   }

   public sprahr(ActiveSlide activeslide) {
      super(activeslide);
      this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
   }
}
