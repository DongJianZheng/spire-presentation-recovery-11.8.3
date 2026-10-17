package com.spire.presentation.packages;

@sprtea
public class sprbgp {
   private sprgtja spr_u2122_;
   private String spr_u2021_;
   private String spr_u2022_;
   private String spr_u00AE_;
   private String spr_u00A9_;
   private String spr_u2019_;
   private spravp spr_u00B6_;
   private String spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private sprgtja spr_u2026_ = sprgtja.spr_u2042_;
   private String spr_u203C_;
   private String spr_u201D_;
   private sprgtja spr_u2031_;

   public void spr_u215C__u2521_/* $VF was: spr⅜┡ */(sprgtja sprgtja) {
      this.spr_u2031_ = sprgtja;
   }

   public String spr_u2555__u2509_/* $VF was: spr╕┉ */() {
      return this.spr_u00AE_;
   }

   public sprgtja spr_u322B__u20E1__u2501_/* $VF was: spr㈫⃡━ */() {
      return this.spr_u2122_;
   }

   public String spr_u250F__u2507_/* $VF was: spr┏┇ */() {
      return this.spr_u201C_;
   }

   public String spr_u2517__u00A9_/* $VF was: spr┗© */() {
      return this.spr_u2020_;
   }

   public void spr_u2525__u2508_/* $VF was: spr┥┈ */(String s) {
      this.spr_u2021_ = s;
   }

   public String spr_u2156__u00B6_/* $VF was: spr⅖¶ */() {
      return this.spr_u2018_;
   }

   public void spr_u2541__u2507_/* $VF was: spr╁┇ */(String s) {
      this.spr_u2018_ = s;
   }

   public String spr_u2019__u203B_/* $VF was: spr’※ */() {
      return this.spr_u2022_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 1;
      int k1 = 4 << 4 ^ 1 << 1;
      int l1 = 4 << 4 ^ (3 ^ 5) << 1;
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

   public void spr_u252B__u2512_/* $VF was: spr┫┒ */(String s) {
      this.spr_u00AE_ = s;
   }

   public void spr_u246B__u2521_/* $VF was: spr⑫┡ */(spravp spravp) {
      this.spr_u00B6_ = spravp;
   }

   public void spr_u222D__u2508_/* $VF was: spr∭┈ */(String s) {
      this.spr_u203C_ = s;
   }

   public String spr_u2542__u2508_/* $VF was: spr╂┈ */() {
      return this.spr_u2019_;
   }

   public void spr_u2582__u2508_/* $VF was: spr▂┈ */(String s) {
      this.spr_u201D_ = s;
   }

   public void spr_u2581__u2507_/* $VF was: spr▁┇ */(String s) {
      this.spr_u00A9_ = s;
   }

   public void spr_u2556__u2507_/* $VF was: spr╖┇ */(String s) {
      this.spr_u201C_ = s;
   }

   public void spr_u2531__u2508_/* $VF was: spr┱┈ */(String s) {
      this.spr_u2022_ = s;
   }

   public String spr_u2542__u2507_/* $VF was: spr╂┇ */() {
      return this.spr_u2021_;
   }

   public void spr_u258E__u2026_/* $VF was: spr▎… */(sprgtja sprgtja) {
      this.spr_u2026_ = sprgtja;
   }

   public void spr_u201D__u2508_/* $VF was: spr”┈ */(String s) {
      this.spr_u2019_ = s;
   }

   public String spr_u21AE__u2508_/* $VF was: spr↮┈ */() {
      return this.spr_u203C_;
   }

   public sprgtja spr_u2514__u2507_/* $VF was: spr└┇ */() {
      return this.spr_u2026_;
   }

   public void spr_u2524__u00A9_/* $VF was: spr┤© */(String s) {
      this.spr_u2020_ = s;
   }

   public String spr_u2539__u2508_/* $VF was: spr┹┈ */() {
      return this.spr_u00A9_;
   }

   public spravp spr_u215F__u2521_/* $VF was: spr⅟┡ */() {
      return this.spr_u00B6_;
   }

   public String spr_u2514__u2508_/* $VF was: spr└┈ */() {
      return this.spr_u201D_;
   }

   public sprgtja spr_u2529__u2521_/* $VF was: spr┩┡ */() {
      return this.spr_u2031_;
   }

   public void spr_u2026__u2512_/* $VF was: spr…┒ */(sprgtja sprgtja) {
      this.spr_u2122_ = sprgtja;
   }

   public sprbgp() {
      this.spr_u2122_ = sprgtja.spr_u2042_;
      this.spr_u2031_ = sprgtja.spr_u2042_;
      this.spr_u00B6_ = new spravp(false);
   }
}
