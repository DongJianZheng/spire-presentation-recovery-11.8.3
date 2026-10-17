package com.spire.presentation.packages;

public abstract class sprfjda extends sprhlda {
   private byte[] spr_u2026_;
   private sprmqda spr_u203C_;
   private byte spr_u201D_;
   private byte spr_u2031_;

   public sprfjda(sprmqda sprmqda, byte i, byte j) {
      this.spr_u203C_ = sprmqda;
      this.spr_u2031_ = (byte)i;
      this.spr_u201D_ = (byte)j;
   }

   public byte spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u201D_;
   }

   public byte spr_u2585__u215D_/* $VF was: spr▅⅝ */() {
      return this.spr_u2031_;
   }

   public abstract void spr_u2542__u215D_/* $VF was: spr╂⅝ */();

   public void spr_u257B__u2444_/* $VF was: spr╻⑄ */() {
      switch (this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2510__u215C_/* $VF was: spr┐⅜ */()) {
         case -1073741824:
         case 192:

            this.spr_u2542__u215D_/* $VF was: spr╂⅝ */();
            return;
         case 12:
         default:
            throw new sprmmia(
               sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "4U\u0012N\u0011K\u000eI\u0015^\u0005\u001b\u0012^\u0002N\u0013R\u0015BAK\u0013T\u0015T\u0002T\r\u001b\u0015B\u0011^"
               )
            );
         case 48:
            this.spr_u2532__u215D_/* $VF was: spr┲⅝ */();
      }
   }

   public sprfjda(sprmqda sprmqda, byte i) {
      this(sprmqda, (byte)i, (byte)22);
   }

   public static boolean spr_u25A0__u215C_/* $VF was: spr■⅜ */(byte[] abyte, byte[] abyte1) {
      if (abyte != null && abyte1 != null) {
         if (abyte.length != abyte1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j < abyte.length; j = ++i) {
            if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte1[i], 6)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void spr_u2511__u253A_/* $VF was: spr┑┺ */() {
      if (this.spr_u201D__u2502_/* $VF was: spr”│ */()) {
         if (this.spr_u2026_ == null) {
            this.spr_u2026_ = this.spr_u2529__u215D_/* $VF was: spr┩⅝ */();
         }

         this.spr_u203C_.spr_u222D__u215D_/* $VF was: spr∭⅝ */().spr_u25A1__u00A9_/* $VF was: spr□© */(this.spr_u2026_);
         this.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2026_ = null;
      }
   }

   public sprfjda(sprmqda sprmqda, byte i, byte[] abyte) {
      super(abyte);
      this.spr_u203C_ = sprmqda;
      this.spr_u2031_ = (byte)i;
   }

   public byte[] spr_u2529__u215D_/* $VF was: spr┩⅝ */() {
      this.spr_u2026_ = null;
      if (this.spr_u201D__u2502_/* $VF was: spr”│ */()) {
         byte[] abyte;
         int i = (abyte = this.spr_u2584__u222B_/* $VF was: spr▄∫ */()).length;
         byte[] abyte1 = new byte[4 + i];
         boolean flag = true;
         this.spr_u2026_ = abyte1;
         this.spr_u2026_[0] = this.spr_u2585__u215D_/* $VF was: spr▅⅝ */();
         this.spr_u2026_[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 16, 9);
         this.spr_u2026_[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 8, 9);
         this.spr_u2026_[3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 9);
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 4, i);
      }

      return this.spr_u2026_;
   }

   public abstract void spr_u2532__u215D_/* $VF was: spr┲⅝ */();

   public sprmqda spr_u2531__u00AC_/* $VF was: spr┱¬ */() {
      return this.spr_u203C_;
   }
}
