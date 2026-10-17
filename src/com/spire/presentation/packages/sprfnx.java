package com.spire.presentation.packages;

public final class sprfnx extends sprdnx {
   public final sprzwba spr_u201D_;
   public final sprjht spr_u2031_;

   public boolean spr_u2509__u2584_/* $VF was: spr┉▄ */(sprgvx sprgvx) {
      sprlkt a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprlkt.class)) == null) {
         return false;
      }

      sprsct ax;
      if ((
            ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
               a.spr_u252A__u2553_/* $VF was: spr┪╓ */().spr_u2579__u2554_/* $VF was: spr╹╔ */().spr_u2504__u21C7_/* $VF was: spr┄⇇ */().spr_u2514__u2022_/* $VF was: spr└• */(), sprsct.class
            )
         )
         == null) {
         return false;
      }

      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spruwga.spr_u222B__u21A1__uFEFF__u2014_/* $VF was: spr∫↡﻿— */(ax.spr_u25CD__u2555_/* $VF was: spr◍╕ */()), 10) == this.spr_u201D_.spr_u2120__u253E_/* $VF was: spr℠┾ */()
         )
       {
         return true;
      }

      sprgvx[] axx;
      int i = (axx = this.spr_u2031_.spr_u250A__u2555_/* $VF was: spr┊╕ */()).length;

      int axxx;
      for (int k = axxx = 0; k < i; k = ++axxx) {
         sprlkt axxxx;
         if ((axxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axx[axxx].spr_u2514__u2022_/* $VF was: spr└• */(), sprlkt.class)) != null) {
            return sprcrx.spr_u252C__u2585_/* $VF was: spr┬▅ */(axxxx, ax.spr_u25CD__u2555_/* $VF was: spr◍╕ */());
         }
      }

      return false;
   }

   public sprfnx(sprzwba sprzwba, sprjht sprjht) {
      this.spr_u201D_ = sprzwba;
      this.spr_u2031_ = sprjht;
   }

   public boolean spr_u203B__u2585_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = (com.spire.presentation.packages.sprgvx)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprfnx)(this)).spr_u2509__u2584_((com.spire.presentation.packages.sprgvx)(recoveredValue0));
      return recoveredValue1;
   }

}
