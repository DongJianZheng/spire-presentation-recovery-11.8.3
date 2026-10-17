package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprsok extends sprxnk {
   private sprsok() { super(null); }

   public sprsok(sprhkk ignored) { this(); }

   @Override
   public spryye spr_u2158__u222F_/* $VF was: spr⅘∯ */(sprvhm sprvhm, Object object) throws IOException {
      BigInteger biginteger = spriim.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */()).spr_u3181_();
      sprdgm sprdgmx;
      sprdgm sprdgmx__local11_14 = sprdgmx = sprdgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
      BigInteger biginteger1 = sprdgmx__local11_14.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      BigInteger biginteger2 = sprdgmx__local11_14.spr_u2584__u2020_/* $VF was: spr▄† */();
      BigInteger biginteger3 = sprdgmx__local11_14.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      BigInteger biginteger4 = null;
      if (sprdgmx__local11_14.spr_u215B__uFE3B_/* $VF was: spr⅛︻ */() != null) {
         biginteger4 = sprdgmx__local11_14.spr_u215B__uFE3B_/* $VF was: spr⅛︻ */();
      }

      sprsuk sprsuk = null;
      sprhdm sprhdm;
      if ((sprhdm = sprdgmx__local11_14.spr_u2585__u2501_/* $VF was: spr▅━ */()) != null) {
         byte[] abyte = sprhdm.spr_u222E__u2031_/* $VF was: spr∮‱ */();
         BigInteger biginteger5 = sprhdm.spr_u2553__u21AE_/* $VF was: spr╓↮ */();
         sprsuk = new sprsuk(abyte, biginteger5.intValue());
      }

      return new sprryk(biginteger, new sprwsk(biginteger1, biginteger2, biginteger3, biginteger4, sprsuk));
   }
}
