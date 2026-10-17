package com.spire.presentation.packages;

public class sprheg implements sprii {
   private sprpvf spr_u2031_;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2031_ = (sprpvf)sprgye;
   }

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      int i = this.spr_u2031_.spr_u2121__u2243_/* $VF was: spr℡≃ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      int j = this.spr_u2031_.spr_u2121__u2243_/* $VF was: spr℡≃ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      int k = this.spr_u2031_.spr_u2121__u2243_/* $VF was: spr℡≃ */().spr_u2521__u203B_/* $VF was: spr┡※ */();
      byte[] abyte9 = new byte[32];
      boolean flag7 = true;
      byte[] abyte = abyte9;
      this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */().nextBytes(abyte);
      short[] ashort4 = new short[i];
      boolean flag6 = true;
      short[] ashort = ashort4;
      sprqeg.spr_u2525__u224B_/* $VF was: spr┥≋ */(ashort4, abyte, i, j);
      byte[] abyte6 = new byte[i];
      flag6 = true;
      byte[] abyte1 = abyte6;
      sprqeg.spr_u215C__u2243_/* $VF was: spr⅜≃ */(this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */(), abyte1, i, k);
      short[] ashort3 = new short[i];
      boolean flag4 = true;
      short[] ashort1 = ashort3;
      sprqeg.spr_u222E__u224B_/* $VF was: spr∮≋ */(ashort1, ashort, abyte1, i, j);
      ashort3 = new short[i];
      boolean flag5 = true;
      short[] ashort2 = ashort3;
      sprqeg.spr_u258F__u2243_/* $VF was: spr▏≃ */(ashort3, ashort1);
      byte[] abyte8 = new byte[this.spr_u2031_.spr_u2121__u2243_/* $VF was: spr℡≃ */().spr_u250E__u2046_/* $VF was: spr┎⁆ */() - 32];
      boolean flag1 = true;
      byte[] abyte2 = abyte8;
      sprqeg.spr_u2522__u224B_/* $VF was: spr┢≋ */(abyte8, ashort2, i, j);
      sprpwf sprpwf = new sprpwf(this.spr_u2031_.spr_u2121__u2243_/* $VF was: spr℡≃ */(), abyte, abyte2);
      abyte8 = new byte[(i + 3) / 4];
      boolean flag2 = true;
      byte[] abyte3 = abyte8;
      sprqeg.spr_u2547__u2243_/* $VF was: spr╇≃ */(abyte3, abyte1, i);
      abyte8 = new byte[32];
      boolean flag3 = true;
      byte[] abyte4 = abyte8;
      this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */().nextBytes(abyte4);
      byte[] abyte7 = new byte[1];
      boolean flag = true;
      abyte7[0] = 4;
      byte[] abyte5 = sprqeg.spr_u25A8__u224B_/* $VF was: spr▨≋ */(abyte7, sprpwf.spr_u2018_/* $VF was: spr‘ */());
      sprxxf sprxxf = new sprxxf(
         this.spr_u2031_.spr_u2121__u2243_/* $VF was: spr℡≃ */(),
         abyte3,
         sprpwf.spr_u2018_/* $VF was: spr‘ */(),
         abyte4,
         sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte5, 0, abyte5.length / 2)
      );
      return new sprsil(sprpwf, sprxxf);
   }

   public sprpvf spr_u253E__u2013_/* $VF was: spr┾– */() {
      return this.spr_u2031_;
   }
}
