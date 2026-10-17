package com.spire.presentation.packages;

public final class sprhur {
   private sprwvn spr_u2031_;

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public int spr_u2519__u2546_/* $VF was: spr┙╆ */(sprfcs sprfcs) {
      return this.spr_u2031_.indexOf(sprfcs);
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public sprhur(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprfcs spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprfcs)this.spr_u2031_.get(i);
   }

   public void spr_u25A4__u2546_/* $VF was: spr▤╆ */(int i, sprfcs sprfcs) {
      this.spr_u2031_.set(i, sprfcs);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u25D0__u2546_/* $VF was: spr◐╆ */(sprfcs sprfcs) {
      this.spr_u2031_.remove(sprfcs);
   }

   public void spr_u2579__u2546_/* $VF was: spr╹╆ */(sprfcs sprfcs) {
      this.spr_u2031_.add(sprfcs);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ 1;
      int i2 = 5 << 4;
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
