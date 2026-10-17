package com.spire.presentation.packages;

public class sprtqaa extends sprany {
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public void spr_u2103__u25A2_/* $VF was: spr℃▢ */(int i) {
      this.spr_u201D_ = i;
   }

   @Override
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      int a = this.spr_u2539__u2018_/* $VF was: spr┹‘ */() | (this.spr_u2545__u258A_/* $VF was: spr╅▊ */() ? 16384 : 0) | 32768;
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)a);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_.length);
   }

   public void spr_u3020__u2589_/* $VF was: spr〠▉ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_);
   }

   public sprtqaa(int i, boolean j, int k) {
      super(i, (boolean)j);
      this.spr_u201D_ = k;
   }

   public byte[] spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 6 + this.spr_u2031_.length;
   }

   public void spr_u25A5__u232D_/* $VF was: spr▥⌭ */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public int spr_u258D__u25A2_/* $VF was: spr▍▢ */() {
      return this.spr_u201D_;
   }

   public void spr_u00A9__u258B_/* $VF was: spr©▋ */(sprujo sprujo) throws Exception {
      this.spr_u2031_ = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u201D_);
   }
}
