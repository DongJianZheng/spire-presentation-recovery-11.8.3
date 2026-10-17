package com.spire.presentation.packages;

public class sprvom extends sprqqe {
   private sprlem spr_u201D_;
   private sproug spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprvom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvom)(null);
         } else {
            com.spire.presentation.packages.sprvom recoveredValue3 = new com.spire.presentation.packages.sprvom((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvom recoveredValue4 = (com.spire.presentation.packages.sprvom)(arg0);
         return (com.spire.presentation.packages.sprvom)(recoveredValue4);
      }
   }

   public sprlem spr_u2153__u21C6_/* $VF was: spr⅓⇆ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   

   public static sprvom spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }


   private sprvom(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sproug recoveredValue3 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprlem recoveredValue5 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue4));
      this.spr_u201D_ = recoveredValue5;
      return;
   }

   public sprvom(byte[] arg0, com.spire.presentation.packages.sprlem arg1) {
      super();
      com.spire.presentation.packages.sprfvg recoveredValue2 = new com.spire.presentation.packages.sprfvg((byte[])((com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0)))));
      this.spr_u2031_ = recoveredValue2;
      this.spr_u201D_ = arg1;
      return;
   }
}
