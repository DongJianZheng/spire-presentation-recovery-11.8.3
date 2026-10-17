package com.spire.presentation.packages;

@sprtea
public class sprpxo {
   public static final int spr_u2026_ = 65536;
   public int spr_u203C_;
   public static final int spr_u201D_ = 1330926671;
   public int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3;
      int l1 = 2 << 3 ^ 2;
      int i2 = (3 ^ 5) << 4 ^ 2 << 1;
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

   public boolean spr_u2046__u2026_/* $VF was: spr⁆… */() {
      return (this.spr_u203C_ == 65536 || this.spr_u203C_ == 1330926671) && (this.spr_u2031_ & 65535) > 0;
   }

   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
      sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2031_ & 65535);
      int i = 0;

      int j;
      for (int k = j = 1; (k & 65535) < (this.spr_u2031_ & 65535) >> 1; j = k) {
         k = j << 1;
         i++;
      }

      j <<= 4;
      int l = (this.spr_u2031_ & 65535) * 16 - (j & 65535);
      sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(j & 65535);
      sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(i & 65535);
      sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(l & 65535);
   }

   public static sprpxo spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo sprmzo) {
      sprpxo sprpxo = new sprpxo();
      sprpxo.spr_u203C_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprpxo.spr_u2031_ = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
      sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
      sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
      sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
      return sprpxo;
   }
}
