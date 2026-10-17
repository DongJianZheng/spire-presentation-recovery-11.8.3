package com.spire.presentation.packages;

import java.math.BigInteger;

public class spreum extends sprqqe {
   public static final sprktm spr_u2026_ = new sprktm(1L);
   public static final sprktm spr_u203C_ = new sprktm(0L);
   private sprszm spr_u201D_;
   private sprktm spr_u2031_;

   public sprktm spr_u257E__u222B_/* $VF was: spr╾∫ */() {
      return this.spr_u2031_;
   }

   

   public sprmlm[] spr_u258F__u222B_/* $VF was: spr▏∫ */() {
      if (this.spr_u201D_ == null) {
         return null;
      }

      sprmlm[] asprmlm1 = new sprmlm[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprmlm[] asprmlm = asprmlm1;

      int i;
      for (int j = i = 0; j != asprmlm.length; j = i) {
         int k = i;
         sprmlm sprmlm = com.spire.presentation.packages.sprmlm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprmlm[k] = sprmlm;
      }

      return asprmlm;
   }

   

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      }

      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.spreum spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spreum);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spreum)(null);
         } else {
            com.spire.presentation.packages.spreum recoveredValue3 = new com.spire.presentation.packages.spreum((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spreum)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spreum recoveredValue4 = (com.spire.presentation.packages.spreum)(arg0);
         return (com.spire.presentation.packages.spreum)(recoveredValue4);
      }
   }

   


   public spreum(com.spire.presentation.packages.sprmlm arg0) {
      com.spire.presentation.packages.sprmlm[] recoveredValue5;
      joinrecoveredValue0: {
if (arg0 == null) {
         com.spire.presentation.packages.sprmlm[] recoveredValue1 = (com.spire.presentation.packages.sprmlm[])((java.lang.Object)(null));
         recoveredValue5 = (com.spire.presentation.packages.sprmlm[])(recoveredValue1);
         break joinrecoveredValue0;
      } else {
         com.spire.presentation.packages.sprmlm[] recoveredValue3 = new com.spire.presentation.packages.sprmlm[1];
         ((java.lang.Object[])(recoveredValue3))[0] = arg0;
         recoveredValue5 = (com.spire.presentation.packages.sprmlm[])(recoveredValue3);
         break joinrecoveredValue0;
      }
      }
      this((com.spire.presentation.packages.sprmlm[])(recoveredValue5));
      return;
   }

   public spreum(java.math.BigInteger arg0) {
      com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg0));
      this((com.spire.presentation.packages.sprktm)(recoveredValue1));
      return;
   }

   public spreum(com.spire.presentation.packages.sprktm arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public spreum(com.spire.presentation.packages.sprmlm[] arg0) {
      super();
      com.spire.presentation.packages.sprktm recoveredValue0 = com.spire.presentation.packages.spreum.spr_u2026_;
      this.spr_u2031_ = recoveredValue0;
      if (!(arg0 == null)) {
         com.spire.presentation.packages.sprcen recoveredValue2 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg0));
         this.spr_u201D_ = recoveredValue2;
         return;
      }
      this.spr_u201D_ = null;
      return;
   }

   private spreum(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprktm recoveredValue1 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprszm recoveredValue4 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         this.spr_u201D_ = recoveredValue4;
         return;
      }
   }
}
