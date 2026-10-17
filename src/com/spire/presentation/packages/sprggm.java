package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprctl;
import com.spire.presentation.packages.sprcty;
import com.spire.presentation.packages.sprdcm;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sprqqe;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprxgf;
public class sprggm extends sprqqe {
   private final sprdcm[] spr_u2031_;

   public static sprggm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public static com.spire.presentation.packages.sprggm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprggm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprggm)(null);
         } else {
            com.spire.presentation.packages.sprggm recoveredValue3 = new com.spire.presentation.packages.sprggm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprggm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprggm recoveredValue4 = (com.spire.presentation.packages.sprggm)(arg0);
         return (com.spire.presentation.packages.sprggm)(recoveredValue4);
      }
   }

   public sprdcm spr_u2584__u2501_/* $VF was: spr▄━ */(sprlem sprlem) {
      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = ++i) {
         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(this.spr_u2031_[i].spr_u222B__u21C7_/* $VF was: spr∫⇇ */())) {
            return this.spr_u2031_[i];
         }
      }

      return null;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         if (stringbuffer.length() != 0) {
            stringbuffer.append(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"w"));
         }

         stringbuffer.append(this.spr_u2031_[i++]);
      }

      return new StringBuilder()
         .insert(0, sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007>6/-=-8%/!\u000b+7-8->7ad\u0000"))
         .append((Object)stringbuffer)
         .append("]")
         .toString();
   }

   public sprdcm[] spr_u2159__u21AE_/* $VF was: spr⅙↮ */() {
      return spr_u2592__u2500_/* $VF was: spr▒─ */(this.spr_u2031_);
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprcen(this.spr_u2031_);
   }

   

   public static sprggm spr_u2122__u222C_/* $VF was: spr™∬ */(sprhgm sprhgm) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprhgm.spr_u2440__u2501_/* $VF was: spr⑀━ */(sprhgm, sprrdm.spr_u21A0_));
   }

   private static /* synthetic */ sprdcm[] spr_u2592__u2500_(sprdcm[] arg0) {
        sprdcm[] sprdcmArray = new sprdcm[arg0.length];
        System.arraycopy(arg0, 0, sprdcmArray, 0, arg0.length);
        return sprdcmArray;
    }


   private sprggm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprdcm[] recoveredValue1 = new com.spire.presentation.packages.sprdcm[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue4 == recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.sprdcm[] recoveredValue7 = ((com.spire.presentation.packages.sprggm)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
            com.spire.presentation.packages.sprdcm recoveredValue9 = com.spire.presentation.packages.sprdcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue7))[recoveredValue3] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue3 = recoveredValue11;
            recoveredValue4 = recoveredValue12;
            continue looprecoveredValue5;
         }
      }
   }

   public sprggm(com.spire.presentation.packages.sprdcm[] arg0) {
      super();
      com.spire.presentation.packages.sprdcm[] recoveredValue0 = com.spire.presentation.packages.sprggm.spr_u2592__u2500_((com.spire.presentation.packages.sprdcm[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   public sprggm(com.spire.presentation.packages.sprdcm arg0) {
      super();
      com.spire.presentation.packages.sprdcm[] recoveredValue0 = new com.spire.presentation.packages.sprdcm[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg0;
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
