package com.spire.presentation.packages;

public class sprulga extends sprhjga {
   @Override
   public Object spr_u25A7__u2030__uFEFF__u2014_/* $VF was: spr▧‰﻿— */(String s, spruiha spruiha, sprdsa sprdsa) {
      return this.spr_u2158__u203C__uFEFF__u2014_/* $VF was: spr⅘‼﻿— */(s, spruiha, sprdsa);
   }

   @Override
   public sprdyp spr_u2158__u203C__uFEFF__u2014_/* $VF was: spr⅘‼﻿— */(String s, spruiha spruiha, sprdsa sprdsa) {
      return new sprlqca<>(spruwga.spr_u257D__u06E9__uFEFF__u2014_/* $VF was: spr╽۩﻿— */(this.spr_u2530__u2030__uFEFF__u2014_/* $VF was: spr┰‰﻿— */(s)));
   }

   @Override
   public int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 48;
   }

   @Override
   public sprvfia spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(long.class);
   }

   @Override
   public int spr_u25A1__u2030__uFEFF__u2014_/* $VF was: spr□‰﻿— */(Object object, Object object1) {
      object = spr_u2511__u2521_/* $VF was: spr┑┡ */(object);
      object1 = spr_u2511__u2521_/* $VF was: spr┑┡ */(object1);
      if (object instanceof Long && object1 instanceof Long) {
         if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */((Long)object, (Long)object1)) {
            return 0;
         } else {
            return (Long)object < (Long)object1 ? -1 : 1;
         }
      } else {
         return 2;
      }
   }
}
