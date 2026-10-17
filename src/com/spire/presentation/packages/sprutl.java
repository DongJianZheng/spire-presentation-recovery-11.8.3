package com.spire.presentation.packages;

public abstract class sprutl {
   private static final int spr_u2026_ = 64;
   private int spr_u203C_;
   private long spr_u201D_;
   private byte[] spr_u2031_;

   public sprutl(sprutl sprutl) {
      byte[] abyte = new byte[sprutl.spr_u2031_.length];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2553__u2476_/* $VF was: spr╓⑶ */(sprutl);
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      sprutl sprutl = this;

      while (sprutl.spr_u203C_ != 0 && j > 0) {
         sprutl = this;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
         j--;
      }

      for (int k = j; k > this.spr_u2031_.length; k = j) {
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(abyte, i);
         i += this.spr_u2031_.length;
         j -= this.spr_u2031_.length;
         this.spr_u201D_ = this.spr_u201D_ + this.spr_u2031_.length;
      }

      for (int l = j; l > 0; l = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }
   }

   public void spr_u2547__uFE34_/* $VF was: spr╇︴ */() {
      sprutl sprutl = this;
      long i = this.spr_u201D_ << 3;
      this.spr_u244A_/* $VF was: spr⑊ */((byte)-128);

      while (sprutl.spr_u203C_ != 0) {
         sprutl = this;
         this.spr_u244A_/* $VF was: spr⑊ */((byte)0);
      }

      this.spr_u233C__u06E9_/* $VF was: spr⌼۩ */(i);
      this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
   }

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_[this.spr_u203C_++] = (byte)i;
      if (this.spr_u203C_ == this.spr_u2031_.length) {
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(this.spr_u2031_, 0);
         this.spr_u203C_ = 0;
      }

      this.spr_u201D_++;
   }

   public abstract void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i);

   public abstract void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i);

   public void spr_u2553__u2476_/* $VF was: spr╓⑶ */(sprutl sprutl) {
      System.arraycopy(sprutl.spr_u2031_, 0, this.spr_u2031_, 0, sprutl.spr_u2031_.length);
      this.spr_u203C_ = sprutl.spr_u203C_;
      this.spr_u201D_ = sprutl.spr_u201D_;
   }

   public abstract void spr_u2588__uFE3C_/* $VF was: spr█︼ */();

   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      this.spr_u201D_ = 0L;
      this.spr_u203C_ = 0;

      for (int i = 0; j < this.spr_u2031_.length; j = i) {
         this.spr_u2031_[i++] = 0;
      }
   }

   public sprutl() {
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = 0;
   }
}
