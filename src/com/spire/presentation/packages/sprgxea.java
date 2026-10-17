package com.spire.presentation.packages;

public final class sprgxea extends spravea {
   private byte[] spr_u2031_;

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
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

   public byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((sprgxea)sprxpea).spr_u2031_ = sprsmfa.spr_u246B__u201D__uFEFF__u2014_/* $VF was: spr⑫”﻿— */(this.spr_u2031_);
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   public sprgxea(int i) {
      super(i);
   }

   @Override
   public sprvvja spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
   }

   @Override
   public void spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea sprbsea) {
      sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(this.spr_u2031_);
      byte[] abyte = new byte[4 - this.spr_u2031_.length];
      boolean flag = true;
      sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   public void spr_u00A7__u00A7__uFEFF__u2014_/* $VF was: spr§§﻿— */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, byte[].class)) {
         throw new sprquha(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("?t\u001ccPx\tn\u0015:\u0011h\u0002{\t:\u0019iPi\u0005j\u0000u\u0002n\u0015~^"));
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, byte[].class);
   }

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 1;
   }

   @Override
   public long spr_u2109__u2589_/* $VF was: spr℉▉ */() {
      return 1L;
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprwzq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001?\u0011?6*\u0017;\u00043"));
      }

      long i = 0L;
      if (this.spr_u2031_ != null && this.spr_u2031_.length > 4) {
         sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(this.spr_u2031_);
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_.length, 9);
      }

      return i;
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new sprgxea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }
}
