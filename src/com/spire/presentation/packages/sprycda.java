package com.spire.presentation.packages;

public class sprycda {
   public int spr_u2018_;
   public int spr_u2020_;
   public byte[] spr_u2026_;
   public int spr_u203C_;
   public boolean spr_u201D_;
   public char[] spr_u2031_;

   public boolean spr_u2535__u215C_/* $VF was: spr┵⅜ */(int i) {
      return this.spr_u2018_ <= this.spr_u2026_.length - i;
   }

   public boolean spr_u2511__u215C_/* $VF was: spr┑⅜ */() {
      return this.spr_u2018_ < this.spr_u2026_.length;
   }

   public void spr_u2527__u215B_/* $VF was: spr┧⅛ */(char i) {
      if (this.spr_u2020_ >= this.spr_u2031_.length) {
         throw new sprquha(sprzro.spr_u2156__u201C_/* $VF was: spr⅖“ */("!g\u001b|\u000eo\u0001j\u0001l\u0006}HZ\u0018h\u000bl"), spruxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("xxzbh"));
      }

      this.spr_u2031_[this.spr_u2020_++] = (char)i;
   }

   public sprycda(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      this.spr_u2026_ = abyte;
      this.spr_u2031_ = achar;
      this.spr_u2018_ = i;
      this.spr_u203C_ = i + j;
      this.spr_u2020_ = k;
      this.spr_u201D_ = (boolean)l;
   }
}
