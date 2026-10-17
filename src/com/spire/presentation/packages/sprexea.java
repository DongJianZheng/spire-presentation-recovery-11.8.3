package com.spire.presentation.packages;

public final class sprexea extends spravea {
   private double[] spr_u2031_;

   public double[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvvja spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
   }

   @Override
   public void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i) {
      sprbsea.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprbsea.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */(), 10), 0);
      this.spr_u2031_ = sprbsea.spr_u3028__u2122__uFEFF__u2014_/* $VF was: spr〨™﻿— */(i);
   }

   public void spr_u2556__u322B__u20E1_/* $VF was: spr╖㈫⃡ */(double[] adouble) {
      this.spr_u2031_ = adouble;
   }

   @Override
   public sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */() {
      return new sprexea(this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
   }

   @Override
   public long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e-\u001e-98\u0018)\u000b!"));
      }

      double[] adouble = this.spr_u2031_;
      if (this.spr_u2031_ == null || this.spr_u2031_.length == 0) {
         double[] adouble1 = new double[1];
         boolean flag = true;
         adouble1[0] = 0.0;
         adouble = adouble1;
      }

      sprbsea.spr_u2515__u2122__uFEFF__u2014_/* $VF was: spr┕™﻿— */(adouble);
      return spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(adouble.length, 9), 10) * 8L, 10);
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      ((sprexea)sprxpea).spr_u2031_ = sprsmfa.spr_u233E__u201D__uFEFF__u2014_/* $VF was: spr⌾”﻿— */(this.spr_u2031_);
      super.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea);
   }

   @Override
   public void spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea sprbsea) {
      throw new sprrdia(sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\Xm\u0010|Qo\u0010~QdEm\u0010kQf^gD(VaD(\u0004(RqDmC&"));
   }

   @Override
   public long spr_u2109__u2589_/* $VF was: spr℉▉ */() {
      return 8L;
   }

   public sprexea(int i) {
      super(i);
   }

   @Override
   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      if (object != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, double[].class)) {
         throw new sprquha(
            sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u0004 \u0013l\u000e#\u001f.\u0006)J-\u0018>\u000b5J%\u0019l\u00199\u001a<\u0005>\u001e)\u000eb")
         );
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, double[].class);
   }

   @Override
   public int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */() {
      return 12;
   }
}
