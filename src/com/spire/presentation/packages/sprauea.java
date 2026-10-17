package com.spire.presentation.packages;

public final class sprauea extends spravea {
   private sprovea[] spr_u2031_;

   public sprauea(int i) {
      super(i);
   }

   @Override
   public void spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea sprbsea) {
      throw new sprrdia(sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nJ;\u0002*C9\u0002(C2W;\u0002=C0L1V~D7V~\u0016~@'V;Qp"));
   }

   @Override
   public long spr_u2109__u2589_/* $VF was: spr℉▉ */() {
      return 8L;
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new sprauea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 5;
   }

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((sprauea)sprxpea).spr_u2031_ = spr_u215C__u00AE__uFEFF__u2014_/* $VF was: spr⅜®﻿— */(this.spr_u2031_);
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   public sprovea[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvvja spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
   }

   @Override
   public void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i) {
      sprbsea.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprbsea.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */(), 10), 0);
      this.spr_u2031_ = sprbsea.spr_u222D__u2122__uFEFF__u2014_/* $VF was: spr∭™﻿— */(i);
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u000e[\u000e|\u001b]\nN\u0002"));
      }

      sprovea[] asprovea = this.spr_u2031_;
      if (this.spr_u2031_ == null || this.spr_u2031_.length == 0) {
         sprovea[] asprovea1 = new sprovea[1];
         boolean flag = true;
         boolean flag1 = false;
         asprovea1[0] = new sprovea();
         asprovea = asprovea1;
      }

      sprbsea.spr_u2525__u2122__uFEFF__u2014_/* $VF was: spr┥™﻿— */(asprovea);
      return spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(asprovea.length, 9), 10) * 8L, 10);
   }

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, sprovea[].class)) {
         throw new sprquha(sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011L2[~v7D8p?V7M0C2\u0002?P,C'\u00027Q~Q+R.M,V;Fp"));
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprovea[].class);
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public void spr_u252B__u2122__uFEFF__u2014_/* $VF was: spr┫™﻿— */(sprovea[] asprovea) {
      this.spr_u2031_ = asprovea;
   }


    private static  sprovea[] spr_u215C__u00AE__uFEFF__u2014_(sprovea[] arg0) {
        sprovea[] sproveaArray = null;
        if (arg0 != null) {
            long l;
            sproveaArray = new sprovea[arg0.length];
            long l2 = l = 0L;
            while (spresca.spr_u250C__u2158_(l2, 10) < (long)arg0.length) {
                long l3 = l;
                sproveaArray[(int)l3] = arg0[(int)l];
                l2 = l3 + 1L;
            }
        }
        return sproveaArray;
    }
}
