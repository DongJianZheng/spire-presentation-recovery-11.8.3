package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;

public class sprlfk {
   private spryo spr_u2031_ = new sprnkk();

   public sprlfk spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprfgk(s);
      return this;
   }

   public sprlfk spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprrfk(provider);
      return this;
   }

   public sprfnm spr_u2503__u2446_/* $VF was: spr┃⑆ */(sprlem sprlem, PublicKey publickey) {
      if (publickey instanceof RSAPublicKey) {
         RSAPublicKey rsapublickey = (RSAPublicKey)publickey;
         return new sprkqm(sprlem, rsapublickey.getModulus(), rsapublickey.getPublicExponent());
      } else {
         ECPublicKey ecpublickey;
         ECParameterSpec ecparameterspec;
         EllipticCurve ellipticcurve;
         sprgxh sprgxh = spr_u2533__u2446_/* $VF was: spr┳⑆ */(
            ellipticcurve = (ecparameterspec = (ecpublickey = (ECPublicKey)publickey).getParams()).getCurve(),
            ecparameterspec.getOrder(),
            ecparameterspec.getCofactor()
         );
         spreuh spreuhx = spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxh, ecparameterspec.getGenerator());
         spreuh spreuhx__local42_17 = spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxh, ecpublickey.getW());
         return new sprntm(
            sprlem,
            ((ECFieldFp)ellipticcurve.getField()).getP(),
            ellipticcurve.getA(),
            ellipticcurve.getB(),
            spreuhx__local42_17.spr_u2593__u203B_/* $VF was: spr▓※ */(false),
            ecparameterspec.getOrder(),
            spreuhx__local42_17.spr_u2593__u203B_/* $VF was: spr▓※ */(false),
            ecparameterspec.getCofactor()
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 1;
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = 4 << 3 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public java.security.PublicKey spr_u253C__u2444_(com.spire.presentation.packages.sprfnm arg0) throws com.spire.presentation.packages.sprbjk, java.security.spec.InvalidKeySpecException {
      com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprfnm)(arg0)).spr_u2511__u21C6_();
      com.spire.presentation.packages.sprlem recoveredValue1 = com.spire.presentation.packages.sprws.spr_u00A7_;
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprlem)(recoveredValue0)).spr_u251D__u2500_((com.spire.presentation.packages.sprlem)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprntm recoveredValue3 = (com.spire.presentation.packages.sprntm)((java.lang.Object)(arg0));
         java.security.PublicKey recoveredValue4 = this.spr_u2502__u2446_((com.spire.presentation.packages.sprntm)(recoveredValue3));
         return (java.security.PublicKey)(recoveredValue4);
      }
      com.spire.presentation.packages.sprkqm recoveredValue5 = (com.spire.presentation.packages.sprkqm)((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprkqm recoveredValue6 = recoveredValue5;
      java.security.spec.RSAPublicKeySpec recoveredValue10 = new java.security.spec.RSAPublicKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sprkqm)(recoveredValue6)).spr_u2542__uFE3B_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprkqm)(recoveredValue6)).spr_u2157__uFE34_())));
      java.security.spec.RSAPublicKeySpec recoveredValue11 = recoveredValue10;
      try {
         com.spire.presentation.packages.spryo recoveredValue12 = ((com.spire.presentation.packages.sprlfk)(this)).spr_u2031_;
         java.lang.String recoveredValue13 = "RSA";
         java.security.KeyFactory recoveredValue14 = ((com.spire.presentation.packages.spryo)(recoveredValue12)).spr_u2158_((java.lang.String)(recoveredValue13));
         java.security.KeyFactory recoveredValue15 = recoveredValue14;
         java.security.PublicKey recoveredValue16 = ((java.security.KeyFactory)(recoveredValue14)).generatePublic((java.security.spec.KeySpec)(recoveredValue11));
         return (java.security.PublicKey)(recoveredValue16);
      } catch (java.security.NoSuchProviderException recoveredValue17) {
         com.spire.presentation.packages.sprbjk recoveredValue27 = new com.spire.presentation.packages.sprbjk((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvro.spr_u2156__u201C_((java.lang.String)(("!,,#-9b++#&m2?-;+)'?xm"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue17)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue17));
         throw recoveredValue27;
      } catch (java.security.NoSuchAlgorithmException recoveredValue28) {
         com.spire.presentation.packages.sprbjk recoveredValue38 = new com.spire.presentation.packages.sprbjk((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqnja.spr_u2156__u201C_((java.lang.String)(("\u0010d\u001dk\u001cqSc\u001ak\u0017%\u0012i\u0014j\u0001l\u0007m\u001e%6F7V2?S"))))))))).append((java.lang.String)((((java.security.NoSuchAlgorithmException)(recoveredValue28)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue28));
         throw recoveredValue38;
      }
   }

   private static com.spire.presentation.packages.spreuh spr_u06E9__u233E_(com.spire.presentation.packages.sprgxh arg0, java.security.spec.ECPoint arg1) {
      java.math.BigInteger recoveredValue0 = ((java.security.spec.ECPoint)(arg1)).getAffineX();
      java.math.BigInteger recoveredValue1 = ((java.security.spec.ECPoint)(arg1)).getAffineY();
      com.spire.presentation.packages.spreuh recoveredValue2 = ((com.spire.presentation.packages.sprgxh)(arg0)).spr_u2595__u203B_((java.math.BigInteger)(recoveredValue0), (java.math.BigInteger)(recoveredValue1));
      return recoveredValue2;
   }

   private static com.spire.presentation.packages.sprgxh spr_u2533__u2446_(java.security.spec.EllipticCurve arg0, java.math.BigInteger arg1, int arg2) {
      java.security.spec.ECField recoveredValue0 = ((java.security.spec.EllipticCurve)(arg0)).getField();
      java.security.spec.ECField recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = ((java.security.spec.EllipticCurve)(arg0)).getA();
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = ((java.security.spec.EllipticCurve)(arg0)).getB();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = ((java.lang.Object)(recoveredValue1) instanceof java.security.spec.ECFieldFp);
      if (!((recoveredValue6 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprvth recoveredValue12 = new com.spire.presentation.packages.sprvth((java.math.BigInteger)((((java.security.spec.ECFieldFp)(((java.security.spec.ECFieldFp)((java.lang.Object)(recoveredValue1))))).getP())), (java.math.BigInteger)(recoveredValue3), (java.math.BigInteger)(recoveredValue5), (java.math.BigInteger)(arg1), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)(arg2)))))));
         return (com.spire.presentation.packages.sprgxh)(recoveredValue12);
      }
      java.lang.IllegalStateException recoveredValue16 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvro.spr_u2156__u201C_((java.lang.String)((",\"6m+ 2!' '#6(&m;(6lcl"))))));
      throw recoveredValue16;
   }

   private java.security.PublicKey spr_u2502__u2446_(com.spire.presentation.packages.sprntm arg0) throws com.spire.presentation.packages.sprbjk, java.security.spec.InvalidKeySpecException {
      java.security.spec.ECParameterSpec recoveredValue0 = this.spr_u232B__u2446_((com.spire.presentation.packages.sprntm)(arg0));
      java.security.spec.ECParameterSpec recoveredValue1 = recoveredValue0;
      java.security.spec.ECPoint recoveredValue2 = this.spr_u253A__u2444_((com.spire.presentation.packages.sprntm)(arg0));
      java.security.spec.ECPoint recoveredValue3 = recoveredValue2;
      java.security.spec.ECPublicKeySpec recoveredValue5 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue3), (java.security.spec.ECParameterSpec)(recoveredValue1));
      java.security.spec.ECPublicKeySpec recoveredValue6 = recoveredValue5;
      java.security.KeyFactory recoveredValue36;
      tryExitrecoveredValue7: {
try {
         com.spire.presentation.packages.spryo recoveredValue8 = ((com.spire.presentation.packages.sprlfk)(this)).spr_u2031_;
         java.lang.String recoveredValue9 = "6F7V2";
         java.lang.String recoveredValue10 = com.spire.presentation.packages.sprqnja.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
         java.security.KeyFactory recoveredValue11 = ((com.spire.presentation.packages.spryo)(recoveredValue8)).spr_u2158_((java.lang.String)(recoveredValue10));
         java.security.KeyFactory recoveredValue12 = recoveredValue11;
         recoveredValue36 = (java.security.KeyFactory)(recoveredValue12);
         break tryExitrecoveredValue7;
      } catch (java.security.NoSuchProviderException recoveredValue14) {
         com.spire.presentation.packages.sprbjk recoveredValue24 = new com.spire.presentation.packages.sprbjk((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvro.spr_u2156__u201C_((java.lang.String)(("!,,#-9b++#&m2?-;+)'?xm"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue14)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue14));
         throw recoveredValue24;
      } catch (java.security.NoSuchAlgorithmException recoveredValue25) {
         com.spire.presentation.packages.sprbjk recoveredValue35 = new com.spire.presentation.packages.sprbjk((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqnja.spr_u2156__u201C_((java.lang.String)(("\u0010d\u001dk\u001cqSc\u001ak\u0017%\u0012i\u0014j\u0001l\u0007m\u001e%6F7V2?S"))))))))).append((java.lang.String)((((java.security.NoSuchAlgorithmException)(recoveredValue25)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue25));
         throw recoveredValue35;
      }
      }
      java.security.PublicKey recoveredValue37 = ((java.security.KeyFactory)(recoveredValue36)).generatePublic((java.security.spec.KeySpec)(recoveredValue6));
      return (java.security.PublicKey)(recoveredValue37);
   }

   private java.security.spec.ECParameterSpec spr_u232B__u2446_(com.spire.presentation.packages.sprntm arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprntm)(arg0)).spr_u2120__u21C7_();
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvro.spr_u2156__u201C_((java.lang.String)(("\u00128 !+.b&'4b)-(1m,\"6m!\",9#$,>b\b\u0001m\u0012,0,/>"))))));
         throw recoveredValue4;
      }
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprntm)(arg0)).spr_u25A4__u21C7_();
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprvth recoveredValue12 = new com.spire.presentation.packages.sprvth((java.math.BigInteger)(recoveredValue6), (java.math.BigInteger)((((com.spire.presentation.packages.sprntm)(arg0)).spr_u322B__u20E1__u21C7_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprntm)(arg0)).spr_u2539__u21C6_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprntm)(arg0)).spr_u2510__u21C6_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprntm)(arg0)).spr_u250C__u21C7_())));
      com.spire.presentation.packages.sprvth recoveredValue13 = recoveredValue12;
      byte[] recoveredValue14 = ((com.spire.presentation.packages.sprntm)(arg0)).spr_u2555__u21C7_();
      com.spire.presentation.packages.spreuh recoveredValue15 = ((com.spire.presentation.packages.sprvth)(recoveredValue12)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue14));
      com.spire.presentation.packages.spreuh recoveredValue16 = recoveredValue15;
      java.math.BigInteger recoveredValue17 = ((com.spire.presentation.packages.sprntm)(arg0)).spr_u2510__u21C6_();
      java.math.BigInteger recoveredValue18 = recoveredValue17;
      java.math.BigInteger recoveredValue19 = ((com.spire.presentation.packages.sprntm)(arg0)).spr_u250C__u21C7_();
      java.math.BigInteger recoveredValue20 = recoveredValue19;
      java.security.spec.EllipticCurve recoveredValue21 = com.spire.presentation.packages.sprlfk.spr_u253B__u2444_((com.spire.presentation.packages.sprgxh)(recoveredValue13));
      java.security.spec.EllipticCurve recoveredValue22 = recoveredValue21;
      java.security.spec.ECParameterSpec recoveredValue31 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue22), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprlsh)((((com.spire.presentation.packages.spreuh)(recoveredValue16)).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsh)((((com.spire.presentation.packages.spreuh)(recoveredValue16)).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)(recoveredValue18), (int)((((java.math.BigInteger)(recoveredValue20)).intValue())));
      return (java.security.spec.ECParameterSpec)(recoveredValue31);
   }

   private java.security.spec.ECPoint spr_u253A__u2444_(com.spire.presentation.packages.sprntm arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprntm)(arg0)).spr_u2120__u21C7_();
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqnja.spr_u2156__u201C_((java.lang.String)(("U\u0006g\u001fl\u0010%\u0018`\n%\u0017j\u0016vSk\u001cqSf\u001ck\u0007d\u001ak\u0000%6FSU\u0012w\u0012h\u0000"))))));
         throw recoveredValue4;
      }
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprntm)(arg0)).spr_u25A4__u21C7_();
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprvth recoveredValue12 = new com.spire.presentation.packages.sprvth((java.math.BigInteger)(recoveredValue6), (java.math.BigInteger)((((com.spire.presentation.packages.sprntm)(arg0)).spr_u322B__u20E1__u21C7_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprntm)(arg0)).spr_u2539__u21C6_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprntm)(arg0)).spr_u2510__u21C6_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprntm)(arg0)).spr_u250C__u21C7_())));
      byte[] recoveredValue13 = ((com.spire.presentation.packages.sprntm)(arg0)).spr_u2022__u21C6_();
      com.spire.presentation.packages.spreuh recoveredValue14 = ((com.spire.presentation.packages.sprvth)(recoveredValue12)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue13));
      com.spire.presentation.packages.sprfrh recoveredValue15 = (com.spire.presentation.packages.sprfrh)((java.lang.Object)(recoveredValue14));
      com.spire.presentation.packages.sprfrh recoveredValue16 = recoveredValue15;
      java.security.spec.ECPoint recoveredValue22 = new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprlsh)((((com.spire.presentation.packages.sprfrh)(recoveredValue16)).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsh)((((com.spire.presentation.packages.sprfrh)(recoveredValue16)).spr_u2578__u203C_()))).spr_u2158__u203C_())));
      return (java.security.spec.ECPoint)(recoveredValue22);
   }

   private static java.security.spec.EllipticCurve spr_u253B__u2444_(com.spire.presentation.packages.sprgxh arg0) {
      com.spire.presentation.packages.sprjd recoveredValue0 = ((com.spire.presentation.packages.sprgxh)(arg0)).spr_u2580__u2020_();
      java.security.spec.ECField recoveredValue1 = com.spire.presentation.packages.sprlfk.spr_u2578__u233B_((com.spire.presentation.packages.sprjd)(recoveredValue0));
      java.security.spec.ECField recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprlsh recoveredValue3 = ((com.spire.presentation.packages.sprgxh)(arg0)).spr_u2026__u00A9_();
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprlsh)(recoveredValue3)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprlsh recoveredValue6 = ((com.spire.presentation.packages.sprgxh)(arg0)).spr_u2512__u00AC_();
      java.math.BigInteger recoveredValue7 = ((com.spire.presentation.packages.sprlsh)(recoveredValue6)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      java.security.spec.EllipticCurve recoveredValue10 = new java.security.spec.EllipticCurve((java.security.spec.ECField)(recoveredValue2), (java.math.BigInteger)(recoveredValue5), (java.math.BigInteger)(recoveredValue8), (byte[])(null));
      return (java.security.spec.EllipticCurve)(recoveredValue10);
   }

   private static java.security.spec.ECField spr_u2578__u233B_(com.spire.presentation.packages.sprjd arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprmvh.spr_u2501__u233B_((com.spire.presentation.packages.sprjd)(arg0));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.security.spec.ECFieldFp recoveredValue3 = new java.security.spec.ECFieldFp((java.math.BigInteger)((((com.spire.presentation.packages.sprjd)(arg0)).spr_u2518_())));
         return (java.security.spec.ECField)(recoveredValue3);
      }
      com.spire.presentation.packages.sprik recoveredValue4 = (com.spire.presentation.packages.sprik)((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprsk recoveredValue5 = ((com.spire.presentation.packages.sprik)(recoveredValue4)).spr_u2512_();
      com.spire.presentation.packages.sprsk recoveredValue6 = recoveredValue5;
      int[] recoveredValue7 = ((com.spire.presentation.packages.sprsk)(recoveredValue5)).spr_u2590_();
      int[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = recoveredValue8.length;
      int recoveredValue10 = (recoveredValue9 - 1);
      int[] recoveredValue11 = com.spire.presentation.packages.sproze.spr_u3004__u201D_((int[])(recoveredValue8), (int)(1), (int)(recoveredValue10));
      int[] recoveredValue12 = com.spire.presentation.packages.sproze.spr_u21A0__u222C_((int[])(recoveredValue11));
      int[] recoveredValue13 = recoveredValue12;
      java.security.spec.ECFieldF2m recoveredValue16 = new java.security.spec.ECFieldF2m((int)((((com.spire.presentation.packages.sprsk)(recoveredValue6)).spr_u2528_())), (int[])(recoveredValue13));
      return (java.security.spec.ECField)(recoveredValue16);
   }
}
