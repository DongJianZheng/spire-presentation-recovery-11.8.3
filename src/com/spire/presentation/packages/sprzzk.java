package com.spire.presentation.packages;

public class sprzzk implements spraq {
   private sprekl spr_u00A9_;
   private int spr_u2019_;
   private byte[] spr_u00B6_;
   private byte[] spr_u201C_;
   private int spr_u2018_;
   private static final int spr_u2020_ = 8;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private boolean spr_u2031_ = false;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprnkb.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001ap\u001c3_6]I\bg");
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u201C_, (byte)0);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00B6_, (byte)0);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u201D_, (byte)0);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2026_, (byte)0);
      this.spr_u00A9_.spr_u2504_/* $VF was: spr┄ */();
      if (this.spr_u2031_) {
         this.spr_u00A9_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u201D_, 0);
      }

      this.spr_u2018_ = 0;
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      if (sprbj instanceof sprtpk) {
         this.spr_u00A9_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
         this.spr_u2031_ = true;
         this.spr_u2504_/* $VF was: spr┄ */();
      } else {
         throw new IllegalArgumentException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fb m:e2,&m$m;i\"i$,&m%\u007f3hvx9,\u0012\u007f\"ya:d8\u001bm5"));
      }
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2018_ == this.spr_u2026_.length) {
         this.spr_u2327__u21A1_/* $VF was: spr⌧↡ */(this.spr_u2026_, 0);
         this.spr_u2018_ = 0;
      }

      this.spr_u2026_[this.spr_u2018_++] = (byte)i;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(
            sprnkb.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\bjNpIl\br\f$\b$\u0007a\u000ee\u001dm\u001faIm\u0007t\u001cpIh\fj\u000ep\u0001%")
         );
      }

      int k;
      int l = (k = this.spr_u00A9_.spr_u257C_/* $VF was: spr╼ */()) - this.spr_u2018_;
      if (j > l) {
         System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2018_, l);
         this.spr_u2327__u21A1_/* $VF was: spr⌧↡ */(this.spr_u2026_, 0);
         this.spr_u2018_ = 0;
         j -= l;
         i += l;

         for (int i1 = j; i1 > k; i1 = j) {
            this.spr_u2327__u21A1_/* $VF was: spr⌧↡ */(abyte, i);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2018_, j);
      this.spr_u2018_ += j;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      if (this.spr_u2018_ % this.spr_u2026_.length != 0) {
         throw new sprddl(
            sprnkb.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0007t\u001cpIi\u001cw\u001d$\u000baIeIi\u001ch\u001dm\u0019h\f$\u0006bIf\u0005k\no\u001am\u0013a")
         );
      }

      this.spr_u222B__u2447_/* $VF was: spr∫⑇ */(this.spr_u201C_, 0, this.spr_u2026_, 0, this.spr_u00B6_);
      this.spr_u222B__u2447_/* $VF was: spr∫⑇ */(this.spr_u00B6_, 0, this.spr_u201D_, 0, this.spr_u201C_);
      this.spr_u00A9_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201C_, 0, this.spr_u201C_, 0);
      if (this.spr_u2019_ + i > abyte.length) {
         throw new sprwjl(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9y\"|#xvn#j0i$,\"c9,%d9~\""));
      }

      System.arraycopy(this.spr_u201C_, 0, abyte, i, this.spr_u2019_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2019_;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2019_;
   }

   public sprzzk(int i, int j) {
      this.spr_u00A9_ = new sprekl(i);
      this.spr_u203C_ = i / 8;
      this.spr_u2019_ = j / 8;
      byte[] abyte3 = new byte[this.spr_u203C_];
      boolean flag3 = true;
      this.spr_u201C_ = abyte3;
      byte[] abyte2 = new byte[this.spr_u203C_];
      boolean flag2 = true;
      this.spr_u201D_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u203C_];
      boolean flag1 = true;
      this.spr_u00B6_ = abyte1;
      byte[] abyte = new byte[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = abyte;
   }

   private void spr_u2327__u21A1_(byte[] arg0, int arg1) {
      this.spr_u222B__u2447_(this.spr_u201C_, 0, arg0, arg1, this.spr_u00B6_);
      this.spr_u00A9_.spr_u2543_(this.spr_u00B6_, 0, this.spr_u201C_, 0);
   }

   private void spr_u222B__u2447_(byte[] arg0, int arg1, byte[] arg2, int arg3, byte[] arg4) {
      if (arg0.length - arg1 >= this.spr_u203C_ && arg2.length - arg3 >= this.spr_u203C_ && arg4.length >= this.spr_u203C_) {
         int var6;
         for(int var10000 = var6 = 0; var10000 < this.spr_u203C_; var10000 = var6) {
            byte var10002 = arg0[var6 + arg1];
            int var10001 = var6;
            var10002 = (byte)(var10002 ^ arg2[var6 + arg3]);
            ++var6;
            arg4[var10001] = var10002;
         }

      } else {
         throw new IllegalArgumentException(sprayca.spr_u2156__u201C_("%c;ivc0,?b&y\",4y0j3~%,\"c9,%d9~\""));
      }
   }
}
