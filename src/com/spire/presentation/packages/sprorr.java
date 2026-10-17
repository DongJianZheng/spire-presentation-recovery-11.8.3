package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.SlideSize;
import com.spire.presentation.drawing.transition.SlideShowTransition;
import com.spire.presentation.drawing.transition.TransitionType;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public abstract class sprorr {
   public SlideSize spr_u2020_;
   public sprfkr spr_u2026_;
   public long spr_u203C_;
   public SlideShowTransition spr_u201D_;
   public TransitionType spr_u2031_;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u222B__u2541_/* $VF was: spr∫╁ */(sprjjr sprjjr, BufferedImage bufferedimage, sprmrz sprmrz, int[] aint) {
      sprqlr sprqlr = new sprqlr((int)(this.spr_u203C_ / 1000L), this.spr_u2026_);
      BufferedImage bufferedimage1 = sprjjr.spr_u215F__u2540_/* $VF was: spr⅟╀ */();
      if (bufferedimage == null) {
         bufferedimage = new BufferedImage(bufferedimage1.getWidth(), bufferedimage1.getHeight(), 2);
      }

      label43: {
         label42: {
            try {
               try {
                  ImageIO.write(
                     bufferedimage,
                     "png",
                     new File(
                        new StringBuilder()
                           .insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */())
                           .append(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("7G\"C\u0014Y.Q\"j"))
                           .append(aint[0])
                           .append(sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\f\u000e\u001b"))
                           .toString()
                     )
                  );
                  ImageIO.write(
                     bufferedimage1,
                     "png",
                     new File(
                        new StringBuilder()
                           .insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */())
                           .append(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("V2G5P)A\u0014Y.Q\"j"))
                           .append(aint[0])
                           .append(sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\f\u000e\u001b"))
                           .toString()
                     )
                  );
                  sprlkr.spr_u2595__u2540_/* $VF was: spr▕╀ */(
                     new StringBuilder()
                        .insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */())
                        .append(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("7G\"C\u0014Y.Q\"j"))
                        .append(aint[0])
                        .append(sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\f\u000e\u001b"))
                        .toString(),
                     new StringBuilder()
                        .insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */())
                        .append(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("V2G5P)A\u0014Y.Q\"j"))
                        .append(aint[0])
                        .append(sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\f\u000e\u001b"))
                        .toString(),
                     sprqlr,
                     sprmrz,
                     aint
                  );
                  break label43;
               } catch (IOException ioexception) {
                  ioexception.printStackTrace();
                  break label42;
               } catch (InterruptedException interruptedexception) {
                  interruptedexception.printStackTrace();
               }
            } catch (Throwable throwable) {
               aint[1] += sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */() * (int)(this.spr_u203C_ / 1000L);
               throw throwable;
            }

            aint[1] += sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */() * (int)(this.spr_u203C_ / 1000L);
            return;
         }

         aint[1] += sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */() * (int)(this.spr_u203C_ / 1000L);
         return;
      }

      aint[1] += sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */() * (int)(this.spr_u203C_ / 1000L);
   }

   public abstract void spr_u2501__u2541_/* $VF was: spr━╁ */(sprjjr sprjjr, BufferedImage bufferedimage, sprmrz sprmrz, int[] aint);

   public abstract void spr_u233B__u2541_/* $VF was: spr⌻╁ */();

   public abstract float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i);

   public sprorr(ActiveSlide activeslide) {
      this.spr_u201D_ = activeslide.getSlideShowTransition();
      this.spr_u2020_ = activeslide.getPresentation().getSlideSize();
      this.spr_u2031_ = this.spr_u201D_.spr_u2021_.spr_u2031_;
      this.spr_u203C_ = this.spr_u201D_.spr_u2020_;
      if (this.spr_u203C_ == 2147483647L) {
         this.spr_u203C_ = 1000L;
      }
   }
}
