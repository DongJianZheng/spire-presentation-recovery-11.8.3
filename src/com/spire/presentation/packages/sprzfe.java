package com.spire.presentation.packages;

public class sprzfe extends sprkra {
   public static final int spr_u00A9_ = 1;
   public static final int spr_u2019_ = 4;
   public static final int spr_u00B6_ = 8;
   public static final int spr_u201C_ = 32;
   private sprmra spr_u2018_;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 128;
   public static final int spr_u203C_ = 16;
   public static final int spr_u201D_ = 32768;
   public static final int spr_u2031_ = 64;

   

   @Override
   public String toString() {
      byte[] abyte;
      return (abyte = this.spr_u2018_.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length == 1
         ? new StringBuilder().insert(0, sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("J/x\u001fr+f/;j12")).append(Integer.toHexString(abyte[0] & 255)).toString()
         : new StringBuilder()
            .insert(0, sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("R}`Mjy~}#8)`"))
            .append(Integer.toHexString((abyte[1] & 255) << 8 | abyte[0] & 255))
            .toString();
   }

   public boolean spr_u215A__u21AE_/* $VF was: spr⅚↮ */(int i) {
      return (this.spr_u2018_.spr_u25A1__u201C_/* $VF was: spr□“ */() & i) == i;
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2018_.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public static sprzfe spr_u2521__u201C_/* $VF was: spr┡“ */(sprszd sprszd) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszd.spr_u2585__u21AE_/* $VF was: spr▅↮ */(sprtie.spr_u222E_));
   }

   public int spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */() {
      return this.spr_u2018_.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2018_;
   }

   public static com.spire.presentation.packages.sprzfe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzfe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzfe)(null);
         } else {
            com.spire.presentation.packages.sprzfe recoveredValue3 = new com.spire.presentation.packages.sprzfe((com.spire.presentation.packages.sprmra)((com.spire.presentation.packages.sprmra.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzfe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzfe recoveredValue4 = (com.spire.presentation.packages.sprzfe)(arg0);
         return (com.spire.presentation.packages.sprzfe)(recoveredValue4);
      }
   }


   private sprzfe(com.spire.presentation.packages.sprmra arg0) {
      super();
      this.spr_u2018_ = arg0;
      return;
   }

   public sprzfe(int arg0) {
      super();
      com.spire.presentation.packages.sprmra recoveredValue1 = new com.spire.presentation.packages.sprmra((int)(arg0));
      this.spr_u2018_ = recoveredValue1;
      return;
   }
}
