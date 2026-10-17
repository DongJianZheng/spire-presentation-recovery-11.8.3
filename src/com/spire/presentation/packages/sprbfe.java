package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprbfe extends sprkra {
   private sprooe spr_u2026_;
   private sprmee spr_u203C_;
   private sprooe spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(0L);

   public BigInteger spr_u322D__u20DF__u21AE_/* $VF was: spr㈭⃟↮ */() {
      return this.spr_u2026_ == null ? spr_u2031_ : this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
   }

   public static com.spire.presentation.packages.sprbfe spr_u2516__u201C_(com.spire.presentation.packages.spryte arg0, boolean arg1) {
      com.spire.presentation.packages.sprbfe recoveredValue2 = new com.spire.presentation.packages.sprbfe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(arg1)))));
      return (com.spire.presentation.packages.sprbfe)(recoveredValue2);
   }

   public sprmee spr_u00A9__u21AE_/* $VF was: spr©↮ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u2534__u21AE_/* $VF was: spr┴↮ */() {
      return this.spr_u201D_ == null ? null : this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
   }

   

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u2026_ != null && !this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */().equals(spr_u2031_)) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u2026_));
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u201D_));
      }

      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprbfe spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 != null) {
         boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbfe);
         if ((recoveredValue0 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprbfe recoveredValue3 = new com.spire.presentation.packages.sprbfe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbfe)(recoveredValue3);
         } else {
            com.spire.presentation.packages.sprbfe recoveredValue4 = (com.spire.presentation.packages.sprbfe)(arg0);
            return (com.spire.presentation.packages.sprbfe)(recoveredValue4);
         }
      } else {
         return (com.spire.presentation.packages.sprbfe)(null);
      }
   }


   private sprbfe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprmee recoveredValue1 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u203C_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      switch (recoveredValue2) {
         case 1: {
         return;
         }
         case 2: {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.spryte recoveredValue4 = com.spire.presentation.packages.spryte.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.spryte recoveredValue5 = recoveredValue4;
         int recoveredValue6 = ((com.spire.presentation.packages.spryte)(recoveredValue4)).spr_u2502__uFEFF__u2014_();
         switch (recoveredValue6) {
            case 0: {
            com.spire.presentation.packages.sprbfe recoveredValue7 = (com.spire.presentation.packages.sprbfe)(this);
            looprecoveredValue8: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprbfe recoveredValue9 = (com.spire.presentation.packages.sprbfe)(recoveredValue7);
                  recoveredValue7 = recoveredValue9;
                  continue looprecoveredValue8;
               } else {
                  com.spire.presentation.packages.sprooe recoveredValue10 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue5), (boolean)(((0 & 1) != 0)));
                  ((com.spire.presentation.packages.sprbfe)(recoveredValue7)).spr_u2026_ = recoveredValue10;
                  return;
               }
            }
            }
            case 1: {
            com.spire.presentation.packages.sprooe recoveredValue11 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue5), (boolean)(((0 & 1) != 0)));
            this.spr_u201D_ = recoveredValue11;
            return;
            }
            default: {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfql.spr_u2156__u201C_((java.lang.String)(("TXr\u0019bXq\u0019xL{[sK,\u0019"))))))))).append((int)((((com.spire.presentation.packages.spryte)(recoveredValue5)).spr_u2502__uFEFF__u2014_())))))).toString())));
            throw recoveredValue21;
            }
         }
         }
         case 3: {
         com.spire.presentation.packages.spra recoveredValue22 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.spryte recoveredValue23 = com.spire.presentation.packages.spryte.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         com.spire.presentation.packages.spryte recoveredValue24 = recoveredValue23;
         int recoveredValue25 = ((com.spire.presentation.packages.spryte)(recoveredValue23)).spr_u2502__uFEFF__u2014_();
         if (!(recoveredValue25 == 0)) {
            java.lang.IllegalArgumentException recoveredValue35 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmxe.spr_u2156__u201C_((java.lang.String)(("*r\f3\u001cr\u000f3\u0006f\u0005q\raHu\u0007aH4\u0005z\u0006z\u0005f\u00054R3"))))))))).append((int)((((com.spire.presentation.packages.spryte)(recoveredValue24)).spr_u2502__uFEFF__u2014_())))))).toString())));
            throw recoveredValue35;
         }
         com.spire.presentation.packages.sprooe recoveredValue36 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue24), (boolean)(((0 & 1) != 0)));
         this.spr_u2026_ = recoveredValue36;
         com.spire.presentation.packages.spra recoveredValue37 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.spryte recoveredValue38 = com.spire.presentation.packages.spryte.spr_u2531__u201C_((java.lang.Object)(recoveredValue37));
         com.spire.presentation.packages.spryte recoveredValue39 = recoveredValue38;
         int recoveredValue40 = ((com.spire.presentation.packages.spryte)(recoveredValue38)).spr_u2502__uFEFF__u2014_();
         if (!(recoveredValue40 == 1)) {
            java.lang.IllegalArgumentException recoveredValue50 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfql.spr_u2156__u201C_((java.lang.String)(("TXr\u0019bXq\u0019xL{[sK6_yK6\u001e{XnP{L{\u001e,\u0019"))))))))).append((int)((((com.spire.presentation.packages.spryte)(recoveredValue39)).spr_u2502__uFEFF__u2014_())))))).toString())));
            throw recoveredValue50;
         }
         com.spire.presentation.packages.sprooe recoveredValue51 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue39), (boolean)(((0 & 1) != 0)));
         this.spr_u201D_ = recoveredValue51;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue61 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmxe.spr_u2156__u201C_((java.lang.String)(("Q\twH`\rb\u001dv\u0006p\r3\u001bz\u0012vR3"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue61;
         }
      }
   }

   public sprbfe(com.spire.presentation.packages.sprmee arg0) {
      this((com.spire.presentation.packages.sprmee)(arg0), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
      return;
   }

   public sprbfe(com.spire.presentation.packages.sprmee arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      super();
      this.spr_u203C_ = arg0;
      if (arg2 == null) {
         if (arg1 != null) {
            com.spire.presentation.packages.sprooe recoveredValue1 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg1));
            this.spr_u2026_ = recoveredValue1;
            return;
         } else {
            this.spr_u2026_ = null;
            return;
         }
      } else {
         com.spire.presentation.packages.sprooe recoveredValue3 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg2));
         this.spr_u201D_ = recoveredValue3;
         if (arg1 != null) {
            com.spire.presentation.packages.sprooe recoveredValue5 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg1));
            this.spr_u2026_ = recoveredValue5;
            return;
         } else {
            this.spr_u2026_ = null;
            return;
         }
      }
   }
}
