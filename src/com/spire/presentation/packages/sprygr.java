package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationEffect;
import com.spire.presentation.drawing.animation.AnimationEffectSubtype;
import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public abstract class sprygr extends spruqr {
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public BufferedImage spr_u2444__u2540_/* $VF was: spr⑄╀ */(int i, int j, BufferedImage bufferedimage) {
      BufferedImage a;
      Graphics2D ax;
      (ax = (a = new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), 2)).createGraphics())
         .drawImage(bufferedimage, 0, 0, bufferedimage.getWidth(), bufferedimage.getHeight(), null);
      float[] axx = this.spr_u2529__u2541_/* $VF was: spr┩╁ */(i, j);
      int axxx = (int)axx[0];
      int axxxx = (int)axx[1];
      int axxxxx = (int)axx[2];
      int axxxxxx = (int)axx[3];
      ax.setComposite(AlphaComposite.Clear);
      Graphics2D graphics2d1;
      if (this instanceof sprnrr) {
         if (super.spr_u2031_ == sproxq.spr_u2031_) {
            graphics2d1 = ax;
            ax.fillRect(axxx, axxxxx, axxxx, axxxxxx);
         } else if (super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.LEFT) {
            graphics2d1 = ax;
            ax.fillRect(0, 0, axxx, this.spr_u2018_);
         } else if (super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.RIGHT) {
            graphics2d1 = ax;
            ax.fillRect(axxxx, 0, this.spr_u201D_, this.spr_u2018_);
         } else if (super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.TOP) {
            graphics2d1 = ax;
            ax.fillRect(0, 0, this.spr_u201D_, axxxxx);
         } else {
            graphics2d1 = ax;
            ax.fillRect(0, axxxxxx, this.spr_u201D_, this.spr_u2018_);
         }
      } else {
         label69: {
            if (this instanceof sprnlr) {
               if (super.spr_u2031_ == sproxq.spr_u2031_) {
                  if (super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.VERTICAL_OUT) {
                     graphics2d1 = ax;
                     ax.fillRect(0, 0, axxx, bufferedimage.getHeight());
                     ax.fillRect(axxxx, 0, bufferedimage.getWidth() - axxxx, bufferedimage.getHeight());
                     break label69;
                  }

                  if (super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.HORIZONTAL_OUT) {
                     graphics2d1 = ax;
                     ax.fillRect(0, 0, bufferedimage.getWidth(), axxxxx);
                     ax.fillRect(0, axxxxxx, bufferedimage.getWidth(), bufferedimage.getHeight() - axxxxxx);
                     break label69;
                  }

                  if (super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.HORIZONTAL_IN || super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.VERTICAL_IN) {
                     graphics2d1 = ax;
                     ax.fillRect(axxx, axxxxx, axxxx - axxx, axxxxxx - axxxxx);
                     break label69;
                  }
               } else {
                  if (super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.VERTICAL_OUT || super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.HORIZONTAL_OUT) {
                     graphics2d1 = ax;
                     ax.fillRect(axxx, axxxxx, axxxx - axxx, axxxxxx - axxxxx);
                     break label69;
                  }

                  if (super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.VERTICAL_IN) {
                     graphics2d1 = ax;
                     ax.fillRect(0, 0, axxx, bufferedimage.getHeight());
                     ax.fillRect(axxxx, 0, bufferedimage.getWidth() - axxxx, bufferedimage.getHeight());
                     break label69;
                  }

                  if (super.spr_u2018_.spr_uFE34_ == AnimationEffectSubtype.HORIZONTAL_IN) {
                     ax.fillRect(0, 0, bufferedimage.getWidth(), axxxxx);
                     ax.fillRect(0, axxxxxx, bufferedimage.getWidth(), bufferedimage.getHeight() - axxxxxx);
                  }
               }
            }

            graphics2d1 = ax;
         }
      }

      graphics2d1.dispose();
      return a;
   }

   public void spr_u2544__u2540_/* $VF was: spr╄╀ */(int i) {
      this.spr_u2018_ = i;
      this.spr_u2020_ = i;
   }

   public sprygr(AnimationEffect animationeffect) {
      super(animationeffect);
   }

   public abstract float[] spr_u2529__u2541_/* $VF was: spr┩╁ */(int i, int j);

   public void spr_u25CF__u2540_/* $VF was: spr●╀ */(int i) {
      this.spr_u201D_ = i;
      this.spr_u2026_ = i;
   }
}
