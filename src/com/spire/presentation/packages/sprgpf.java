package com.spire.presentation.packages;

import java.io.IOException;

public final class sprgpf extends sprtof implements sprnl, sprjn {
   private final byte[] spr_u2026_;
   private final byte[] spr_u203C_;
   private final sprlpf spr_u201D_;
   private final int spr_u2031_;

   public sprgpf(sprsqf source, sprmpf ignored) {
      this(source);
   }

   private sprgpf(sprsqf source) {
      super(false, sprsqf.spr_u215E__u222E_(source).spr_u2579__uFEFF__u2014_());
      this.spr_u201D_ = sprsqf.spr_u215E__u222E_(source);
      if (this.spr_u201D_ == null) {
         throw new NullPointerException(com.spire.presentation.SaveToHtmlOption.spr_u2156__u201C_("\u001f\u000e\u001d\u000e\u0002\u001cORRO\u0001\u001a\u0003\u0003"));
      }
      int length = this.spr_u201D_.spr_u3027__u222E_();
      byte[] encoded = sprsqf.spr_u2526__u222F_(source);
      if (encoded != null) {
         if (encoded.length == length * 2) {
            this.spr_u2031_ = 0;
            this.spr_u2026_ = sprvof.spr_u322D__u20DF__u222F_(encoded, 0, length);
            this.spr_u203C_ = sprvof.spr_u322D__u20DF__u222F_(encoded, length, length);
            return;
         }
         if (encoded.length == length * 2 + 4) {
            this.spr_u2031_ = sprpxe.spr_u246B__u201D_(encoded, 0);
            this.spr_u2026_ = sprvof.spr_u322D__u20DF__u222F_(encoded, 4, length);
            this.spr_u203C_ = sprvof.spr_u322D__u20DF__u222F_(encoded, 4 + length, length);
            return;
         }
         throw new IllegalArgumentException(sprlfk.spr_u2156__u201C_(",V>O5@|H9Z|K=P|T.L2D|P5Y9"));
      }
      this.spr_u2031_ = this.spr_u201D_.spr_u2522__u2046_();
      byte[] first = sprsqf.spr_u3020__u222E_(source);
      if (first != null) {
         if (first.length != length) {
            throw new IllegalArgumentException(com.spire.presentation.SaveToHtmlOption.spr_u2156__u201C_("\u0003\n\u0001\b\u001b\u0007O\u0000\tO\u001d\u0000\u0000\u001bO\u0002\u001a\u001c\u001bO\r\nO\n\u001e\u001a\u000e\u0003O\u001b\u0000O\u0003\n\u0001\b\u001b\u0007O\u0000\tO\u000b\u0006\b\n\u001c\u001b"));
         }
         this.spr_u2026_ = first;
      } else {
         this.spr_u2026_ = new byte[length];
      }
      byte[] second = sprsqf.spr_u2120__u222F_(source);
      if (second != null) {
         if (second.length != length) {
            throw new IllegalArgumentException(sprlfk.spr_u2156__u201C_("O9M;W4\u00033E|S)A0J?p9F8\u00031V/W|A9\u00039R)B0\u0003(L|O9M;W4\u00033E|G5D9P("));
         }
         this.spr_u203C_ = second;
      } else {
         this.spr_u203C_ = new byte[length];
      }
   }

   /** @deprecated */
   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      int i = this.spr_u201D_.spr_u3027__u222E_/* $VF was: spr〧∮ */();
      byte b0 = 4;
      int j = i;
      int k = i;
      int l = 0;
      byte[] abyte;
      byte[] abyte1;
      if (this.spr_u2031_ != 0) {
         abyte1 = new byte[b0 + j + k];
         boolean flag1 = true;
         abyte = abyte1;
         abyte1 = abyte;
         sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, l);
         l += b0;
      } else {
         abyte1 = new byte[j + k];
         boolean flag = true;
         abyte = abyte1;
      }

      sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte1, this.spr_u2026_, l);
      l += j;
      sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u203C_, l);
      return abyte;
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u21C7_/* $VF was: spr⇇ */();
   }

   public byte[] spr_u250F__u222F_/* $VF was: spr┏∯ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u203C_);
   }

   public sprlpf spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u2026_);
   }
}
