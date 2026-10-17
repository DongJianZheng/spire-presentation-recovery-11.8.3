package com.spire.presentation.packages;

public class sprqld {
   private int spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u203C_ ^ sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public sprqld(byte[] abyte, int i, int j) {
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
   }

   public int spr_u322D__u20DF__uFE3B_/* $VF was: spr㈭⃟︻ */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprqld)) {
         return false;
      }

      sprqld sprqld;
      return (sprqld = (sprqld)object).spr_u203C_ != this.spr_u203C_ ? false : sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprqld.spr_u2031_);
   }

   public int spr_u257D__uFE3C_/* $VF was: spr╽︼ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u222E__u2031_/* $VF was: spr∮‱ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 << 1;
      int k1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 2 << 3 ^ 4;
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

   public sprqld(byte[] abyte, int i) {
      this(abyte, i, -1);
   }
}
