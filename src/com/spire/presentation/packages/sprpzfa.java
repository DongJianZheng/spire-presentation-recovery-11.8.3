package com.spire.presentation.packages;

public class sprpzfa extends sprayfa {
   public sprpzfa(sprmwfa ignored) { }
   @Override
   public int spr_u252A__u2042__uFEFF__u2014_/* $VF was: spr┪⁂﻿— */(Object object) {
      return ((double[])object).length;
   }

   @Override
   public Object spr_u25A0__u2042__uFEFF__u2014_/* $VF was: spr■⁂﻿— */(Object object, int i) {
      return ((double[])object)[i];
   }

   @Override
   public void spr_u2512__u2042__uFEFF__u2014_/* $VF was: spr┒⁂﻿— */(Object object, int i, Object object1) {
      if (object1.getClass().equals(Character.class)) {
         ((double[])object)[i] = ((Character)object1).charValue();
      } else {
         ((double[])object)[i] = sprpkja.spr_u2159__u2444__uFEFF__u2014_/* $VF was: spr⅙⑄﻿— */(object1, null);
      }
   }
}
