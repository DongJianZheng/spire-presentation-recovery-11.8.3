package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

public class sprijc {
   private static Map spr_u2031_ = new HashMap();

   public static sprrlb spr_u2520__u2022_/* $VF was: spr┠• */(sprpib sprpib, ECPoint ecpoint, boolean i) {
      return sprpib.spr_u2545__u203C_/* $VF was: spr╅‼ */(ecpoint.getAffineX(), ecpoint.getAffineY(), (boolean)i);
   }

   public static sprlpb spr_u252B__u2022_/* $VF was: spr┫• */(ECParameterSpec ecparameterspec, boolean i) {
      sprpib sprpib = spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec.getCurve());
      return new sprlpb(
         sprpib,
         spr_u2520__u2022_/* $VF was: spr┠• */(sprpib, ecparameterspec.getGenerator(), (boolean)i),
         ecparameterspec.getOrder(),
         BigInteger.valueOf(ecparameterspec.getCofactor()),
         ecparameterspec.getCurve().getSeed()
      );
   }

   public static sprpib spr_u25A1__u2031_/* $VF was: spr□‱ */(EllipticCurve ellipticcurve) {
      ECField ecfield = ellipticcurve.getField();
      BigInteger biginteger = ellipticcurve.getA();
      BigInteger biginteger1 = ellipticcurve.getB();
      if (ecfield instanceof ECFieldFp) {
         sprtjb sprtjb = new sprtjb(((ECFieldFp)ecfield).getP(), biginteger, biginteger1);
         return spr_u2031_.containsKey(sprtjb) ? (sprpib)spr_u2031_.get(sprtjb) : sprtjb;
      } else {
         ECFieldF2m ecfieldf2m;
         ECFieldF2m ecfieldf2m1 = ecfieldf2m = (ECFieldF2m)ecfield;
         int i = ecfieldf2m1.getM();
         int[] aint = sprjkc.spr_u3181__u2031_/* $VF was: sprㆁ‱ */(ecfieldf2m1.getMidTermsOfReductionPolynomial());
         return new sprktb(i, aint[0], aint[1], aint[2], biginteger, biginteger1);
      }
   }

   static {
      Enumeration enumeration = sprwkd.spr_u2542__u2019_/* $VF was: spr╂’ */();

      while (enumeration.hasMoreElements()) {
         String s;
         sprfpd sprfpd;
         if ((sprfpd = sprahe.spr_u2507__u06E9_/* $VF was: spr┇۩ */(s = (String)enumeration.nextElement())) != null) {
            spr_u2031_.put(sprfpd.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprwkd.spr_u2507__u06E9_/* $VF was: spr┇۩ */(s).spr_u00AC__u203C_/* $VF was: spr¬‼ */());
         }
      }
   }

   public static EllipticCurve spr_u2508__u2030_/* $VF was: spr┈‰ */(sprpib sprpib, byte[] abyte) {
      if (sprunb.spr_u257A__u2030_/* $VF was: spr╺‰ */(sprpib)) {
         return new EllipticCurve(
            new ECFieldFp(sprpib.spr_u2580__u2020_/* $VF was: spr▀† */().spr_u2518_/* $VF was: spr┘ */()),
            sprpib.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
            sprpib.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
            null
         );
      } else {
         sprktb sprktb;
         if ((sprktb = (sprktb)sprpib).spr_u257A__u2020_/* $VF was: spr╺† */()) {
            int[] aint2 = new int[1];
            boolean flag = true;
            aint2[0] = sprktb.spr_u244A__u2030_/* $VF was: spr⑊‰ */();
            int[] aint1 = aint2;
            return new EllipticCurve(
               new ECFieldF2m(sprktb.spr_u21AE__u2042_/* $VF was: spr↮⁂ */(), aint1),
               sprpib.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprpib.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               null
            );
         } else {
            int[] aint3 = new int[3];
            boolean flag1 = true;
            aint3[0] = sprktb.spr_u2585__u2030_/* $VF was: spr▅‰ */();
            aint3[1] = sprktb.spr_uFE3B__u2031_/* $VF was: spr︻‱ */();
            aint3[2] = sprktb.spr_u244A__u2030_/* $VF was: spr⑊‰ */();
            int[] aint = aint3;
            return new EllipticCurve(
               new ECFieldF2m(sprktb.spr_u21AE__u2042_/* $VF was: spr↮⁂ */(), aint),
               sprpib.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprpib.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               null
            );
         }
      }
   }

   public static ECParameterSpec spr_uFE3C__u2022_/* $VF was: spr︼• */(EllipticCurve ellipticcurve, sprlpb sprlpb) {
      return sprlpb instanceof sprlsb
         ? new sprmjb(
            ((sprlsb)sprlpb).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(),
            ellipticcurve,
            new ECPoint(
               sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
            ),
            sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprlpb.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
         )
         : new ECParameterSpec(
            ellipticcurve,
            new ECPoint(
               sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
            ),
            sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprlpb.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
   }

   public static sprrlb spr_u253B__u2022_/* $VF was: spr┻• */(ECParameterSpec ecparameterspec, ECPoint ecpoint, boolean i) {
      return spr_u2520__u2022_/* $VF was: spr┠• */(spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec.getCurve()), ecpoint, (boolean)i);
   }
}
