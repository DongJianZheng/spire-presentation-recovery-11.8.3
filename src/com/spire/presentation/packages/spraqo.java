package com.spire.presentation.packages;

@sprtea
public class spraqo {
   public sprwxo[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public static spraqo spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo sprmzo) {
      spraqo spraqox;
      spraqo spraqox__local11_14 = spraqox = new spraqo();
      int i;
      sprwxo[] asprwxo = new sprwxo[i = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */()];
      boolean flag = true;
      spraqox__local11_14.spr_u203C_ = asprwxo;
      spraqox__local11_14.spr_u201D_ = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      spraqox__local11_14.spr_u2031_ = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      int j = 0;
      int k = 0;

      int l;
      for (int i1 = l = 0; i1 < (i & 65535); i1 = l) {
         spraqox__local11_14.spr_u203C_[l] = sprwxo.spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo);
         j += ((spraqox__local11_14.spr_u203C_[l].spr_u203C_ << 16) + (spraqox__local11_14.spr_u203C_[l].spr_u2031_ & 65535) / 2) / (spraqox__local11_14.spr_u203C_[l].spr_u2031_ & 65535);
         int j1 = (spraqox__local11_14.spr_u203C_[l].spr_u201D_ << 16) - (spraqox__local11_14.spr_u203C_[l].spr_u2031_ & 65535) / 2;
         int l1 = spraqox__local11_14.spr_u203C_[l].spr_u2031_ & 65535;
         l++;
         k += j1 / l1;
      }

      j = (j + (i & 65535) / 2) / (i & 65535);
      int k1 = (k - (i & 65535) / 2) / (i & 65535);
      spraqox__local11_14.spr_u201D_ = j + 16 >> 5;
      spraqox__local11_14.spr_u2031_ = -k1 + 16 >> 5;
      return spraqox__local11_14;
   }

   @sprtea
   public int spr_u2503__u2524_/* $VF was: spr┃┤ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public int spr_u2512__u2524_/* $VF was: spr┒┤ */() {
      return this.spr_u201D_;
   }

   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u203C_.length);
      sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(this.spr_u203C_[0].spr_u2031_ & 65535));
      sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(this.spr_u203C_[this.spr_u203C_.length - 1].spr_u2031_ & 65535));
      sprwxo[] asprwxo = this.spr_u203C_;
      int i = this.spr_u203C_.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         asprwxo[j++].spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo);
      }
   }
}
