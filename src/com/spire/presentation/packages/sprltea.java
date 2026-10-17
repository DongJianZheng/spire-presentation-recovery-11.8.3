package com.spire.presentation.packages;

public class sprltea extends sprhrea {
   private String spr_u201D_;
   private String spr_u2031_;

   public void spr_u3180__u00A7__uFEFF__u2014_/* $VF was: sprㆀ§﻿— */(String s) {
      this.spr_u2031_ = s;
   }

   public String spr_u251C__u00B6__uFEFF__u2014_/* $VF was: spr├¶﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2242__u00B6__uFEFF__u2014_/* $VF was: spr≂¶﻿— */(String s) {
      this.spr_u201D_ = s;
   }

   public String spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] spr_u2543__u00A7__uFEFF__u2014_/* $VF was: spr╃§﻿— */() {
      int i = this.spr_u2031_.length() * 2;
      int j = this.spr_u201D_.length() * 2;
      byte[] abyte1 = new byte[4 + i + 1 + j];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprwofa.spr_u21C7__u2021__uFEFF__u2014_/* $VF was: spr⇇‡﻿— */(1950701684L, abyte, 0);
      int k = 4;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprraia.spr_u2553__u21C6__uFEFF__u2014_/* $VF was: spr╓⇆﻿— */(this.spr_u2031_)), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k, i
      );
      k += i;
      abyte[k++] = 0;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprraia.spr_u2553__u21C6__uFEFF__u2014_/* $VF was: spr╓⇆﻿— */(this.spr_u201D_)), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k, j
      );
      return abyte;
   }
}
