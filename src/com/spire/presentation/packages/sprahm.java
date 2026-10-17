package com.spire.presentation.packages;

public class sprahm extends sprqqe {
   public sprddm spr_u201D_;
   public byte[] spr_u2031_;

   public sprddm spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u201D_;
   }

   

   public static com.spire.presentation.packages.sprahm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprahm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprahm)(null);
         } else {
            com.spire.presentation.packages.sprahm recoveredValue3 = new com.spire.presentation.packages.sprahm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprahm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprahm recoveredValue4 = (com.spire.presentation.packages.sprahm)(arg0);
         return (com.spire.presentation.packages.sprahm)(recoveredValue4);
      }
   }

   public byte[] spr_u2532__u21C7_/* $VF was: spr┲⇇ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_));
      return new sprcen(sprrvm);
   }


   public sprahm(com.spire.presentation.packages.sprddm arg0, byte[] arg1) {
      super();
      this.spr_u201D_ = arg0;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private sprahm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 != 2)) {
         com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprddm recoveredValue2 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u201D_ = recoveredValue2;
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sproug recoveredValue4 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sproug)(recoveredValue4)).spr_u222D__u21C6_();
         this.spr_u2031_ = recoveredValue5;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrdaa.spr_u2156__u201C_((java.lang.String)(("x.z>n%h.+#j8+<y$e,+%~&i.ykd-+.g.f.e?x"))))));
      throw recoveredValue9;
   }
}
