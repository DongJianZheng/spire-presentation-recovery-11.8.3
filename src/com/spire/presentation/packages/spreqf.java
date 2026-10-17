package com.spire.presentation.packages;

public final class spreqf {
   private byte[][] spr_u2031_;

   public spreqf(sprirf sprirf, byte[][] abyte) {
      if (sprirf == null) {
         throw new NullPointerException(sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("x?z?e-(c5~f+d2"));
      }

      if (abyte == null) {
         throw new NullPointerException(sprtoba.spr_u2156__u201C_/* $VF was: spr⅖“ */("'f3a5{!}1/i2ta!c8"));
      }

      if (sprvof.spr_u00B6__u222F_/* $VF was: spr¶∯ */(abyte)) {
         throw new NullPointerException(sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("{7o0i*},m~j'|;(?z,i'(c5~f+d2"));
      }

      if (abyte.length != sprirf.spr_u251A__u222F_/* $VF was: spr┚∯ */()) {
         throw new IllegalArgumentException(sprtoba.spr_u2156__u201C_/* $VF was: spr⅖“ */("x&`:ht|=h:n z&jt|=u1"));
      }

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if (abyte[i].length != sprirf.spr_u3027__u222E_/* $VF was: spr〧∮ */()) {
            throw new IllegalArgumentException(sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f,g0o~{7o0i*},m~n1z3i*"));
         }
      }

      this.spr_u2031_ = sprvof.spr_u2013__u2242_/* $VF was: spr–≂ */(abyte);
   }

   public byte[][] spr_u21C7_/* $VF was: spr⇇ */() {
      return sprvof.spr_u2013__u2242_/* $VF was: spr–≂ */(this.spr_u2031_);
   }
}
