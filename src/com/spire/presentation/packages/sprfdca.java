package com.spire.presentation.packages;

import com.spire.presentation.ParagraphEx;

public final class sprfdca {
   public float spr_u2122_;
   public spruhca spr_u2021_;
   public float spr_u2022_;
   public sprheca spr_u00AE_;
   public float spr_u00A9_;
   public float spr_u2019_;
   public ParagraphEx spr_u00B6_;
   public sprzeca[] spr_u201C_;
   public float spr_u2018_;
   public float spr_u2020_;
   public boolean spr_u2026_;
   public float spr_u203C_ ;
   public sprheca spr_u201D_;
   public float spr_u2031_;

      public sprfdca(com.spire.presentation.packages.spruhca arg0, com.spire.presentation.packages.sprheca arg1, com.spire.presentation.packages.sprheca arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, com.spire.presentation.packages.sprzeca[] arg9, boolean arg10) {
      super();
      this.spr_u203C_ = 0.0F;
      this.spr_u2022_ = 0.0F;
      this.spr_u2021_ = arg0;
      com.spire.presentation.ParagraphEx recoveredValue0 = ((com.spire.presentation.packages.spruhca)(arg0)).spr_u2550__u3027_();
      this.spr_u00B6_ = recoveredValue0;
      tryExitrecoveredValue1: {
try {
         com.spire.presentation.packages.sprheca recoveredValue2 = ((com.spire.presentation.packages.sprheca)(arg1)).spr_u2122__u2042_();
         this.spr_u00AE_ = recoveredValue2;
         com.spire.presentation.packages.sprheca recoveredValue3 = ((com.spire.presentation.packages.sprheca)(arg2)).spr_u2122__u2042_();
         this.spr_u201D_ = recoveredValue3;
         
         break tryExitrecoveredValue1;
      } catch (java.lang.CloneNotSupportedException recoveredValue5) {
         ((java.lang.CloneNotSupportedException)(recoveredValue5)).printStackTrace();
         
         break tryExitrecoveredValue1;
      }
      }
      this.spr_u2019_ = arg3;
      this.spr_u2031_ = arg4;
      this.spr_u2122_ = arg5;
      this.spr_u2018_ = arg6;
      this.spr_u00A9_ = arg7;
      float recoveredValue7 = (arg7 - arg8);
      this.spr_u203C_ = recoveredValue7;
      float recoveredValue8 = ((com.spire.presentation.packages.sprfdca)(this)).spr_u00A9_;
      int recoveredValue9 = (recoveredValue8 > 0.0F ? 1 : recoveredValue8 == 0.0F ? 0 : -1);
      joinrecoveredValue10: {
if (recoveredValue9 != 0) {
         float recoveredValue11 = ((com.spire.presentation.packages.sprfdca)(this)).spr_u203C_;
         float recoveredValue12 = ((com.spire.presentation.packages.sprfdca)(this)).spr_u00A9_;
         float recoveredValue13 = (recoveredValue11 / recoveredValue12);
         this.spr_u2020_ = recoveredValue13;
         
         break joinrecoveredValue10;
      } else {
         this.spr_u2020_ = 0.0F;
         
         break joinrecoveredValue10;
      }
      }
      this.spr_u2022_ = arg8;
      this.spr_u201C_ = arg9;
      this.spr_u2026_ = arg10;
      return;
   }


   public float spr_u2518__u250A_/* $VF was: spr┘┊ */() {
      return this.spr_u2031_ + this.spr_u2022_;
   }

   public float spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      return this.spr_u2031_ - this.spr_u203C_;
   }
}
