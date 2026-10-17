package com.spire.presentation.packages;

public abstract class sprird {
   private long spr_u2026_;
   private int spr_u203C_;
   private static final int spr_u201D_ = 64;
   private byte[] spr_u2031_;

   public void spr_u258D__u21A0_/* $VF was: spr▍↠ */(sprird sprird) {
      System.arraycopy(sprird.spr_u2031_, 0, this.spr_u2031_, 0, sprird.spr_u2031_.length);
      this.spr_u203C_ = sprird.spr_u203C_;
      this.spr_u2026_ = sprird.spr_u2026_;
   }

   public abstract void spr_u2588__uFE3C_/* $VF was: spr█︼ */();

   public sprird() {
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = 0;
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      sprird sprird = this;

      while (sprird.spr_u203C_ != 0 && j > 0) {
         sprird = this;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
         j--;
      }

      for (int k = j; k > this.spr_u2031_.length; k = j) {
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(abyte, i);
         i += this.spr_u2031_.length;
         j -= this.spr_u2031_.length;
         this.spr_u2026_ = this.spr_u2026_ + this.spr_u2031_.length;
      }

      for (int l = j; l > 0; l = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }
   }

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_[this.spr_u203C_++] = (byte)i;
      if (this.spr_u203C_ == this.spr_u2031_.length) {
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(this.spr_u2031_, 0);
         this.spr_u203C_ = 0;
      }

      this.spr_u2026_++;
   }

   public abstract void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i);

   public sprird(sprird sprird) {
      byte[] abyte = new byte[sprird.spr_u2031_.length];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u258D__u21A0_/* $VF was: spr▍↠ */(sprird);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      this.spr_u2026_ = 0L;
      this.spr_u203C_ = 0;

      for (int i = 0; j < this.spr_u2031_.length; j = i) {
         this.spr_u2031_[i++] = 0;
      }
   }

   public void spr_u2547__uFE34_/* $VF was: spr╇︴ */() {
      sprird sprird = this;
      long i = this.spr_u2026_ << 3;
      this.spr_u244A_/* $VF was: spr⑊ */((byte)-128);

      while (sprird.spr_u203C_ != 0) {
         sprird = this;
         this.spr_u244A_/* $VF was: spr⑊ */((byte)0);
      }

      this.spr_u233C__u06E9_/* $VF was: spr⌼۩ */(i);
      this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
   }

   public abstract void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i);
}
