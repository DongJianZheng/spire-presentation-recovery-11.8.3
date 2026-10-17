package com.spire.presentation.packages;

public class sprhum extends sprqqe {
   private sprjhm spr_u201D_;
   private sproug spr_u2031_;

   

   

   public static com.spire.presentation.packages.sprhum spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprhum);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprhum)(null);
         } else {
            com.spire.presentation.packages.sprhum recoveredValue3 = new com.spire.presentation.packages.sprhum((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprhum)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprhum recoveredValue4 = (com.spire.presentation.packages.sprhum)(arg0);
         return (com.spire.presentation.packages.sprhum)(recoveredValue4);
      }
   }

   public sprjhm spr_u2511__u2021_/* $VF was: spr┑‡ */() {
      return this.spr_u201D_;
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

   public byte[] spr_u2122__u2021_/* $VF was: spr™‡ */() {
      return this.spr_u2031_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }


   private sprhum(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwmq.spr_u2156__u201C_((java.lang.String)(("GSa\u0012vWtG`\\fW%AlH`\b%"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwmq.spr_u2156__u201C_((java.lang.String)(("GSa\u0012vWtG`\\fW%AlH`\b%"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sproug recoveredValue23 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u2031_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprjhm recoveredValue26 = com.spire.presentation.packages.sprjhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u201D_ = recoveredValue26;
            return;
         }
      }
   }

   public sprhum(byte[] arg0, com.spire.presentation.packages.sprjhm arg1) {
      super();
      com.spire.presentation.packages.sprfvg recoveredValue2 = new com.spire.presentation.packages.sprfvg((byte[])((com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0)))));
      this.spr_u2031_ = recoveredValue2;
      this.spr_u201D_ = arg1;
      return;
   }

   public sprhum(byte[] arg0) {
      super();
      com.spire.presentation.packages.sprfvg recoveredValue2 = new com.spire.presentation.packages.sprfvg((byte[])((com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0)))));
      this.spr_u2031_ = recoveredValue2;
      return;
   }
}
