package com.spire.presentation.packages;

@sprtea
public class sprseaa implements Cloneable {
   private short spr_u203C_ = 1025;
   private short spr_u201D_;
   private short spr_u2031_ = 2052;

   public short spr_u00AC__u25A8_/* $VF was: spr¬▨ */() {
      return this.spr_u2031_;
   }

   public void spr_u253E__u25A9_/* $VF was: spr┾▩ */(short i) {
      this.spr_u201D_ = (short)i;
   }

   public sprseaa() {
      this.spr_u201D_ = 1033;
   }

   public short spr_u250D__u25A9_/* $VF was: spr┍▩ */() {
      return this.spr_u201D_;
   }

   public sprseaa spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (sprseaa)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i2 = (2 ^ 5) << 3 ^ 3;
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

   public short spr_u2591__u25A9_/* $VF was: spr░▩ */() {
      return this.spr_u203C_;
   }

   public void spr_u2159__u25A9_/* $VF was: spr⅙▩ */(short i) {
      this.spr_u2031_ = (short)i;
   }

   public void spr_u2022__u25A9_/* $VF was: spr•▩ */(short i) {
      this.spr_u203C_ = (short)i;
   }
}
