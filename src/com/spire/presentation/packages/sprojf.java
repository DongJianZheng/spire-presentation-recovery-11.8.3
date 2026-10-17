package com.spire.presentation.packages;

public final class sprojf {
   private final byte[][] spr_u2031_;

   public byte[][] spr_u21C7_/* $VF was: spr⇇ */() {
      return sprvof.spr_u2013__u2242_/* $VF was: spr–≂ */(this.spr_u2031_);
   }

   public sprojf(sprirf sprirf, byte[][] abyte) {
      if (sprirf == null) {
         throw new NullPointerException(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("&U$U;Gv\tk\u00148A:X"));
      }

      if (abyte == null) {
         throw new NullPointerException(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u007f'f,i\u000eo<*x7ed0f)"));
      }

      if (sprvof.spr_u00B6__u222F_/* $VF was: spr¶∯ */(abyte)) {
         throw new NullPointerException(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("&A4X?W\u001dQ/\u00144M\"QvU$F7Mv\tk\u00148A:X"));
      }

      if (abyte.length != sprirf.spr_u251A__u222F_/* $VF was: spr┚∯ */()) {
         throw new IllegalArgumentException(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}7e+mez0h)c&A sey,p "));
      }

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if (abyte[i].length != sprirf.spr_u3027__u222E_/* $VF was: spr〧∮ */()) {
            throw new IllegalArgumentException(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("!F9Z1\u0014&A4X?W\u001dQ/\u00140[$Y7@"));
         }
      }

      this.spr_u2031_ = sprvof.spr_u2013__u2242_/* $VF was: spr–≂ */(abyte);
   }
}
