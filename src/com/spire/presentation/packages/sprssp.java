package com.spire.presentation.packages;

@sprtea
public class sprssp implements Cloneable {
   private sprwvn spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2153__u2529_/* $VF was: spr⅓┩ */(sprwvn sprwvn) {
      this.spr_u203C_ = sprwvn;
   }

   public Object spr_u2541__u2529_/* $VF was: spr╁┩ */() {
      return this.spr_u2022__u2526_/* $VF was: spr•┦ */(0);
   }

   public int spr_u2536__u2522_/* $VF was: spr┶┢ */() {
      return this.spr_u201D_ + this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   public void spr_u322B__u20E1__u2529_/* $VF was: spr㈫⃡┩ */(int i) {
      this.spr_u252F__u2529_/* $VF was: spr┯┩ */(this.spr_u2536__u2522_/* $VF was: spr┶┢ */() - i);
   }

   public void spr_u252F__u2529_/* $VF was: spr┯┩ */(int i) {
      this.spr_u2510__u2512_/* $VF was: spr┐┒ */(i < this.spr_u2517__u2522_/* $VF was: spr┗┢ */() ? 0 : i - this.spr_u201D_);
   }

   public boolean spr_u224C__u2522_/* $VF was: spr≌┢ */() {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0;
   }

   public void spr_u2510__u2512_/* $VF was: spr┐┒ */(int i) {
      this.spr_u2031_ = this.spr_u2517__u2522_/* $VF was: spr┗┢ */() + i > this.spr_u2339__u224C_/* $VF was: spr⌹≌ */().size()
         ? this.spr_u2339__u224C_/* $VF was: spr⌹≌ */().size() - this.spr_u2517__u2522_/* $VF was: spr┗┢ */()
         : i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 1;
      int l1 = 4 << 3 ^ 2 ^ 5;
      int i2 = (2 ^ 5) << 4 ^ 2 ^ 5;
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

   public sprssp(sprwvn sprwvn) {
      if (sprwvn == null) {
         throw new NullPointerException("array");
      }

      this.spr_u203C_ = sprwvn;
      this.spr_u2020__u2522_/* $VF was: spr†┢ */(0);
      this.spr_u2510__u2512_/* $VF was: spr┐┒ */(sprwvn.size());
   }

   public int spr_u2517__u2522_/* $VF was: spr┗┢ */() {
      return this.spr_u201D_;
   }

   public void spr_u253E__u2529_/* $VF was: spr┾┩ */(int i) {
      this.spr_u2020__u2522_/* $VF was: spr†┢ */(this.spr_u2517__u2522_/* $VF was: spr┗┢ */() + i);
   }

   public sprssp spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (sprssp)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public sprwvn spr_u2339__u224C_/* $VF was: spr⌹≌ */() {
      return this.spr_u203C_;
   }

   public Object spr_u2594__u2529_/* $VF was: spr▔┩ */() {
      return this.spr_u2022__u2526_/* $VF was: spr•┦ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1);
   }

   public void spr_u2020__u2522_/* $VF was: spr†┢ */(int i) {
      int j = this.spr_u2536__u2522_/* $VF was: spr┶┢ */();
      this.spr_u201D_ = i <= this.spr_u2536__u2522_/* $VF was: spr┶┢ */() ? i : this.spr_u2536__u2522_/* $VF was: spr┶┢ */();
      this.spr_u2510__u2512_/* $VF was: spr┐┒ */(j - this.spr_u201D_);
   }

   public Object spr_u2022__u2526_/* $VF was: spr•┦ */(int i) {
      if (i >= 0 && i < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
         return this.spr_u203C_.get(this.spr_u2517__u2522_/* $VF was: spr┗┢ */() + i);
      } else {
         throw new IllegalArgumentException(sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004f&f9b b&':f9bn'=i0b,"));
      }
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_;
   }
}
