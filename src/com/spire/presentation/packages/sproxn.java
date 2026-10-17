package com.spire.presentation.packages;

@sprtea
public abstract class sproxn {
   private sprvqo spr_u201D_;
   private sprdsp spr_u2031_ = new sprdsp();

   public abstract sprdsp spr_u3020__u2510_/* $VF was: spr〠┐ */();

   public sprdsp spr_u2122__u250C_/* $VF was: spr™┌ */() {
      return this.spr_u2031_;
   }

   public sproxn(sprvqo sprvqo) {
      this.spr_u201D_ = sprvqo;
   }

   public void spr_u224C__u2510_/* $VF was: spr≌┐ */(int i) {
      this.spr_u21A1__u250D_/* $VF was: spr↡┍ */().spr_u3027__u2524_/* $VF was: spr〧┤ */(i);
      this.spr_u2515__u2510_/* $VF was: spr┕┐ */(
         this.spr_u21A1__u250D_/* $VF was: spr↡┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u2555__u2524_/* $VF was: spr╕┤ */(i).spr_u2520__u2507_/* $VF was: spr┠┇ */(), i
      );
   }

   public void spr_u201C__u2510_/* $VF was: spr“┐ */(int i, int j) {
      int k = this.spr_u21A1__u250D_/* $VF was: spr↡┍ */().spr_u2018__u2525_/* $VF was: spr‘┥ */(i);
      if (j != 0) {
         this.spr_u21A1__u250D_/* $VF was: spr↡┍ */().spr_u2327__u251D_/* $VF was: spr⌧┝ */(j, k);
         this.spr_u2515__u2510_/* $VF was: spr┕┐ */(i, j);
      }
   }

   public void spr_u2515__u2510_/* $VF was: spr┕┐ */(int i, int j) {
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = j;
      this.spr_u233B__u250D_/* $VF was: spr⌻┍ */(i, aint);
   }

   public abstract sprdsp spr_u232B__u2510_/* $VF was: spr⌫┐ */();

   public abstract int spr_u2339__u2510_/* $VF was: spr⌹┐ */(int i);

   public sprvqo spr_u21A1__u250D_/* $VF was: spr↡┍ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3;
      int k1 = (2 ^ 5) << 4 ^ 3;
      int l1 = (2 ^ 5) << 4 ^ 1;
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

   public void spr_u233B__u250D_/* $VF was: spr⌻┍ */(int i, int[] aint) {
      int j = this.spr_u2339__u2510_/* $VF was: spr⌹┐ */(i);
      if (!this.spr_u2031_.spr_u252B__u2529_/* $VF was: spr┫┩ */(j)) {
         this.spr_u2031_.spr_u222F__u2506_/* $VF was: spr∯┆ */(j, aint);
      }
   }

   public boolean spr_u2519__u2510_/* $VF was: spr┙┐ */() {
      return this.spr_u201D_.spr_u2519__u2510_/* $VF was: spr┙┐ */();
   }

   public boolean spr_u222B__u2510_/* $VF was: spr∫┐ */() {
      return this.spr_u201D_.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u222B__u2510_/* $VF was: spr∫┐ */();
   }

   public void spr_u2506__u250D_/* $VF was: spr┆┍ */() {
      int i;
      for (int l = i = 0; l < this.spr_u21A1__u250D_/* $VF was: spr↡┍ */().spr_u232B__u2510_/* $VF was: spr⌫┐ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = i) {
         int j = this.spr_u21A1__u250D_/* $VF was: spr↡┍ */().spr_u232B__u2510_/* $VF was: spr⌫┐ */().spr_u2153__u2326_/* $VF was: spr⅓⌦ */(i);
         int k = (Integer)this.spr_u21A1__u250D_/* $VF was: spr↡┍ */().spr_u232B__u2510_/* $VF was: spr⌫┐ */().spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
         i++;
         this.spr_u2515__u2510_/* $VF was: spr┕┐ */(k, j);
      }
   }

   public void spr_u2512__u250A_/* $VF was: spr┒┊ */(spreen spreen) {
      this.spr_u201D_.spr_u2512__u250A_/* $VF was: spr┒┊ */(spreen);
   }
}
