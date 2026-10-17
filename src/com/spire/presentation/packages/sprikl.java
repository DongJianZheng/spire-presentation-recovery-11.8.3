package com.spire.presentation.packages;

public abstract class sprikl implements sprpl, sprhx {
   public final spriil spr_u2020_;
   private int spr_u2026_;
   private static final int spr_u203C_ = 64;
   private final byte[] spr_u201D_;
   private long spr_u2031_;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      int k;
      int i1;
      label41: {
         j = Math.max(0, j);
         k = 0;
         if (this.spr_u2026_ != 0) {
            while (k < j) {
               byte[] abyte2 = this.spr_u201D_;
               int k2 = this.spr_u2026_++;
               int l2 = i + k;
               k++;
               abyte2[k2] = abyte[l2];
               if (this.spr_u2026_ == 4) {
                  i1 = j;
                  this.spr_u2588__u06E9_/* $VF was: spr█۩ */(this.spr_u201D_, 0);
                  this.spr_u2026_ = 0;
                  break label41;
               }
            }
         }

         i1 = j;
      }

      int l = i1 - 3;

      for (int j1 = k; j1 < l; j1 = k) {
         int i2 = k;
         k += 4;
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(abyte, i + i2);
      }

      for (int k1 = k; k1 < j; k1 = k) {
         byte[] abyte1 = this.spr_u201D_;
         int l1 = this.spr_u2026_++;
         int j2 = i + k;
         k++;
         abyte1[l1] = abyte[j2];
      }

      this.spr_u2031_ += j;
   }

   public abstract sprxq spr_u2013__u244A_/* $VF was: spr–⑊ */();

   

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 64;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      this.spr_u2031_ = 0L;
      this.spr_u2026_ = 0;

      for (int i = 0; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i++] = 0;
      }
   }

   

   

   public abstract void spr_u2588__uFE3C_/* $VF was: spr█︼ */();

   public void spr_u2153__u06E9_/* $VF was: spr⅓۩ */(byte[] abyte) {
      System.arraycopy(this.spr_u201D_, 0, abyte, 0, this.spr_u2026_);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, 4);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2031_, abyte, 8);
   }

   public abstract void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i);

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_[this.spr_u2026_++] = (byte)i;
      if (this.spr_u2026_ == this.spr_u201D_.length) {
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(this.spr_u201D_, 0);
         this.spr_u2026_ = 0;
      }

      this.spr_u2031_++;
   }

   public void spr_u2547__uFE34_/* $VF was: spr╇︴ */() {
      sprikl sprikl = this;
      long i = this.spr_u2031_ << 3;
      this.spr_u244A_/* $VF was: spr⑊ */((byte)-128);

      while (sprikl.spr_u2026_ != 0) {
         sprikl = this;
         this.spr_u244A_/* $VF was: spr⑊ */((byte)0);
      }

      this.spr_u233C__u06E9_/* $VF was: spr⌼۩ */(i);
      this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
   }

   public void spr_u250A__u2449_/* $VF was: spr┊⑉ */(sprikl sprikl) {
      System.arraycopy(sprikl.spr_u201D_, 0, this.spr_u201D_, 0, sprikl.spr_u201D_.length);
      this.spr_u2026_ = sprikl.spr_u2026_;
      this.spr_u2031_ = sprikl.spr_u2031_;
   }

   

   public abstract void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i);


   public sprikl(com.spire.presentation.packages.sprikl arg0) {
      super();
      byte[] recoveredValue0 = new byte[4];
      this.spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.spriil recoveredValue1 = ((com.spire.presentation.packages.sprikl)(arg0)).spr_u2020_;
      this.spr_u2020_ = recoveredValue1;
      ((com.spire.presentation.packages.sprikl)(this)).spr_u250A__u2449_((com.spire.presentation.packages.sprikl)(arg0));
      return;
   }

   public sprikl() {
      com.spire.presentation.packages.spriil recoveredValue0 = com.spire.presentation.packages.spriil.spr_u2020_;
      this((com.spire.presentation.packages.spriil)(recoveredValue0));
      return;
   }

   public sprikl(com.spire.presentation.packages.spriil arg0) {
      super();
      byte[] recoveredValue0 = new byte[4];
      this.spr_u201D_ = recoveredValue0;
      this.spr_u2020_ = arg0;
      this.spr_u2026_ = 0;
      return;
   }

   public sprikl(byte[] arg0) {
      super();
      byte[] recoveredValue0 = new byte[4];
      this.spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.spriil[] recoveredValue1 = com.spire.presentation.packages.spriil.values();
      int recoveredValue2 = arg0.length;
      int recoveredValue3 = (recoveredValue2 - 1);
      byte recoveredValue4 = arg0[recoveredValue3];
      com.spire.presentation.packages.spriil recoveredValue5 = recoveredValue1[recoveredValue4];
      this.spr_u2020_ = recoveredValue5;
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprikl)(this)).spr_u201D_;
      byte[] recoveredValue7 = ((com.spire.presentation.packages.sprikl)(this)).spr_u201D_;
      int recoveredValue8 = recoveredValue7.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue6), (int)(0), (int)(recoveredValue8));
      int recoveredValue9 = com.spire.presentation.packages.sprpxe.spr_u246B__u201D_((byte[])(arg0), (int)(4));
      this.spr_u2026_ = recoveredValue9;
      long recoveredValue10 = com.spire.presentation.packages.sprpxe.spr_u251B__u2021_((byte[])(arg0), (int)(8));
      this.spr_u2031_ = recoveredValue10;
      return;
   }
}
