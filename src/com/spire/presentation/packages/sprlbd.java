package com.spire.presentation.packages;

public class sprlbd {
   public int spr_u201D_;
   public byte[] spr_u2031_;

   public int spr_u2504__uFE34_/* $VF was: spr┄︴ */() {
      return this.spr_u201D_;
   }

   public sprlbd(int i, byte[] abyte) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = abyte;
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 1;
      int l1 = 4 << 3 ^ 3;
      int i2 = 4 << 4 ^ 2 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
