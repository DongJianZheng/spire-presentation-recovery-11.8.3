package com.spire.presentation.packages;

public abstract class sprpqda extends sprcyda {
   private sprdyia spr_u2031_;

   public sprdyia spr_u233E__u2534_/* $VF was: spr⌾┴ */() {
      return this.spr_u2031_;
   }

   public sprpqda(sprcyda sprcyda, int i) {
      this.spr_u258A__u2122_/* $VF was: spr▊™ */(sprcyda);
      sprrxja sprrxja = sprcyda.spr_u2534__u00AE_/* $VF was: spr┴® */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprrxja.spr_u2339__u224C_/* $VF was: spr⌹≌ */()),
         sprrxja.spr_u257B__u00A7_/* $VF was: spr╻§ */(),
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte),
         0,
         i
      );
      this.spr_u2031_ = new sprdyia(abyte);
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = super.toString();
      astring[1] = sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u000bs.e/d9-j");
      return stringbuilder.append(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring)).append(this.spr_u2031_).toString();
   }
}
