package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzwg extends sprqqe {
   private static final BigInteger spr_u2026_ = new BigInteger(sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("BhX`V`V`V`V"));
   private static final BigInteger spr_u203C_ = new BigInteger(sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("hWi_i_i_i^"));
   private static final BigInteger spr_u201D_ = new BigInteger(sprbqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("b~cvcvcvcv"));
   private final BigInteger spr_u2031_;

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   

   public static com.spire.presentation.packages.sprzwg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzwg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzwg)(null);
         } else {
            com.spire.presentation.packages.sprzwg recoveredValue3 = new com.spire.presentation.packages.sprzwg((com.spire.presentation.packages.sprktm)((com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzwg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzwg recoveredValue4 = (com.spire.presentation.packages.sprzwg)(arg0);
         return (com.spire.presentation.packages.sprzwg)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u2031_);
   }

   


   private sprzwg(com.spire.presentation.packages.sprktm arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprktm)(arg0)).spr_u2540_();
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }

   public sprzwg(java.math.BigInteger arg0) {
      super();
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprzwg.spr_u203C_;
      boolean recoveredValue1 = ((java.math.BigInteger)(arg0)).equals((java.lang.Object)(recoveredValue0));
      if ((recoveredValue1 ? 1 : 0) != 0) {
         this.spr_u2031_ = arg0;
         return;
      } else {
         java.math.BigInteger recoveredValue2 = com.spire.presentation.packages.sprzwg.spr_u2026_;
         int recoveredValue3 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue2));
         if (!(recoveredValue3 >= 0)) {
            java.lang.IllegalStateException recoveredValue7 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqzz.spr_u2156__u201C_((java.lang.String)(("\u00007\ny\n0\b1\u001b O=\n>\u001d<\ny\u00067\u001by\f8\u00017\u0000-O;\ny\u0003<\u001c*O-\u00078\u0001yBhX`V`V`V`V"))))));
            throw recoveredValue7;
         }
         java.math.BigInteger recoveredValue8 = com.spire.presentation.packages.sprzwg.spr_u201D_;
         int recoveredValue9 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue8));
         if (!(recoveredValue9 <= 0)) {
            java.lang.IllegalStateException recoveredValue13 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprbqy.spr_u2156__u201C_((java.lang.String)((")=#s#:!;2*f7#446#s/=2s%2(=)'f1#s!!#2264s2;'=fb~cvcvcvcv"))))));
            throw recoveredValue13;
         }
         this.spr_u2031_ = arg0;
         return;
      }
   }

   public sprzwg(long arg0) {
      java.math.BigInteger recoveredValue0 = java.math.BigInteger.valueOf((long)(arg0));
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }
}
