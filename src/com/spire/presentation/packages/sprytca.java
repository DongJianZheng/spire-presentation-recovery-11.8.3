package com.spire.presentation.packages;

public abstract class sprytca extends sprnbda {
   private char spr_u2031_ = 0;

   private char[] spr_u253B__u215C_/* $VF was: spr┻⅜ */(char[] achar, int i, int j) {
      char[] achar1 = new char[j + 1];
      achar1[0] = this.spr_u2031_;
      System.arraycopy(achar, i, achar1, 1, j);
      return achar1;
   }

   public abstract void spr_u250C__u215C_/* $VF was: spr┌⅜ */(sprtuca sprtuca, char c0, char c1);

   public void spr_u2540__u215B_/* $VF was: spr╀⅛ */(sprtuca sprtuca, char i) {
      if (sprtuca.spr_u2031_) {
         this.spr_u2518__u215B_/* $VF was: spr┘⅛ */(sprtuca, (char)i, sprtuca.spr_u2020_ - 1);
      } else {
         this.spr_u2031_ = (char)i;
      }
   }

   public void spr_u2518__u215B_/* $VF was: spr┘⅛ */(sprtuca sprtuca, char i, int j) {
      if (super.spr_u2031_.spr_uFE34__u2519_/* $VF was: spr︴┙ */((char)i, j)) {
         sprytca sprytca = this;

         while (((sprnbda)sprytca).spr_u2031_.spr_u257A__u21C6_/* $VF was: spr╺⇆ */() > 0) {
            sprytca = this;
            this.spr_u203C__u215C_/* $VF was: spr‼⅜ */(sprtuca, super.spr_u2031_.spr_u00B6__u2516_/* $VF was: spr¶┖ */());
         }

         super.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = 0;
   }

   public abstract void spr_u203C__u215C_/* $VF was: spr‼⅜ */(sprtuca sprtuca, int i);

   public sprytca(sprwko sprwko) {
      super(sprwko);
   }

   @Override
   public void spr_u215B__u215A_/* $VF was: spr⅛⅚ */(sprtuca sprtuca) {
      char c0;
      if (sprmbka.spr_u2109__u252A_/* $VF was: spr℉┪ */(c0 = sprtuca.spr_u2018_[sprtuca.spr_u2020_++])) {
         this.spr_u2520__u215A_/* $VF was: spr┠⅚ */(sprtuca, c0);
      } else {
         this.spr_u233B__u215A_/* $VF was: spr⌻⅚ */(sprtuca, c0);
      }
   }

   public void spr_u2520__u215C_/* $VF was: spr┠⅜ */(sprtuca sprtuca, char i) {
      this.spr_u2518__u215B_/* $VF was: spr┘⅛ */(sprtuca, (char)i, sprtuca.spr_u2020_ - 1);
   }

   public void spr_uFE3C__u215B_/* $VF was: spr︼⅛ */(sprtuca sprtuca, char i) {
      this.spr_u2518__u215B_/* $VF was: spr┘⅛ */(sprtuca, (char)i, sprtuca.spr_u2020_);
   }

   public void spr_u233B__u215A_/* $VF was: spr⌻⅚ */(sprtuca sprtuca, char i) {
      this.spr_u203C__u215C_/* $VF was: spr‼⅜ */(sprtuca, i);
   }

   public void spr_u2520__u215A_/* $VF was: spr┠⅚ */(sprtuca sprtuca, char i) {
      char c0 = (char)i;
      if (!Character.isHighSurrogate((char)i)) {
         this.spr_u2520__u215C_/* $VF was: spr┠⅜ */(sprtuca, c0);
      } else if (sprtuca.spr_u2020_ >= sprtuca.spr_u203C_) {
         this.spr_u2540__u215B_/* $VF was: spr╀⅛ */(sprtuca, c0);
      } else {
         char c1;
         if (!Character.isLowSurrogate(c1 = sprtuca.spr_u2018_[sprtuca.spr_u2020_])) {
            this.spr_uFE3C__u215B_/* $VF was: spr︼⅛ */(sprtuca, c0);
         } else {
            sprtuca.spr_u2020_++;
            this.spr_u250C__u215C_/* $VF was: spr┌⅜ */(sprtuca, c0, c1);
         }
      }
   }

   @Override
   public sprtuca spr_u2524__u215A_/* $VF was: spr┤⅚ */(char[] achar, int i, int j, byte[] abyte, int k, boolean l) {
      if (this.spr_u2031_ == 0) {
         return new sprtuca(achar, i, j, abyte, k, (boolean)l);
      }

      char[] achar1 = this.spr_u253B__u215C_/* $VF was: spr┻⅜ */(achar, i, j);
      this.spr_u2504_/* $VF was: spr┄ */();
      return new sprtuca(achar1, 0, achar1.length, abyte, k, (boolean)l);
   }
}
