package com.spire.presentation.packages;

public final class sprkgs {
   private sprwvn spr_u2031_;

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u2328__u2547_/* $VF was: spr⌨╇ */(sprfjs sprfjs) {
      this.spr_u2031_.remove(sprfjs);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public sprfjs spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprfjs)this.spr_u2031_.get(i);
   }

   public sprkgs() {
      this.spr_u2031_ = new sprwvn();
   }

   public void spr_u2109__u2546_/* $VF was: spr℉╆ */(int i, sprfjs sprfjs) {
      this.spr_u2031_.set(i, sprfjs);
   }

   public void spr_u25A7__u2545_/* $VF was: spr▧╅ */(sprkgs sprkgs) {
      int a;
      for (int j = a = 0; j < sprkgs.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         this.spr_u2031_.add(sprkgs.spr_u2534_/* $VF was: spr┴ */(a++));
      }
   }

   public sprkgs(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   public void spr_u322C__u20DD__u2545_/* $VF was: spr㈬⃝╅ */(sprfjs sprfjs) {
      this.spr_u2031_.add(sprfjs);
   }

   public void spr_u25D1__u2546_/* $VF was: spr◑╆ */(int i, sprfjs sprfjs) {
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprfjs);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 5;
      int k1 = 2 << 3 ^ 5;
      int l1 = 1 << 3 ^ 2;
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
}
