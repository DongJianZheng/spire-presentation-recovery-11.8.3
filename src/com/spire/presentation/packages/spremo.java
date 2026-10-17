package com.spire.presentation.packages;

@sprtea
public class spremo {
   private sprpdja spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private sprggo spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 1;
      int i2 = 4 << 4 ^ 3 << 1;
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

   public spremo(sprggo sprggo) {
      this.spr_u203C_ = sprggo;
   }

   public void spr_u250A__u2514_/* $VF was: spr┊└ */() {
      boolean flag = this.spr_u25A8__u2514_/* $VF was: spr▨└ */().spr_u2528__u21C7_/* $VF was: spr┨⇇ */().spr_u2019__u2514_/* $VF was: spr’└ */(0);
      int i = this.spr_u25A8__u2514_/* $VF was: spr▨└ */().spr_u2528__u21C7_/* $VF was: spr┨⇇ */().spr_u2503__u2518_/* $VF was: spr┃┘ */(1, 7);
      int j = this.spr_u25A8__u2514_/* $VF was: spr▨└ */().spr_u2528__u21C7_/* $VF was: spr┨⇇ */().spr_u2503__u2518_/* $VF was: spr┃┘ */(8, 15);
      if (this.spr_u2031_) {
         this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         byte[] abyte = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u25A8__u2514_/* $VF was: spr▨└ */().spr_u2557__u2514_/* $VF was: spr╗└ */() - 4);
         this.spr_u2018_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
         if (!flag || this.spr_u2018_.spr_u2031__u2013_/* $VF was: spr‱– */() >= this.spr_u2026_) {
            this.spr_u2551__u2514_/* $VF was: spr║└ */();
            return;
         }
      } else {
         this.spr_u2018_ = new sprpdja();
         this.spr_u2020_ = j;
         this.spr_u201D_ = i;
         if (flag) {
            this.spr_u2031_ = true;
            this.spr_u2026_ = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
            byte[] abyte2 = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u25A8__u2514_/* $VF was: spr▨└ */().spr_u2557__u2514_/* $VF was: spr╗└ */() - 4);
            this.spr_u2018_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte2, 0, abyte2.length);
            return;
         }

         this.spr_u2026_ = this.spr_u25A8__u2514_/* $VF was: spr▨└ */().spr_u2557__u2514_/* $VF was: spr╗└ */();
         byte[] abyte1 = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u25A8__u2514_/* $VF was: spr▨└ */().spr_u2557__u2514_/* $VF was: spr╗└ */());
         this.spr_u2018_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, abyte1.length);
         this.spr_u2551__u2514_/* $VF was: spr║└ */();
      }
   }

   private sprxno spr_u25A8__u2514_() {
      return this.spr_u203C_.spr_u25A8__u2514_();
   }

   private sprhio spr_u2447__u2514_() {
      return this.spr_u203C_.spr_u2447__u2514_();
   }

   private void spr_u2551__u2514_() {
      this.spr_u2018_.spr_u25CF__u2501_(0L);
      Object var2;
      if ((var2 = (new sprjlo(this.spr_u2018_, this.spr_u203C_)).spr_u246B__u2514_(this.spr_u201D_, (int)this.spr_u2018_.spr_u2031__u2013_())) != null) {
         this.spr_u203C_.spr_u2588__u2514_().spr_u222B__u2514_(this.spr_u2020_, var2);
         sprmvo.spr_u2515__u251A_(this.spr_u2018_);
         this.spr_u2018_ = null;
         this.spr_u2031_ = false;
      }
   }
}
