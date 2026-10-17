package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprrhb extends sprgxa {
   private SecureRandom spr_u203C_;
   private SecretKey spr_u201D_;
   private sprlxa spr_u2031_ = new sprlxa(new sprkvd());

   public sprrhb spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u203C_ = securerandom;
      return this;
   }

   public sprrhb(SecretKey secretkey) {
      super(spr_u2554__u203B_/* $VF was: spr╔※ */(secretkey));
      this.spr_u201D_ = secretkey;
   }

   public sprrhb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprlxa(new sprrwd(s));
      return this;
   }

   public sprrhb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprlxa(new spritd(provider));
      return this;
   }

   @Override
   public byte[] spr_u251B_/* $VF was: spr┛ */(spreya spreya) throws sprmfb {
      Key key = sprmdb.spr_u2503__u2042_/* $VF was: spr┃⁂ */(spreya);
      Cipher cipher = this.spr_u2031_.spr_u2524__u203B_/* $VF was: spr┤※ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */());

      try {
         cipher.init(3, this.spr_u201D_, this.spr_u203C_);
         return cipher.wrap(key);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprmfb(
            new StringBuilder()
               .insert(0, sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rW\u0000X\u0001BNA\u001cW\u001e\u0016\u0005S\u0017\fN"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   private static com.spire.presentation.packages.sprije spr_u2554__u203B_(javax.crypto.SecretKey arg0) {
      java.lang.String recoveredValue0 = ((javax.crypto.SecretKey)(arg0)).getAlgorithm();
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "DES";
      boolean recoveredValue3 = ((java.lang.String)(recoveredValue0)).startsWith((java.lang.String)(recoveredValue2));
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprije recoveredValue9 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)(("1.2.840.113549.1.9.16.3.6"))))), (com.spire.presentation.packages.spra)((com.spire.presentation.packages.sprume.spr_u201D_)));
         return (com.spire.presentation.packages.sprije)(recoveredValue9);
      }
      java.lang.String recoveredValue10 = "RC2";
      boolean recoveredValue11 = ((java.lang.String)(recoveredValue1)).startsWith((java.lang.String)(recoveredValue10));
      if (!((recoveredValue11 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprije recoveredValue19 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((com.spire.presentation.packages.sprrnr.spr_u2156__u201C_((java.lang.String)(("t\u0000w\u0000}\u001au\u0000t\u001fv\u001bq\u0017k\u001fk\u0017k\u001fs\u0000v\u0000r")))))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprooe((long)(58L)))));
         return (com.spire.presentation.packages.sprije)(recoveredValue19);
      }
      java.lang.String recoveredValue20 = "/s=";
      java.lang.String recoveredValue21 = com.spire.presentation.packages.sprdtr.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
      boolean recoveredValue22 = ((java.lang.String)(recoveredValue1)).startsWith((java.lang.String)(recoveredValue21));
      if (!((recoveredValue22 ? 1 : 0) == 0)) {
         byte[] recoveredValue23 = ((javax.crypto.SecretKey)(arg0)).getEncoded();
         int recoveredValue24 = recoveredValue23.length;
         int recoveredValue25 = (recoveredValue24 * 8);
         int recoveredValue26 = recoveredValue25;
         if (recoveredValue25 != 128) {
            if (recoveredValue26 != 192) {
               if (recoveredValue26 != 256) {
                  java.lang.IllegalArgumentException recoveredValue30 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrnr.spr_u2156__u201C_((java.lang.String)(("G)B I$BeE W6G?KeG+\u000e\u0004k\u0016"))))));
                  throw recoveredValue30;
               } else {
                  com.spire.presentation.packages.sprtzd recoveredValue31 = com.spire.presentation.packages.sprdg.spr_u2018_;
                  com.spire.presentation.packages.sprtzd recoveredValue32 = recoveredValue31;
                  com.spire.presentation.packages.sprije recoveredValue34 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)(recoveredValue32));
                  return (com.spire.presentation.packages.sprije)(recoveredValue34);
               }
            } else {
               com.spire.presentation.packages.sprtzd recoveredValue35 = com.spire.presentation.packages.sprdg.spr_u201D_;
               com.spire.presentation.packages.sprtzd recoveredValue36 = recoveredValue35;
               com.spire.presentation.packages.sprije recoveredValue38 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)(recoveredValue36));
               return (com.spire.presentation.packages.sprije)(recoveredValue38);
            }
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue39 = com.spire.presentation.packages.sprdg.spr_u224B_;
            com.spire.presentation.packages.sprtzd recoveredValue40 = recoveredValue39;
            com.spire.presentation.packages.sprije recoveredValue42 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)(recoveredValue40));
            return (com.spire.presentation.packages.sprije)(recoveredValue42);
         }
      }
      java.lang.String recoveredValue43 = "e+s*";
      java.lang.String recoveredValue44 = com.spire.presentation.packages.sprdtr.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
      boolean recoveredValue45 = ((java.lang.String)(recoveredValue1)).startsWith((java.lang.String)(recoveredValue44));
      if (!((recoveredValue45 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprije recoveredValue48 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprdn.spr_u2026_)));
         return (com.spire.presentation.packages.sprije)(recoveredValue48);
      }
      java.lang.String recoveredValue49 = "m$C B)G$";
      java.lang.String recoveredValue50 = com.spire.presentation.packages.sprrnr.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
      boolean recoveredValue51 = ((java.lang.String)(recoveredValue1)).startsWith((java.lang.String)(recoveredValue50));
      if (!((recoveredValue51 ? 1 : 0) == 0)) {
         byte[] recoveredValue52 = ((javax.crypto.SecretKey)(arg0)).getEncoded();
         int recoveredValue53 = recoveredValue52.length;
         int recoveredValue54 = (recoveredValue53 * 8);
         int recoveredValue55 = recoveredValue54;
         if (recoveredValue54 != 128) {
            if (recoveredValue55 != 192) {
               if (recoveredValue55 != 256) {
                  java.lang.IllegalArgumentException recoveredValue59 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdtr.spr_u2156__u201C_((java.lang.String)(("\u0007Z\u0002S\tW\u0002\u0016\u0005S\u0017E\u0007L\u000b\u0016\u0007XNu\u000f[\u000bZ\u0002_\u000f"))))));
                  throw recoveredValue59;
               } else {
                  com.spire.presentation.packages.sprtzd recoveredValue60 = com.spire.presentation.packages.sprae.spr_u2018_;
                  com.spire.presentation.packages.sprtzd recoveredValue61 = recoveredValue60;
                  com.spire.presentation.packages.sprije recoveredValue63 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)(recoveredValue61));
                  return (com.spire.presentation.packages.sprije)(recoveredValue63);
               }
            } else {
               com.spire.presentation.packages.sprtzd recoveredValue64 = com.spire.presentation.packages.sprae.spr_u2020_;
               com.spire.presentation.packages.sprtzd recoveredValue65 = recoveredValue64;
               com.spire.presentation.packages.sprije recoveredValue67 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)(recoveredValue65));
               return (com.spire.presentation.packages.sprije)(recoveredValue67);
            }
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue68 = com.spire.presentation.packages.sprae.spr_u2031_;
            com.spire.presentation.packages.sprtzd recoveredValue69 = recoveredValue68;
            com.spire.presentation.packages.sprije recoveredValue71 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)(recoveredValue69));
            return (com.spire.presentation.packages.sprije)(recoveredValue71);
         }
      }
      java.lang.IllegalArgumentException recoveredValue75 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrnr.spr_u2156__u201C_((java.lang.String)(("0@.@*Y+\u000e$B\"A7G1F("))))));
      throw recoveredValue75;
   }
}
