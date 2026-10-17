package com.spire.presentation.packages;

public final class sprqcs {
   private sprwvn spr_u2031_ = new sprwvn();

   public sprkbs spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprkbs)this.spr_u2031_.get(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 1;
      int k1 = 5 << 3 ^ 2;
      int l1 = 4 << 4 ^ 2 << 2 ^ 3;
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

   public int spr_u2020__u2546_/* $VF was: spr†╆ */(sprkbs sprkbs) {
      return this.spr_u2031_.indexOf(sprkbs);
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u2531__u2546_/* $VF was: spr┱╆ */(sprkbs sprkbs) {
      this.spr_u2031_.add(sprkbs);
   }

   public void spr_u2103__u2546_/* $VF was: spr℃╆ */(sprkbs sprkbs) {
      this.spr_u2031_.remove(sprkbs);
   }

   public void spr_u253C__u2546_/* $VF was: spr┼╆ */(int i, sprkbs sprkbs) {
      this.spr_u2031_.set(i, sprkbs);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }
}
