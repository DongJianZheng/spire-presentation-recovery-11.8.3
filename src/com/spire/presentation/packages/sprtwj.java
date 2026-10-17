package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

public class sprtwj {
   public static ECPoint spr_u252E__u233E_/* $VF was: spr┮⌾ */(spreuh spreuh) {
      spreuh = spreuh.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      return new ECPoint(spreuh.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), spreuh.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */());
   }

   public static ECField spr_u2578__u233B_/* $VF was: spr╸⌻ */(sprjd sprjd) {
      if (sprmvh.spr_u2501__u233B_/* $VF was: spr━⌻ */(sprjd)) {
         return new ECFieldFp(sprjd.spr_u2518_/* $VF was: spr┘ */());
      }

      sprsk sprsk;
      int[] aint = (sprsk = ((sprik)sprjd).spr_u2512_/* $VF was: spr┒ */()).spr_u2590_/* $VF was: spr▐ */();
      int[] aint1 = sproze.spr_u21A0__u222C_/* $VF was: spr↠∬ */(sproze.spr_u3004__u201D_/* $VF was: spr〄” */(aint, 1, aint.length - 1));
      return new ECFieldF2m(sprsk.spr_u2528_/* $VF was: spr┨ */(), aint1);
   }

   public static ECParameterSpec spr_u257D__u233E_/* $VF was: spr╽⌾ */(sprhfm sprhfm) {
      return new ECParameterSpec(
         spr_u2588__u233B_/* $VF was: spr█⌻ */(sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), null),
         spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprhfm.spr_u2584__u2020_/* $VF was: spr▄† */()),
         sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
         sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
      );
   }

   public static EllipticCurve spr_u2588__u233B_/* $VF was: spr█⌻ */(sprgxh sprgxh, byte[] abyte) {
      ECField ecfield = spr_u2578__u233B_/* $VF was: spr╸⌻ */(sprgxh.spr_u2580__u2020_/* $VF was: spr▀† */());
      BigInteger biginteger = sprgxh.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
      BigInteger biginteger1 = sprgxh.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
      return new EllipticCurve(ecfield, biginteger, biginteger1, null);
   }
}
