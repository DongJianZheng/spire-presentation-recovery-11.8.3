package com.spire.presentation.packages;

public class sprosm extends sprqqe {
   private spravm spr_u203C_;
   private sprigm spr_u201D_;
   private sprirm spr_u2031_;

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("iRnW\u007fa\\qHwY$V\u000e_a\\qHwYMCbBv@eYmBj\u0017$"))
         .append(this.spr_u203C_)
         .append("\n")
         .append(sprhkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016i\u0006iH("))
         .append(this.spr_u2031_)
         .append("\n")
         .append(
            this.spr_u201D_ != null
               ? new StringBuilder().insert(0, sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("p_eCwLgYmBjd`HjYmKmHv\u0017$")).append(this.spr_u201D_).append("\n").toString()
               : ""
         )
         .append(sprhkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0002"))
         .toString();
   }

   

   public spravm spr_u2520__u21C7_/* $VF was: spr┠⇇ */() {
      return this.spr_u203C_;
   }

   public sprirm spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public sprigm spr_u2512__u2022_/* $VF was: spr┒• */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprosm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprosm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprosm)(null);
         } else {
            com.spire.presentation.packages.sprosm recoveredValue3 = new com.spire.presentation.packages.sprosm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprosm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprosm recoveredValue4 = (com.spire.presentation.packages.sprosm)(arg0);
         return (com.spire.presentation.packages.sprosm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local53_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local53_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvmx__local53_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprrvmx__local53_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      }

      return new sprcen(sprrvmx__local53_14);
   }

   

   public static sprosm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }


   public sprosm(com.spire.presentation.packages.spravm arg0, com.spire.presentation.packages.sprirm arg1) {
      this((com.spire.presentation.packages.spravm)(arg0), (com.spire.presentation.packages.sprirm)(arg1), (com.spire.presentation.packages.sprigm)(null));
      return;
   }

   private sprosm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.spravm recoveredValue1 = com.spire.presentation.packages.spravm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprirm recoveredValue3 = com.spire.presentation.packages.sprirm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue4 <= 2) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprigm recoveredValue6 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u201D_ = recoveredValue6;
         return;
      }
   }

   public sprosm(com.spire.presentation.packages.spravm arg0, com.spire.presentation.packages.sprirm arg1, com.spire.presentation.packages.sprigm arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u201D_ = arg2;
      return;
   }
}
