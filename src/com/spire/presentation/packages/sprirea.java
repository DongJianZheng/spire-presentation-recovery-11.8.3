package com.spire.presentation.packages;

public final class sprirea extends spravea {
   private byte[] spr_u2031_;

   @Override
   public void spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea sprbsea) {
      sprbsea.spr_uFE34__u00A7__uFEFF__u2014_/* $VF was: spr︴§﻿— */(this.spr_u2031_);
      byte[] abyte = new byte[4 - this.spr_u2031_.length];
      boolean flag = true;
      sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   @Override
   public sprvvja spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public void spr_u00A7__u00A7__uFEFF__u2014_/* $VF was: spr§§﻿— */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u0016\u001d\u0016:\u0003\u001b\u0012\b\u001a"));
      }

      long i = 0L;
      if (this.spr_u2031_ != null && this.spr_u2031_.length > 4) {
         sprbsea.spr_uFE34__u00A7__uFEFF__u2014_/* $VF was: spr︴§﻿— */(this.spr_u2031_);
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_.length, 9);
      }

      return i;
   }

   public sprirea(int i) {
      super(i);
   }

   @Override
   public long spr_u2109__u2589_/* $VF was: spr℉▉ */() {
      return 1L;
   }

   @Override
   public void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i) {
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) <= 4L) {
         this.spr_u2031_ = sprbsea.spr_u2590__u2122__uFEFF__u2014_/* $VF was: spr▐™﻿— */(i);
      } else {
         sprbsea.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprbsea.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */(), 10), 0);
         this.spr_u2031_ = sprbsea.spr_u2590__u2122__uFEFF__u2014_/* $VF was: spr▐™﻿— */(i);
      }
   }

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 6;
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new sprirea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((sprirea)sprxpea).spr_u2031_ = sprsmfa.spr_u252F__u201D__uFEFF__u2014_/* $VF was: spr┯”﻿— */(this.spr_u2031_);
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, byte[].class)) {
         throw new sprquha(sprbgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003, ;l1%%\"'(b.;8'l#>0-;l+?b?7<2#08'(l"));
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, byte[].class);
   }

   public byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }
}
