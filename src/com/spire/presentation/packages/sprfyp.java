package com.spire.presentation.packages;

public class sprfyp implements CharSequence {
   public char[] spr_u2031_;

   @Override
   public CharSequence subSequence(int i, int j) {
      return new String(this.spr_u2031_, i, j - i);
   }

   @Override
   public int length() {
      return this.spr_u2031_.length;
   }

   @Override
   public char charAt(int i) {
      return this.spr_u2031_[i];
   }
}
