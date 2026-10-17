package com.spire.presentation.packages;

public final class spryrea extends spravea {
   private short[] spr_u2031_;

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, short[].class)) {
         throw new sprquha(sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lroe#oj{myg<ptlnw<bnq}z<jo#ovlssqhfx-"));
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, short[].class);
   }

   public short[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea sprbsea) {
      sprbsea.spr_u233A__u00A7__uFEFF__u2014_/* $VF was: spr⌺§﻿— */(this.spr_u2031_);
      byte[] abyte = new byte[4 - this.spr_u2031_.length * 2];
      boolean flag = true;
      sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   @Override
   public long spr_u2109__u2589_/* $VF was: spr℉▉ */() {
      return 2L;
   }

   @Override
   public void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i) {
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) <= 2L) {
         this.spr_u2031_ = sprbsea.spr_u2122__u00A7__uFEFF__u2014_/* $VF was: spr™§﻿— */(i);
      } else {
         sprbsea.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprbsea.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */(), 10), 0);
         this.spr_u2031_ = sprbsea.spr_u2122__u00A7__uFEFF__u2014_/* $VF was: spr™§﻿— */(i);
      }
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprrpk.spr_u2156__u201C_/* $VF was: spr⅖“ */(".f>f\u0019s8b+j"));
      }

      long i = 0L;
      if (this.spr_u2031_ != null && this.spr_u2031_.length > 2) {
         sprbsea.spr_u233A__u00A7__uFEFF__u2014_/* $VF was: spr⌺§﻿— */(this.spr_u2031_);
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_.length, 9), 10) * 2L, 10);
      }

      return i;
   }

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 8;
   }

   @Override
   public sprvvja spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((spryrea)sprxpea).spr_u2031_ = sprsmfa.spr_u2159__u201C__uFEFF__u2014_/* $VF was: spr⅙“﻿— */(this.spr_u2031_);
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   public void spr_u2159__u2122__uFEFF__u2014_/* $VF was: spr⅙™﻿— */(short[] ashort) {
      this.spr_u2031_ = ashort;
   }

   public spryrea(int i) {
      super(i);
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new spryrea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }
}
