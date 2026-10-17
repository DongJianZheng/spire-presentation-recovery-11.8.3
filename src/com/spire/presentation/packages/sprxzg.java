package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprxzg extends sprqqe {
   private static final BigInteger spr_u2026_ = new BigInteger(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\n{\n{\n{\nz"));
   private final BigInteger spr_u203C_;
   private static final BigInteger spr_u201D_ = new BigInteger(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017r\n{\n{\n{\n{"));
   private static final BigInteger spr_u2031_ = new BigInteger(sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("c=j=j=j=j"));

   

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   

   public static com.spire.presentation.packages.sprxzg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxzg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxzg)(null);
         } else {
            com.spire.presentation.packages.sprxzg recoveredValue3 = new com.spire.presentation.packages.sprxzg((com.spire.presentation.packages.sprktm)((com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxzg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxzg recoveredValue4 = (com.spire.presentation.packages.sprxzg)(arg0);
         return (com.spire.presentation.packages.sprxzg)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u203C_);
   }


   public sprxzg(java.math.BigInteger arg0) {
      super();
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprxzg.spr_u2026_;
      boolean recoveredValue1 = ((java.math.BigInteger)(arg0)).equals((java.lang.Object)(recoveredValue0));
      if ((recoveredValue1 ? 1 : 0) != 0) {
         this.spr_u203C_ = arg0;
         return;
      } else {
         java.math.BigInteger recoveredValue2 = com.spire.presentation.packages.sprxzg.spr_u201D_;
         int recoveredValue3 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue2));
         if (!(recoveredValue3 >= 0)) {
            java.lang.IllegalStateException recoveredValue7 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(("T\"T.N2\u001a/_,H._kS%NkY*T%U?\u001a)_kV.I8\u001a?R*Tk\u0017r\n{\n{\n{\n{"))))));
            throw recoveredValue7;
         }
         java.math.BigInteger recoveredValue8 = com.spire.presentation.packages.sprxzg.spr_u2031_;
         int recoveredValue9 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue8));
         if (!(recoveredValue9 <= 0)) {
            java.lang.IllegalStateException recoveredValue13 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprtma.spr_u2156__u201C_((java.lang.String)(("c3c?y#->h=\u007f?hzd4yzn;c4b.-8hzj(h;y?\u007fzy2l4-c=j=j=j=j"))))));
            throw recoveredValue13;
         }
         this.spr_u203C_ = arg0;
         return;
      }
   }

   private sprxzg(com.spire.presentation.packages.sprktm arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprktm)(arg0)).spr_u2540_();
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }

   public sprxzg(long arg0) {
      java.math.BigInteger recoveredValue0 = java.math.BigInteger.valueOf((long)(arg0));
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }
}
