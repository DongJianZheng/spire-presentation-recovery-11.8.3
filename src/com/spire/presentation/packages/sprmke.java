package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;

public class sprmke extends sprkra {
   private sprere spr_u203C_;
   private sprxue spr_u201D_;
   private sprije spr_u2031_;

   

   public sprere spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u203C_;
   }

   public sprije spr_u25D1__u21C7_/* $VF was: spr◑⇇ */() {
      return this.spr_u2031_;
   }

   /** @deprecated */
   

   /** @deprecated */
   public sprije spr_u203B__u21AE_/* $VF was: spr※↮ */() {
      return this.spr_u2031_;
   }

   public spra spr_u2518__u21C7_/* $VF was: spr┘⇇ */() throws IOException {
      return sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u201D_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   

   public static sprmke spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprmke) {
         return (sprmke)object;
      } else {
         return object != null ? new sprmke(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public static sprmke spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   /** @deprecated */
   public sprvva spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      try {
         return this.spr_u2518__u21C7_/* $VF was: spr┘⇇ */().spr_u201C_/* $VF was: spr“ */();
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            sprkyp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0003\u001a\u0017\u0016\u001a\u0011V\u0000\u0019T\u0006\u0015\u0004\u0007\u0013T\u0006\u0006\u001f\u0002\u0017\u0000\u0013T\u001d\u0011\u000f"
            )
         );
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local80_14 = sprlrex = new sprlre();
      sprlrex__local80_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(0L));
      sprlrex__local80_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex__local80_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u203C_ != null) {
         sprlrex__local80_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u203C_));
      }

      return new sprpse(sprlrex__local80_14);
   }


   public sprmke(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.spra arg1, com.spire.presentation.packages.sprere arg2) throws java.io.IOException {
      super();
      com.spire.presentation.packages.sprlqe recoveredValue4 = new com.spire.presentation.packages.sprlqe((byte[])((((com.spire.presentation.packages.sprvva)((((com.spire.presentation.packages.spra)(arg1)).spr_u201C_()))).spr_u2339__u201C_((java.lang.String)(("DER"))))));
      this.spr_u201D_ = recoveredValue4;
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg2;
      return;
   }

   public sprmke(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue3 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue2));
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprooe)(recoveredValue3)).spr_u2540_();
      int recoveredValue5 = ((java.math.BigInteger)(recoveredValue4)).intValue();
      if (!(recoveredValue5 == 0)) {
         java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvfo.spr_u2156__u201C_((java.lang.String)(("(@0\\8\u0012)W-A6]1\u00129]-\u0012/@6D>F:\u00124W&\u00126\\9]"))))));
         throw recoveredValue9;
      }
      java.lang.Object recoveredValue10 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprije recoveredValue11 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
      this.spr_u2031_ = recoveredValue11;
      java.lang.Object recoveredValue12 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprxue recoveredValue13 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue12));
      this.spr_u201D_ = recoveredValue13;
      boolean recoveredValue14 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue14 ? 1 : 0) == 0) {
         return;
      } else {
         java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.spryte recoveredValue16 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue15));
         com.spire.presentation.packages.sprere recoveredValue17 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue16), (boolean)(((0 & 1) != 0)));
         this.spr_u203C_ = recoveredValue17;
         return;
      }
   }

   public sprmke(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.spra arg1) throws java.io.IOException {
      this((com.spire.presentation.packages.sprije)(arg0), (com.spire.presentation.packages.spra)(arg1), (com.spire.presentation.packages.sprere)(null));
      return;
   }
}
