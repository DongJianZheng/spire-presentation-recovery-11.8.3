package com.spire.presentation.packages;

public final class sprstea extends spravea {
   private long[] spr_u2031_;

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 4;
   }

   @Override
   public void spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea sprbsea) {
      sprbsea.spr_u222C__u00A7__uFEFF__u2014_/* $VF was: spr∬§﻿— */(this.spr_u2031_);
      byte[] abyte = new byte[4 - this.spr_u2031_.length * 4];
      boolean flag = true;
      sprbsea.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((sprstea)sprxpea).spr_u2031_ = sprsmfa.spr_u222B__u201D__uFEFF__u2014_/* $VF was: spr∫”﻿— */(this.spr_u2031_);
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(spridfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013v\u0003v$c\u0005r\u0016z"));
      }

      long i = 0L;
      if (this.spr_u2031_ != null && this.spr_u2031_.length > 1) {
         sprbsea.spr_u222C__u00A7__uFEFF__u2014_/* $VF was: spr∬§﻿— */(this.spr_u2031_);
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_.length, 9), 10) * 4L, 10);
      }

      return i;
   }

   public long[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, long[].class)) {
         throw new sprquha(sprulg.spr_u2156__u201C_/* $VF was: spr⅖“ */("*,\t;E7\f,\u0011b\u00040\u0017#\u001cb\f1E1\u00102\u0015-\u00176\u0000&K"));
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, long[].class);
   }

   @Override
   public long spr_u2109__u2589_/* $VF was: spr℉▉ */() {
      return 4L;
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new sprstea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }

   public void spr_u222C__u2122__uFEFF__u2014_/* $VF was: spr∬™﻿— */(long[] along) {
      this.spr_u2031_ = along;
   }

   @Override
   public sprvvja spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
   }

   public sprstea(int i) {
      super(i);
   }

   @Override
   public void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i) {
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) == 1L) {
         this.spr_u2031_ = sprbsea.spr_u2532__u2122__uFEFF__u2014_/* $VF was: spr┲™﻿— */(1);
      } else {
         sprbsea.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprbsea.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */(), 10), 0);
         this.spr_u2031_ = sprbsea.spr_u254B__u2122__uFEFF__u2014_/* $VF was: spr╋™﻿— */(i);
      }
   }
}
