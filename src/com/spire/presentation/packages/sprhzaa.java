package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;
import java.lang.reflect.InvocationTargetException;

public class sprhzaa extends ImageTransformOperationEx implements sprica {
   private ColorFormat spr_u2031_;

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprloaa(this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr));
   }

   @Override
   public ImageTransformOperationEx spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprhzaa a;
      (a = new sprhzaa()).spr_u2031_.spr_u25A4__u2547_/* $VF was: spr▤╇ */((sprfat)this.spr_u2031_);
      return a;
   }

   public sprhzaa() {
      try {
         this.spr_u2031_ = new ColorFormat(this);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      int a;
      for (int k = a = 0; k < sprzsaa.spr_u201D_.length; k = a) {
         int j = sprzsaa.spr_u201D_[a] >> 24 & 0xFF;
         j = 255 - j;
         int i1 = j << 24;
         int l = a;
         i1 |= sprzsaa.spr_u201D_[a] & 16777215;
         a++;
         sprzsaa.spr_u201D_[l] = i1;
      }

      return sprzsaa;
   }

   public sprhzaa(sprhfr sprhfr) {
      try {
         this.spr_u2031_ = ColorFormat.spr_u2515__u2557_/* $VF was: spr┕╗ */(sprhfr, this);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u2031_.spr_u2447__u2557_/* $VF was: spr⑇╗ */(sprhfr, null, true);
   }
}
