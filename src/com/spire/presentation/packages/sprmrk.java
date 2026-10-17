package com.spire.presentation.packages;

public class sprmrk implements spraq {
   private byte[] spr_u00B6_;
   private sprmr spr_u201C_;
   private byte[] spr_u2018_;
   private sprtpk spr_u2020_;
   private sprcs spr_u2026_;
   private int spr_u203C_;
   private sprtpk spr_u201D_;
   private int spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("qxw\u0012\u000f\u0012\u000fjTL\u000b");
   }

   public sprmrk(sprmr sprmr, sprcs sprcs) {
      this(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8, sprcs);
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u2504_/* $VF was: spr┄ */();
      if (!(sprbj instanceof sprtpk) && !(sprbj instanceof sprkpk)) {
         throw new IllegalArgumentException(
            sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("6Z4Z+HfV3H2\u001b$^fZ(\u001b/U5O'U%^fT \u001b\r^?k'I'V#O#IfT4\u001b\u0016Z4Z+^2^4H\u0011R2S\u000fm")
         );
      }

      sprtpk sprtpkx;
      sprtpk sprtpkx__local32_14;
      byte[] abyte;
      sprbj sprbjx;
      if ((abyte = (sprbj instanceof sprtpk ? (sprtpkx__local32_14 = (sprtpk)sprbj) : (sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */()).spr_u2447_/* $VF was: spr⑇ */()).length
         == 16) {
         sprtpkx__local32_14 = new sprtpk(abyte, 0, 8);
         sprbjx = sprbj;
         this.spr_u201D_ = new sprtpk(abyte, 8, 8);
         this.spr_u2020_ = sprtpkx__local32_14;
      } else {
         if (abyte.length != 24) {
            throw new IllegalArgumentException(
               sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("`]R\u0018FMXL\u000bZN\u0018NQ_PNJ\u000b\t\u001a\n\u000bWY\u0018\u001a\u000e\u0013\u0018IQ_\u0018GWE_")
            );
         }

         sprtpkx__local32_14 = new sprtpk(abyte, 0, 8);
         sprbjx = sprbj;
         this.spr_u201D_ = new sprtpk(abyte, 8, 8);
         this.spr_u2020_ = new sprtpk(abyte, 16, 8);
      }

      if (sprbjx instanceof sprkpk) {
         this.spr_u201C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprkpk(sprtpkx__local32_14, ((sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()));
      } else {
         this.spr_u201C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprtpkx__local32_14);
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u00B6_.length; j = i) {
         this.spr_u00B6_[i++] = 0;
      }

      this.spr_u203C_ = 0;
      this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprmrk(sprmr sprmr, int i) {
      this(sprmr, i, null);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("x'UaOfS'M#\u001b'\u001b(^!Z2R0^fR(K3OfW#U!O.\u001a"));
      }

      int k = this.spr_u201C_.spr_u257C_/* $VF was: spr╼ */();
      int l = 0;
      int i1 = k - this.spr_u203C_;
      if (j > i1) {
         System.arraycopy(abyte, i, this.spr_u00B6_, this.spr_u203C_, i1);
         l += this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00B6_, 0, this.spr_u2018_, 0);
         this.spr_u203C_ = 0;
         j -= i1;
         i += i1;

         for (int j1 = j; j1 > k; j1 = j) {
            l += this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u2018_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u00B6_, this.spr_u203C_, j);
      this.spr_u203C_ += j;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_u201C_.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u2026_ == null) {
         for (sprmrk sprmrk = this; sprmrk.spr_u203C_ < j; this.spr_u203C_++) {
            sprmrk = this;
            this.spr_u00B6_[this.spr_u203C_] = 0;
         }
      } else {
         if (this.spr_u203C_ == j) {
            this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00B6_, 0, this.spr_u2018_, 0);
            this.spr_u203C_ = 0;
         }

         this.spr_u2026_.spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(this.spr_u00B6_, this.spr_u203C_);
      }

      this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00B6_, 0, this.spr_u2018_, 0);
      sprtll sprtll = new sprtll();
      sprtll.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u201D_);
      sprtll.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);
      sprtll.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u2020_);
      sprtll.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);
      System.arraycopy(this.spr_u2018_, 0, abyte, i, this.spr_u2031_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2031_;
   }

   public sprmrk(sprmr sprmr) {
      this(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8, null);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u203C_ == this.spr_u00B6_.length) {
         this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00B6_, 0, this.spr_u2018_, 0);
         this.spr_u203C_ = 0;
      }

      this.spr_u00B6_[this.spr_u203C_++] = (byte)i;
   }

   public sprmrk(sprmr sprmr, int i, sprcs sprcs) {
      if (i % 8 != 0) {
         throw new IllegalArgumentException(sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("fyh\u0018XQQ]\u000bU^K_\u0018I]\u000bU^T_Q[TN\u0018D^\u000b\u0000"));
      }

      if (!(sprmr instanceof sprtll)) {
         throw new IllegalArgumentException(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("%R6S#IfV3H2\u001b$^fR(H2Z(X#\u001b)]f\u007f#H\u0003U!R(^"));
      }

      this.spr_u201C_ = sprhqk.spr_u253E__u2447_/* $VF was: spr┾⑇ */(sprmr);
      this.spr_u2026_ = sprcs;
      this.spr_u2031_ = i / 8;
      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
      this.spr_u203C_ = 0;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2031_;
   }
}
