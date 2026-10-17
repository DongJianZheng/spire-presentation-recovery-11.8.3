package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

public class spryvja {
   public static boolean spr_u203C_ = false;
   private static sprszca spr_u201D_ = new sprkfha(false);
   private static final sprusca spr_u2031_;

   public static byte[] spr_u2031__u244A__uFEFF__u2014_(java.lang.String arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.spryvja.spr_u00A7__u2449__uFEFF__u2014_((java.lang.String)(arg0));
      return (byte[])(recoveredValue0);
   }

   public static byte[] spr_u2019__u2449__uFEFF__u2014_/* $VF was: spr’⑉﻿— */() {
      return spr_u2018__u244A__uFEFF__u2014_/* $VF was: spr‘⑊﻿— */(
         "bguyrKZ22gEAGVMcAHz5PM3nY58QGkiEhVs7DauWetHrpgzEDeccYD9nNFm+CdYCgTeXIiAZbwW/ffUcQxUkO9RdKViTcnoz1zAqu21moG6ljI4zQWLOxPruPYByg9TiuLzt1Vki2pHHSfmDb9zMZx8JdFQzp9ePkWLC/coTTI5FOplYTXZy2hk1EHDUxFp1koJBbzu280+cK74JqZX9Llwxx0o6ouUUta2qTAD351iOAHUNKtjC60oMqRtdahUF9MxL+5bBagCPo5nsWiZ4E+NHTyvrKRrBCRB2NBDbW1fm0dr/5Mu/yyLuBedZWZQMnsyJrsqjW4goMbf5Q0WoHRz3kYchhyIVOWX0RBHUWAi3IXqUHS0b/qjtyODow4/wZDpl74OhYh/Ka8vgK3NokenM/LQeFTfKlizBtRu5pMLakQUKYodu90iysXqyNwFoVL03iff3qKft9xPwvrGEBS6kAzsCwotrtNOklUqc9JepKYokHmyAqvIzKjNaL5QnjZZPaGti15yIIT5VXEMBIuYXvozLOtXRH0Q9QBwLJ0tBunY09ejE5XgsU/TeJidTDMl7JQPeQusUafOIdwfefrrCX9LYsO/Shyzw1cectvIO4++/25ZK0F0pyxBHcRdqfrSojewTtKiaTB37CSXHDkHdKWkcKZAs+w3FkTSUhJNRl1t7HIpPCfIJ+xkNwjmuOhw4X1Gq2jF0gWbOBDeqyjf7D+rOO/lPWpTUMAtnenmLDB8+Mbnq7iKaRmg7t9Xw4AmlIWm2jvipouD+/MqYQBb0HxstSuAyqN/s/XcGLUxLQ1M9hPtxZ82qe5gz7cKMWhrdds/iV1/AxDewglR8ks1UoVkT5cmy8Mjq4W3yeypD25GNeJES1j/PAEcQZi1t3f0ix1jlyNSrT5oVJA3Dvzs9FHF9osxIiDn42VLY2a12GfeQmEGS5dCDnEec3EOgP28gHXe0+ZY/gY3xJtF+UZ4os9EPFditieDUTNN9xPHpIod1LfZYVA=="
      );
   }

   static {
      String[] astring = new String[23];
      boolean flag = true;
      astring[0] = sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u001fl\u0013a\u0005j");
      astring[1] = "Type";
      astring[2] = "Username";
      astring[3] = "Email";
      astring[4] = "Organization";
      astring[5] = "LicensedDate";
      astring[6] = "ExpiredDate";
      astring[7] = "Products";
      astring[8] = "Issuer";
      astring[9] = "Name";
      astring[10] = "Url";
      astring[11] = "Product";
      astring[12] = "Version";
      astring[13] = "Subscription";
      astring[14] = "NumberOfPermittedDeveloper";
      astring[15] = "NumberOfPermittedSite";
      astring[16] = sprgho.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rq\u0004{");
      astring[17] = sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0003a\u0002f\u001bj");
      astring[18] = sprgho.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\fy\u0019{\u001bu\u001bm");
      astring[19] = "SerialNumber";
      astring[20] = "NumberOfServerLicenses";
      astring[21] = "ServerInfo";
      astring[22] = sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005z\u0014|\u0015}\u001f\u007f\u0002f\u0019a");
      spr_u2031_ = new sprusca(astring);
   }

   public static com.spire.presentation.packages.sprtvja spr_u2444__u2449__uFEFF__u2014_(java.io.InputStream arg0) throws java.lang.ClassNotFoundException, javax.xml.parsers.ParserConfigurationException, org.xml.sax.SAXException, java.io.IOException {
      java.lang.Object recoveredValue0 = null;
      boolean recoveredValue1 = com.spire.presentation.packages.spryvja.spr_u203C_;
      if ((recoveredValue1 ? 1 : 0) == 0) {
         java.lang.Object recoveredValue2 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
         com.spire.presentation.packages.sprzyja recoveredValue37;
         tryExitrecoveredValue3: {
   try {
            com.spire.presentation.packages.sprzyja recoveredValue4 = com.spire.presentation.packages.sprsaka.spr_u00A7__u244A__uFEFF__u2014_((java.io.InputStream)(arg0));
            com.spire.presentation.packages.sprzyja recoveredValue5 = recoveredValue4;
            recoveredValue2 = (java.lang.Object)(recoveredValue5);
            recoveredValue37 = (com.spire.presentation.packages.sprzyja)(recoveredValue5);
            break tryExitrecoveredValue3;
         } catch (javax.xml.parsers.ParserConfigurationException recoveredValue7) {
            java.lang.Object recoveredValue8 = recoveredValue2;
            ((javax.xml.parsers.ParserConfigurationException)(recoveredValue7)).printStackTrace();
            if (recoveredValue8 == null) {
               return (com.spire.presentation.packages.sprtvja)(null);
            } else {
               java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprzyja)(recoveredValue8)).spr_u2447_();
               if (recoveredValue9 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprzyja)(recoveredValue8)).spr_u2447_();
                  int recoveredValue11 = ((java.lang.String)(recoveredValue10)).length();
                  if (!(recoveredValue11 != 0)) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  }
                  java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprzyja)(recoveredValue8)).spr_u2447_();
                  byte[] recoveredValue13 = com.spire.presentation.packages.spryvja.spr_u2018__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue12));
                  byte[] recoveredValue14 = recoveredValue13;
                  com.spire.presentation.packages.sprszca recoveredValue15 = com.spire.presentation.packages.spryvja.spr_u201D_;
                  com.spire.presentation.packages.sprtvja recoveredValue16 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue13), (com.spire.presentation.packages.sprszca)(recoveredValue15), (com.spire.presentation.packages.sprzyja)((com.spire.presentation.packages.sprzyja)(recoveredValue8)));
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue16);
               }
            }
         } catch (org.xml.sax.SAXException recoveredValue17) {
            java.lang.Object recoveredValue18 = recoveredValue2;
            ((org.xml.sax.SAXException)(recoveredValue17)).printStackTrace();
            if (recoveredValue18 == null) {
               return (com.spire.presentation.packages.sprtvja)(null);
            } else {
               java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprzyja)(recoveredValue18)).spr_u2447_();
               if (recoveredValue19 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprzyja)(recoveredValue18)).spr_u2447_();
                  int recoveredValue21 = ((java.lang.String)(recoveredValue20)).length();
                  if (!(recoveredValue21 != 0)) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  }
                  java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprzyja)(recoveredValue18)).spr_u2447_();
                  byte[] recoveredValue23 = com.spire.presentation.packages.spryvja.spr_u2018__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue22));
                  byte[] recoveredValue24 = recoveredValue23;
                  com.spire.presentation.packages.sprszca recoveredValue25 = com.spire.presentation.packages.spryvja.spr_u201D_;
                  com.spire.presentation.packages.sprtvja recoveredValue26 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue23), (com.spire.presentation.packages.sprszca)(recoveredValue25), (com.spire.presentation.packages.sprzyja)((com.spire.presentation.packages.sprzyja)(recoveredValue18)));
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue26);
               }
            }
         } catch (java.io.IOException recoveredValue27) {
            java.lang.Object recoveredValue28 = recoveredValue2;
            ((java.io.IOException)(recoveredValue27)).printStackTrace();
            if (recoveredValue28 == null) {
               return (com.spire.presentation.packages.sprtvja)(null);
            } else {
               java.lang.String recoveredValue29 = ((com.spire.presentation.packages.sprzyja)(recoveredValue28)).spr_u2447_();
               if (recoveredValue29 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprzyja)(recoveredValue28)).spr_u2447_();
                  int recoveredValue31 = ((java.lang.String)(recoveredValue30)).length();
                  if (!(recoveredValue31 != 0)) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  }
                  java.lang.String recoveredValue32 = ((com.spire.presentation.packages.sprzyja)(recoveredValue28)).spr_u2447_();
                  byte[] recoveredValue33 = com.spire.presentation.packages.spryvja.spr_u2018__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue32));
                  byte[] recoveredValue34 = recoveredValue33;
                  com.spire.presentation.packages.sprszca recoveredValue35 = com.spire.presentation.packages.spryvja.spr_u201D_;
                  com.spire.presentation.packages.sprtvja recoveredValue36 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue33), (com.spire.presentation.packages.sprszca)(recoveredValue35), (com.spire.presentation.packages.sprzyja)((com.spire.presentation.packages.sprzyja)(recoveredValue28)));
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue36);
               }
            }
         }
         }
         if (recoveredValue37 == null) {
            return (com.spire.presentation.packages.sprtvja)(null);
         } else {
            java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprzyja)(recoveredValue37)).spr_u2447_();
            if (recoveredValue38 == null) {
               return (com.spire.presentation.packages.sprtvja)(null);
            } else {
               java.lang.String recoveredValue39 = ((com.spire.presentation.packages.sprzyja)(recoveredValue37)).spr_u2447_();
               int recoveredValue40 = ((java.lang.String)(recoveredValue39)).length();
               if (!(recoveredValue40 != 0)) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               }
               java.lang.String recoveredValue41 = ((com.spire.presentation.packages.sprzyja)(recoveredValue37)).spr_u2447_();
               byte[] recoveredValue42 = com.spire.presentation.packages.spryvja.spr_u2018__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue41));
               byte[] recoveredValue43 = recoveredValue42;
               com.spire.presentation.packages.sprszca recoveredValue44 = com.spire.presentation.packages.spryvja.spr_u201D_;
               com.spire.presentation.packages.sprtvja recoveredValue45 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue42), (com.spire.presentation.packages.sprszca)(recoveredValue44), (com.spire.presentation.packages.sprzyja)(recoveredValue37));
               return (com.spire.presentation.packages.sprtvja)(recoveredValue45);
            }
         }
      } else {
         if (recoveredValue0 == null) {
            return (com.spire.presentation.packages.sprtvja)(null);
         } else {
            java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprzyja)(recoveredValue0)).spr_u2447_();
            if (recoveredValue46 == null) {
               return (com.spire.presentation.packages.sprtvja)(null);
            } else {
               java.lang.String recoveredValue47 = ((com.spire.presentation.packages.sprzyja)(recoveredValue0)).spr_u2447_();
               int recoveredValue48 = ((java.lang.String)(recoveredValue47)).length();
               if (!(recoveredValue48 != 0)) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               }
               java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprzyja)(recoveredValue0)).spr_u2447_();
               byte[] recoveredValue50 = com.spire.presentation.packages.spryvja.spr_u2018__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue49));
               byte[] recoveredValue51 = recoveredValue50;
               com.spire.presentation.packages.sprszca recoveredValue52 = com.spire.presentation.packages.spryvja.spr_u201D_;
               com.spire.presentation.packages.sprtvja recoveredValue53 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue50), (com.spire.presentation.packages.sprszca)(recoveredValue52), (com.spire.presentation.packages.sprzyja)((com.spire.presentation.packages.sprzyja)(recoveredValue0)));
               return (com.spire.presentation.packages.sprtvja)(recoveredValue53);
            }
         }
      }
   }

   public static com.spire.presentation.packages.sprtvja spr_u2502__u2449__uFEFF__u2014_(java.lang.String arg0) throws java.lang.ClassNotFoundException, javax.xml.parsers.ParserConfigurationException, org.xml.sax.SAXException, java.io.IOException {
      byte[] recoveredValue0 = com.spire.presentation.packages.spryvja.spr_u2018__u244A__uFEFF__u2014_((java.lang.String)(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 != null)) {
         return (com.spire.presentation.packages.sprtvja)(null);
      }
      java.lang.Object recoveredValue2 = null;
      java.io.ByteArrayInputStream recoveredValue4 = new java.io.ByteArrayInputStream((byte[])(recoveredValue1));
      java.io.ByteArrayInputStream recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = com.spire.presentation.packages.spryvja.spr_u203C_;
      if ((recoveredValue6 ? 1 : 0) == 0) {
         java.lang.Object recoveredValue7 = (java.lang.Object)((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.sprzyja recoveredValue24;
         tryExitrecoveredValue8: {
   try {
            com.spire.presentation.packages.sprzyja recoveredValue9 = com.spire.presentation.packages.sprsaka.spr_u00A7__u244A__uFEFF__u2014_((java.io.InputStream)(recoveredValue5));
            com.spire.presentation.packages.sprzyja recoveredValue10 = recoveredValue9;
            recoveredValue7 = (java.lang.Object)(recoveredValue10);
            recoveredValue24 = (com.spire.presentation.packages.sprzyja)(recoveredValue10);
            break tryExitrecoveredValue8;
         } catch (javax.xml.parsers.ParserConfigurationException recoveredValue12) {
            java.lang.Object recoveredValue13 = recoveredValue7;
            ((javax.xml.parsers.ParserConfigurationException)(recoveredValue12)).printStackTrace();
            if (!(recoveredValue13 != null)) {
               return (com.spire.presentation.packages.sprtvja)(null);
            }
            ((com.spire.presentation.packages.sprzyja)(recoveredValue13)).spr_u2247__u2023__uFEFF__u2014_((java.lang.String)(arg0));
            com.spire.presentation.packages.sprszca recoveredValue14 = com.spire.presentation.packages.spryvja.spr_u201D_;
            com.spire.presentation.packages.sprtvja recoveredValue15 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue1), (com.spire.presentation.packages.sprszca)(recoveredValue14), (com.spire.presentation.packages.sprzyja)((com.spire.presentation.packages.sprzyja)(recoveredValue13)));
            return (com.spire.presentation.packages.sprtvja)(recoveredValue15);
         } catch (org.xml.sax.SAXException recoveredValue16) {
            java.lang.Object recoveredValue17 = recoveredValue7;
            ((org.xml.sax.SAXException)(recoveredValue16)).printStackTrace();
            if (!(recoveredValue17 != null)) {
               return (com.spire.presentation.packages.sprtvja)(null);
            }
            ((com.spire.presentation.packages.sprzyja)(recoveredValue17)).spr_u2247__u2023__uFEFF__u2014_((java.lang.String)(arg0));
            com.spire.presentation.packages.sprszca recoveredValue18 = com.spire.presentation.packages.spryvja.spr_u201D_;
            com.spire.presentation.packages.sprtvja recoveredValue19 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue1), (com.spire.presentation.packages.sprszca)(recoveredValue18), (com.spire.presentation.packages.sprzyja)((com.spire.presentation.packages.sprzyja)(recoveredValue17)));
            return (com.spire.presentation.packages.sprtvja)(recoveredValue19);
         } catch (java.io.IOException recoveredValue20) {
            java.lang.Object recoveredValue21 = recoveredValue7;
            ((java.io.IOException)(recoveredValue20)).printStackTrace();
            if (!(recoveredValue21 != null)) {
               return (com.spire.presentation.packages.sprtvja)(null);
            }
            ((com.spire.presentation.packages.sprzyja)(recoveredValue21)).spr_u2247__u2023__uFEFF__u2014_((java.lang.String)(arg0));
            com.spire.presentation.packages.sprszca recoveredValue22 = com.spire.presentation.packages.spryvja.spr_u201D_;
            com.spire.presentation.packages.sprtvja recoveredValue23 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue1), (com.spire.presentation.packages.sprszca)(recoveredValue22), (com.spire.presentation.packages.sprzyja)((com.spire.presentation.packages.sprzyja)(recoveredValue21)));
            return (com.spire.presentation.packages.sprtvja)(recoveredValue23);
         }
         }
         if (!(recoveredValue24 != null)) {
            return (com.spire.presentation.packages.sprtvja)(null);
         }
         ((com.spire.presentation.packages.sprzyja)(recoveredValue24)).spr_u2247__u2023__uFEFF__u2014_((java.lang.String)(arg0));
         com.spire.presentation.packages.sprszca recoveredValue25 = com.spire.presentation.packages.spryvja.spr_u201D_;
         com.spire.presentation.packages.sprtvja recoveredValue26 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue1), (com.spire.presentation.packages.sprszca)(recoveredValue25), (com.spire.presentation.packages.sprzyja)(recoveredValue24));
         return (com.spire.presentation.packages.sprtvja)(recoveredValue26);
      } else {
         if (!(recoveredValue2 != null)) {
            return (com.spire.presentation.packages.sprtvja)(null);
         }
         ((com.spire.presentation.packages.sprzyja)(recoveredValue2)).spr_u2247__u2023__uFEFF__u2014_((java.lang.String)(arg0));
         com.spire.presentation.packages.sprszca recoveredValue27 = com.spire.presentation.packages.spryvja.spr_u201D_;
         com.spire.presentation.packages.sprtvja recoveredValue28 = com.spire.presentation.packages.spryvja.spr_u2583__u2449__uFEFF__u2014_((byte[])(recoveredValue1), (com.spire.presentation.packages.sprszca)(recoveredValue27), (com.spire.presentation.packages.sprzyja)((com.spire.presentation.packages.sprzyja)(recoveredValue2)));
         return (com.spire.presentation.packages.sprtvja)(recoveredValue28);
      }
   }

   private static byte[] spr_u2018__u244A__uFEFF__u2014_(String arg0) {
      byte[] var1 = sprpkja.spr_u2550__u2444__uFEFF__u2014_(arg0);
      byte[] var10000 = new byte[15];
      boolean var10002 = true;
      byte[] var2 = var10000;
      System.arraycopy(var1, 0, var2, 0, var2.length);
      int var3;
      var10000 = new byte[(var2[(var3 = (var2[0] & 255) % 13) + 1] & 255 & 255) << 8 | var2[var3 + 2] & 255 & 255];
      var10002 = true;
      byte[] var5 = var10000;
      System.arraycopy(var1, 15, var5, 0, var5.length);
      var3 = var2.length + var5.length;
      var10000 = new byte[var1.length - var3];
      var10002 = true;
      byte[] var6 = var10000;
      System.arraycopy(var1, var3, var6, 0, var6.length);

      try {
         PublicKey var7 = sprgdka.spr_u2157_();
         Signature var8 = Signature.getInstance(sprjcz.spr_u2156__u201C_("\\>NGx\u001f{\u001e]%N"));
         var8.initVerify(var7);
         var8.update(var6);
         if (!var8.verify(var5)) {
            return null;
         } else {
            byte[] var10001 = new byte[var6[0]];
            boolean var10003 = true;
            byte[] var10 = var10001;
            System.arraycopy(var6, 1, var10, 0, var10.length);
            var10000 = new byte[var6.length - 1 - var10.length];
            var10002 = true;
            byte[] var12 = var10000;
            System.arraycopy(var6, 1 + var10.length, var12, 0, var12.length);
            Object var13 = null;
            Cipher var14 = Cipher.getInstance(sprgho.spr_u2156__u201C_("-Q:;*V*;9_*G\\D\bp\r}\u0007s"));
            SecretKey var15 = sprgdka.spr_u2476__u244A__uFEFF__u2014_();
            IvParameterSpec var16 = new IvParameterSpec(var10);
            var14.init(2, var15, var16);
            byte[] var26 = var14.doFinal(var12);
            return var26;
         }
      } catch (InvalidKeyException var17) {
         throw new sprfcka(var17);
      } catch (NoSuchAlgorithmException var18) {
         throw new sprfcka(var18);
      } catch (InvalidKeySpecException var19) {
         throw new sprfcka(var19);
      } catch (SignatureException var20) {
         throw new sprfcka(var20);
      } catch (NoSuchPaddingException var21) {
         throw new sprfcka(var21);
      } catch (InvalidAlgorithmParameterException var22) {
         throw new sprfcka(var22);
      } catch (IllegalBlockSizeException var23) {
         throw new sprfcka(var23);
      } catch (BadPaddingException var24) {
         throw new sprfcka(var24);
      }
   }

   private static sprtvja spr_u2583__u2449__uFEFF__u2014_(byte[] arg0, sprszca arg1, sprzyja arg2) throws ClassNotFoundException, ParserConfigurationException, SAXException, IOException {
      sprtvja var3 = null;
      ByteArrayInputStream var4 = new ByteArrayInputStream(arg0);
      if (spr_u203C_) {
         if (Class.forName((new StringBuilder()).insert(0, sprgho.spr_u2156__u201C_("G\u0019}\u001bqGX\u0000w\fz\u001aqGB")).append(arg2.spr_u201D_().replace('.', '_')).append(sprjcz.spr_u2156__u201C_("XC\u001fl\u0013a\u0005j?a\u0010`")).toString()) == null) {
            Class var6 = sprtvja.class;
         }
      } else {
         var3 = sprsaka.spr_u252E__u2449__uFEFF__u2014_(var4);
      }

      if (var3 != null) {
         ((sprvzja)var3).spr_u2247__u2023__uFEFF__u2014_(arg2.spr_u2447_());
         return ((sprvzja)var3).spr_u215D__u2447__uFEFF__u2014_();
      } else {
         return null;
      }
   }

   private static byte[] spr_u00A7__u2449__uFEFF__u2014_(java.lang.String arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprpkja.spr_u2550__u2444__uFEFF__u2014_((java.lang.String)(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[15];
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = recoveredValue3.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue3), (int)(0), (int)(recoveredValue4));
      byte recoveredValue5 = recoveredValue3[0];
      int recoveredValue6 = (recoveredValue5 & 255);
      int recoveredValue7 = (recoveredValue6 % 13);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (recoveredValue7 + 1);
      byte recoveredValue10 = recoveredValue3[recoveredValue9];
      int recoveredValue11 = (recoveredValue10 & 255);
      int recoveredValue12 = (recoveredValue11 & 255);
      int recoveredValue13 = (recoveredValue12 << 8);
      int recoveredValue14 = (recoveredValue8 + 2);
      byte recoveredValue15 = recoveredValue3[recoveredValue14];
      int recoveredValue16 = (recoveredValue15 & 255);
      int recoveredValue17 = (recoveredValue16 & 255);
      int recoveredValue18 = (recoveredValue13 | recoveredValue17);
      byte[] recoveredValue19 = new byte[recoveredValue18];
      byte[] recoveredValue20 = recoveredValue19;
      int recoveredValue21 = recoveredValue20.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(15), (java.lang.Object)(recoveredValue20), (int)(0), (int)(recoveredValue21));
      int recoveredValue22 = recoveredValue3.length;
      int recoveredValue23 = recoveredValue20.length;
      int recoveredValue24 = (recoveredValue22 + recoveredValue23);
      int recoveredValue25 = recoveredValue24;
      int recoveredValue26 = recoveredValue1.length;
      int recoveredValue27 = (recoveredValue26 - recoveredValue25);
      byte[] recoveredValue28 = new byte[recoveredValue27];
      byte[] recoveredValue29 = recoveredValue28;
      int recoveredValue30 = recoveredValue29.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(recoveredValue25), (java.lang.Object)(recoveredValue29), (int)(0), (int)(recoveredValue30));
      try {
         java.security.PublicKey recoveredValue31 = com.spire.presentation.packages.sprgdka.spr_u2030__u2449__uFEFF__u2014_();
         java.security.PublicKey recoveredValue32 = recoveredValue31;
         java.lang.String recoveredValue33 = "\\>NGx\u001f{\u001e]%N";
         java.lang.String recoveredValue34 = com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
         java.security.Signature recoveredValue35 = java.security.Signature.getInstance((java.lang.String)(recoveredValue34));
         java.security.Signature recoveredValue36 = recoveredValue35;
         ((java.security.Signature)(recoveredValue36)).initVerify((java.security.PublicKey)(recoveredValue32));
         ((java.security.Signature)(recoveredValue36)).update((byte[])(recoveredValue29));
         boolean recoveredValue37 = ((java.security.Signature)(recoveredValue36)).verify((byte[])(recoveredValue20));
         if (!((recoveredValue37 ? 1 : 0) != 0)) {
            return (byte[])(null);
         }
         byte recoveredValue38 = recoveredValue29[0];
         byte[] recoveredValue39 = new byte[recoveredValue38];
         byte[] recoveredValue40 = recoveredValue39;
         int recoveredValue41 = recoveredValue40.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue29), (int)(1), (java.lang.Object)(recoveredValue40), (int)(0), (int)(recoveredValue41));
         int recoveredValue42 = recoveredValue29.length;
         int recoveredValue43 = (recoveredValue42 - 1);
         int recoveredValue44 = recoveredValue40.length;
         int recoveredValue45 = (recoveredValue43 - recoveredValue44);
         byte[] recoveredValue46 = new byte[recoveredValue45];
         byte[] recoveredValue47 = recoveredValue46;
         int recoveredValue48 = recoveredValue40.length;
         int recoveredValue49 = (1 + recoveredValue48);
         int recoveredValue50 = recoveredValue47.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue29), (int)(recoveredValue49), (java.lang.Object)(recoveredValue47), (int)(0), (int)(recoveredValue50));
         java.lang.Object recoveredValue51 = null;
         java.lang.String recoveredValue52 = "-Q:;*V*;9_*G\\D\bp\r}\u0007s";
         java.lang.String recoveredValue53 = com.spire.presentation.packages.sprgho.spr_u2156__u201C_((java.lang.String)(recoveredValue52));
         javax.crypto.Cipher recoveredValue54 = javax.crypto.Cipher.getInstance((java.lang.String)(recoveredValue53));
         javax.crypto.Cipher recoveredValue55 = recoveredValue54;
         javax.crypto.SecretKey recoveredValue56 = com.spire.presentation.packages.sprgdka.spr_u2476__u244A__uFEFF__u2014_();
         javax.crypto.SecretKey recoveredValue57 = recoveredValue56;
         javax.crypto.spec.IvParameterSpec recoveredValue59 = new javax.crypto.spec.IvParameterSpec((byte[])(recoveredValue40));
         javax.crypto.spec.IvParameterSpec recoveredValue60 = recoveredValue59;
         ((javax.crypto.Cipher)(recoveredValue55)).init((int)(2), (java.security.Key)(recoveredValue57), (java.security.spec.AlgorithmParameterSpec)(recoveredValue60));
         byte[] recoveredValue61 = ((javax.crypto.Cipher)(recoveredValue55)).doFinal((byte[])(recoveredValue47));
         byte[] recoveredValue62 = recoveredValue61;
         return (byte[])(recoveredValue62);
      } catch (java.security.InvalidKeyException recoveredValue63) {
         com.spire.presentation.packages.sprfcka recoveredValue65 = new com.spire.presentation.packages.sprfcka((java.lang.Throwable)(recoveredValue63));
         throw recoveredValue65;
      } catch (java.security.NoSuchAlgorithmException recoveredValue66) {
         com.spire.presentation.packages.sprfcka recoveredValue68 = new com.spire.presentation.packages.sprfcka((java.lang.Throwable)(recoveredValue66));
         throw recoveredValue68;
      } catch (java.security.spec.InvalidKeySpecException recoveredValue69) {
         com.spire.presentation.packages.sprfcka recoveredValue71 = new com.spire.presentation.packages.sprfcka((java.lang.Throwable)(recoveredValue69));
         throw recoveredValue71;
      } catch (java.security.SignatureException recoveredValue72) {
         com.spire.presentation.packages.sprfcka recoveredValue74 = new com.spire.presentation.packages.sprfcka((java.lang.Throwable)(recoveredValue72));
         throw recoveredValue74;
      } catch (javax.crypto.NoSuchPaddingException recoveredValue75) {
         com.spire.presentation.packages.sprfcka recoveredValue77 = new com.spire.presentation.packages.sprfcka((java.lang.Throwable)(recoveredValue75));
         throw recoveredValue77;
      } catch (java.security.InvalidAlgorithmParameterException recoveredValue78) {
         com.spire.presentation.packages.sprfcka recoveredValue80 = new com.spire.presentation.packages.sprfcka((java.lang.Throwable)(recoveredValue78));
         throw recoveredValue80;
      } catch (javax.crypto.IllegalBlockSizeException recoveredValue81) {
         com.spire.presentation.packages.sprfcka recoveredValue83 = new com.spire.presentation.packages.sprfcka((java.lang.Throwable)(recoveredValue81));
         throw recoveredValue83;
      } catch (javax.crypto.BadPaddingException recoveredValue84) {
         com.spire.presentation.packages.sprfcka recoveredValue86 = new com.spire.presentation.packages.sprfcka((java.lang.Throwable)(recoveredValue84));
         throw recoveredValue86;
      }
   }
}
