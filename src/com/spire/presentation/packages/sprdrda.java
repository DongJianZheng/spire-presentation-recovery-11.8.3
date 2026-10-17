package com.spire.presentation.packages;

public class sprdrda {
   public int spr_u2026_;
   public int spr_u203C_;
   public byte[] spr_u201D_;
   public int spr_u2031_;

   public byte spr_u3020__u2122_/* $VF was: spr〠™ */() {
      return this.spr_u201D_[this.spr_u203C_++];
   }

   public void spr_u244A__u2121_/* $VF was: spr⑊℡ */() {
      this.spr_u203C_ = this.spr_u203C_ + this.spr_u2031_;
   }

   public void spr_u2154__u2122_/* $VF was: spr⅔™ */(byte i) {
      this.spr_u201D_[this.spr_u203C_++] = (byte)i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3;
      int k1 = 2 << 3 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprdrda(int i, int j, byte[] abyte) {
      this.spr_u2026_ = i;
      this.spr_u2031_ = j;
      this.spr_u201D_ = abyte;
   }
}
