package com.spire.presentation.packages;

public class sprjqy extends sprany {
   private static final int spr_u201D_ = 6;
   private byte[] spr_u2031_;

   public byte[] spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public void spr_u25A5__u232D_/* $VF was: spr▥⌭ */(byte[] abyte) throws Exception {
      this.spr_u2031_ = abyte;
   }

   @Override
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      int a = this.spr_u2539__u2018_/* $VF was: spr┹‘ */() | (this.spr_u2545__u258A_/* $VF was: spr╅▊ */() ? 16384 : 0) | 32768;
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)a);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_.length);
   }

   public sprjqy(int i, byte[] abyte, int j, int k) {
      super(i, false);
      byte[] abyte1 = new byte[k];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, j, this.spr_u2031_, 0, k);
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_.length;
   }

   public void spr_u25A4__u258A_/* $VF was: spr▤▊ */(int i) throws Exception {
      byte[] a = this.spr_u2031_;
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      this.spr_u25A5__u232D_/* $VF was: spr▥⌭ */(abyte1);
      System.arraycopy(a, 0, this.spr_u2031_, 0, a.length < this.spr_u2031_.length ? a.length : this.spr_u2031_.length);
   }

   public void spr_u00A9__u258B_/* $VF was: spr©▋ */(sprujo sprujo) throws Exception {
      sprujo.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2031_, 0, this.spr_u2031_.length);
   }

   public sprjqy(int i, String s) {
      super(i, false);
      byte[] a;
      int ax = (a = new sprfkha().spr_u2557__u2513_/* $VF was: spr╗┓ */(s)).length + 2;
      byte[] abyte1 = new byte[ax];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(a, 0, this.spr_u2031_, 0, a.length);
      this.spr_u2031_[this.spr_u2031_.length - 1] = 0;
      this.spr_u2031_[this.spr_u2031_.length - 2] = 0;
   }

   public sprjqy(int i, int j) {
      super(i, false);
      byte[] abyte = new byte[j];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   public void spr_u3020__u2589_/* $VF was: spr〠▉ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 6 + this.spr_u2540_/* $VF was: spr╀ */().length;
   }

   public sprjqy(int i, byte[] abyte) {
      this(i, abyte, 0, abyte.length);
   }
}
