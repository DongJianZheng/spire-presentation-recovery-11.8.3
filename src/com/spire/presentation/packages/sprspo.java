package com.spire.presentation.packages;

@sprtea
public class sprspo {
   private int spr_u00A9_;
   private int spr_u2019_;
   private sprqt spr_u00B6_;
   private int spr_u201C_ = 0;
   private boolean spr_u2018_;
   private boolean spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprqt spr_u2159__u00AC_/* $VF was: spr⅙¬ */() {
      return this.spr_u00B6_;
   }

   public void spr_u3004__u2507_/* $VF was: spr〄┇ */(int i) {
      if (i >= 0 && i <= 100) {
         this.spr_u00A9_ = i;
      } else {
         throw new IllegalArgumentException("value");
      }
   }

   public boolean spr_u2328__u250B_/* $VF was: spr⌨┋ */() {
      return this.spr_u2020_;
   }

   public int spr_u258C__u250A_/* $VF was: spr▌┊ */() {
      return this.spr_u2031_;
   }

   public void spr_u2508__u250A_/* $VF was: spr┈┊ */(int i) {
      if (i <= 0) {
         throw new IllegalArgumentException("value");
      }

      this.spr_u2031_ = i;
   }

   public void spr_u2542__u250A_/* $VF was: spr╂┊ */(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(
            sprrbia.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0005\u001e\u0005\u0001\u0001\u0018\u0001\u001eD\u0002\u0005\u0001\u0001VD\u001a\u0005\u0000\u0011\t")
         );
      }

      this.spr_u201D_ = i;
   }

   public void spr_u2557__u2508_/* $VF was: spr╗┈ */(sprqt sprqt) {
      this.spr_u00B6_ = sprqt;
   }

   public void spr_u215D__u250A_/* $VF was: spr⅝┊ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public void spr_u2511__u250B_/* $VF was: spr┑┋ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public int spr_u233C__u250B_/* $VF was: spr⌼┋ */() {
      return this.spr_u2019_;
   }

   public int spr_u2022__u2508_/* $VF was: spr•┈ */() {
      return this.spr_u00A9_;
   }

   public void spr_u2109__u250A_/* $VF was: spr℉┊ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public sprspo() {
      this.spr_u00A9_ = 100;
      this.spr_u2026_ = true;
      this.spr_u2031_ = 220;
      this.spr_u201D_ = 0;
   }

   public boolean spr_u2122__u250B_/* $VF was: spr™┋ */() {
      return this.spr_u2018_;
   }

   public void spr_u2158__u250A_/* $VF was: spr⅘┊ */(int i) {
      this.spr_u2019_ = i;
   }

   public void spr_u250B__u250B_/* $VF was: spr┋┋ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public boolean spr_u2327__u250B_/* $VF was: spr⌧┋ */() {
      return this.spr_u203C_;
   }

   public int spr_u2247__u250A_/* $VF was: spr≇┊ */() {
      return this.spr_u201C_;
   }

   public boolean spr_u250E__u250B_/* $VF was: spr┎┋ */() {
      return this.spr_u2026_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 3 ^ 5;
      int k1 = 5 << 3 ^ 4;
      int l1 = 3 << 3 ^ 1;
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

   public int spr_u250C__u250B_/* $VF was: spr┌┋ */() {
      return this.spr_u201D_;
   }

   public void spr_u2019__u250B_/* $VF was: spr’┋ */(int i) {
      this.spr_u201C_ = i;
   }
}
