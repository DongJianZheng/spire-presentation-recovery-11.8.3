package com.spire.presentation.packages;

public class spriwfa extends sprayfa {
   public spriwfa(sprmwfa ignored) { }
   @Override
   public int spr_u252A__u2042__uFEFF__u2014_/* $VF was: spr┪⁂﻿— */(Object object) {
      return ((float[])object).length;
   }

   @Override
   public Object spr_u25A0__u2042__uFEFF__u2014_/* $VF was: spr■⁂﻿— */(Object object, int i) {
      return ((float[])object)[i];
   }

   @Override
   public void spr_u2512__u2042__uFEFF__u2014_/* $VF was: spr┒⁂﻿— */(Object object, int i, Object object1) {
      if (object1.getClass().equals(Character.class)) {
         ((float[])object)[i] = ((Character)object1).charValue();
      } else {
         ((float[])object)[i] = sprpkja.spr_u224B__u2446__uFEFF__u2014_/* $VF was: spr≋⑆﻿— */(object1, null);
      }
   }
}
