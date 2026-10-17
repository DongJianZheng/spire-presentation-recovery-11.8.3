package com.spire.presentation.packages;

public class sprnoq {
   private sprauq spr_u203C_;
   private sprovq spr_u201D_;
   private sprtuq spr_u2031_;

   public sprauq spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      return this.spr_u203C_;
   }

   public void spr_u2527__u252D_/* $VF was: spr┧┭ */(sprtuq sprtuq) {
      this.spr_u2031_ = sprtuq;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4;
      int l1 = (3 ^ 5) << 4 ^ 1 << 1;
      int i2 = 4 << 3 ^ 5;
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

   public void spr_u2243__u252C_/* $VF was: spr≃┬ */(sprovq sprovq) {
      this.spr_u201D_ = sprovq;
   }

   public void spr_u222E__u252C_/* $VF was: spr∮┬ */(sprauq sprauq) {
      this.spr_u203C_ = sprauq;
   }

   public sprtuq spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u2031_;
   }

   public sprnoq() {
      this.spr_u2243__u252C_/* $VF was: spr≃┬ */(new sprovq());
      this.spr_u2031_ = sprtuq.spr_u203C_;
      this.spr_u222E__u252C_/* $VF was: spr∮┬ */(new sprauq());
   }

   public sprovq spr_u2555__u2512_/* $VF was: spr╕┒ */() {
      return this.spr_u201D_;
   }
}
