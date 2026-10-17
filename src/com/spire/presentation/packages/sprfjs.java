package com.spire.presentation.packages;

public final class sprfjs {
   private sprwvn spr_u2031_;

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.removeAt(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 ^ 5;
      int l1 = 1 << 3 ^ 5;
      int i2 = 5 << 4 ^ (3 ^ 5) << 1;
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

   public sprogs spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprogs)this.spr_u2031_.get(i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u2021__u2547_/* $VF was: spr‡╇ */(sprogs[] asprogs) {
      int a;
      for (int j = a = 0; j < asprogs.length; j = a) {
         this.spr_u2031_.add(asprogs[a++]);
      }
   }

   public void spr_u251E__u2546_/* $VF was: spr┞╆ */(sprogs sprogs) {
      this.spr_u2031_.remove(sprogs);
   }

   public sprfjs(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public sprfjs() {
      this.spr_u2031_ = new sprwvn();
   }

   public void spr_u2546__u2546_/* $VF was: spr╆╆ */(int i, sprogs sprogs) {
      this.spr_u2031_.set(i, sprogs);
   }

   public void spr_u250A__u2546_/* $VF was: spr┊╆ */(int i, sprogs sprogs) {
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprogs);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u2516__u2546_/* $VF was: spr┖╆ */(sprfjs sprfjs) {
      int a;
      for (int j = a = 0; j < sprfjs.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         this.spr_u2031_.add(sprfjs.spr_u2534_/* $VF was: spr┴ */(a++));
      }
   }

   public void spr_uFE3C__u2547_/* $VF was: spr︼╇ */(sprogs sprogs) {
      this.spr_u2031_.add(sprogs);
   }

   public void spr_u2046__u2546_/* $VF was: spr⁆╆ */(sprqtq<sprogs> sprqtq) {
      this.spr_u2031_.sort(sprqtq);
   }
}
