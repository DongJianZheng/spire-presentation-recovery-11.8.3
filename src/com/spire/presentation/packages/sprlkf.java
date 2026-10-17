package com.spire.presentation.packages;

public final class sprlkf {
   private final byte[][] spr_u2031_;

   public byte[][] spr_u21C7_/* $VF was: spr⇇ */() {
      return sprvof.spr_u2013__u2242_/* $VF was: spr–≂ */(this.spr_u2031_);
   }

   public sprlkf(sprirf sprirf, byte[][] abyte) {
      if (sprirf == null) {
         throw new NullPointerException(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("~t|tcf.(35``by"));
      }

      if (abyte == null) {
         throw new NullPointerException(sprhwia.spr_u2156__u201C_/* $VF was: spr⅖“ */("~qguowkHkz.>3#`vbo"));
      }

      if (sprvof.spr_u00B6__u222F_/* $VF was: spr¶∯ */(abyte)) {
         throw new NullPointerException(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("e||xtzpEpw5llzp.t|gol.(35``by"));
      }

      if (abyte.length != sprirf.spr_u251A__u222F_/* $VF was: spr┚∯ */()) {
         throw new IllegalArgumentException(sprhwia.spr_u2156__u201C_/* $VF was: spr⅖“ */("t|l`d.s|jxbzfEfw#hl|now"));
      }

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if (abyte[i].length != sprirf.spr_u3027__u222E_/* $VF was: spr〧∮ */()) {
            throw new IllegalArgumentException(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b|z`r.e||xtzpEpw5hz|xoa"));
         }
      }

      this.spr_u2031_ = sprvof.spr_u2013__u2242_/* $VF was: spr–≂ */(abyte);
   }
}
