package com.spire.presentation.packages;

public abstract class sprckea extends sprtcea {
   public float[] spr_u2031_ = null;

   public abstract boolean spr_u2555__u2527_/* $VF was: spr╕┧ */();

   public abstract float spr_u25D0__u00A9__uFEFF__u2014_/* $VF was: spr◐©﻿— */(float f);

   public void spr_u2531__u00AE__uFEFF__u2014_/* $VF was: spr┱®﻿— */() {
   }

   public void spr_u257C__u00A9__uFEFF__u2014_/* $VF was: spr╼©﻿— */(float[] afloat) {
      this.spr_u2031_ = afloat;
   }

   public float spr_u2530__u00AE__uFEFF__u2014_/* $VF was: spr┰®﻿— */(float f) {
      return this.spr_u25A7__u00AE__uFEFF__u2014_/* $VF was: spr▧®﻿— */(f, 0.0F, this.spr_u25D0__u00A9__uFEFF__u2014_/* $VF was: spr◐©﻿— */(0.0F), 1.0F, this.spr_u25D0__u00A9__uFEFF__u2014_/* $VF was: spr◐©﻿— */(1.0F));
   }

   public float[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   private float spr_u25A7__u00AE__uFEFF__u2014_(float arg0, float arg1, float arg2, float arg3, float arg4) {
      int recoveredValue0 = (arg0 < arg2 ? -1 : arg0 == arg2 ? 0 : 1);
      if (recoveredValue0 > 0) {
         int recoveredValue1 = (arg0 > arg4 ? 1 : arg0 == arg4 ? 0 : -1);
         if (recoveredValue1 < 0) {
            float recoveredValue2 = (arg3 - arg1);
            double recoveredValue3 = (double)(recoveredValue2);
            int recoveredValue4 = (recoveredValue3 < 1e-05D ? -1 : recoveredValue3 == 1e-05D ? 0 : 1);
            if (recoveredValue4 > 0) {
               float recoveredValue5 = (arg1 + arg3);
               float recoveredValue6 = (recoveredValue5 / 2.0F);
               float recoveredValue7 = recoveredValue6;
               float recoveredValue8 = ((com.spire.presentation.packages.sprckea)(this)).spr_u25D0__u00A9__uFEFF__u2014_((float)(recoveredValue7));
               float recoveredValue9 = recoveredValue8;
               int recoveredValue10 = (arg0 < recoveredValue9 ? -1 : arg0 == recoveredValue9 ? 0 : 1);
               if (recoveredValue10 > 0) {
                  float recoveredValue11 = this.spr_u25A7__u00AE__uFEFF__u2014_((float)(arg0), (float)(recoveredValue7), (float)(recoveredValue9), (float)(arg3), (float)(arg4));
                  return (float)(recoveredValue11);
               } else {
                  float recoveredValue12 = this.spr_u25A7__u00AE__uFEFF__u2014_((float)(arg0), (float)(arg1), (float)(arg2), (float)(recoveredValue7), (float)(recoveredValue9));
                  return (float)(recoveredValue12);
               }
            } else {
               float recoveredValue13 = (arg0 - arg2);
               float recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u21A0__u203B__uFEFF__u2014_((float)(recoveredValue13));
               float recoveredValue15 = recoveredValue14;
               float recoveredValue16 = (arg4 - arg0);
               float recoveredValue17 = com.spire.presentation.packages.sprrgga.spr_u21A0__u203B__uFEFF__u2014_((float)(recoveredValue16));
               float recoveredValue18 = recoveredValue17;
               int recoveredValue19 = (recoveredValue15 < recoveredValue18 ? -1 : recoveredValue15 == recoveredValue18 ? 0 : 1);
               if (recoveredValue19 >= 0) {
                  return (float)(arg3);
               } else {
                  return (float)(arg1);
               }
            }
         } else {
            return (float)(arg3);
         }
      } else {
         return (float)(arg1);
      }
   }
}
