package com.spire.presentation.packages;

public class sprzom extends sprqqe {
   private sprddm spr_u201D_;
   private byte[] spr_u2031_;

   public static com.spire.presentation.packages.sprzom spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprzom recoveredValue0 = (com.spire.presentation.packages.sprzom)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprzom)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprzom);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprzom recoveredValue2 = (com.spire.presentation.packages.sprzom)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprzom)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprszm);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprzom recoveredValue6 = new com.spire.presentation.packages.sprzom((com.spire.presentation.packages.sprszm)(((com.spire.presentation.packages.sprszm)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzom)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcxe.spr_u2156__u201C_((java.lang.String)(("\u0014_\u0011V\u001aR\u0011\u0013\u0012Q\u0017V\u001eG]Z\u0013\u0013\u001aV\tz\u0013@\tR\u0013P\u0018\t]"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   

   public byte[] spr_u246B__u21C6_/* $VF was: spr⑫⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_));
      return new sprcen(sprrvm);
   }

   public sprddm spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u201D_;
   }


   public sprzom(com.spire.presentation.packages.sprddm arg0, byte[] arg1) {
      super();
      this.spr_u201D_ = arg0;
      int recoveredValue0 = arg1.length;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprzom)(this)).spr_u2031_;
      int recoveredValue3 = arg1.length;
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(recoveredValue3));
      return;
   }

   private sprzom(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprubs.spr_u2156__u201C_((java.lang.String)(("n\u0013HR_\u0017]\u0007I\u001cO\u0017\f\u0001E\bIH\f"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprddm recoveredValue12 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u201D_ = recoveredValue12;
      com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sproug recoveredValue14 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sproug)(recoveredValue14)).spr_u222D__u21C6_();
      this.spr_u2031_ = recoveredValue15;
      return;
   }
}
