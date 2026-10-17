package com.spire.presentation.packages;

public abstract class sprzyda {
   private String spr_u2026_;
   private String spr_u203C_;
   private byte spr_u201D_;
   private int spr_u2031_;

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) {
      if (this.spr_u2026_ != null && this.spr_u2026_.length() > this.spr_u2031_) {
         String s2 = sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "S\u0012i\u0006`Si\u0016k\u0014q\u001b%\u0011l\u0014b\u0016wSq\u001bd\u001d%\u0006u\u0003`\u0001g\u001cp\u001daS-\b5\u000e,]"
         );
         Object[] aobject1 = new Object[0];
         boolean flag = true;
         String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject1);
         Object[] aobject = new Object[1];
         boolean flag1 = true;
         aobject[0] = this.spr_u2031_;
         throw new sprrpha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      }

      this.spr_u2026_ = s;
   }

   public sprzyda(String s, int i) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = i;
      this.spr_u201D_ = -1;
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public sprosda spr_u2521__u215D_/* $VF was: spr┡⅝ */(byte i) {
      byte b0 = (byte)i;
      if ((i & 0xFF) == 255) {
         b0 = this.spr_u3020__u215D_/* $VF was: spr〠⅝ */();
      }

      sprosda sprosda = new sprosda((byte)48);
      sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprvuda.spr_u222B__u215E_/* $VF was: spr∫⅞ */(this.spr_u203C_));
      switch (b0) {
         case 19:

            sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)19, sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2026_)));
            return sprosda;
         case 22:
            sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)22, sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2026_)));
            return sprosda;
         case 30:
            sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)30, sprszca.spr_u233B__u215C_/* $VF was: spr⌻⅜ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2026_)));
         default:
            return sprosda;
      }
   }

   public sprosda spr_u2026__u215E_/* $VF was: spr…⅞ */() {
      return this.spr_u2521__u215D_/* $VF was: spr┡⅝ */(this.spr_u201D_);
   }

   public byte[] spr_u2536__u215D_/* $VF was: spr┶⅝ */(byte i) {
      return this.spr_u2521__u215D_/* $VF was: spr┡⅝ */((byte)i).spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public sprzyda(String s, int i, byte j) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = i;
      this.spr_u201D_ = (byte)j;
   }

   public sprosda spr_u257A__u215D_/* $VF was: spr╺⅝ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */();
   }

   private byte spr_u3020__u215D_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzyda)(this)).spr_u2026_;
         int recoveredValue5 = ((java.lang.String)(recoveredValue4)).length();
         if (recoveredValue2 >= recoveredValue5) {
            return (byte)((byte)(19));
         } else {
            java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprzyda)(this)).spr_u2026_;
            char recoveredValue7 = ((java.lang.String)(recoveredValue6)).charAt((int)(recoveredValue1));
            char recoveredValue8 = recoveredValue7;
            switch (recoveredValue7) {
               case 64: case 95: {
               int recoveredValue9 = (int)(30);
               looprecoveredValue10: while (true) {
                  if (0 != 0) {
                     int recoveredValue11 = (int)(recoveredValue9);
                     recoveredValue9 = recoveredValue11;
                     continue looprecoveredValue10;
                  } else {
                     return (byte)((byte)(recoveredValue9));
                  }
               }
               }
               default: {
               if (recoveredValue8 <= 127) {
                  int recoveredValue12 = recoveredValue1 + (1);
                  int recoveredValue13 = (int)(recoveredValue12);
                  int recoveredValue14 = (int)(recoveredValue12);
                  recoveredValue1 = recoveredValue13;
                  recoveredValue2 = recoveredValue14;
                  continue looprecoveredValue3;
               } else {
                  return (byte)((byte)(30));
               }
               }
            }
         }
      }
   }
}
