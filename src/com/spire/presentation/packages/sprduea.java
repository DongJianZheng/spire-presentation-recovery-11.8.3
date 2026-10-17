package com.spire.presentation.packages;

public final class sprduea extends spravea {
   private float[] spr_u2031_;

   @Override
   public void spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea sprbsea) {
      sprbsea.spr_u2556__u250A_/* $VF was: spr╖┊ */(this.spr_u2031_);
      byte[] abyte = new byte[4 - this.spr_u2031_.length * 4];
      boolean flag = true;
      sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   public sprduea(int i) {
      super(i);
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("b^r^UKtZgR"));
      }

      long i = 0L;
      if (this.spr_u2031_ != null && this.spr_u2031_.length > 1) {
         sprbsea.spr_u2556__u250A_/* $VF was: spr╖┊ */(this.spr_u2031_);
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_.length, 9), 10) * 4L, 10);
      }

      return i;
   }

   @Override
   public void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i) {
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) == 1L) {
         this.spr_u2031_ = sprbsea.spr_u2527__u2122__uFEFF__u2014_/* $VF was: spr┧™﻿— */(1);
      } else {
         sprbsea.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprbsea.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */(), 10), 0);
         this.spr_u2031_ = sprbsea.spr_u21A0__u2122__uFEFF__u2014_/* $VF was: spr↠™﻿— */(i);
      }
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvvja spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new sprduea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }

   public void spr_u2328__u00A7__uFEFF__u2014_/* $VF was: spr⌨§﻿— */(float[] afloat) {
      this.spr_u2031_ = afloat;
   }

   @Override
   public long spr_u2109__u2589_/* $VF was: spr℉▉ */() {
      return 4L;
   }

   public float[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((sprduea)sprxpea).spr_u2031_ = sprsmfa.spr_u2154__u201D__uFEFF__u2014_/* $VF was: spr⅔”﻿— */(this.spr_u2031_);
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, float[].class)) {
         throw new sprquha(sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000en\u0019\"\u0006n\u000fc\u0014\"\u0001p\u0012c\u0019\"\tq@q\u0015r\u0010m\u0012v\u0005fN"));
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, float[].class);
   }

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 11;
   }
}
