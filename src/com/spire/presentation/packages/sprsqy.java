package com.spire.presentation.packages;

public class sprsqy extends sprcpy {
   public static final int spr_u201D_ = 4000;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4000;
   }

   

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return new sprfkha().spr_u232E__u215C_/* $VF was: spr⌮⅜ */(this.spr_u2026_.spr_u252B__u2590_/* $VF was: spr┫▐ */());
   }

   @Override
   public String spr_u215B__u258F_/* $VF was: spr⅛▏ */() {
      String a = this.spr_u2513__u258F_/* $VF was: spr┓▏ */();
      if (this.spr_u2026_ != null && this.spr_u2026_.spr_u2031_ != null) {
         a = "";

         int ax;
         for (int j = ax = 0; j < this.spr_u2026_.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ax) {
            if (ax > 0) {
               a = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(a, '\r');
            }

            sprjkba sprjkba = this.spr_u2026_.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(ax);
            ax++;
            a = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(a, sprjkba.spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
         }
      }

      return a;
   }

   

   

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      byte[] a;
      System.arraycopy(a = new sprfkha().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2026_.spr_u252B__u2590_/* $VF was: spr┫▐ */()), 0, abyte, i, a.length);
      return a.length;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      char[] a;
      if ((a = new sprfkha().spr_u25A5__u215B_/* $VF was: spr▥⅛ */(abyte, i, j)) != null) {
         this.spr_u203C_ = new String(a);
      }
   }

   


   public sprsqy() {
      super();
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4000;
      return;
   }

   public sprsqy(com.spire.presentation.packages.sprcpy arg0) {
      super();
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4000;
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprtwr)(arg0)).spr_u2019_;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2019_ = recoveredValue0;
      com.spire.presentation.packages.sprqjy recoveredValue1 = ((com.spire.presentation.packages.sprcpy)(arg0)).spr_u2026_;
      ((com.spire.presentation.packages.sprcpy)(this)).spr_u2026_ = recoveredValue1;
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprcpy)(arg0)).spr_u2513__u258F_();
      ((com.spire.presentation.packages.sprcpy)(this)).spr_u203C_ = recoveredValue2;
      short recoveredValue3 = ((com.spire.presentation.packages.sprcpy)(arg0)).spr_u232C__u2527_();
      ((com.spire.presentation.packages.sprsqy)(this)).spr_u244A__u2544_((short)(recoveredValue3));
      return;
   }

   public sprsqy(java.lang.Object arg0, int arg1, int arg2, int arg3, byte[] arg4, com.spire.presentation.packages.sprqjy arg5) {
      super((java.lang.Object)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (byte[])(arg4), (com.spire.presentation.packages.sprqjy)(arg5));
      return;
   }

   public sprsqy(com.spire.presentation.packages.sprqjy arg0) {
      super((com.spire.presentation.packages.sprqjy)(arg0));
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4000;
      return;
   }
}
