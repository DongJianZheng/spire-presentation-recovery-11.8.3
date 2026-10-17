package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.BlendMode;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.FillOverlayEffect;

public class sprfcr extends EffectNode {
   private sprxzq spr_u201D_;
   private BlendMode spr_u2031_ = BlendMode.LIGHTEN;

   public sprfcr(FillOverlayEffect filloverlayeffect, ActiveSlide activeslide, sprodr sprodr) {
      this.spr_u201D_ = new sprxzq(filloverlayeffect.getFillFormat(), activeslide, sprodr);
   }

   public BlendMode spr_u257A__u00A9_/* $VF was: spr╺© */() {
      return this.spr_u2031_;
   }

   public sprxzq spr_u2594__u2026_/* $VF was: spr▔… */() {
      return this.spr_u201D_;
   }
}
