package com.spire.presentation.packages;

public class sprekm extends sprqqe {
   private final byte[] spr_u201D_;
   private final sprlem spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u201D_));
      }

      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprekm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprekm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprekm)(null);
         } else {
            com.spire.presentation.packages.sprekm recoveredValue3 = new com.spire.presentation.packages.sprekm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprekm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprekm recoveredValue4 = (com.spire.presentation.packages.sprekm)(arg0);
         return (com.spire.presentation.packages.sprekm)(recoveredValue4);
      }
   }

   public sprlem spr_u2153__u21C6_/* $VF was: spr⅓⇆ */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u2525__u2500_/* $VF was: spr┥─ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   

   


   private sprekm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 != 2)) {
         com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprlem recoveredValue2 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u2031_ = recoveredValue2;
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sproug recoveredValue4 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sproug)(recoveredValue4)).spr_u222D__u21C6_();
         this.spr_u201D_ = recoveredValue5;
         return;
      }
      int recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue6 != 1)) {
         com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u2031_ = recoveredValue8;
         this.spr_u201D_ = null;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdxba.spr_u2156__u201C_((java.lang.String)(("\u0018^\u0006^\u0002G\u0003\u0010\u001eU\u001cE\b^\u000eUM\\\b^\nD\u0005\nM"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
      throw recoveredValue18;
   }

   public sprekm(com.spire.presentation.packages.sprlem arg0) {
      this((com.spire.presentation.packages.sprlem)(arg0), (byte[])(null));
      return;
   }

   public sprekm(com.spire.presentation.packages.sprlem arg0, byte[] arg1) {
      super();
      this.spr_u2031_ = arg0;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
      this.spr_u201D_ = recoveredValue0;
      return;
   }
}
