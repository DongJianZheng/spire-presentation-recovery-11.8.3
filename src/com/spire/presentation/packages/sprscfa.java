package com.spire.presentation.packages;

public class sprscfa extends spreffa {
   private String spr_u203C_ = " ";
   public static final byte spr_u201D_ = -2;
   public static final int spr_u2031_ = 2;

   public sprscfa(String s) {
      this.spr_u203C_ = s;
   }

   public String spr_u2120__u2500_/* $VF was: spr℠─ */() {
      return this.spr_u203C_;
   }

   public sprscfa() {
   }

   public void spr_u2328__u2503_/* $VF was: spr⌨┃ */(String s) {
      if (s == null) {
         throw new sprkyja("value");
      }

      if (s.length() == 0) {
         throw new sprawja(
            "value",
            sprfoq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "6\u001d\u0018\u001f\u0010\u001c\u0001R\u0006\u001a\u001a\u0007\u0019\u0016U\u0011\u001a\u001c\u0001\u0013\u001c\u001cU\u0013\u0001R\u0019\u0017\u0014\u0001\u0001R\u001a\u001c\u0010R\u0006\u000b\u0018\u0010\u001a\u001e["
            )
         );
      }

      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u203C_)) {
         this.spr_u203C_ = s;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   @Override
   public void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen) {
      if (spreen == null) {
         throw new sprkyja("stream");
      }

      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)33);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-2);
      sprbifa.spr_u322F__u20E0__u2026__uFEFF__u2014_/* $VF was: spr㈯⃠…﻿— */(sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u203C_), spreen);
   }
}
