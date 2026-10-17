package com.spire.presentation.packages;

@sprtea
public class sprbgo {
   private sprtbp spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public boolean spr_u322E__u20DE__u2514_/* $VF was: spr㈮⃞└ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 4;
      int k1 = (2 ^ 5) << 3 ^ 1;
      int l1 = 5 << 4 ^ 3 << 2 ^ 1;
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

   public void spr_u2031__u2518_/* $VF was: spr‱┘ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public sprbgo(sprtbp sprtbp, boolean i) {
      this.spr_u203C_ = sprtbp;
      this.spr_u201D_ = (boolean)i;
   }

   public sprtbp spr_u2544__u2514_/* $VF was: spr╄└ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2584__u2514_/* $VF was: spr▄└ */() {
      return this.spr_u2031_;
   }
}
