package com.spire.presentation.packages;

public class sprstq {
   private Object spr_u203C_;
   private sprfuq spr_u201D_;
   private int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 4 << 1;
      int l1 = 4 << 3 ^ 3;
      int i2 = 4 << 4 ^ 3 << 2 ^ 1;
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

   public sprfuq spr_u2449__u252F_/* $VF was: spr⑉┯ */() {
      return this.spr_u201D_;
   }

   public void spr_u2534__u252F_/* $VF was: spr┴┯ */(sprfuq sprfuq) {
      this.spr_u201D_ = sprfuq;
   }

   public void spr_u25CF__u252F_/* $VF was: spr●┯ */(Object object) {
      this.spr_u203C_ = object;
   }

   public Object spr_u201D__u252F_/* $VF was: spr”┯ */() {
      return this.spr_u203C_;
   }

   public void spr_u25A4__u2530_/* $VF was: spr▤┰ */(int i) {
      this.spr_u2031_ = i;
   }

   public int spr_u224C__u252F_/* $VF was: spr≌┯ */() {
      return this.spr_u2031_;
   }
}
