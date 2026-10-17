package com.spire.presentation.packages;

public final class sprhxr {
   private sprwvn spr_u2031_;

   public int spr_u258B__u2546_/* $VF was: spr▋╆ */(sprzvr sprzvr) {
      return this.spr_u2031_.indexOf(sprzvr);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprhxr(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   public sprzvr spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprzvr)this.spr_u2031_.get(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4;
      int l1 = 4 << 4 ^ 5 << 1;
      int i2 = (2 ^ 5) << 4 ^ 1;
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

   public sprhxr() {
      this.spr_u2031_ = new sprwvn();
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public void spr_u2528__u2546_/* $VF was: spr┨╆ */(int i, sprzvr sprzvr) {
      this.spr_u2031_.set(i, sprzvr);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u2155__u2545_/* $VF was: spr⅕╅ */(sprzvr sprzvr) {
      this.spr_u2031_.add(sprzvr);
   }

   public void spr_u25A0__u2546_/* $VF was: spr■╆ */(sprzvr sprzvr) {
      this.spr_u2031_.remove(sprzvr);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }
}
