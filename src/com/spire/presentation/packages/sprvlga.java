package com.spire.presentation.packages;

public class sprvlga extends sprhoga {
   @Override
   public int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 51;
   }

   @Override
   public sprvfia spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(byte.class);
   }

   @Override
   public int spr_u25A1__u2030__uFEFF__u2014_/* $VF was: spr□‰﻿— */(Object object, Object object1) {
      object = spr_u2511__u2521_/* $VF was: spr┑┡ */(object);
      object1 = spr_u2511__u2521_/* $VF was: spr┑┡ */(object1);
      if (object instanceof Byte && object1 instanceof Byte) {
         if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */((Byte)object, (Byte)object1)) {
            return 0;
         } else {
            return ((Byte)object & 0xFF) < ((Byte)object1 & 0xFF) ? -1 : 1;
         }
      } else {
         return 2;
      }
   }

   @Override
   public Object spr_u25A7__u2030__uFEFF__u2014_/* $VF was: spr▧‰﻿— */(String s, spruiha spruiha, sprdsa sprdsa) {
      return this.spr_u2158__u203C__uFEFF__u2014_/* $VF was: spr⅘‼﻿— */(s, spruiha, sprdsa);
   }

   @Override
   public sprdyp spr_u2158__u203C__uFEFF__u2014_/* $VF was: spr⅘‼﻿— */(String s, spruiha spruiha, sprdsa sprdsa) {
      return new sprlqca<>(spruwga.spr_u2243__u06E9__uFEFF__u2014_/* $VF was: spr≃۩﻿— */(this.spr_u2530__u2030__uFEFF__u2014_/* $VF was: spr┰‰﻿— */(s)));
   }
}
