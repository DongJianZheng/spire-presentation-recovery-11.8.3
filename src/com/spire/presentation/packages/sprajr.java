package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.transition.SideDirectionTransition;
import com.spire.presentation.drawing.transition.TransitionSideDirectionType;
import com.spire.presentation.drawing.transition.TransitionType;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class sprajr extends sprorr {
   private TransitionSideDirectionType spr_u2020_;
   private float spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private float spr_u2031_;

   @Override
   public void spr_u2501__u2541_/* $VF was: spr━╁ */(sprjjr sprjjr, BufferedImage bufferedimage, sprmrz sprmrz, int[] aint) {
      BufferedImage bufferedimage1 = sprjjr.spr_u215F__u2540_/* $VF was: spr⅟╀ */();
      int i = (int)(sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */() * this.spr_u203C_ / 1000L);

      int a;
      for (int i1 = a = 0; i1 <= i; i1 = ++a) {
         float[] afloat = this.spr_u251C__u2541_/* $VF was: spr├╁ */(a, i);
         BufferedImage ax;
         Graphics2D graphics2d = (ax = new BufferedImage(bufferedimage1.getWidth(), bufferedimage1.getHeight(), 1)).createGraphics();
         int axx = (int)afloat[0];
         int axxx = (int)afloat[1];
         graphics2d.drawImage(bufferedimage1, axx * 1280 / 960, axxx * 1280 / 960, null);
         if (bufferedimage != null) {
            if (this.spr_u2020_ != TransitionSideDirectionType.UP && this.spr_u2020_ != TransitionSideDirectionType.DOWN) {
               graphics2d.drawImage(bufferedimage, axx * 1280 / 960 - bufferedimage.getWidth(), axxx * 1280 / 960, null);
            } else {
               graphics2d.drawImage(bufferedimage, axx * 1280 / 960, axxx * 1280 / 960 - bufferedimage.getHeight(), null);
            }
         }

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

   @Override
   public float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i) {
      float a = (float)Math.min(1.0 * f / i, 1.0);
      float ax = this.spr_u203C_ + (this.spr_u201D_ - this.spr_u203C_) * a;
      float f3 = this.spr_u2026_ + (this.spr_u2031_ - this.spr_u2026_) * a;
      float[] afloat = new float[2];
      boolean flag = true;
      afloat[0] = ax;
      afloat[1] = f3;
      return afloat;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u233B__u2541_() {
      com.spire.presentation.drawing.transition.SlideShowTransition recoveredValue0 = ((com.spire.presentation.packages.sprorr)(this)).spr_u201D_;
      com.spire.presentation.drawing.transition.Transition recoveredValue1 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(recoveredValue0)).spr_u2021_;
      com.spire.presentation.drawing.transition.TransitionType recoveredValue2 = ((com.spire.presentation.drawing.transition.Transition)(recoveredValue1)).spr_u2031_;
      com.spire.presentation.drawing.transition.TransitionType recoveredValue3 = com.spire.presentation.drawing.transition.TransitionType.PUSH;
      if (!(((java.lang.Object)(recoveredValue2)) == ((java.lang.Object)(recoveredValue3)))) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException();
         throw recoveredValue5;
      }
      com.spire.presentation.drawing.transition.SlideShowTransition recoveredValue6 = ((com.spire.presentation.packages.sprorr)(this)).spr_u201D_;
      com.spire.presentation.drawing.transition.Transition recoveredValue7 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(recoveredValue6)).spr_u2021_;
      com.spire.presentation.drawing.transition.SideDirectionTransition recoveredValue8 = (com.spire.presentation.drawing.transition.SideDirectionTransition)((java.lang.Object)(recoveredValue7));
      com.spire.presentation.drawing.transition.SideDirectionTransition recoveredValue9 = recoveredValue8;
      com.spire.presentation.SlideSize recoveredValue10 = ((com.spire.presentation.packages.sprorr)(this)).spr_u2020_;
      long recoveredValue11 = ((com.spire.presentation.SlideSize)(recoveredValue10)).spr_u203C_;
      float recoveredValue12 = (float)(recoveredValue11);
      float recoveredValue13 = (recoveredValue12 / 12700.0F);
      float recoveredValue14 = recoveredValue13;
      com.spire.presentation.SlideSize recoveredValue15 = ((com.spire.presentation.packages.sprorr)(this)).spr_u2020_;
      long recoveredValue16 = ((com.spire.presentation.SlideSize)(recoveredValue15)).spr_u201C_;
      float recoveredValue17 = (float)(recoveredValue16);
      float recoveredValue18 = (recoveredValue17 / 12700.0F);
      float recoveredValue19 = recoveredValue18;
      com.spire.presentation.drawing.transition.TransitionSideDirectionType recoveredValue20 = ((com.spire.presentation.drawing.transition.SideDirectionTransition)(recoveredValue9)).getDirection();
      ((com.spire.presentation.packages.sprajr)(this)).spr_u2020_ = recoveredValue20;
      ((com.spire.presentation.packages.sprajr)(this)).spr_u2031_ = 0.0F;
      ((com.spire.presentation.packages.sprajr)(this)).spr_u201D_ = 0.0F;
      int[] recoveredValue21 = com.spire.presentation.packages.sprzjr.spr_u2031_;
      com.spire.presentation.drawing.transition.TransitionSideDirectionType recoveredValue22 = ((com.spire.presentation.packages.sprajr)(this)).spr_u2020_;
      int recoveredValue23 = ((com.spire.presentation.drawing.transition.TransitionSideDirectionType)(recoveredValue22)).ordinal();
      int recoveredValue24 = recoveredValue21[recoveredValue23];
      switch (recoveredValue24) {
         case 1: {
         com.spire.presentation.packages.sprajr recoveredValue25 = (com.spire.presentation.packages.sprajr)(this);
         looprecoveredValue26: while (true) {
            if (!(0 != 0)) {
               ((com.spire.presentation.packages.sprajr)(this)).spr_u203C_ = 0.0F;
               ((com.spire.presentation.packages.sprajr)(recoveredValue25)).spr_u2026_ = recoveredValue19;
               return;
            }
            com.spire.presentation.packages.sprajr recoveredValue27 = (com.spire.presentation.packages.sprajr)(recoveredValue25);
            recoveredValue25 = recoveredValue27;
            continue looprecoveredValue26;
         }
         }
         case 2: {
         ((com.spire.presentation.packages.sprajr)(this)).spr_u203C_ = 0.0F;
         float recoveredValue28 = -(recoveredValue19);
         ((com.spire.presentation.packages.sprajr)(this)).spr_u2026_ = recoveredValue28;
         return;
         }
         case 3: {
         ((com.spire.presentation.packages.sprajr)(this)).spr_u203C_ = recoveredValue14;
         ((com.spire.presentation.packages.sprajr)(this)).spr_u2026_ = 0.0F;
         return;
         }
         case 4: {
         float recoveredValue29 = -(recoveredValue14);
         ((com.spire.presentation.packages.sprajr)(this)).spr_u203C_ = recoveredValue29;
         ((com.spire.presentation.packages.sprajr)(this)).spr_u2026_ = 0.0F;
         return;
         }
         default: {
         com.spire.presentation.packages.sprmmia recoveredValue31 = new com.spire.presentation.packages.sprmmia();
         throw recoveredValue31;
         }
      }
   }

   public sprajr(ActiveSlide activeslide) {
      super(activeslide);
      this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
   }
}
