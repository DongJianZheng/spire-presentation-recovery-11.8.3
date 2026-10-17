package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfhe extends sprkra {
   public sprooe spr_u201D_;
   public sprxue spr_u2031_;

   public BigInteger spr_u253E__u21C7_/* $VF was: spr┾⇇ */() {
      return this.spr_u201D_ == null ? null : this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
   }

   

   

   public static com.spire.presentation.packages.sprfhe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfhe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprfhe)(null);
         } else {
            com.spire.presentation.packages.sprfhe recoveredValue3 = new com.spire.presentation.packages.sprfhe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfhe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprfhe recoveredValue4 = (com.spire.presentation.packages.sprfhe)(arg0);
         return (com.spire.presentation.packages.sprfhe)(recoveredValue4);
      }
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u2031_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }


   private sprfhe(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 != 1) {
         com.spire.presentation.packages.spra recoveredValue1 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprooe recoveredValue2 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue1));
         this.spr_u201D_ = recoveredValue2;
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprxue recoveredValue4 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue3));
         this.spr_u2031_ = recoveredValue4;
         return;
      } else {
         this.spr_u201D_ = null;
         com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprxue recoveredValue6 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue5));
         this.spr_u2031_ = recoveredValue6;
         return;
      }
   }

   public sprfhe(byte[] arg0) {
      super();
      this.spr_u201D_ = null;
      com.spire.presentation.packages.sprlqe recoveredValue1 = new com.spire.presentation.packages.sprlqe((byte[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprfhe(int arg0, byte[] arg1) {
      super();
      com.spire.presentation.packages.sprooe recoveredValue2 = new com.spire.presentation.packages.sprooe((long)(((long)(arg0))));
      this.spr_u201D_ = recoveredValue2;
      com.spire.presentation.packages.sprlqe recoveredValue4 = new com.spire.presentation.packages.sprlqe((byte[])(arg1));
      this.spr_u2031_ = recoveredValue4;
      return;
   }
}
