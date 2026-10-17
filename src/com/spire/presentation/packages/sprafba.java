package com.spire.presentation.packages;

public class sprafba {
   private boolean spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private sprmia spr_u201D_;
   private sprveba spr_u2031_;

   public sprveba spr_u2122__u322C__u20DD_/* $VF was: spr™㈬⃝ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 4 << 4 ^ 3 << 1;
      int i2 = (3 ^ 5) << 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 4;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public String spr_u2157__u322E__u20DE_/* $VF was: spr⅗㈮⃞ */() {
      return this.spr_u2018_;
   }

   public sprmia spr_u2519__u25A1_/* $VF was: spr┙□ */() {
      return this.spr_u201D_;
   }

   public void spr_u250D__u25A1_/* $VF was: spr┍□ */(sprmia sprmia) {
      this.spr_u201D_ = sprmia;
   }

   public void spr_u2328__u322D__u20DF_/* $VF was: spr⌨㈭⃟ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public String spr_u2102__u322D__u20DF_/* $VF was: sprℂ㈭⃟ */() {
      return this.spr_u2020_;
   }

   public sprafba(sprveba sprveba) {
      this.spr_u2031_ = sprveba;
      this.spr_u2020_ = "Arial";
      this.spr_u203C_ = "Wingdings";
      this.spr_u2018_ = "MS PGothic";
   }

   public boolean spr_u2582__u322D__u20DF_/* $VF was: spr▂㈭⃟ */() {
      return this.spr_u201C_;
   }

   public void spr_u25A6__u322D__u20DF_/* $VF was: spr▦㈭⃟ */(String s) {
      this.spr_u203C_ = s;
   }

   public void spr_u25CF__u322E__u20DE_/* $VF was: spr●㈮⃞ */(String s) {
      this.spr_u2020_ = s;
   }

   public void spr_u00A7__u322C__u20DD_/* $VF was: spr§㈬⃝ */(sprveba sprveba) {
      this.spr_u2031_ = sprveba;
   }

   public void spr_u203C__u2504_/* $VF was: spr‼┄ */(String s) {
      this.spr_u2026_ = s;
   }

   public String spr_u203B__u322C__u20DD_/* $VF was: spr※㈬⃝ */() {
      return this.spr_u203C_;
   }

   public void spr_u258D__u322D__u20DF_/* $VF was: spr▍㈭⃟ */(String s) {
      this.spr_u2018_ = s;
   }

   public String spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u2026_;
   }

   public sprafba() {
      this(sprveba.spr_u203C_);
   }
}
