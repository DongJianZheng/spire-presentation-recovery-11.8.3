package com.spire.presentation.packages;

public class sprpcda extends sprytca {
   private boolean spr_u2031_;

   @Override
   public void spr_u250C__u215C_/* $VF was: spr┌⅜ */(sprtuca sprtuca, char i, char j) {
      this.spr_u203C__u215C_/* $VF was: spr‼⅜ */(sprtuca, i);
      this.spr_u203C__u215C_/* $VF was: spr‼⅜ */(sprtuca, j);
   }

   public sprpcda(boolean i, sprwko sprwko) {
      super(sprwko);
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public void spr_u203C__u215C_/* $VF was: spr‼⅜ */(sprtuca sprtuca, int i) {
      if (this.spr_u2031_) {
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i >> 8));
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i & 0xFF));
      } else {
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i & 0xFF));
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i >> 8));
      }
   }

   @Override
   public int spr_u251D__u2018_/* $VF was: spr┝‘ */(char[] achar, int i, int j, boolean k) {
      return j * 2;
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      return (int)(i + 1L) << 1;
   }
}
