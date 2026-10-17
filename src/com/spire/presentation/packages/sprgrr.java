package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.transition.TransitionEightDirection;
import com.spire.presentation.drawing.transition.TransitionType;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class sprgrr extends sprorr {
   private float spr_u2020_;
   private float spr_u2026_;
   private TransitionEightDirection spr_u203C_;
   private float spr_u201D_;
   private float spr_u2031_;

   @Override
   public void spr_u2501__u2541_(com.spire.presentation.packages.sprjjr arg0, java.awt.image.BufferedImage arg1, com.spire.presentation.packages.sprmrz arg2, int[] arg3) {
      if (!(arg1 != null)) {
         return;
      }
      java.awt.image.BufferedImage recoveredValue0 = ((com.spire.presentation.packages.sprjjr)(arg0)).spr_u215F__u2540_();
      java.awt.image.BufferedImage recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprmrz)(arg2)).spr_u2543__u2541_();
      long recoveredValue3 = (long)(recoveredValue2);
      long recoveredValue4 = ((com.spire.presentation.packages.sprorr)(this)).spr_u203C_;
      long recoveredValue5 = (recoveredValue3 * recoveredValue4);
      long recoveredValue6 = (recoveredValue5 / 1000L);
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 > recoveredValue8) {
            return;
         } else {
            float recoveredValue13 = (float)(recoveredValue10);
            float[] recoveredValue14 = ((com.spire.presentation.packages.sprgrr)(this)).spr_u251C__u2541_((float)(recoveredValue13), (int)(recoveredValue8));
            float[] recoveredValue15 = recoveredValue14;
            java.awt.image.BufferedImage recoveredValue19 = new java.awt.image.BufferedImage((int)((((java.awt.image.BufferedImage)(recoveredValue1)).getWidth())), (int)((((java.awt.image.BufferedImage)(recoveredValue1)).getHeight())), (int)(1));
            java.awt.image.BufferedImage recoveredValue20 = recoveredValue19;
            java.awt.Graphics2D recoveredValue21 = ((java.awt.image.BufferedImage)(recoveredValue19)).createGraphics();
            java.awt.Graphics2D recoveredValue22 = recoveredValue21;
            float recoveredValue23 = recoveredValue15[0];
            int recoveredValue24 = (int)(recoveredValue23);
            int recoveredValue25 = recoveredValue24;
            float recoveredValue26 = recoveredValue15[1];
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = recoveredValue27;
            boolean recoveredValue29 = ((java.awt.Graphics2D)(recoveredValue21)).drawImage((java.awt.Image)(recoveredValue1), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
            int recoveredValue30 = (recoveredValue25 * 1280);
            int recoveredValue31 = (recoveredValue30 / 960);
            int recoveredValue32 = (recoveredValue28 * 1280);
            int recoveredValue33 = (recoveredValue32 / 960);
            boolean recoveredValue34 = ((java.awt.Graphics2D)(recoveredValue22)).drawImage((java.awt.Image)(arg1), (int)(recoveredValue31), (int)(recoveredValue33), (java.awt.image.ImageObserver)(null));
            java.lang.String recoveredValue60;
            tryExitrecoveredValue35: {
      try {
               java.lang.StringBuilder recoveredValue37 = new java.lang.StringBuilder();
               java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprmrz)(arg2)).spr_u322B__u20E1__u25A0_();
               java.lang.StringBuilder recoveredValue39 = ((java.lang.StringBuilder)(recoveredValue37)).insert((int)(0), (java.lang.String)(recoveredValue38));
               java.lang.String recoveredValue40 = "slide_%03d_frame_%05d.png";
               java.lang.StringBuilder recoveredValue41 = ((java.lang.StringBuilder)(recoveredValue39)).append((java.lang.String)(recoveredValue40));
               java.lang.String recoveredValue42 = ((java.lang.StringBuilder)(recoveredValue41)).toString();
               java.lang.Object[] recoveredValue43 = new java.lang.Object[2];
               int recoveredValue44 = arg3[0];
               java.lang.Integer recoveredValue45 = java.lang.Integer.valueOf((int)(recoveredValue44));
               ((java.lang.Object[])(recoveredValue43))[0] = recoveredValue45;
               int recoveredValue46 = arg3[1];
               int recoveredValue47 = (recoveredValue46 + 1);
               arg3[1] = recoveredValue47;
               java.lang.Integer recoveredValue48 = java.lang.Integer.valueOf((int)(recoveredValue46));
               ((java.lang.Object[])(recoveredValue43))[1] = recoveredValue48;
               java.lang.String recoveredValue49 = java.lang.String.format((java.lang.String)(recoveredValue42), (java.lang.Object[])(recoveredValue43));
               java.lang.String recoveredValue50 = recoveredValue49;
               java.lang.String recoveredValue51 = "png";
               java.io.File recoveredValue53 = new java.io.File((java.lang.String)(recoveredValue50));
               boolean recoveredValue54 = javax.imageio.ImageIO.write((java.awt.image.RenderedImage)(recoveredValue20), (java.lang.String)(recoveredValue51), (java.io.File)(recoveredValue53));
               recoveredValue60 = (java.lang.String)(recoveredValue50);
               break tryExitrecoveredValue35;
            } catch (java.io.IOException recoveredValue56) {
               ((java.io.IOException)(recoveredValue56)).printStackTrace();
               int recoveredValue57 = recoveredValue10 + (1);
               int recoveredValue58 = (int)(recoveredValue57);
               int recoveredValue59 = (int)(recoveredValue57);
               recoveredValue10 = recoveredValue58;
               recoveredValue11 = recoveredValue59;
               continue looprecoveredValue12;
            }
            }
            int recoveredValue61 = recoveredValue10 + (1);
            int recoveredValue62 = (int)(recoveredValue61);
            int recoveredValue63 = (int)(recoveredValue61);
            recoveredValue10 = recoveredValue62;
            recoveredValue11 = recoveredValue63;
            continue looprecoveredValue12;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() {
      if (super.spr_u201D_.spr_u2021_.spr_u2031_ != TransitionType.PULL) {
         throw new IllegalArgumentException();
      }

      sprnfr sprnfr = (sprnfr)super.spr_u201D_.spr_u2021_;
      float a = (float)super.spr_u2020_.spr_u203C_ / 12700.0F;
      float ax = (float)super.spr_u2020_.spr_u201C_ / 12700.0F;
      this.spr_u203C_ = sprnfr.spr_u3181__u2506_/* $VF was: sprㆁ┆ */();
      this.spr_u201D_ = this.spr_u2031_ = 0.0F;
      switch (sprlor.spr_u2031_[this.spr_u203C_.ordinal()]) {
         case 1:

            this.spr_u2020_ = 0.0F;
            this.spr_u2026_ = -ax;
            return;
         case 2:
            this.spr_u2020_ = 0.0F;
            this.spr_u2026_ = ax;
            return;
         case 3:
            this.spr_u2020_ = -a;
            this.spr_u2026_ = 0.0F;
            return;
         case 4:
            this.spr_u2020_ = a;
            this.spr_u2026_ = 0.0F;
            return;
         case 5:
            this.spr_u2020_ = -a;
            this.spr_u2026_ = -ax;
            return;
         case 6:
            this.spr_u2020_ = -a;
            this.spr_u2026_ = ax;
            return;
         case 7:
            this.spr_u2020_ = a;
            this.spr_u2026_ = -ax;
            return;
         case 8:
            this.spr_u2020_ = a;
            this.spr_u2026_ = ax;
            return;
         default:
            throw new sprmmia();
      }
   }

   @Override
   public float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i) {
      float a = (float)Math.min(1.0 * f / i, 1.0);
      float ax = this.spr_u201D_ + (this.spr_u2020_ - this.spr_u201D_) * a;
      float f3 = this.spr_u2031_ + (this.spr_u2026_ - this.spr_u2031_) * a;
      float[] afloat = new float[2];
      boolean flag = true;
      afloat[0] = ax;
      afloat[1] = f3;
      return afloat;
   }

   public sprgrr(ActiveSlide activeslide) {
      super(activeslide);
      this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
   }
}
