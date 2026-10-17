package com.spire.presentation.packages;

@sprtea
public class sprmto extends sprkqo {
   @sprtea
   public int spr_u2026_;
   @sprtea
   public spruqo[] spr_u203C_;
   @sprtea
   public int spr_u201D_;
   @sprtea
   public int spr_u2031_;

   @sprtea
   public void spr_u2507__u251D_/* $VF was: spr┇┝ */() {
      this.spr_u2026_ = spryxp.spr_u252D__u252B_/* $VF was: spr┭┫ */(spruqo.spr_u2506__u251D_/* $VF was: spr┆┝ */(this.spr_u201D_), 4);
   }

   @sprtea
   @Override
   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      int j = 0;
      this.spr_u2023__u2524_/* $VF was: spr‣┤ */(sprruo);

      for (int i = 0; j < this.spr_u203C_.length; j = i) {
         spruqo spruqo = this.spr_u203C_[i];
         i++;
         spruqo.spr_u257C__u251D_/* $VF was: spr╼┝ */(sprruo, this.spr_u2026_);
      }
   }

   @sprtea
   public void spr_u2023__u2524_/* $VF was: spr‣┤ */(sprruo sprruo) {
      sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2031_ & 65535);
      sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u203C_.length);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2026_);
   }

   @sprtea
   public static sprmto spr_uFE34__u251D_/* $VF was: spr︴┝ */(sprmzo sprmzo, int i) {
      sprmto sprmto = new sprmto();
      sprmto.spr_u201D_ = i;
      sprmto.spr_u2031_ = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
      short short1 = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      sprmto.spr_u2026_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      if (short1 >= 0 && sprmto.spr_u2026_ >= spruqo.spr_u2506__u251D_/* $VF was: spr┆┝ */(i)) {
         spruqo[] aspruqo1 = new spruqo[short1];
         boolean flag = true;
         sprmto.spr_u203C_ = aspruqo1;

         int j;
         for (int l = j = 0; l < short1; l = j) {
            spruqo[] aspruqo = sprmto.spr_u203C_;
            int k = j;
            spruqo spruqo = com.spire.presentation.packages.spruqo.spr_u2515__u251D_/* $VF was: spr┕┝ */(sprmzo, i, sprmto.spr_u2026_);
            j++;
            aspruqo[k] = spruqo;
         }

         return sprmto;
      } else {
         throw new IllegalStateException(sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("rcTxW}H\u007fShC-OiJu\u0007yFoKh\u0007kH\u007fJlS#"));
      }
   }
}
