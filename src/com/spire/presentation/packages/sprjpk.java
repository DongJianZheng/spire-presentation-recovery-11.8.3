package com.spire.presentation.packages;

import java.io.IOException;

public class sprjpk extends sprxnk {
   private sprjpk() { super(null); }

   public sprjpk(sprhkk ignored) { this(); }

   @Override
   public spryye spr_u2158__u222F_/* $VF was: spr⅘∯ */(sprvhm sprvhm, Object object) {
      sprddm sprddm = sprvhm.spr_u250F_/* $VF was: spr┏ */();
      sprlem sprlemx = sprddm.spr_u250F_/* $VF was: spr┏ */();
      sprxum sprxum;
      sprlem sprlemx__local11_14 = (sprxum = com.spire.presentation.packages.sprxum.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */())).spr_u25D1__u222B_/* $VF was: spr◑∫ */();
      sprbuk sprbuk = new sprbuk(
         new sprxrk(sprlemx__local11_14, spralm.spr_u21A0__u2501_/* $VF was: spr↠━ */(sprlemx__local11_14)), sprlemx__local11_14, sprxum.spr_u2444__u222B_/* $VF was: spr⑄∫ */(), sprxum.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */()
      );

      sproug sproug;
      try {
         sproug = (sproug)sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("QbF\u007fF0FuW\u007fBuFyZw\u0014W{C`#\u0000!\u0004O\u0006 \u0005\"\u0014`ArXyW0_uM")
         );
      }

      byte b0 = 32;
      if (sprlemx__local11_14.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdt.spr_u2018_)) {
         b0 = 64;
      }

      int i = 2 * b0;
      byte[] abyte;
      if ((abyte = sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).length != i) {
         throw new IllegalArgumentException(sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("EwZx@pH9@|B~Xq\f\u007fCk\f^cJx*\u0018(\u001cF\u001e)\u001d+\fiY{@pO9G|U"));
      }

      byte[] abyte2 = new byte[1 + i];
      byte b1 = 1;
      byte[] abyte1 = abyte2;
      int k = 1;
      abyte1[0] = 4;

      for (int j = 1; k <= b0; k = j) {
         abyte1[j] = abyte[b0 - j];
         int l = j + b0;
         b1 = abyte[i - j];
         j++;
         abyte1[l] = b1;
      }

      spreuh spreuh = sprbuk.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(abyte1);
      return new sprnzk(spreuh, sprbuk);
   }
}
