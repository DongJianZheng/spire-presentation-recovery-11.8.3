package com.spire.presentation.packages;

public class sprikga extends sprllga {
   @Override
   public int spr_u2120__u2030__uFEFF__u2014_/* $VF was: spr℠‰﻿— */() {
      return 11;
   }

   @Override
   public Object spr_u25A7__u2030__uFEFF__u2014_/* $VF was: spr▧‰﻿— */(String s, spruiha spruiha, sprdsa sprdsa) {
      if (!sprazga.spr_u00A9__u21A1__uFEFF__u2014_/* $VF was: spr©↡﻿— */(s)) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("c");
         astring[1] = s;
         astring[2] = sprbpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0010.CgQ)\u0010.^1Q+Y#\u0010\ts\tQ*Ui");
         throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      } else {
         return s;
      }
   }

   @Override
   public sprvfia spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class);
   }

   @Override
   public int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 36;
   }

   @Override
   public sprdyp spr_u2158__u203C__uFEFF__u2014_/* $VF was: spr⅘‼﻿— */(String s, spruiha spruiha, sprdsa sprdsa) {
      Object object = this.spr_u25A7__u2030__uFEFF__u2014_/* $VF was: spr▧‰﻿— */(s, spruiha, sprdsa);
      return new sprutga(object instanceof String ? (String)object : null);
   }
}
