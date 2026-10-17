package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Map;
import java.util.Set;

public class sprnlj {
   public static sprgxh spr_u25A1__u2031_/* $VF was: spr□‱ */(EllipticCurve ellipticcurve) {
      ECField ecfield = ellipticcurve.getField();
      BigInteger biginteger = ellipticcurve.getA();
      BigInteger biginteger1 = ellipticcurve.getB();
      if (ecfield instanceof ECFieldFp) {
         return sprnnj.spr_u25D1__u233C_/* $VF was: spr◑⌼ */(new sprvth(((ECFieldFp)ecfield).getP(), biginteger, biginteger1, null, null));
      }

      int i = ((ECFieldF2m)ecfield).getM();
      int[] aint = sprqpj.spr_u3181__u2031_/* $VF was: sprㆁ‱ */(((ECFieldF2m)ecfield).getMidTermsOfReductionPolynomial());
      return new sprgoh(i, aint[0], aint[1], aint[2], biginteger, biginteger1, null, null);
   }

   public static sprrxh spr_u2580__u233C_/* $VF was: spr▀⌼ */(ECParameterSpec ecparameterspec) {
      sprgxh sprgxh;
      spreuh spreuh = spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxh = spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec.getCurve()), ecparameterspec.getGenerator());
      BigInteger biginteger = ecparameterspec.getOrder();
      BigInteger biginteger1 = BigInteger.valueOf(ecparameterspec.getCofactor());
      byte[] abyte = ecparameterspec.getCurve().getSeed();
      return ecparameterspec instanceof sprxvh
         ? new spreph(((sprxvh)ecparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprgxh, spreuh, biginteger, biginteger1, abyte)
         : new sprrxh(sprgxh, spreuh, biginteger, biginteger1, abyte);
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

   public static ECParameterSpec spr_u2506__u233E_/* $VF was: spr┆⌾ */(EllipticCurve ellipticcurve, sprrxh sprrxh) {
      ECPoint ecpoint = spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */());
      if (sprrxh instanceof spreph) {
         String s = ((spreph)sprrxh).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         return new sprxvh(s, ellipticcurve, ecpoint, sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */());
      } else {
         return new ECParameterSpec(ellipticcurve, ecpoint, sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue());
      }
   }

   public static sprqxk spr_u25A5__u233C_/* $VF was: spr▥⌼ */(sprqw sprqw, ECParameterSpec ecparameterspec) {
      if (ecparameterspec == null) {
         sprrxh sprrxh = sprqw.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new sprqxk(
            sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
            sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */(),
            sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
            sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
      } else {
         return sprqpj.spr_u215B__u233C_/* $VF was: spr⅛⌼ */(sprqw, spr_u2580__u233C_/* $VF was: spr▀⌼ */(ecparameterspec));
      }
   }

   public static sprgxh spr_u2440__u233E_/* $VF was: spr⑀⌾ */(sprqw sprqw, sprcgm sprcgm) {
      Set set = sprqw.spr_u2446__u00AC_/* $VF was: spr⑆¬ */();
      if (sprcgm.spr_u258C__u21AE_/* $VF was: spr▌↮ */()) {
         sprlem sprlem = com.spire.presentation.packages.sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcgm.spr_u25D1_/* $VF was: spr◑ */());
         if (!set.isEmpty() && !set.contains(sprlem)) {
            throw new IllegalStateException(
               sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0002\u0006\u0001\u0002\bG\u000f\u0012\u001e\u0011\tG\u0002\b\u0018G\r\u0004\u000f\u0002\u001c\u0013\r\u0005\u0000\u0002"
               )
            );
         }

         sprhfm sprhfm;
         if ((sprhfm = sprqpj.spr_u2542__u233E_/* $VF was: spr╂⌾ */(sprlem)) == null) {
            sprhfm = (sprhfm)sprqw.spr_u257C__u2013_/* $VF was: spr╼– */().get(sprlem);
         }

         return sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      } else if (sprcgm.spr_u2544__u21AE_/* $VF was: spr╄↮ */()) {
         return sprqw.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      } else {
         sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcgm.spr_u25D1_/* $VF was: spr◑ */());
         if (set.isEmpty()) {
            return sprszm.spr_u2339_/* $VF was: spr⌹ */() > 3
               ? sprhfm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm).spr_u00AC__u203C_/* $VF was: spr¬‼ */()
               : spralm.spr_u21A0__u2501_/* $VF was: spr↠━ */(sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0))).spr_u00AC__u203C_/* $VF was: spr¬‼ */();
         } else {
            throw new IllegalStateException(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("KmMlJfJ#^b\\bCfZf\\p\u000emAw\u000ebM`KsZbLoK"));
         }
      }
   }

   public static ECParameterSpec spr_u2551__u233C_/* $VF was: spr║⌼ */(sprqxk sprqxk) {
      return new ECParameterSpec(
         spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), null),
         spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */()),
         sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
         sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
      );
   }

   public static spreuh spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxh sprgxh, ECPoint ecpoint) {
      return sprgxh.spr_u2595__u203B_/* $VF was: spr▕※ */(ecpoint.getAffineX(), ecpoint.getAffineY());
   }

   public static spreuh spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(ECParameterSpec ecparameterspec, ECPoint ecpoint) {
      return spr_u06E9__u233E_/* $VF was: spr۩⌾ */(spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec.getCurve()), ecpoint);
   }

   public static java.security.spec.ECParameterSpec spr_u232D__u233E_(com.spire.presentation.packages.sprcgm arg0, com.spire.presentation.packages.sprgxh arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprcgm)(arg0)).spr_u258C__u21AE_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprxgf recoveredValue1 = ((com.spire.presentation.packages.sprcgm)(arg0)).spr_u25D1_();
         com.spire.presentation.packages.sprlem recoveredValue2 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.sprlem recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprhfm recoveredValue4 = com.spire.presentation.packages.sprqpj.spr_u2542__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue2));
         com.spire.presentation.packages.sprhfm recoveredValue5 = recoveredValue4;
         if (recoveredValue4 != null) {
            byte[] recoveredValue6 = ((com.spire.presentation.packages.sprhfm)(recoveredValue5)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue7 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(arg1), (byte[])(recoveredValue6));
            java.security.spec.EllipticCurve recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprxvh recoveredValue15 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue3)))), (java.security.spec.EllipticCurve)(recoveredValue8), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue5)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue5)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue5)).spr_u2507__u2046_())));
            com.spire.presentation.packages.sprxvh recoveredValue16 = recoveredValue15;
            return (java.security.spec.ECParameterSpec)(recoveredValue15);
         } else {
            com.spire.presentation.packages.sprqw recoveredValue17 = com.spire.presentation.packages.sprsci.spr_u203B_;
            java.util.Map recoveredValue18 = ((com.spire.presentation.packages.sprqw)(recoveredValue17)).spr_u257C__u2013_();
            java.util.Map recoveredValue19 = recoveredValue18;
            boolean recoveredValue20 = ((java.util.Map)(recoveredValue18)).isEmpty();
            if ((recoveredValue20 ? 1 : 0) != 0) {
               byte[] recoveredValue21 = ((com.spire.presentation.packages.sprhfm)(recoveredValue5)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue22 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(arg1), (byte[])(recoveredValue21));
               java.security.spec.EllipticCurve recoveredValue23 = recoveredValue22;
               com.spire.presentation.packages.sprxvh recoveredValue30 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue3)))), (java.security.spec.EllipticCurve)(recoveredValue23), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue5)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue5)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue5)).spr_u2507__u2046_())));
               com.spire.presentation.packages.sprxvh recoveredValue31 = recoveredValue30;
               return (java.security.spec.ECParameterSpec)(recoveredValue30);
            } else {
               java.lang.Object recoveredValue32 = ((java.util.Map)(recoveredValue19)).get((java.lang.Object)(recoveredValue3));
               com.spire.presentation.packages.sprhfm recoveredValue33 = (com.spire.presentation.packages.sprhfm)((java.lang.Object)(recoveredValue32));
               com.spire.presentation.packages.sprhfm recoveredValue34 = recoveredValue33;
               byte[] recoveredValue35 = ((com.spire.presentation.packages.sprhfm)(recoveredValue34)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue36 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(arg1), (byte[])(recoveredValue35));
               java.security.spec.EllipticCurve recoveredValue37 = recoveredValue36;
               com.spire.presentation.packages.sprxvh recoveredValue44 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue3)))), (java.security.spec.EllipticCurve)(recoveredValue37), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue34)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue34)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue34)).spr_u2507__u2046_())));
               com.spire.presentation.packages.sprxvh recoveredValue45 = recoveredValue44;
               return (java.security.spec.ECParameterSpec)(recoveredValue44);
            }
         }
      }
      boolean recoveredValue46 = ((com.spire.presentation.packages.sprcgm)(arg0)).spr_u2544__u21AE_();
      if (!((recoveredValue46 ? 1 : 0) == 0)) {
         java.lang.Object recoveredValue47 = null;
         return (java.security.spec.ECParameterSpec)(null);
      }
      com.spire.presentation.packages.sprxgf recoveredValue48 = ((com.spire.presentation.packages.sprcgm)(arg0)).spr_u25D1_();
      com.spire.presentation.packages.sprszm recoveredValue49 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue48));
      com.spire.presentation.packages.sprszm recoveredValue50 = recoveredValue49;
      int recoveredValue51 = ((com.spire.presentation.packages.sprszm)(recoveredValue49)).spr_u2339_();
      if (recoveredValue51 <= 3) {
         com.spire.presentation.packages.sprxum recoveredValue52 = com.spire.presentation.packages.sprxum.spr_u2531__u201C_((java.lang.Object)(recoveredValue50));
         com.spire.presentation.packages.sprxum recoveredValue53 = recoveredValue52;
         com.spire.presentation.packages.sprlem recoveredValue54 = ((com.spire.presentation.packages.sprxum)(recoveredValue52)).spr_u25D1__u222B_();
         java.lang.String recoveredValue55 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue54));
         com.spire.presentation.packages.spreph recoveredValue56 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue55));
         com.spire.presentation.packages.spreph recoveredValue57 = recoveredValue56;
         com.spire.presentation.packages.sprgxh recoveredValue58 = ((com.spire.presentation.packages.spreph)(recoveredValue56)).spr_u00AC__u203C_();
         com.spire.presentation.packages.sprgxh recoveredValue59 = recoveredValue58;
         byte[] recoveredValue60 = ((com.spire.presentation.packages.spreph)(recoveredValue57)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue61 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue58), (byte[])(recoveredValue60));
         java.security.spec.EllipticCurve recoveredValue62 = recoveredValue61;
         com.spire.presentation.packages.sprxvh recoveredValue70 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprxum)(recoveredValue53)).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue62), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue57)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue57)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue57)).spr_u2507__u2046_())));
         com.spire.presentation.packages.sprxvh recoveredValue71 = recoveredValue70;
         return (java.security.spec.ECParameterSpec)(recoveredValue71);
      } else {
         com.spire.presentation.packages.sprhfm recoveredValue72 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue50));
         com.spire.presentation.packages.sprhfm recoveredValue73 = recoveredValue72;
         byte[] recoveredValue74 = ((com.spire.presentation.packages.sprhfm)(recoveredValue73)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue75 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(arg1), (byte[])(recoveredValue74));
         java.security.spec.EllipticCurve recoveredValue76 = recoveredValue75;
         java.math.BigInteger recoveredValue77 = ((com.spire.presentation.packages.sprhfm)(recoveredValue73)).spr_u2507__u2046_();
         if (recoveredValue77 == null) {
            java.security.spec.ECParameterSpec recoveredValue82 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue76), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue73)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue73)).spr_u2444__u00AC_())), (int)(1));
            java.security.spec.ECParameterSpec recoveredValue83 = recoveredValue82;
            return (java.security.spec.ECParameterSpec)(recoveredValue83);
         } else {
            java.security.spec.ECParameterSpec recoveredValue89 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue76), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue73)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue73)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue73)).spr_u2507__u2046_()))).intValue())));
            java.security.spec.ECParameterSpec recoveredValue90 = recoveredValue89;
            return (java.security.spec.ECParameterSpec)(recoveredValue90);
         }
      }
   }

   public static EllipticCurve spr_u2588__u233B_/* $VF was: spr█⌻ */(sprgxh sprgxh, byte[] abyte) {
      ECField ecfield = spr_u2578__u233B_/* $VF was: spr╸⌻ */(sprgxh.spr_u2580__u2020_/* $VF was: spr▀† */());
      BigInteger biginteger = sprgxh.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
      BigInteger biginteger1 = sprgxh.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
      return new EllipticCurve(ecfield, biginteger, biginteger1, null);
   }

   public static ECParameterSpec spr_u257D__u233E_/* $VF was: spr╽⌾ */(sprhfm sprhfm) {
      return new ECParameterSpec(
         spr_u2588__u233B_/* $VF was: spr█⌻ */(sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), null),
         spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprhfm.spr_u2584__u2020_/* $VF was: spr▄† */()),
         sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
         sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
      );
   }

   public static ECPoint spr_u252E__u233E_/* $VF was: spr┮⌾ */(spreuh spreuh) {
      spreuh = spreuh.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      return new ECPoint(spreuh.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), spreuh.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */());
   }


   public sprnlj() {
      super();
      return;
   }
}
