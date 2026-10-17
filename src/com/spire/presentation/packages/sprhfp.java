package com.spire.presentation.packages;

@sprtea
public class sprhfp {
   private sprwbp spr_u201D_;
   private sprwbp spr_u2031_;

   public void spr_u2536__u2520_/* $VF was: spr┶┠ */(sprwbp sprwbp) {
      if (sprwbp == null) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_ = sprwbp;
   }

   public sprwbp spr_u21C7__u2520_/* $VF was: spr⇇┠ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2;
      int k1 = (3 ^ 5) << 3 ^ 4;
      int l1 = 4 << 4 ^ 5;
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

   public void spr_u253E__u2520_/* $VF was: spr┾┠ */(sprwbp sprwbp) {
      if (sprwbp == null) {
         throw new NullPointerException("value");
      }

      this.spr_u201D_ = sprwbp;
   }

      public sprhfp(com.spire.presentation.packages.sprwbp arg0, com.spire.presentation.packages.sprwbp arg1) {
      super();
      ((com.spire.presentation.packages.sprhfp)(this)).spr_u253E__u2520_((com.spire.presentation.packages.sprwbp)(arg0));
      ((com.spire.presentation.packages.sprhfp)(this)).spr_u2536__u2520_((com.spire.presentation.packages.sprwbp)(arg1));
      return;
   }


   public sprwbp spr_u2538__u2520_/* $VF was: spr┸┠ */() {
      return this.spr_u2031_;
   }
}
