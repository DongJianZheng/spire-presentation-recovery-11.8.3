package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public class spryab extends KeyFactorySpi {
   public static final String spr_u2031_ = "1.3.6.1.4.1.8301.3.1.3.4.2";

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      return null;
   }

   public java.security.PrivateKey spr_u2515__u2046_(java.security.spec.KeySpec arg0) throws java.security.spec.InvalidKeySpecException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprxoa);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprreb recoveredValue3 = new com.spire.presentation.packages.sprreb((com.spire.presentation.packages.sprxoa)(((com.spire.presentation.packages.sprxoa)((java.lang.Object)(arg0)))));
         return (java.security.PrivateKey)(recoveredValue3);
      }
      boolean recoveredValue4 = ((java.lang.Object)(arg0) instanceof java.security.spec.PKCS8EncodedKeySpec);
      if ((recoveredValue4 ? 1 : 0) == 0) {
         java.security.spec.InvalidKeySpecException recoveredValue16 = new java.security.spec.InvalidKeySpecException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhzz.spr_u2156__u201C_((java.lang.String)(("iqOjLoSmHzX?WzE?OoY|UyU|]kUpR%\u001c"))))))))).append((java.lang.Object)((((java.lang.Object)(arg0)).getClass())))))).append((java.lang.String)((".")))))).toString())));
         throw recoveredValue16;
      } else {
         java.security.spec.PKCS8EncodedKeySpec recoveredValue17 = (java.security.spec.PKCS8EncodedKeySpec)((java.lang.Object)(arg0));
         byte[] recoveredValue18 = ((java.security.spec.PKCS8EncodedKeySpec)(recoveredValue17)).getEncoded();
         byte[] recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprmke recoveredValue35;
         tryExitrecoveredValue20: {
   try {
            com.spire.presentation.packages.sprvva recoveredValue21 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue19));
            com.spire.presentation.packages.sprmke recoveredValue22 = com.spire.presentation.packages.sprmke.spr_u2531__u201C_((java.lang.Object)(recoveredValue21));
            com.spire.presentation.packages.sprmke recoveredValue23 = recoveredValue22;
            recoveredValue35 = (com.spire.presentation.packages.sprmke)(recoveredValue23);
            break tryExitrecoveredValue20;
         } catch (java.io.IOException recoveredValue25) {
            java.security.spec.InvalidKeySpecException recoveredValue34 = new java.security.spec.InvalidKeySpecException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhzz.spr_u2156__u201C_((java.lang.String)(("JR~^sY?Hp\u001c{Y|S{Y?lT\u007fL\u0004ZR|S{Y{wzELLz_%\u001c"))))))))).append((java.lang.Object)(recoveredValue25))))).toString())));
            throw recoveredValue34;
         }
         }
         try {
            com.spire.presentation.packages.spra recoveredValue36 = ((com.spire.presentation.packages.sprmke)(recoveredValue35)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sprvva recoveredValue37 = ((com.spire.presentation.packages.spra)(recoveredValue36)).spr_u201C_();
            com.spire.presentation.packages.sprvva recoveredValue38 = recoveredValue37;
            com.spire.presentation.packages.sprbne recoveredValue39 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue37));
            com.spire.presentation.packages.sprbne recoveredValue40 = recoveredValue39;
            com.spire.presentation.packages.spra recoveredValue41 = ((com.spire.presentation.packages.sprbne)(recoveredValue39)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprtzd recoveredValue42 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue41));
            java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprtzd)(recoveredValue42)).toString();
            java.lang.String recoveredValue44 = recoveredValue43;
            com.spire.presentation.packages.spra recoveredValue45 = ((com.spire.presentation.packages.sprbne)(recoveredValue40)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprooe recoveredValue46 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue45));
            java.math.BigInteger recoveredValue47 = ((com.spire.presentation.packages.sprooe)(recoveredValue46)).spr_u2540_();
            int recoveredValue48 = ((java.math.BigInteger)(recoveredValue47)).intValue();
            int recoveredValue49 = recoveredValue48;
            com.spire.presentation.packages.spra recoveredValue50 = ((com.spire.presentation.packages.sprbne)(recoveredValue40)).spr_u2026__u222B_((int)(2));
            com.spire.presentation.packages.sprooe recoveredValue51 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue50));
            java.math.BigInteger recoveredValue52 = ((com.spire.presentation.packages.sprooe)(recoveredValue51)).spr_u2540_();
            int recoveredValue53 = ((java.math.BigInteger)(recoveredValue52)).intValue();
            int recoveredValue54 = recoveredValue53;
            com.spire.presentation.packages.spra recoveredValue55 = ((com.spire.presentation.packages.sprbne)(recoveredValue40)).spr_u2026__u222B_((int)(3));
            com.spire.presentation.packages.sprxue recoveredValue56 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue55));
            byte[] recoveredValue57 = ((com.spire.presentation.packages.sprxue)(recoveredValue56)).spr_u222D__u21C6_();
            byte[] recoveredValue58 = recoveredValue57;
            com.spire.presentation.packages.spra recoveredValue59 = ((com.spire.presentation.packages.sprbne)(recoveredValue40)).spr_u2026__u222B_((int)(4));
            com.spire.presentation.packages.sprxue recoveredValue60 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue59));
            byte[] recoveredValue61 = ((com.spire.presentation.packages.sprxue)(recoveredValue60)).spr_u222D__u21C6_();
            byte[] recoveredValue62 = recoveredValue61;
            com.spire.presentation.packages.spra recoveredValue63 = ((com.spire.presentation.packages.sprbne)(recoveredValue40)).spr_u2026__u222B_((int)(5));
            com.spire.presentation.packages.sprxue recoveredValue64 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue63));
            byte[] recoveredValue65 = ((com.spire.presentation.packages.sprxue)(recoveredValue64)).spr_u222D__u21C6_();
            byte[] recoveredValue66 = recoveredValue65;
            com.spire.presentation.packages.spra recoveredValue67 = ((com.spire.presentation.packages.sprbne)(recoveredValue40)).spr_u2026__u222B_((int)(6));
            com.spire.presentation.packages.sprxue recoveredValue68 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue67));
            byte[] recoveredValue69 = ((com.spire.presentation.packages.sprxue)(recoveredValue68)).spr_u222D__u21C6_();
            byte[] recoveredValue70 = recoveredValue69;
            com.spire.presentation.packages.spra recoveredValue71 = ((com.spire.presentation.packages.sprbne)(recoveredValue40)).spr_u2026__u222B_((int)(7));
            com.spire.presentation.packages.sprbne recoveredValue72 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue71));
            com.spire.presentation.packages.sprbne recoveredValue73 = recoveredValue72;
            int recoveredValue74 = ((com.spire.presentation.packages.sprbne)(recoveredValue72)).spr_u2339_();
            byte[][] recoveredValue75 = new byte[recoveredValue74][];
            byte[][] recoveredValue76 = recoveredValue75;
            int recoveredValue77 = 0;
            int recoveredValue78 = (int)(recoveredValue77);
            int recoveredValue79 = (int)(0);
            looprecoveredValue80: while (true) {
               int recoveredValue81 = ((com.spire.presentation.packages.sprbne)(recoveredValue73)).spr_u2339_();
               if (recoveredValue79 >= recoveredValue81) {
                  com.spire.presentation.packages.sprreb recoveredValue86 = new com.spire.presentation.packages.sprreb((com.spire.presentation.packages.sprxoa)((new com.spire.presentation.packages.sprxoa((java.lang.String)(("1.3.6.1.4.1.8301.3.1.3.4.2")), (int)(recoveredValue49), (int)(recoveredValue54), (byte[])(recoveredValue58), (byte[])(recoveredValue62), (byte[])(recoveredValue66), (byte[])(recoveredValue70), (byte[][])(recoveredValue76)))));
                  return (java.security.PrivateKey)(recoveredValue86);
               } else {
                  com.spire.presentation.packages.spra recoveredValue87 = ((com.spire.presentation.packages.sprbne)(recoveredValue73)).spr_u2026__u222B_((int)(recoveredValue78));
                  com.spire.presentation.packages.sprxue recoveredValue88 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue87));
                  byte[] recoveredValue89 = ((com.spire.presentation.packages.sprxue)(recoveredValue88)).spr_u222D__u21C6_();
                  int recoveredValue90 = recoveredValue78 + (1);
                  ((java.lang.Object[])(recoveredValue76))[recoveredValue78] = recoveredValue89;
                  int recoveredValue91 = (int)(recoveredValue90);
                  int recoveredValue92 = (int)(recoveredValue90);
                  recoveredValue78 = recoveredValue91;
                  recoveredValue79 = recoveredValue92;
                  continue looprecoveredValue80;
               }
            }
         } catch (java.io.IOException recoveredValue93) {
            java.security.spec.InvalidKeySpecException recoveredValue97 = new java.security.spec.InvalidKeySpecException((java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("\u001aV.Z#]oL \u0018+],W+]oh\u0004{\u001c\u0000\nV,W+]+s*A\u001cH*[a"))))));
            throw recoveredValue97;
         }
      }
   }

   public PublicKey spr_u233B_/* $VF was: spr⌻ */(sprdce sprdce) throws InvalidKeySpecException {
      try {
         sprnhb sprnhb = com.spire.presentation.packages.sprnhb.spr_u2531__u201C_/* $VF was: spr┱“ */((sprbne)sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
         return new sprodb(
            sprnhb.spr_u203C__u201C_/* $VF was: spr‼“ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(),
            sprnhb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprnhb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(),
            sprnhb.spr_u2584__u2020_/* $VF was: spr▄† */()
         );
      } catch (IOException ioexception) {
         throw new InvalidKeySpecException(sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aV.Z#]oL \u0018+],W+]o`z\bv}![ \\*\\\u0004]6k?],"));
      }
   }

   public Key spr_u2326__u2042_/* $VF was: spr⌦⁂ */(Key key) throws InvalidKeyException {
      if (!(key instanceof sprreb) && !(key instanceof sprodb)) {
         throw new InvalidKeyException(sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("iqOjLoSmHzX?WzE?HfLz\u0012"));
      } else {
         return key;
      }
   }

   public PrivateKey spr_u2328_/* $VF was: spr⌨ */(sprmke sprmke) throws InvalidKeySpecException {
      try {
         sprjab sprjab = com.spire.presentation.packages.sprjab.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */().spr_u201C_/* $VF was: spr“ */());
         return new sprreb(
            sprjab.spr_u203C__u201C_/* $VF was: spr‼“ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(),
            sprjab.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprjab.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
            sprjab.spr_u2580__u2020_/* $VF was: spr▀† */(),
            sprjab.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
            sprjab.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
            sprjab.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
            sprjab.spr_u2542__u2046_/* $VF was: spr╂⁆ */()
         );
      } catch (IOException ioexception) {
         throw new InvalidKeySpecException(sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("m!Y-T*\u0018;Wo\\*[ \\*\u0018\u001fs\fkw}![ \\*\\\u0004]6k?],"));
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      return null;
   }

   public PublicKey spr_u2503__u2046_/* $VF was: spr┃⁆ */(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprzna) {
         return new sprodb((sprzna)keyspec);
      }

      if (keyspec instanceof X509EncodedKeySpec) {
         byte[] abyte = ((X509EncodedKeySpec)keyspec).getEncoded();

         sprdce sprdcex;
         try {
            sprdcex = sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         } catch (IOException ioexception1) {
            throw new InvalidKeySpecException(ioexception1.toString());
         }

         sprdce sprdcex__local141_17 = sprdcex;

         try {
            sprbne sprbne;
            String s = ((sprtzd)(sprbne = (sprbne)sprdcex__local141_17.spr_u2156__u21A0_/* $VF was: spr⅖↠ */()).spr_u2026__u222B_/* $VF was: spr…∫ */(0)).toString();
            int i = ((sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u2540_/* $VF was: spr╀ */().intValue();
            int j = ((sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2)).spr_u2540_/* $VF was: spr╀ */().intValue();
            byte[] abyte1 = ((sprxue)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(3)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            return new sprodb(new sprzna("1.3.6.1.4.1.8301.3.1.3.4.2", i, j, abyte1));
         } catch (IOException ioexception) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("iq]}Pz\u001ckS?Xz_pXz\u001cG\t/\u0005ZR|S{Y{wzELLz_%\u001c"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aV<M?H J;]+\u0018$]6\u0018<H*[&^&[.L&W!\u0002o"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      return null;
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      return null;
   }

   public KeySpec spr_u2581__u2046_/* $VF was: spr▁⁆ */(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprreb) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }

         if (sprxoa.class.isAssignableFrom(oclass)) {
            sprreb sprreb = (sprreb)key;
            return new sprxoa(
               "1.3.6.1.4.1.8301.3.1.3.4.2",
               sprreb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprreb.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
               sprreb.spr_u2580__u2020_/* $VF was: spr▀† */(),
               sprreb.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
               sprreb.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
               sprreb.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
               sprreb.spr_u2542__u2046_/* $VF was: spr╂⁆ */()
            );
         }
      } else {
         if (!(key instanceof sprodb)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("JRlIoLpNkY{\u001ctYf\u001ckEoY%\u001c"))
                  .append(key.getClass())
                  .append(".")
                  .toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }

         if (sprzna.class.isAssignableFrom(oclass)) {
            sprodb sprodb = (sprodb)key;
            return new sprzna(
               "1.3.6.1.4.1.8301.3.1.3.4.2", sprodb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprodb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprodb.spr_u2584__u2020_/* $VF was: spr▄† */()
            );
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder()
            .insert(0, sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aV$V O!\u0018$]6\u0018<H*[&^&[.L&W!\u0002o"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }
}
