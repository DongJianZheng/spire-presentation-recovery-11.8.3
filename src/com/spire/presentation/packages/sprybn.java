package com.spire.presentation.packages;

public class sprybn extends sprqqe {
   private final long spr_u201D_;
   public static final long spr_u2031_ = 4294967295L;

   

   public static com.spire.presentation.packages.sprybn spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprybn);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprybn)(null);
         } else {
            com.spire.presentation.packages.sprybn recoveredValue3 = new com.spire.presentation.packages.sprybn((com.spire.presentation.packages.sprktm)((com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprybn)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprybn recoveredValue4 = (com.spire.presentation.packages.sprybn)(arg0);
         return (com.spire.presentation.packages.sprybn)(recoveredValue4);
      }
   }

   public long spr_u2544__u00B6_/* $VF was: spr╄¶ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u201D_);
   }


   private sprybn(com.spire.presentation.packages.sprktm arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprktm)(arg0)).spr_u2540_();
      long recoveredValue1 = com.spire.presentation.packages.sprybn.spr_u233E__u2502_((java.math.BigInteger)(recoveredValue0));
      this((long)(recoveredValue1));
      return;
   }

   public sprybn(long arg0) {
      super();
      int recoveredValue0 = (arg0 > 0L ? 1 : arg0 == 0L ? 0 : -1);
      if (recoveredValue0 < 0) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbeea.spr_u2156__u201C_((java.lang.String)(("K\u001d\u0002\u0016W\r\u0002\u0016DYP\u0018L\u001eG"))))));
         throw recoveredValue4;
      } else {
         int recoveredValue5 = (arg0 > 4294967295L ? 1 : arg0 == 4294967295L ? 0 : -1);
         if (!(recoveredValue5 <= 0)) {
            java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbeea.spr_u2156__u201C_((java.lang.String)(("K\u001d\u0002\u0016W\r\u0002\u0016DYP\u0018L\u001eG"))))));
            throw recoveredValue9;
         }
         this.spr_u201D_ = arg0;
         return;
      }
   }

   private static long spr_u233E__u2502_(java.math.BigInteger arg0) {
      int recoveredValue0 = ((java.math.BigInteger)(arg0)).bitLength();
      if (!(recoveredValue0 <= 32)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvro.spr_u2156__u201C_((java.lang.String)(("$&m-86m-+b?##%("))))));
         throw recoveredValue4;
      }
      long recoveredValue5 = ((java.math.BigInteger)(arg0)).longValue();
      return (long)(recoveredValue5);
   }
}
