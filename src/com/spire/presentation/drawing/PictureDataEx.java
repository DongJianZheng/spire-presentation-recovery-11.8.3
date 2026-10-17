package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.PictureShape;
import com.spire.presentation.collections.EffectDataCollection;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprrar;
import com.spire.presentation.packages.spryfz;
import java.util.Iterator;

public class PictureDataEx {
   private EffectDataCollection spr_u203C_;
   public String spr_u201D_ = null;
   public spryfz spr_u2031_ = null;

   public PictureDataEx(PictureShape pictureshape, ActiveSlide activeslide, sprodr sprodr) {
      this.spr_u201D_ = pictureshape.spr_u2018_;
      this.spr_u2031_ = pictureshape.spr_u2026_;
      this.spr_u203C_ = new EffectDataCollection();
      Iterator a;
      Iterator iterator1 = a = pictureshape.spr_u2031__u2156_/* $VF was: spr‱⅖ */().iterator();

      while (iterator1.hasNext()) {
         ImageTransformOperationEx ax = (ImageTransformOperationEx)a.next();
         iterator1 = a;
         this.spr_u203C_.spr_u322C__u20DD__u3020_/* $VF was: spr㈬⃝〠 */(ax, activeslide, sprodr);
      }
   }

   public IImageData getSourceEmbedImage() {
      return this.spr_u2031_ != null ? (sprrar)this.spr_u2031_.spr_u201D_ : null;
   }

   public EffectDataCollection getImageTransform() {
      return this.spr_u203C_;
   }

   public String getUrl() {
      return this.spr_u201D_;
   }
}
