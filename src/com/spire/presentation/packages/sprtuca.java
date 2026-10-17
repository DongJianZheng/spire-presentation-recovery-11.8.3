package com.spire.presentation.packages;

public class sprtuca {
   public char[] spr_u2018_;
   public int spr_u2020_;
   public byte[] spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public boolean spr_u2031_;

   public sprtuca(char[] achar, int i, int j, byte[] abyte, int k, boolean l) {
      this.spr_u2018_ = achar;
      this.spr_u2026_ = abyte;
      this.spr_u2020_ = i;
      this.spr_u203C_ = i + j;
      this.spr_u201D_ = k;
      this.spr_u2031_ = (boolean)l;
   }

   public void spr_u25A0__u215B_/* $VF was: spr■⅛ */(byte i) {
      if (this.spr_u201D_ >= this.spr_u2026_.length) {
         throw new sprquha(sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bM2V'E(@(F/Wap1B\"F"), sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\"<>;"));
      }

      this.spr_u2026_[this.spr_u201D_++] = (byte)i;
   }
}
