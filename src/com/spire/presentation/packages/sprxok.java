package com.spire.presentation.packages;

import java.io.IOException;

public class sprxok extends sprxnk {
   private sprxok() { super(null); }

   public sprxok(sprhkk ignored) { this(); }

   @Override
   public spryye spr_u2158__u222F_/* $VF was: spr⅘∯ */(sprvhm sprvhm, Object object) {
      sprxum sprxum;
      sprlem sprlem = (sprxum = com.spire.presentation.packages.sprxum.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */())).spr_u25D1__u222B_/* $VF was: spr◑∫ */();
      sprbuk sprbuk = new sprbuk(
         new sprxrk(sprlem, spralm.spr_u21A0__u2501_/* $VF was: spr↠━ */(sprlem)), sprlem, sprxum.spr_u2444__u222B_/* $VF was: spr⑄∫ */(), sprxum.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */()
      );

      sproug sproug;
      try {
         sproug = (sproug)sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprtoba.spr_u2156__u201C_/* $VF was: spr⅖“ */("1}&`&/&j7`\"j&f:htH\u001b\\\u0000<`>dPf?d>t\u007f!m8f7/?j-"));
      }

      byte b0 = 32;
      int i = 2 * b0;
      byte[] abyte;
      if ((abyte = sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).length != i) {
         throw new IllegalArgumentException(
            sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("G/X B(JaB$@&Z)\u000e'A3\u000e\u0006a\u0012zr\u001ap\u001e\u001e\u001cq\u001ep\u000e1[#B(MaE$W")
         );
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
