package com.spire.presentation.packages;

@sprtea
public class sprxno {
   private int spr_u2018_;
   private sprcpo spr_u2020_ = new sprcpo();
   private sprhio spr_u2026_;
   private int spr_u203C_;
   private long spr_u201D_;
   private int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = 5 << 3 ^ 3 ^ 5;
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

   public long spr_u2555__u2514_/* $VF was: spr╕└ */() {
      return this.spr_u201D_;
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u2018_;
   }

   public void spr_u3028__u2513_/* $VF was: spr〨┓ */() {
      this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u201D_);
   }

   public int spr_u00A9__u2518_/* $VF was: spr©┘ */() {
      return (int)(this.spr_u201D_ - this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */());
   }

   public int spr_u2557__u2514_/* $VF was: spr╗└ */() {
      return this.spr_u203C_;
   }

   public int spr_u250B__u2514_/* $VF was: spr┋└ */() {
      return this.spr_u2031_;
   }

   public void spr_u222E__uFE3B_/* $VF was: spr∮︻ */() {
      long i = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u2031_ = this.spr_u2026_.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      this.spr_u2020_.spr_u322D__u20DF__u2514_/* $VF was: spr㈭⃟└ */(this.spr_u2026_);
      this.spr_u2018_ = this.spr_u2026_.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u203C_ = this.spr_u2026_.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u201D_ = i + this.spr_u2018_;
   }

   public sprcpo spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u2020_;
   }

   public sprhio spr_u2447__u2514_/* $VF was: spr⑇└ */() {
      return this.spr_u2026_;
   }

   public sprxno(sprhio sprhio) {
      this.spr_u2026_ = sprhio;
   }
}
