package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;
import java.lang.reflect.InvocationTargetException;

public class sprqsaa extends ImageTransformOperationEx implements sprica, Cloneable {
   private ColorFormat spr_u2031_;

   public sprqsaa() {
      try {
         this.spr_u2031_ = new ColorFormat(this);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public sprqsaa(sprhfr sprhfr) {
      try {
         this.spr_u2031_ = ColorFormat.spr_u2515__u2557_/* $VF was: spr┕╗ */(sprhfr, null);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u2031_.spr_u2447__u2557_/* $VF was: spr⑇╗ */(sprhfr, null, true);
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      sprmqja a;
      int i = (a = this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr)).spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() << 16
         | a.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() << 8
         | a.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();

      int ax;
      for (int l = ax = 0; l < sprzsaa.spr_u201D_.length; l = ax) {
         int axx = sprzsaa.spr_u201D_[ax];
         int i1 = ax;
         int j1 = i | axx & 0xFF000000;
         ax++;
         sprzsaa.spr_u201D_[i1] = j1;
      }

      return sprzsaa;
   }

   @Override
   public ImageTransformOperationEx spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprqsaa sprqsaa = (sprqsaa)this.spr_u201C__u2503_/* $VF was: spr“┃ */();

      sprqsaa sprqsaax;
      label14: {
         try {
            sprqsaa.spr_u2031_ = new ColorFormat(sprqsaa);
         } catch (Exception exception) {
            sprqsaax = sprqsaa;
            exception.printStackTrace();
            break label14;
         }

         sprqsaax = sprqsaa;
      }

      sprqsaax.spr_u2031_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(this.spr_u2031_);
      return sprqsaa;
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder()
         .insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr))
         .append(this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr))
         .toString();
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprtoaa(this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr));
   }

   public ColorFormat spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u2031_;
   }

   @Override
   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }
}
