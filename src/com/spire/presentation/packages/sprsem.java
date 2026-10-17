package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprsem extends sprqqe {
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(0L);
   private sprktm spr_u203C_;
   private sprigm spr_u201D_;
   private sprktm spr_u2031_;

   public static com.spire.presentation.packages.sprsem spr_u250B__u222D_(com.spire.presentation.packages.sprnvm arg0, boolean arg1) {
      com.spire.presentation.packages.sprsem recoveredValue2 = new com.spire.presentation.packages.sprsem((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(arg1)))));
      return (com.spire.presentation.packages.sprsem)(recoveredValue2);
   }

   

   public BigInteger spr_u322D__u20DF__u21AE_/* $VF was: spr㈭⃟↮ */() {
      return this.spr_u203C_ == null ? spr_u2026_ : this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(3)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u203C_ != null && !this.spr_u203C_.spr_u2508__u232E_/* $VF was: spr┈⌮ */(0)) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u203C_));
      }

      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, this.spr_u2031_));
      }

      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprsem spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 != null) {
         boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsem);
         if ((recoveredValue0 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprsem recoveredValue3 = new com.spire.presentation.packages.sprsem((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsem)(recoveredValue3);
         } else {
            com.spire.presentation.packages.sprsem recoveredValue4 = (com.spire.presentation.packages.sprsem)(arg0);
            return (com.spire.presentation.packages.sprsem)(recoveredValue4);
         }
      } else {
         return (com.spire.presentation.packages.sprsem)(null);
      }
   }

   public sprigm spr_u00A9__u21AE_/* $VF was: spr©↮ */() {
      return this.spr_u201D_;
   }

   

   public BigInteger spr_u2534__u21AE_/* $VF was: spr┴↮ */() {
      return this.spr_u2031_ == null ? null : this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }


   private sprsem(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprigm recoveredValue1 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      switch (recoveredValue2) {
         case 1: {
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprnvm recoveredValue4 = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprnvm recoveredValue5 = recoveredValue4;
         int recoveredValue6 = ((com.spire.presentation.packages.sprnvm)(recoveredValue4)).spr_u2502__uFEFF__u2014_();
         switch (recoveredValue6) {
            case 0: {
            com.spire.presentation.packages.sprsem recoveredValue7 = (com.spire.presentation.packages.sprsem)(this);
            looprecoveredValue8: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprsem recoveredValue9 = (com.spire.presentation.packages.sprsem)(recoveredValue7);
                  recoveredValue7 = recoveredValue9;
                  continue looprecoveredValue8;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue10 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue5), (boolean)(((0 & 1) != 0)));
                  ((com.spire.presentation.packages.sprsem)(recoveredValue7)).spr_u203C_ = recoveredValue10;
                  return;
               }
            }
            }
            case 1: {
            com.spire.presentation.packages.sprktm recoveredValue11 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue5), (boolean)(((0 & 1) != 0)));
            this.spr_u2031_ = recoveredValue11;
            return;
            }
            default: {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxmf.spr_u2156__u201C_((java.lang.String)(("Oti5ytj5c``whg75"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(recoveredValue5)).spr_u2502__uFEFF__u2014_())))))).toString())));
            throw recoveredValue21;
            }
         }
         }
         case 3: {
         com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprnvm recoveredValue23 = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         com.spire.presentation.packages.sprnvm recoveredValue24 = recoveredValue23;
         int recoveredValue25 = ((com.spire.presentation.packages.sprnvm)(recoveredValue23)).spr_u2502__uFEFF__u2014_();
         if (!(recoveredValue25 == 0)) {
            java.lang.IllegalArgumentException recoveredValue35 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprugg.spr_u2156__u201C_((java.lang.String)(("G}a<q}b<kih~`n%zjn%;hukuhih;?<"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(recoveredValue24)).spr_u2502__uFEFF__u2014_())))))).toString())));
            throw recoveredValue35;
         }
         com.spire.presentation.packages.sprktm recoveredValue36 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue24), (boolean)(((0 & 1) != 0)));
         this.spr_u203C_ = recoveredValue36;
         com.spire.presentation.packages.sprco recoveredValue37 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprnvm recoveredValue38 = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue37));
         com.spire.presentation.packages.sprnvm recoveredValue39 = recoveredValue38;
         int recoveredValue40 = ((com.spire.presentation.packages.sprnvm)(recoveredValue38)).spr_u2502__uFEFF__u2014_();
         if (!(recoveredValue40 == 1)) {
            java.lang.IllegalArgumentException recoveredValue50 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxmf.spr_u2156__u201C_((java.lang.String)(("Oti5ytj5c``whg-sbg-2`tu|```275"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(recoveredValue39)).spr_u2502__uFEFF__u2014_())))))).toString())));
            throw recoveredValue50;
         }
         com.spire.presentation.packages.sprktm recoveredValue51 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue39), (boolean)(((0 & 1) != 0)));
         this.spr_u2031_ = recoveredValue51;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue61 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprugg.spr_u2156__u201C_((java.lang.String)(("^dx%o`mpyk\u007f`<vu\u007fy?<"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue61;
         }
      }
   }

   public sprsem(com.spire.presentation.packages.sprigm arg0) {
      this((com.spire.presentation.packages.sprigm)(arg0), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
      return;
   }

   public sprsem(com.spire.presentation.packages.sprigm arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      super();
      this.spr_u201D_ = arg0;
      if (arg2 == null) {
         if (arg1 != null) {
            com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg1));
            this.spr_u203C_ = recoveredValue1;
            return;
         } else {
            this.spr_u203C_ = null;
            return;
         }
      } else {
         com.spire.presentation.packages.sprktm recoveredValue3 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg2));
         this.spr_u2031_ = recoveredValue3;
         if (arg1 != null) {
            com.spire.presentation.packages.sprktm recoveredValue5 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg1));
            this.spr_u203C_ = recoveredValue5;
            return;
         } else {
            this.spr_u203C_ = null;
            return;
         }
      }
   }
}
