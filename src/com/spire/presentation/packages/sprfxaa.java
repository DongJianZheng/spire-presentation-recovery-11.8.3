package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;
import com.spire.presentation.drawing.SchemeColor;
import java.lang.reflect.InvocationTargetException;

public class sprfxaa extends ImageTransformOperationEx implements sprica {
   private boolean spr_u203C_;
   private ColorFormat spr_u201D_;
   private ColorFormat spr_u2031_;

   public ColorFormat spr_u222F__u25A2_/* $VF was: spr∯▢ */() {
      return this.spr_u2031_;
   }

      public sprfxaa(com.spire.presentation.packages.sprmqja arg0, com.spire.presentation.drawing.SchemeColor arg1, boolean arg2) {
      this();
      com.spire.presentation.drawing.ColorFormat recoveredValue0 = ((com.spire.presentation.packages.sprfxaa)(this)).spr_u2031_;
      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue0)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(arg0));
      tryExitrecoveredValue1: {
try {
         com.spire.presentation.drawing.ColorFormat recoveredValue2 = ((com.spire.presentation.packages.sprfxaa)(this)).spr_u201D_;
         ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(arg1));
         
         break tryExitrecoveredValue1;
      } catch (java.lang.Exception recoveredValue4) {
         ((java.lang.Exception)(recoveredValue4)).printStackTrace();
         
         break tryExitrecoveredValue1;
      }
      }
      this.spr_u203C_ = arg2;
      return;
   }


      public sprfxaa(com.spire.presentation.packages.sprmqja arg0, com.spire.presentation.packages.sprmqja arg1, boolean arg2) {
      this();
      com.spire.presentation.drawing.ColorFormat recoveredValue0 = ((com.spire.presentation.packages.sprfxaa)(this)).spr_u2031_;
      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue0)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(arg0));
      com.spire.presentation.drawing.ColorFormat recoveredValue1 = ((com.spire.presentation.packages.sprfxaa)(this)).spr_u201D_;
      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(arg1));
      this.spr_u203C_ = arg2;
      return;
   }


   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprixaa(this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr), this.spr_u201D_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr), this.spr_u203C_);
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder()
         .insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr))
         .append(this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr))
         .append(" ")
         .append(this.spr_u201D_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr))
         .append(' ')
         .append(this.spr_u203C_)
         .toString();
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u2031_.spr_u2447__u2557_/* $VF was: spr⑇╗ */(sprhfr, "clrFrom", true);
      this.spr_u201D_.spr_u2447__u2557_/* $VF was: spr⑇╗ */(sprhfr, "clrTo", true);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("useA", "", this.spr_u203C_, true);
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      sprmqja a = this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
      sprmqja sprmqjax = this.spr_u201D_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
      long i = new sprjvaa().spr_u252A__u25A2_/* $VF was: spr┪▢ */(sprzsaa.spr_u201D_);
      int j = 17;
      if (i == 2977303692L || i == 2897523304L || i == 3908366719L) {
         j = 2;
      }

      int ax = a.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() - j;
      int axx = a.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() + j;
      int axxx = a.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() - j;
      int axxxx = a.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() + j;
      int axxxxx = a.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() - j;
      int axxxxxx = a.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() + j;
      int axxxxxxx = (sprmqjax.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() << 16)
         + (sprmqjax.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() << 8)
         + sprmqjax.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
      int i4;
      if (this.spr_u203C_) {
         axxxxxxx += sprmqjax.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() << 24;
         i4 = a.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() - j;
         int j2 = a.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() + j;

         int axxxxxxxx;
         for (int l5 = axxxxxxxx = 0; l5 < sprzsaa.spr_u201D_.length; l5 = ++axxxxxxxx) {
            int axxxxxxxxx;
            int i3 = (axxxxxxxxx = sprzsaa.spr_u201D_[axxxxxxxx]) >> 24 & 0xFF;
            int j3 = axxxxxxxxx >> 16 & 0xFF;
            int k3 = axxxxxxxxx >> 8 & 0xFF;
            int l3 = axxxxxxxxx & 0xFF;
            if (i4 < i3 && i3 < j2 && ax < j3 && j3 < axx && axxx < k3 && k3 < axxxx && axxxxx < l3 && l3 < axxxxxx) {
               sprzsaa.spr_u201D_[axxxxxxxx] = axxxxxxx;
            }
         }
      } else {
         for (int k5 = i4 = 0; k5 < sprzsaa.spr_u201D_.length; k5 = ++i4) {
            int j4;
            int k4 = (j4 = sprzsaa.spr_u201D_[i4]) >> 24 & 0xFF;
            int l4 = j4 >> 16 & 0xFF;
            int i5 = j4 >> 8 & 0xFF;
            int j5 = j4 & 0xFF;
            if (ax < l4 && l4 < axx && axxx < i5 && i5 < axxxx && axxxxx < j5 && j5 < axxxxxx) {
               sprzsaa.spr_u201D_[i4] = k4 << 24 | axxxxxxx;
            }
         }
      }

      return sprzsaa;
   }

   public ColorFormat spr_u2582__u25A4_/* $VF was: spr▂▤ */() {
      return this.spr_u201D_;
   }

      public sprfxaa(com.spire.presentation.packages.sprhfr arg0) {
      java.lang.String recoveredValue0 = "clrFrom";
      super();
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprhfr recoveredValue3 = recoveredValue2;
      tryExitrecoveredValue4: {
try {
         com.spire.presentation.drawing.ColorFormat recoveredValue5 = com.spire.presentation.drawing.ColorFormat.spr_u2515__u2557_((com.spire.presentation.packages.sprhfr)(recoveredValue3), (com.spire.presentation.ISlideComponent)(this));
         this.spr_u2031_ = recoveredValue5;
         
         break tryExitrecoveredValue4;
      } catch (java.lang.Exception recoveredValue7) {
         ((java.lang.Exception)(recoveredValue7)).printStackTrace();
         
         break tryExitrecoveredValue4;
      }
      }
      java.lang.String recoveredValue9 = "clrTo";
      java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue11 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue9), (java.lang.String)(recoveredValue10));
      com.spire.presentation.packages.sprhfr recoveredValue12 = recoveredValue11;
      tryExitrecoveredValue13: {
try {
         com.spire.presentation.drawing.ColorFormat recoveredValue14 = com.spire.presentation.drawing.ColorFormat.spr_u2515__u2557_((com.spire.presentation.packages.sprhfr)(recoveredValue12), (com.spire.presentation.ISlideComponent)(this));
         this.spr_u201D_ = recoveredValue14;
         
         break tryExitrecoveredValue13;
      } catch (java.lang.Exception recoveredValue16) {
         ((java.lang.Exception)(recoveredValue16)).printStackTrace();
         
         break tryExitrecoveredValue13;
      }
      }
      java.lang.String recoveredValue18 = "useA";
      java.lang.String recoveredValue19 = "";
      boolean recoveredValue20 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u00AE__u253C_((java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue19), (boolean)(((1 & 1) != 0)));
      this.spr_u203C_ = recoveredValue20;
      return;
   }


      public sprfxaa() {
      super();
      tryExitrecoveredValue0: {
try {
         com.spire.presentation.drawing.ColorFormat recoveredValue2 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)(this));
         this.spr_u2031_ = recoveredValue2;
         
         break tryExitrecoveredValue0;
      } catch (java.lang.Exception recoveredValue4) {
         ((java.lang.Exception)(recoveredValue4)).printStackTrace();
         
         break tryExitrecoveredValue0;
      }
      }
      tryExitrecoveredValue6: {
try {
         com.spire.presentation.drawing.ColorFormat recoveredValue8 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)(this));
         this.spr_u201D_ = recoveredValue8;
         
         break tryExitrecoveredValue6;
      } catch (java.lang.Exception recoveredValue10) {
         ((java.lang.Exception)(recoveredValue10)).printStackTrace();
         
         break tryExitrecoveredValue6;
      }
      }
      this.spr_u203C_ = ((1 & 1) != 0);
      return;
   }


}
