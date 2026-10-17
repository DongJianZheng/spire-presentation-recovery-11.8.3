package com.spire.presentation.packages;

@sprtea
public class sprnnp {
   private String spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public boolean spr_u246B__u252A_/* $VF was: spr⑫┪ */() {
      return this.spr_u2031_;
   }

   public int spr_u3004__u2522_/* $VF was: spr〄┢ */() {
      return this.spr_u2026_;
   }

   public void spr_u3180__u252A_/* $VF was: sprㆀ┪ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u2243__u2523_/* $VF was: spr≃┣ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public boolean spr_u21A0__u252A_/* $VF was: spr↠┪ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 2 ^ 3;
      int k1 = 4 << 4 ^ 4 << 1;
      int l1 = 5 << 4 ^ (2 ^ 5) << 1;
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

   public sprnnp(String s, int i, int j) {
      this.spr_u203C_ = i;
      this.spr_u2020_ = s;
      this.spr_u2026_ = j;
   }

   public int spr_u203C__u2508_/* $VF was: spr‼┈ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2591__u252A_/* $VF was: spr░┪ */() {
      return this.spr_u203C_ % 2 != 0;
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2020_;
   }

   public sprnnp(String s, int i) {
      this(s, i, 0);
   }

   public boolean spr_u258A__u252A_/* $VF was: spr▊┪ */() {
      return this.spr_u2591__u252A_/* $VF was: spr░┪ */() && this.spr_u2031_ && this.spr_u201D_;
   }
}
