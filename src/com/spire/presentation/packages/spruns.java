package com.spire.presentation.packages;

public final class spruns {
   private sprwvn spr_u2031_;

   public void spr_u254B__u2521_/* $VF was: spr╋┡ */(sprgvja sprgvja) {
      this.spr_u2031_.add(sprgvja);
   }

   public spruns(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3 << 2 ^ 3;
      int l1 = 4 << 4;
      int i2 = (3 ^ 5) << 4 ^ 3;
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

   public spruns() {
      this.spr_u2031_ = new sprwvn();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.removeAt(i);
   }

   public void spr_u2528__u2521_/* $VF was: spr┨┡ */(int i, sprgvja sprgvja) {
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprgvja);
   }

   public sprgvja spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprgvja)this.spr_u2031_.get(i);
   }

   public void spr_u2046__u2546_/* $VF was: spr⁆╆ */(sprqtq<sprgvja> sprqtq) {
      this.spr_u2031_.sort(sprqtq);
   }

   public void spr_u246B__u2529_/* $VF was: spr⑫┩ */(sprgvja[] asprgvja) {
      int a;
      for (int j = a = 0; j < asprgvja.length; j = a) {
         this.spr_u2031_.add(asprgvja[a++]);
      }
   }

   public void spr_u21A1__u2521_/* $VF was: spr↡┡ */(sprgvja sprgvja) {
      this.spr_u2031_.remove(sprgvja);
   }

   public void spr_u00A9__u2547_/* $VF was: spr©╇ */(spruns spruns) {
      int a;
      for (int j = a = 0; j < spruns.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         this.spr_u2031_.add(spruns.spr_u2534_/* $VF was: spr┴ */(a++));
      }
   }

   public void spr_u2242__u2529_/* $VF was: spr≂┩ */(int i, sprgvja sprgvja) {
      this.spr_u2031_.set(i, sprgvja);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
