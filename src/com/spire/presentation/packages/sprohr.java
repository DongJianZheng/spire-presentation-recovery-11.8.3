package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.transition.TransitionEightDirection;
import com.spire.presentation.drawing.transition.TransitionType;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class sprohr extends sprorr {
   private float spr_u2020_;
   private TransitionEightDirection spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private float spr_u2031_;

   public sprohr(ActiveSlide activeslide) {
      super(activeslide);
      this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
   }

   @Override
   public float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i) {
      float a = (float)Math.min(1.0 * f / i, 1.0);
      float ax = this.spr_u2020_ + (this.spr_u201D_ - this.spr_u2020_) * a;
      float f3 = this.spr_u2031_ + (this.spr_u203C_ - this.spr_u2031_) * a;
      float[] afloat = new float[2];
      boolean flag = true;
      afloat[0] = ax;
      afloat[1] = f3;
      return afloat;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() {
      if (super.spr_u201D_.spr_u2021_.spr_u2031_ != TransitionType.COVER) {
         throw new IllegalArgumentException();
      }

      sprnfr sprnfr = (sprnfr)super.spr_u201D_.spr_u2021_;
      float a = (float)super.spr_u2020_.spr_u203C_ / 12700.0F;
      float ax = (float)super.spr_u2020_.spr_u201C_ / 12700.0F;
      this.spr_u2026_ = sprnfr.spr_u3181__u2506_/* $VF was: sprㆁ┆ */();
      this.spr_u201D_ = this.spr_u203C_ = 0.0F;
      switch (sprpmr.spr_u2031_[this.spr_u2026_.ordinal()]) {
         case 1:

            this.spr_u2020_ = 0.0F;
            this.spr_u2031_ = ax;
            return;
         case 2:
            this.spr_u2020_ = 0.0F;
            this.spr_u2031_ = -ax;
            return;
         case 3:
            this.spr_u2020_ = a;
            this.spr_u2031_ = 0.0F;
            return;
         case 4:
            this.spr_u2020_ = -a;
            this.spr_u2031_ = 0.0F;
            return;
         case 5:
            this.spr_u2020_ = a;
            this.spr_u2031_ = ax;
            return;
         case 6:
            this.spr_u2020_ = a;
            this.spr_u2031_ = -ax;
            return;
         case 7:
            this.spr_u2020_ = -a;
            this.spr_u2031_ = ax;
            return;
         case 8:
            this.spr_u2020_ = -a;
            this.spr_u2031_ = -ax;
            return;
         default:
            throw new sprmmia();
      }
   }

   @Override
   public void spr_u2501__u2541_/* $VF was: spr━╁ */(sprjjr sprjjr, BufferedImage bufferedimage, sprmrz sprmrz, int[] aint) {
      BufferedImage bufferedimage1 = sprjjr.spr_u215F__u2540_/* $VF was: spr⅟╀ */();
      int i = (int)(sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */() * this.spr_u203C_ / 1000L);

      int a;
      for (int i1 = a = 0; i1 <= i; i1 = ++a) {
         float[] afloat = this.spr_u251C__u2541_/* $VF was: spr├╁ */(a, i);
         BufferedImage ax;
         Graphics2D axx = (ax = new BufferedImage(bufferedimage1.getWidth(), bufferedimage1.getHeight(), 1)).createGraphics();
         int axxx = (int)afloat[0];
         int axxxx = (int)afloat[1];
         if (bufferedimage != null) {
            axx.drawImage(bufferedimage, 0, 0, null);
         }

         axx.drawImage(bufferedimage1, axxx * 1280 / 960, axxxx * 1280 / 960, null);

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
}
