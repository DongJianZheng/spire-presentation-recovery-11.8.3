package com.spire.presentation.packages;

public final class sprktea extends sprxpea {
   private byte[] spr_u2031_;

   @Override
   public long spr_u2557__u2514_/* $VF was: spr╗└ */() {
      long i;
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), 10) <= 4L) {
         i = 0L;
      }

      return i;
   }

   @Override
   public void spr_u224B__u2122__uFEFF__u2014_/* $VF was: spr≋™﻿— */(sprbsea sprbsea, long i) {
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), 10) > 4L) {
         sprbsea.spr_u2553__u2122__uFEFF__u2014_/* $VF was: spr╓™﻿— */(i);
      } else if (this.spr_u2031_ != null) {
         sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(this.spr_u2031_);
         byte[] abyte = new byte[4 - this.spr_u2031_.length];
         boolean flag = true;
         sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
      } else {
         byte[] abyte1 = new byte[4];
         boolean flag1 = true;
         sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
      }
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((sprktea)sprxpea).spr_u2031_ = sprsmfa.spr_u246B__u201D__uFEFF__u2014_/* $VF was: spr⑫”﻿— */(this.spr_u2031_);
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   public sprktea(int i) {
      super(i);
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new sprktea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, byte[].class)) {
         throw new sprquha(sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cJ?]sF*P6\u00042V!E*\u0004:WsW&T#K!P6@}"));
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, byte[].class);
   }

   @Override
   public void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i) {
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) <= 4L) {
         byte[] abyte = new byte[(int)spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10)];
         boolean flag = true;
         this.spr_u2031_ = abyte;
         sprbsea.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(this.spr_u2031_);
      } else {
         sprbsea.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprbsea.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */(), 10), 0);
         this.spr_u2031_ = sprbsea.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */(i);
      }
   }

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 7;
   }

   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0012\u0007\u0012 \u0007\u0001\u0016\u0012\u001e"));
      }

      long i = 0L;
      if (this.spr_u2031_ != null && this.spr_u2031_.length > 4) {
         sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(this.spr_u2031_);
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_.length, 9);
      }

      return i;
   }

   @Override
   public long spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      long i = 0L;
      if (this.spr_u2031_ != null) {
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_.length, 9);
      }

      return i;
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }
}
