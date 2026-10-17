package com.spire.presentation.packages;

public class sprgida {
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private sprsnda spr_u2031_;

   public void spr_u222F__u215D_/* $VF was: spr∯⅝ */(byte[] abyte) {
      this.spr_u201D_ = abyte;
   }

   public byte[] spr_u2593__u215D_/* $VF was: spr▓⅝ */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int k1 = 5 << 4 ^ 3;
      int l1 = 4 << 3 ^ 4;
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

   public byte[] spr_u2153__u215D_/* $VF was: spr⅓⅝ */() {
      return this.spr_u201D_;
   }

   public void spr_u25A9__u215C_/* $VF was: spr▩⅜ */(sprsnda sprsnda) {
      this.spr_u2031_ = sprsnda;
   }

   public void spr_u2507__u215D_/* $VF was: spr┇⅝ */(byte[] abyte) {
      this.spr_u203C_ = abyte;
   }

   public sprsnda spr_u2531_/* $VF was: spr┱ */() {
      return this.spr_u2031_;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_ = null;
   }
}
