package com.spire.presentation.packages;

@sprtea
public abstract class sprshn {
   private sprktp spr_u2031_;

   public static void spr_u2512__u2509_/* $VF was: spr┒┉ */(sprshn sprshn, sprktp sprktp) {
      sprshn.spr_u2031_ = sprktp;
   }

   public void spr_u2326__u2509_/* $VF was: spr⌦┉ */(sprsuja sprsuja) {
      byte b0 = 4;
      if (this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */() == 0) {
         this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(b0 * this.spr_u253E__u2509_/* $VF was: spr┾┉ */());
      }

      this.spr_u2031_.spr_u250A__u2522_/* $VF was: spr┊┢ */(sprsuja);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 2;
      int k1 = 4 << 4 ^ 5 << 1;
      int l1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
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

   public sprsuja spr_u2501__u2509_/* $VF was: spr━┉ */(int i, int j) {
      return this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(i * this.spr_u253E__u2509_/* $VF was: spr┾┉ */() + j);
   }

   public abstract int spr_u253E__u2509_/* $VF was: spr┾┉ */();

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() / this.spr_u253E__u2509_/* $VF was: spr┾┉ */();
   }

   public void spr_u3028__u2509_/* $VF was: spr〨┉ */(int i, int j, sprsuja sprsuja) {
      this.spr_u2031_.spr_u2513__u2521_/* $VF was: spr┓┡ */(i * this.spr_u253E__u2509_/* $VF was: spr┾┉ */() + j, sprsuja);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.spr_u222D_/* $VF was: spr∭ */();
   }

   public sprshn() {
      this.spr_u2031_ = new sprktp();
   }

   public sprshn(int i) {
      this.spr_u2031_ = new sprktp(i * this.spr_u253E__u2509_/* $VF was: spr┾┉ */());
   }

   public static sprktp spr_u2553__u2509_/* $VF was: spr╓┉ */(sprshn sprshn) {
      return sprshn.spr_u2031_;
   }

   public static int spr_u2528__u2509_/* $VF was: spr┨┉ */(sprshn sprshn) {
      return sprshn.spr_u253E__u2509_/* $VF was: spr┾┉ */();
   }
}
