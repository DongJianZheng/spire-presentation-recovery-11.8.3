package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;
import java.lang.reflect.InvocationTargetException;

public class sprkvaa extends ImageTransformOperationEx implements sprica {
   private ColorFormat spr_u201D_;
   private ColorFormat spr_u2031_;

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_u2031_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr, null, true);
      this.spr_u201D_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr, null, true);
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sproxaa(this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr), this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr));
   }

   public ColorFormat spr_u258F__u2539_/* $VF was: spr▏┹ */() {
      return this.spr_u201D_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public sprkvaa() {
      sprkvaa sprkvaa;
      label23: {
         try {
            this.spr_u2031_ = new ColorFormat(null);
         } catch (Exception exception2) {
            exception2.printStackTrace();

            try {
               sprkvaa = this;
               break label23;
            } catch (Exception exception1) {
               exception1.printStackTrace();
               return;
            }
         }

         sprkvaa = this;
      }

      try {
         sprkvaa.spr_u201D_ = new ColorFormat(null);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      sprmqja a = this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
      sprmqja sprmqjax = this.spr_u201D_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
      int ax = a.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
      int axx = sprmqjax.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() - ax;
      int axxx = a.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
      int axxxx = sprmqjax.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() - axxx;
      int axxxxx = a.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
      int j1 = sprmqjax.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() - axxxxx;

      int axxxxxx;
      for (int i3 = axxxxxx = 0; i3 < sprzsaa.spr_u201D_.length; i3 = axxxxxx) {
         int axxxxxxx;
         int i2 = (axxxxxxx = sprzsaa.spr_u201D_[axxxxxx]) >> 24 & 0xFF;
         int j2 = axxxxxxx >> 16 & 0xFF;
         int k2 = axxxxxxx >> 8 & 0xFF;
         int l2 = axxxxxxx & 0xFF;
         float axxxxxxxx = (j2 * 0.2126F + k2 * 0.7151F + l2 * 0.0722F) / 255.0F;
         int j3 = axxxxxx;
         int k3 = (i2 << 24) + ((int)(ax + axx * axxxxxxxx) << 16) + ((int)(axxx + axxxx * axxxxxxxx) << 8) + (int)(axxxxx + j1 * axxxxxxxx);
         axxxxxx++;
         sprzsaa.spr_u201D_[j3] = k3;
      }

      return sprzsaa;
   }

   public ColorFormat spr_u2509__u2539_/* $VF was: spr┉┹ */() {
      return this.spr_u2031_;
   }

   public sprkvaa(sprhfr sprhfr) {
      sprkvaa sprkvaa;
      label25: {
         try {
            this.spr_u2031_ = new ColorFormat(null);
         } catch (Exception exception1) {
            sprkvaa = this;
            exception1.printStackTrace();
            break label25;
         }

         sprkvaa = this;
      }

      sprkvaa.spr_u2031_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr, true);

      label20: {
         try {
            this.spr_u201D_ = new ColorFormat(null);
         } catch (Exception exception) {
            sprkvaa = this;
            exception.printStackTrace();
            break label20;
         }

         sprkvaa = this;
      }

      sprkvaa.spr_u201D_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr, true);
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder()
         .insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr))
         .append(this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr))
         .append(' ')
         .append(this.spr_u201D_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr))
         .toString();
   }

   @Override
   public ImageTransformOperationEx spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprkvaa sprkvaa = new sprkvaa();
      sprkvaa.spr_u2031_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(this.spr_u2031_);
      sprkvaa.spr_u201D_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(this.spr_u201D_);
      return sprkvaa;
   }
}
