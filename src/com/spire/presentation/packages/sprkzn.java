package com.spire.presentation.packages;

@sprtea
public class sprkzn {
   private sprfzn spr_u2020_;
   private sprkun spr_u2026_;
   private spruvn spr_u203C_;
   private sprzyn spr_u201D_;
   private spruzn spr_u2031_;

   @sprtea
   public spruzn spr_u25A5__u2031_/* $VF was: spr▥‱ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprfzn spr_u2578__u250D_/* $VF was: spr╸┍ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public sprkun spr_u252C__u250D_/* $VF was: spr┬┍ */() {
      return this.spr_u2026_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ (3 ^ 5) << 1;
      int l1 = (3 ^ 5) << 4 ^ 5;
      int i2 = 1 << 3 ^ 5;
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

   @sprtea
   public spruvn spr_u251A__u2511_/* $VF was: spr┚┑ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public sprkzn(sprzyn sprzyn, spruvn spruvn) {
      this.spr_u201D_ = sprzyn;
      this.spr_u203C_ = spruvn;
      this.spr_u2020_ = new sprfzn(this);
      this.spr_u2026_ = new sprkun(spruvn.spr_u257D__u250D_/* $VF was: spr╽┍ */());
      this.spr_u2031_ = new spruzn(this);
   }

   @sprtea
   public sprzyn spr_u258E__u2507_/* $VF was: spr▎┇ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public void spr_u2556__u2508_/* $VF was: spr╖┈ */(int i, String s) {
   }
}
