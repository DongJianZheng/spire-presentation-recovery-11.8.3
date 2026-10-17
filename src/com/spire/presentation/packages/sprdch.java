package com.spire.presentation.packages;

public class sprdch extends sprqqe {
   private final byte[] spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprfvg(this.spr_u2031_);
   }

   

   public byte[] spr_u201D__u232E_/* $VF was: spr”⌮ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprdch spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdch);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdch)(null);
         } else {
            com.spire.presentation.packages.sprdch recoveredValue3 = new com.spire.presentation.packages.sprdch((com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdch)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdch recoveredValue4 = (com.spire.presentation.packages.sprdch)(arg0);
         return (com.spire.presentation.packages.sprdch)(recoveredValue4);
      }
   }


   public sprdch(byte[] arg0) {
      super();
      int recoveredValue0 = arg0.length;
      if (!(recoveredValue0 == 16)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprprc.spr_u2156__u201C_((java.lang.String)(("ym{otcp$fap`5jzp55#$w}aaf"))))));
         throw recoveredValue4;
      }
      byte[] recoveredValue5 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0));
      this.spr_u2031_ = recoveredValue5;
      return;
   }

   private sprdch(com.spire.presentation.packages.sproug arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sproug)(arg0)).spr_u222D__u21C6_();
      this((byte[])(recoveredValue0));
      return;
   }
}
