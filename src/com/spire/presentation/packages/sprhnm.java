package com.spire.presentation.packages;

public class sprhnm extends sprqqe {
   private sprgbf spr_u2026_;
   private final sprdvm spr_u203C_;
   private final sprhvm spr_u201D_;
   private sprszm spr_u2031_;

   public sprxpm[] spr_u2587__u21C6_/* $VF was: spr▇⇆ */() {
      if (this.spr_u2031_ == null) {
         return null;
      }

      sprxpm[] asprxpm1 = new sprxpm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprxpm[] asprxpm = asprxpm1;

      int i;
      for (int j = i = 0; j < asprxpm.length; j = i) {
         int k = i;
         sprxpm sprxpm = com.spire.presentation.packages.sprxpm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprxpm[k] = sprxpm;
      }

      return asprxpm;
   }

   public sprhvm spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprhnm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprhnm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprhnm)(null);
         } else {
            com.spire.presentation.packages.sprhnm recoveredValue3 = new com.spire.presentation.packages.sprhnm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprhnm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprhnm recoveredValue4 = (com.spire.presentation.packages.sprhnm)(arg0);
         return (com.spire.presentation.packages.sprhnm)(recoveredValue4);
      }
   }

   public sprdvm spr_u224B__uFE3B_/* $VF was: spr≋︻ */() {
      return this.spr_u203C_;
   }

   

   

   public sprgbf spr_u251E__u222B_/* $VF was: spr┞∫ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local65_14 = sprrvmx = new sprrvm(4);
      sprrvmx__local65_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvmx__local65_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      this.spr_u25CD__u2500_/* $VF was: spr◍─ */(sprrvmx__local65_14, 0, this.spr_u2026_);
      this.spr_u25CD__u2500_/* $VF was: spr◍─ */(sprrvmx__local65_14, 1, this.spr_u2031_);
      return new sprcen(sprrvmx__local65_14);
   }

   

   private void spr_u25CD__u2500_(sprrvm arg0, int arg1, sprco arg2) {
      if (arg2 != null) {
         arg0.spr_u2153__u2502_(new sprycn(true, arg1, arg2));
      }

   }


   public sprhnm(com.spire.presentation.packages.sprhvm arg0, com.spire.presentation.packages.sprdvm arg1) {
      this((com.spire.presentation.packages.sprhvm)(arg0), (com.spire.presentation.packages.sprdvm)(arg1), (com.spire.presentation.packages.sprgbf)(null), (com.spire.presentation.packages.sprxpm[])(null));
      return;
   }

   private sprhnm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprhvm recoveredValue3 = com.spire.presentation.packages.sprhvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprdvm recoveredValue5 = com.spire.presentation.packages.sprdvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u203C_ = recoveredValue5;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprnvm recoveredValue9 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprnvm recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((com.spire.presentation.packages.sprnvm)(recoveredValue9)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue11 != 0) {
               com.spire.presentation.packages.sprszm recoveredValue12 = com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue10), (boolean)(((1 & 1) != 0)));
               this.spr_u2031_ = recoveredValue12;
               continue looprecoveredValue6;
            } else {
               com.spire.presentation.packages.sprgbf recoveredValue13 = com.spire.presentation.packages.sprgbf.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue10), (boolean)(((1 & 1) != 0)));
               this.spr_u2026_ = recoveredValue13;
               continue looprecoveredValue6;
            }
         }
      }
   }

   public sprhnm(com.spire.presentation.packages.sprhvm arg0, com.spire.presentation.packages.sprdvm arg1, com.spire.presentation.packages.sprgbf arg2, com.spire.presentation.packages.sprxpm[] arg3) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2026_ = arg2;
      if (arg3 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg3));
         this.spr_u2031_ = recoveredValue1;
         return;
      }
   }

   public sprhnm(com.spire.presentation.packages.sprhvm arg0, com.spire.presentation.packages.sprdvm arg1, com.spire.presentation.packages.sprgbf arg2) {
      this((com.spire.presentation.packages.sprhvm)(arg0), (com.spire.presentation.packages.sprdvm)(arg1), (com.spire.presentation.packages.sprgbf)(arg2), (com.spire.presentation.packages.sprxpm[])(null));
      return;
   }
}
