package com.spire.presentation.packages;

public class sprkria extends sprkpda {
   public final sprdpia spr_u2031_;

   public sprkria(sprdpia sprdpia) {
      this.spr_u2031_ = sprdpia;
   }

   @Override
   public boolean spr_u2544__u215B_/* $VF was: spr╄⅛ */(sprezha sprezha, int[] aint) {
      sprpuha sprpuha = new sprpuha();
      spritha spritha;
      if ((spritha = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprezha, spritha.class)) == null) {
         spritha = new spritha(sprezha);
      }

      if (!sprjoia.spr_u2594__u224C__uFEFF__u2014_/* $VF was: spr▔≌﻿— */()) {
         sprpuha.spr_u2591__u222C__uFEFF__u2014_/* $VF was: spr░∬﻿— */().spr_u2159__u222C__uFEFF__u2014_/* $VF was: spr⅙∬﻿— */(0);
      }

      byte b0 = 0;
      int[] aint1 = aint;
      int i = aint.length;

      int j;
      for (int i1 = j = 0; i1 < i; i1 = ++j) {
         int k;
         switch (k = aint1[j]) {
            case -2146762490:

               b0 |= 1;
               break;
            case -2146762481:
               b0 |= 2;
               break;
            default:
               b0 |= 4;
         }
      }

      sprpuha.spr_u2156__u222B__uFEFF__u2014_/* $VF was: spr⅖∫﻿— */(spritha);
      sprsqha[] asprsqha = sprpuha.spr_u252B__u222C__uFEFF__u2014_/* $VF was: spr┫∬﻿— */();
      i = asprsqha.length;

      for (int l = j = 0; l < i; l = ++j) {
         sprsqha sprsqha;
         if ((sprsqha = asprsqha[j]).spr_u2591__u201D_/* $VF was: spr░” */() != 0) {
            if ((sprsqha.spr_u2591__u201D_/* $VF was: spr░” */() & 65536) != 0) {
               b0 |= 1;
            } else {
               b0 |= 4;
            }
         }
      }

      return sprdpia.spr_u2022__u224C__uFEFF__u2014_/* $VF was: spr•≌﻿— */(this.spr_u2031_).spr_u2121__u2447__uFEFF__u2014_/* $VF was: spr℡⑇﻿— */(this, sprezha, sprpuha, b0);
   }
}
