package com.spire.presentation.packages;

public class sprukm extends sprqqe {
   private sprhmm spr_u201D_;
   private sprigm spr_u2031_;

   public static sprukm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   

   

   public static com.spire.presentation.packages.sprukm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprukm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprukm)(null);
         } else {
            com.spire.presentation.packages.sprukm recoveredValue3 = new com.spire.presentation.packages.sprukm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprukm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprukm recoveredValue4 = (com.spire.presentation.packages.sprukm)(arg0);
         return (com.spire.presentation.packages.sprukm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public sprhmm spr_u2523__u21C7_/* $VF was: spr┣⇇ */() {
      return this.spr_u201D_;
   }

   public sprigm spr_u2512__u2022_/* $VF was: spr┒• */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bu\u001cp\u001aQ-L-m0W6@:\u0003$)+Q>M,B<W6L1p+B+V,\u0019\u007f"))
         .append(this.spr_u201D_)
         .append("\n")
         .append(
            this.spr_u2031_ != null
               ? new StringBuilder()
                  .insert(0, sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001x\u0014d\u0006k\u0016~\u001ce\u001bC\u0011o\u001b~\u001cl\u001co\u00070U"))
                  .append(this.spr_u2031_)
                  .append("\n")
                  .toString()
               : ""
         )
         .append(sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^U"))
         .toString();
   }


   public sprukm(com.spire.presentation.packages.sprhmm arg0, com.spire.presentation.packages.sprigm arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   public sprukm(com.spire.presentation.packages.sprhmm arg0) {
      this((com.spire.presentation.packages.sprhmm)(arg0), (com.spire.presentation.packages.sprigm)(null));
      return;
   }

   private sprukm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprhmm recoveredValue1 = com.spire.presentation.packages.sprhmm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprigm recoveredValue4 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         this.spr_u2031_ = recoveredValue4;
         return;
      }
   }
}
