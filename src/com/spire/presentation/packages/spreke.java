package com.spire.presentation.packages;

import java.util.Enumeration;

public class spreke extends sprkra {
   private sprxue spr_u201C_;
   private sprere spr_u2018_;
   private sprije spr_u2020_;
   private sprere spr_u2026_;
   private sprije spr_u203C_;
   private sprooe spr_u201D_;
   private sprace spr_u2031_;

   public sprije spr_u2555__u2013_/* $VF was: spr╕– */() {
      return this.spr_u2020_;
   }

   public sprije spr_u2510__u21C7_/* $VF was: spr┐⇇ */() {
      return this.spr_u203C_;
   }

   public static spreke spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spreke) {
         return (spreke)object;
      } else if (object instanceof sprbne) {
         return new spreke((sprbne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0, sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007^\u0019^\u001dG\u001c\u0010\u001dR\u0018U\u0011DRY\u001c\u0010\u0014Q\u0011D\u001dB\u000b\nR")
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local42_14 = sprlrex = new sprlre();
      sprlrex__local42_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local42_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex__local42_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2020_);
      if (this.spr_u2018_ != null) {
         sprlrex__local42_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u2018_));
      }

      sprlrex__local42_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlrex__local42_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201C_);
      if (this.spr_u2026_ != null) {
         sprlrex__local42_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u2026_));
      }

      return new sprpse(sprlrex__local42_14);
   }

   public sprere spr_u252D__u21C6_/* $VF was: spr┭⇆ */() {
      return this.spr_u2018_;
   }

   public sprere spr_u2529__u21C7_/* $VF was: spr┩⇇ */() {
      return this.spr_u2026_;
   }

      public spreke(com.spire.presentation.packages.sprooe arg0, com.spire.presentation.packages.sprace arg1, com.spire.presentation.packages.sprije arg2, com.spire.presentation.packages.sprere arg3, com.spire.presentation.packages.sprije arg4, com.spire.presentation.packages.sprxue arg5, com.spire.presentation.packages.sprere arg6) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u2020_ = arg2;
      this.spr_u2018_ = arg3;
      this.spr_u203C_ = arg4;
      this.spr_u201C_ = arg5;
      this.spr_u2026_ = arg6;
      return;
   }


      public spreke(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue3 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprace recoveredValue5 = com.spire.presentation.packages.sprace.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u2031_ = recoveredValue5;
      java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprije recoveredValue7 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      this.spr_u2020_ = recoveredValue7;
      java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      java.lang.Object recoveredValue9 = recoveredValue8;
      boolean recoveredValue10 = ((java.lang.Object)(recoveredValue8) instanceof com.spire.presentation.packages.spryte);
      if ((recoveredValue10 ? 1 : 0) == 0) {
         this.spr_u2018_ = null;
         com.spire.presentation.packages.sprije recoveredValue11 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         this.spr_u203C_ = recoveredValue11;
         java.lang.Object recoveredValue12 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprxue recoveredValue13 = com.spire.presentation.packages.sprlqe.spr_u2531__u201C_((java.lang.Object)(recoveredValue12));
         this.spr_u201C_ = recoveredValue13;
         boolean recoveredValue14 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if (!((recoveredValue14 ? 1 : 0) == 0)) {
            java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.spryte recoveredValue16 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue15));
            com.spire.presentation.packages.sprere recoveredValue17 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue16), (boolean)(((0 & 1) != 0)));
            this.spr_u2026_ = recoveredValue17;
            return;
         }
         this.spr_u2026_ = null;
         return;
      } else {
         com.spire.presentation.packages.spryte recoveredValue18 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue9));
         com.spire.presentation.packages.sprere recoveredValue19 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue18), (boolean)(((0 & 1) != 0)));
         this.spr_u2018_ = recoveredValue19;
         java.lang.Object recoveredValue20 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprije recoveredValue21 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue20));
         this.spr_u203C_ = recoveredValue21;
         java.lang.Object recoveredValue22 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprxue recoveredValue23 = com.spire.presentation.packages.sprlqe.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u201C_ = recoveredValue23;
         boolean recoveredValue24 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if (!((recoveredValue24 ? 1 : 0) == 0)) {
            java.lang.Object recoveredValue25 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.spryte recoveredValue26 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue25));
            com.spire.presentation.packages.sprere recoveredValue27 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue26), (boolean)(((0 & 1) != 0)));
            this.spr_u2026_ = recoveredValue27;
            return;
         }
         this.spr_u2026_ = null;
         return;
      }
   }


   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }

   public sprace spr_u2020__u21C6_/* $VF was: spr†⇆ */() {
      return this.spr_u2031_;
   }

   public sprxue spr_u2538__u21C7_/* $VF was: spr┸⇇ */() {
      return this.spr_u201C_;
   }
}
