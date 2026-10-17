package com.spire.presentation.packages;

@sprtea
public class sprrgo {
   private spravp spr_u00B6_ = new spravp(false);
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private boolean spr_u203C_;
   private spravp spr_u201D_ = new spravp();
   private sprwbp spr_u2031_ = sprwbp.spr_u2508_;

   public void spr_u203C__u2519_/* $VF was: spr‼┙ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public int spr_u2242__u2508_/* $VF was: spr≂┈ */() {
      return this.spr_u2020_;
   }

   public int spr_u2553__u2519_/* $VF was: spr╓┙ */() {
      return this.spr_u2026_;
   }

   public void spr_u2540__u2507_/* $VF was: spr╀┇ */(int i) {
      this.spr_u2020_ = i;
   }

   public spravp spr_u25A1__u2515_/* $VF was: spr□┕ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2510__u2519_/* $VF was: spr┐┙ */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = 2 << 3 ^ 3;
      int i2 = 4 << 3 ^ 3 ^ 5;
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

   public void spr_u233C__u2519_/* $VF was: spr⌼┙ */(int i) {
      this.spr_u201C_ = i;
   }

   public sprwbp spr_u2507__u00AC_/* $VF was: spr┇¬ */() {
      return this.spr_u2031_;
   }

   public int spr_u258F__u2515_/* $VF was: spr▏┕ */() {
      return this.spr_u201C_;
   }

   public void spr_u257B__u2519_/* $VF was: spr╻┙ */(int i) {
      this.spr_u2018_ = i;
   }

   public void spr_u2550__u250A_/* $VF was: spr═┊ */(sprwbp sprwbp) {
      this.spr_u2031_ = sprwbp;
   }

   public void spr_u224C__u2519_/* $VF was: spr≌┙ */(int i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2022__u2519_/* $VF was: spr•┙ */(spravp spravp) {
      this.spr_u201D_ = spravp;
   }

   public int spr_u252A__u2519_/* $VF was: spr┪┙ */() {
      return this.spr_u2018_;
   }

   public void spr_u25A5__u2519_/* $VF was: spr▥┙ */(spravp spravp) {
      this.spr_u00B6_ = spravp;
   }

   public sprrgo() {
      this.spr_u2026_ = 0;
   }

   public spravp spr_u2587__u2519_/* $VF was: spr▇┙ */() {
      return this.spr_u00B6_;
   }
}
