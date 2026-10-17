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

public class sprrya extends KeyFactorySpi {
   public static final String spr_u2031_ = "1.3.6.1.4.1.8301.3.1.3.4.1";

   public PublicKey spr_u2503__u2046_/* $VF was: spr┃⁆ */(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprzoa) {
         return new sprdbb((sprzoa)keyspec);
      }

      if (keyspec instanceof X509EncodedKeySpec) {
         byte[] abyte = ((X509EncodedKeySpec)keyspec).getEncoded();

         sprdce sprdcex;
         try {
            sprdcex = sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         } catch (IOException ioexception1) {
            throw new InvalidKeySpecException(ioexception1.toString());
         }

         sprdce sprdcex__local32_17 = sprdcex;

         try {
            sprbne sprbne;
            String s = ((sprtzd)(sprbne = (sprbne)sprdcex__local32_17.spr_u2156__u21A0_/* $VF was: spr⅖↠ */()).spr_u2026__u222B_/* $VF was: spr…∫ */(0)).toString();
            int i = ((sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u2540_/* $VF was: spr╀ */().intValue();
            int j = ((sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2)).spr_u2540_/* $VF was: spr╀ */().intValue();
            byte[] abyte1 = ((sprxue)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(3)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            return new sprdbb(new sprzoa("1.3.6.1.4.1.8301.3.1.3.4.1", j, i, abyte1));
         } catch (IOException ioexception) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(
                     0, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0X\u0004T\tSEB\n\u0016\u0001S\u0006Y\u0001SEnP\u0006\\s\u000bU\nR\u0000R.S\u001ce\u0015S\u0006\fE")
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("rkTpWuHwS`C%L`^%TuBfNcNfFqNjI?\u0007"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   public PublicKey spr_u233B_/* $VF was: spr⌻ */(sprdce sprdce) throws InvalidKeySpecException {
      try {
         sprcdb sprcdb = com.spire.presentation.packages.sprcdb.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
         return new sprdbb(
            sprcdb.spr_u203C__u201C_/* $VF was: spr‼“ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(),
            sprcdb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprcdb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(),
            sprcdb.spr_u2584__u2020_/* $VF was: spr▄† */()
         );
      } catch (IOException ioexception) {
         throw new InvalidKeySpecException(
            sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0X\u0004T\tSEB\n\u0016\u0001S\u0006Y\u0001SEnP\u0006\\s\u000bU\nR\u0000R.S\u001ce\u0015S\u0006")
         );
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      return null;
   }

   public KeySpec spr_u2581__u2046_/* $VF was: spr▁⁆ */(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprhdb) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }

         if (spruna.class.isAssignableFrom(oclass)) {
            sprhdb sprhdb = (sprhdb)key;
            return new spruna(
               "1.3.6.1.4.1.8301.3.1.3.4.1",
               sprhdb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprhdb.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
               sprhdb.spr_u2580__u2020_/* $VF was: spr▀† */(),
               sprhdb.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
               sprhdb.spr_u322F__u20E0__u2046_/* $VF was: spr㈯⃠⁆ */(),
               sprhdb.spr_u2534__u2046_/* $VF was: spr┴⁆ */(),
               sprhdb.spr_u2326__u2046_/* $VF was: spr⌦⁆ */(),
               sprhdb.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
               sprhdb.spr_u2542__u2046_/* $VF was: spr╂⁆ */()
            );
         }
      } else {
         if (!(key instanceof sprdbb)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("PIvRuWjUqBa\u0007nB|\u0007q^uB?\u0007"))
                  .append(key.getClass())
                  .append(".")
                  .toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }

         if (sprzoa.class.isAssignableFrom(oclass)) {
            sprdbb sprdbb = (sprdbb)key;
            return new sprzoa(
               "1.3.6.1.4.1.8301.3.1.3.4.1", sprdbb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprdbb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprdbb.spr_u2584__u2020_/* $VF was: spr▄† */()
            );
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder()
            .insert(0, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0X\u000eX\nA\u000b\u0016\u000eS\u001c\u0016\u0016F\u0000U\fP\fU\u0004B\fY\u000b\fE"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }

   public Key spr_u2326__u2042_/* $VF was: spr⌦⁂ */(Key key) throws InvalidKeyException {
      if (!(key instanceof sprhdb) && !(key instanceof sprdbb)) {
         throw new InvalidKeyException(sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("rkTpWuHwS`C%L`^%S|W`\t"));
      } else {
         return key;
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      return null;
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      return null;
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      return null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 3;
      int l1 = 5 << 3 ^ 2 ^ 5;
      int i2 = (2 ^ 5) << 4 ^ 4 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public PrivateKey spr_u2328_/* $VF was: spr⌨ */(sprmke sprmke) throws InvalidKeySpecException {
      try {
         sprxgb sprxgb = com.spire.presentation.packages.sprxgb.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */().spr_u201C_/* $VF was: spr“ */());
         return new sprhdb(
            sprxgb.spr_u203C__u201C_/* $VF was: spr‼“ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(),
            sprxgb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprxgb.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
            sprxgb.spr_u2580__u2020_/* $VF was: spr▀† */(),
            sprxgb.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
            sprxgb.spr_u322F__u20E0__u2046_/* $VF was: spr㈯⃠⁆ */(),
            sprxgb.spr_u2534__u2046_/* $VF was: spr┴⁆ */(),
            sprxgb.spr_u2326__u2046_/* $VF was: spr⌦⁆ */(),
            sprxgb.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
            sprxgb.spr_u2542__u2046_/* $VF was: spr╂⁆ */()
         );
      } catch (IOException ioexception) {
         throw new InvalidKeySpecException(
            sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u000bW\u0007Z\u0000\u0016\u0011YER\u0000U\nR\u0000\u00165}&e]s\u000bU\nR\u0000R.S\u001ce\u0015S\u0006")
         );
      }
   }

   public java.security.PrivateKey spr_u2515__u2046_(java.security.spec.KeySpec arg0) throws java.security.spec.InvalidKeySpecException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spruna);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprhdb recoveredValue3 = new com.spire.presentation.packages.sprhdb((com.spire.presentation.packages.spruna)(((com.spire.presentation.packages.spruna)((java.lang.Object)(arg0)))));
         return (java.security.PrivateKey)(recoveredValue3);
      }
      boolean recoveredValue4 = ((java.lang.Object)(arg0) instanceof java.security.spec.PKCS8EncodedKeySpec);
      if ((recoveredValue4 ? 1 : 0) == 0) {
         java.security.spec.InvalidKeySpecException recoveredValue16 = new java.security.spec.InvalidKeySpecException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhql.spr_u2156__u201C_((java.lang.String)(("rkTpWuHwS`C%L`^%TuBfNcNfFqNjI?\u0007"))))))))).append((java.lang.Object)((((java.lang.Object)(arg0)).getClass())))))).append((java.lang.String)((".")))))).toString())));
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
            java.security.spec.InvalidKeySpecException recoveredValue34 = new java.security.spec.InvalidKeySpecException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhql.spr_u2156__u201C_((java.lang.String)(("PIdEiB%Sj\u0007aBfHaB%wNdV\u001f@IfHaBal`^VW`D?\u0007"))))))))).append((java.lang.Object)(recoveredValue25))))).toString())));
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
            com.spire.presentation.packages.sprxue recoveredValue72 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue71));
            byte[] recoveredValue73 = ((com.spire.presentation.packages.sprxue)(recoveredValue72)).spr_u222D__u21C6_();
            byte[] recoveredValue74 = recoveredValue73;
            com.spire.presentation.packages.spra recoveredValue75 = ((com.spire.presentation.packages.sprbne)(recoveredValue40)).spr_u2026__u222B_((int)(8));
            com.spire.presentation.packages.sprxue recoveredValue76 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue75));
            byte[] recoveredValue77 = ((com.spire.presentation.packages.sprxue)(recoveredValue76)).spr_u222D__u21C6_();
            byte[] recoveredValue78 = recoveredValue77;
            com.spire.presentation.packages.spra recoveredValue79 = ((com.spire.presentation.packages.sprbne)(recoveredValue40)).spr_u2026__u222B_((int)(9));
            com.spire.presentation.packages.sprbne recoveredValue80 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue79));
            com.spire.presentation.packages.sprbne recoveredValue81 = recoveredValue80;
            int recoveredValue82 = ((com.spire.presentation.packages.sprbne)(recoveredValue80)).spr_u2339_();
            byte[][] recoveredValue83 = new byte[recoveredValue82][];
            byte[][] recoveredValue84 = recoveredValue83;
            int recoveredValue85 = 0;
            int recoveredValue86 = (int)(recoveredValue85);
            int recoveredValue87 = (int)(0);
            looprecoveredValue88: while (true) {
               int recoveredValue89 = ((com.spire.presentation.packages.sprbne)(recoveredValue81)).spr_u2339_();
               if (recoveredValue87 >= recoveredValue89) {
                  com.spire.presentation.packages.sprhdb recoveredValue94 = new com.spire.presentation.packages.sprhdb((com.spire.presentation.packages.spruna)((new com.spire.presentation.packages.spruna((java.lang.String)(("1.3.6.1.4.1.8301.3.1.3.4.1")), (int)(recoveredValue49), (int)(recoveredValue54), (byte[])(recoveredValue58), (byte[])(recoveredValue62), (byte[])(recoveredValue66), (byte[])(recoveredValue70), (byte[])(recoveredValue74), (byte[])(recoveredValue78), (byte[][])(recoveredValue84)))));
                  return (java.security.PrivateKey)(recoveredValue94);
               } else {
                  com.spire.presentation.packages.spra recoveredValue95 = ((com.spire.presentation.packages.sprbne)(recoveredValue81)).spr_u2026__u222B_((int)(recoveredValue86));
                  com.spire.presentation.packages.sprxue recoveredValue96 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue95));
                  byte[] recoveredValue97 = ((com.spire.presentation.packages.sprxue)(recoveredValue96)).spr_u222D__u21C6_();
                  int recoveredValue98 = recoveredValue86 + (1);
                  ((java.lang.Object[])(recoveredValue84))[recoveredValue86] = recoveredValue97;
                  int recoveredValue99 = (int)(recoveredValue98);
                  int recoveredValue100 = (int)(recoveredValue98);
                  recoveredValue86 = recoveredValue99;
                  recoveredValue87 = recoveredValue100;
                  continue looprecoveredValue88;
               }
            }
         } catch (java.io.IOException recoveredValue101) {
            java.security.spec.InvalidKeySpecException recoveredValue105 = new java.security.spec.InvalidKeySpecException((java.lang.String)((com.spire.presentation.packages.sprlwy.spr_u2156__u201C_((java.lang.String)(("0X\u0004T\tSEB\n\u0016\u0001S\u0006Y\u0001SEf.u6\u000e X\u0006Y\u0001S\u0001}\u0000O6F\u0000UK"))))));
            throw recoveredValue105;
         }
      }
   }
}
