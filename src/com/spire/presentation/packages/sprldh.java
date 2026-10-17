package com.spire.presentation.packages;

public class sprldh extends sprqqe {
   private final byte[] spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprfvg(this.spr_u2031_);
   }

   public static com.spire.presentation.packages.sprldh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprldh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprldh)(null);
         } else {
            com.spire.presentation.packages.sprldh recoveredValue3 = new com.spire.presentation.packages.sprldh((com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprldh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprldh recoveredValue4 = (com.spire.presentation.packages.sprldh)(arg0);
         return (com.spire.presentation.packages.sprldh)(recoveredValue4);
      }
   }

   

   public byte[] spr_u232D__u232E_/* $VF was: spr⌭⌮ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   private void spr_u252D__u232D_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprldh)(this)).spr_u2031_;
      int recoveredValue1 = recoveredValue0.length;
      if (!(recoveredValue1 == 2)) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxxda.spr_u2156__u201C_((java.lang.String)(("8\u0000\u001d\u0005t\f!\u0012 A6\u0004tSt\u000e7\u00151\u0015'"))))));
         throw recoveredValue5;
      }
      return;
   }


   private sprldh(com.spire.presentation.packages.sproug arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sproug)(arg0)).spr_u222D__u21C6_();
      this((byte[])(recoveredValue0));
      return;
   }

   public sprldh(byte[] arg0) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u252D__u232D_();
      return;
   }
}
