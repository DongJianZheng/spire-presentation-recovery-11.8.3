package com.spire.presentation.packages;

public class sprecca {
   private int[] spr_u201D_;
   private float[] spr_u2031_;

   public sprecca(int[] aint, float[] afloat) {
      this.spr_u201D_ = aint;
      this.spr_u2031_ = afloat;
   }

   public String spr_u25A1__u3028_/* $VF was: spr□〨 */(String s, int[] aint) {
      int a = aint[0];
      if (aint[0] >= s.length()) {
         return "";
      }

      float ax = this.spr_u258E__u3028_/* $VF was: spr▎〨 */(s.charAt(aint[0]));
      aint[0]++;
      if (Float.isNaN(ax)) {
         for (int[] aint2 = aint; aint2[0] < s.length() && Float.isNaN(this.spr_u258E__u3028_/* $VF was: spr▎〨 */(s.charAt(aint[0]))); aint[0]++) {
            aint2 = aint;
         }
      } else {
         for (int[] aint1 = aint; aint1[0] < s.length() && ax == this.spr_u258E__u3028_/* $VF was: spr▎〨 */(s.charAt(aint[0])); aint[0]++) {
            aint1 = aint;
         }
      }

      return a == 0 && aint[0] == s.length() ? s : s.substring(a, a + (aint[0] - a));
   }

   public float spr_u258E__u3028_/* $VF was: spr▎〨 */(char i) {
      int j = -1;
      int a;
      int l = a = 0;

      while (true) {
         if (l >= this.spr_u201D_.length) {
            l = j;
            break;
         }

         if (this.spr_u201D_[a] == i) {
            l = j = a;
            break;
         }

         l = ++a;
      }

      if (l < 0) {
         l = a = 0;

         while (true) {
            if (l >= this.spr_u201D_.length) {
               l = j;
               break;
            }

            if (this.spr_u201D_[a] > i) {
               l = j = a - 1;
               break;
            }

            l = ++a;
         }

         if (l == -1) {
            j = this.spr_u201D_.length - 1;
         }
      }

      return this.spr_u2031_[j];
   }
}
