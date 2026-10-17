package com.spire.presentation.packages;

public class sprllm extends sprqqe {
   private sprddm spr_u201D_;
   private sproug spr_u2031_;

   public static com.spire.presentation.packages.sprllm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprllm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprllm)(null);
         } else {
            com.spire.presentation.packages.sprllm recoveredValue3 = new com.spire.presentation.packages.sprllm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprllm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprllm recoveredValue4 = (com.spire.presentation.packages.sprllm)(arg0);
         return (com.spire.presentation.packages.sprllm)(recoveredValue4);
      }
   }

   

   public byte[] spr_u06E9__u21C6_/* $VF was: spr۩⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public sprddm spr_u2594__u21C7_/* $VF was: spr▔⇇ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }


   public sprllm(com.spire.presentation.packages.sprddm arg0, byte[] arg1) {
      super();
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.sprfvg recoveredValue2 = new com.spire.presentation.packages.sprfvg((byte[])((com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1)))));
      this.spr_u2031_ = recoveredValue2;
      return;
   }

   private sprllm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprddm recoveredValue3 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sproug recoveredValue5 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u2031_ = recoveredValue5;
      return;
   }
}
