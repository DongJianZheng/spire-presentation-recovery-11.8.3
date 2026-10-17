package com.spire.presentation.packages;

@sprtea
public class sprdfp {
   private sprzsp spr_u201D_;
   private sprzsp spr_u2031_ = new sprzsp();

   public int spr_u2553__u2521_/* $VF was: spr╓┡ */(int i) {
      return spr_u251C__u2529_/* $VF was: spr├┩ */(this.spr_u201D_, i, Integer.MIN_VALUE);
   }

   public int spr_u2120__u2521_/* $VF was: spr℠┡ */(int i) {
      return spr_u2026__u2529_/* $VF was: spr…┩ */(this.spr_u2031_, i);
   }

   public int spr_u2031__u2521_/* $VF was: spr‱┡ */(int i, int j) {
      return spr_u251C__u2529_/* $VF was: spr├┩ */(this.spr_u201D_, i, j);
   }

   public sprdfp() {
      this.spr_u201D_ = new sprzsp();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = (3 ^ 5) << 3 ^ 3;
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

   public void spr_u2511__u2529_/* $VF was: spr┑┩ */(int i, int j) {
      this.spr_u2031_.spr_u257D__u2020_/* $VF was: spr╽† */(i, j);
      this.spr_u201D_.spr_u257D__u2020_/* $VF was: spr╽† */(j, i);
   }

   public int spr_u2592__u2521_/* $VF was: spr▒┡ */(int i) {
      return spr_u2026__u2529_/* $VF was: spr…┩ */(this.spr_u201D_, i);
   }

   public int spr_u00AE__u2529_/* $VF was: spr®┩ */(int i) {
      return spr_u251C__u2529_/* $VF was: spr├┩ */(this.spr_u2031_, i, Integer.MIN_VALUE);
   }

   public int spr_u2578__u2521_/* $VF was: spr╸┡ */(int i, int j) {
      return spr_u251C__u2529_/* $VF was: spr├┩ */(this.spr_u2031_, i, j);
   }

   private static int spr_u251C__u2529_(sprzsp arg0, int arg1, int arg2) {
      return sprfgp.spr_u222B__u2521_(spr_u2026__u2529_(arg0, arg1), arg2);
   }

   private static int spr_u2026__u2529_(sprzsp arg0, int arg1) {
      if (arg1 == Integer.MIN_VALUE) {
         return Integer.MIN_VALUE;
      } else {
         int var2;
         return sprzsp.spr_u2339__u2521_(var2 = arg0.spr_u2534_(arg1)) ? Integer.MIN_VALUE : var2;
      }
   }
}
