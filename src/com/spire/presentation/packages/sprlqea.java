package com.spire.presentation.packages;

public final class sprlqea extends spravea {
   private int[] spr_u2031_;

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((sprlqea)sprxpea).spr_u2031_ = sprsmfa.spr_u2587__u201D__uFEFF__u2014_/* $VF was: spr▇”﻿— */(this.spr_u2031_);
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   @Override
   public sprvvja spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
   }

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, int[].class)) {
         throw new sprquha(sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("N3m$!(r5n/u}`/s<x}h.!.t-q2s)d9/"));
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, int[].class);
   }

   @Override
   public long spr_u2109__u2589_/* $VF was: spr℉▉ */() {
      return 2L;
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new sprlqea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }

   @Override
   public void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i) {
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) <= 2L) {
         this.spr_u2031_ = sprbsea.spr_u253E__u2122__uFEFF__u2014_/* $VF was: spr┾™﻿— */(i);
      } else {
         sprbsea.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprbsea.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */(), 10), 0);
         this.spr_u2031_ = sprbsea.spr_u253E__u2122__uFEFF__u2014_/* $VF was: spr┾™﻿— */(i);
      }
   }

   public void spr_u232D__u2122__uFEFF__u2014_/* $VF was: spr⌭™﻿— */(int[] aint) {
      this.spr_u2031_ = aint;
   }

   public sprlqea(int i) {
      super(i);
   }

   @Override
   public void spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea sprbsea) {
      sprbsea.spr_u3027__u00AE__uFEFF__u2014_/* $VF was: spr〧®﻿— */(this.spr_u2031_);
      byte[] abyte = new byte[4 - this.spr_u2031_.length * 2];
      boolean flag = true;
      sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 3;
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprkhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0005j\u0005M\u0010l\u0001\u007f\t"));
      }

      long i = 0L;
      if (this.spr_u2031_ != null && this.spr_u2031_.length > 2) {
         sprbsea.spr_u3027__u00AE__uFEFF__u2014_/* $VF was: spr〧®﻿— */(this.spr_u2031_);
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_.length, 9), 10) * 2L, 10);
      }

      return i;
   }
}
