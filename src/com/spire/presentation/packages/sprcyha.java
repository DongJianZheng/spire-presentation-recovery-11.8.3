package com.spire.presentation.packages;

public class sprcyha extends sprxaia {
   public boolean spr_u2031_;

   public sprcyha() {
   }

   public String spr_u25A7__u222B__uFEFF__u2014_/* $VF was: spr▧∫﻿— */(byte[] abyte) {
      if (abyte != null && abyte.length != 0) {
         sprghha sprghha = new sprghha();

         int i;
         for (int j = i = 0; j < abyte.length; j = i) {
            byte b0 = abyte[i];
            i++;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprlyja.spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */(b0, sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0013")));
         }

         return sprghha.toString();
      } else {
         return sprraia.spr_u201D_;
      }
   }

   @Override
   public void spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia sprxaia) {
      if (sprxaia == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("cGeFbLbmg]g"));
      }

      sprcyha sprcyha;
      if ((sprcyha = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprxaia, sprcyha.class)) == null) {
         String s = sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("*Y\u001fD\fU\nEO@OyZ\u0011Vd\u0017U\nO\u001cH\u0000OOH\u0001R\u001b@\u0001B\n\u000f");
         Object[] aobject = new Object[0];
         boolean flag = true;
         throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }

      super.spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia);
      this.spr_u2031_ = sprcyha.spr_u257B__u250E_/* $VF was: spr╻┎ */();
   }

   public sprcyha(String s, byte[] abyte, boolean i) {
      super(s, abyte);
      this.spr_u2031_ = (boolean)i;
   }

   public sprcyha(sprxaia sprxaia, boolean i) {
      if (sprxaia == null) {
         throw new sprdmia();
      }

      if (sprxaia.spr_u232B__u2013_/* $VF was: spr⌫– */() == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("LhJiMcMCQrLhZoFh\u0007I@b"));
      }

      this.spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(sprxaia.spr_u232B__u2013_/* $VF was: spr⌫– */());
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(sprxaia.spr_u2556__u00A9_/* $VF was: spr╖© */());
      this.spr_u2031_ = (boolean)i;
   }

   public boolean spr_u257B__u250E_/* $VF was: spr╻┎ */() {
      return this.spr_u2031_;
   }

   public sprcyha(spravha spravha, byte[] abyte, boolean i) {
      if (spravha == null) {
         throw new sprkyja(sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0006E"));
      }

      this.spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(spravha);
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(abyte);
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u251E__u2031_/* $VF was: spr┞‱ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }
}
