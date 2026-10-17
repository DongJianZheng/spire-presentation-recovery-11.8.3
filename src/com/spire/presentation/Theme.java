package com.spire.presentation;

import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorScheme;
import com.spire.presentation.drawing.FormatScheme;
import com.spire.presentation.packages.sprhzba;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprucr;
import com.spire.presentation.packages.sprvwq;
import com.spire.presentation.packages.sprwkca;

public abstract class Theme implements IActivePresentation {
   public String spr_u201D_;
   private sprrbca spr_u2031_;

   public abstract ColorScheme getColorScheme();

   public abstract FormatScheme getFormatScheme();

   public sprucr spr_u232E__u253A_/* $VF was: spr⌮┺ */(ActiveSlide activeslide, long i, ColorFormat colorformat) {
      return (i & 4294967295L) == 0L
         ? null
         : new sprucr(
            this.getFormatScheme().getEffectStyles().get((int)(i & 4294967295L) - 1).getEffectDag(), colorformat.spr_u2528__u2557_/* $VF was: spr┨╗ */(activeslide, null)
         );
   }

   public sprhzba spr_u00AE__u253A_/* $VF was: spr®┺ */(ActiveSlide activeslide, long i, ColorFormat colorformat) {
      return (i & 4294967295L) == 0L
         ? null
         : new sprhzba(
            this.getFormatScheme().getEffectStyles().get((int)(i & 4294967295L) - 1).getFormatThreeDFormat(),
            colorformat.spr_u2528__u2557_/* $VF was: spr┨╗ */(activeslide, null)
         );
   }

   public abstract FontScheme getFontScheme();

   @Override
   public Presentation getPresentation() {
      return new Presentation(this.spr_u2031_);
   }

   public sprwkca spr_u2533__u253A_/* $VF was: spr┳┺ */(ActiveSlide activeslide, int i, ColorFormat colorformat) {
      return i == 0 ? null : new sprwkca(this.getFormatScheme().getLineStyles().get(i - 1), colorformat.spr_u2528__u2557_/* $VF was: spr┨╗ */(activeslide, null));
   }

   public Theme(sprrbca sprrbca) {
      this.spr_u2031_ = sprrbca;
   }

   public String getName() {
      return this.spr_u201D_;
   }

   public sprvwq spr_u2543__u253A_/* $VF was: spr╃┺ */(ActiveSlide activeslide, int i, ColorFormat colorformat) {
      if (i == 0) {
         return null;
      }

      if (i > 0) {
         return i <= this.getFormatScheme().getFillStyles().getCount()
            ? new sprvwq(this.getFormatScheme().getFillStyles().get(i - 1), colorformat.spr_u2528__u2557_/* $VF was: spr┨╗ */(activeslide, null))
            : null;
      }

      int j;
      return (j = -i) <= this.getFormatScheme().getBackgroundFillStyles().getCount()
         ? new sprvwq(this.getFormatScheme().getBackgroundFillStyles().get(j - 1), colorformat.spr_u2528__u2557_/* $VF was: spr┨╗ */(activeslide, null))
         : null;
   }
}
