package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;

public class sprjkc {
   public static sprhgb spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprab) {
         sprab sprab;
         sprlpb sprlpb;
         if ((sprlpb = (sprab = (sprab)privatekey).spr_u25D1_/* $VF was: spr◑ */()) == null) {
            sprlpb = sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         }

         return new spreed(
            sprab.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */(),
            new sprqid(
               sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */(),
               sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprlpb.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
               sprlpb.spr_u222E__u2031_/* $VF was: spr∮‱ */()
            )
         );
      } else {
         if (privatekey instanceof ECPrivateKey) {
            ECPrivateKey ecprivatekey;
            sprlpb sprlpbx = sprijc.spr_u252B__u2022_/* $VF was: spr┫• */((ecprivatekey = (ECPrivateKey)privatekey).getParams(), false);
            return new spreed(
               ecprivatekey.getS(),
               new sprqid(
                  sprlpbx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                  sprlpbx.spr_u2584__u2020_/* $VF was: spr▄† */(),
                  sprlpbx.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                  sprlpbx.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
                  sprlpbx.spr_u222E__u2031_/* $VF was: spr∮‱ */()
               )
            );
         }

         try {
            byte[] abyte;
            if ((abyte = privatekey.getEncoded()) == null) {
               throw new InvalidKeyException(sprfmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("W@\u0019JWLVKPA^\u000f_@K\u000f|l\u0019_KFONMJ\u0019D\\V"));
            }

            PrivateKey privatekey1;
            if ((privatekey1 = sprbrb.spr_u2018__u2046_/* $VF was: spr‘⁆ */(sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte))) instanceof ECPrivateKey) {
               return spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey1);
            }
         } catch (Exception exception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\rx\u0002y\u00186\u0005r\tx\u0018\u007f\noLS/6\u001cd\u0005`\rb\t6\u0007s\u0015,L"))
                  .append(exception.toString())
                  .toString()
            );
         }

         throw new InvalidKeyException(sprfmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZNW\bM\u000fPK\\AMF_V\u0019jz\u000fI]PYX[\\\u000fRJ@\u0001"));
      }
   }

   public static int[] spr_u3181__u2031_/* $VF was: sprㆁ‱ */(int[] aint) {
      int[] aint2 = new int[3];
      boolean flag = true;
      int[] aint1 = aint2;
      if (aint.length == 1) {
         aint1[0] = aint[0];
         return aint1;
      }

      if (aint.length != 3) {
         throw new IllegalArgumentException(
            sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Y\u0002z\u001568d\u0005x\u0003{\u0005w\u0000eLw\u0002rLf\tx\u0018w\u0002y\u0001\u007f\rz\u001f6\u001fc\u001cf\u0003d\u0018s\b"
            )
         );
      }

      if (aint[0] < aint[1] && aint[0] < aint[2]) {
         aint1[0] = aint[0];
         if (aint[1] < aint[2]) {
            aint1[1] = aint[1];
            aint1[2] = aint[2];
            return aint1;
         } else {
            aint1[1] = aint[2];
            aint1[2] = aint[1];
            return aint1;
         }
      } else if (aint[1] < aint[2]) {
         aint1[0] = aint[1];
         if (aint[0] < aint[2]) {
            aint1[1] = aint[0];
            aint1[2] = aint[2];
            return aint1;
         } else {
            aint1[1] = aint[2];
            aint1[2] = aint[0];
            return aint1;
         }
      } else {
         aint1[0] = aint[2];
         if (aint[0] < aint[1]) {
            aint1[1] = aint[0];
            aint1[2] = aint[1];
            return aint1;
         } else {
            aint1[1] = aint[1];
            aint1[2] = aint[0];
            return aint1;
         }
      }
   }

   public static sprtzd spr_u2522__u2022_/* $VF was: spr┢• */(String s) {
      sprtzd sprtzd;
      if ((sprtzd = sprpie.spr_u215B__u2031_/* $VF was: spr⅛‱ */(s)) == null) {
         if ((sprtzd = sprsie.spr_u215B__u2031_/* $VF was: spr⅛‱ */(s)) == null) {
            sprtzd = sprnae.spr_u215B__u2031_/* $VF was: spr⅛‱ */(s);
         }

         if (sprtzd == null) {
            sprtzd = sprcfe.spr_u215B__u2031_/* $VF was: spr⅛‱ */(s);
         }

         if (sprtzd == null) {
            sprtzd = sprste.spr_u215B__u2031_/* $VF was: spr⅛‱ */(s);
         }
      }

      return sprtzd;
   }

   public static sprfpd spr_u2531__u2022_/* $VF was: spr┱• */(sprtzd sprtzd) {
      sprfpd sprfpd;
      if ((sprfpd = sprwkd.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd)) == null) {
         if ((sprfpd = sprpie.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd)) == null) {
            sprfpd = sprsie.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd);
         }

         if (sprfpd == null) {
            sprfpd = sprnae.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd);
         }

         if (sprfpd == null) {
            sprfpd = sprcfe.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd);
         }
      }

      return sprfpd;
   }

   public static String spr_u2530__u2022_/* $VF was: spr┰• */(sprtzd sprtzd) {
      String s;
      if ((s = sprpie.spr_u251A__u2031_/* $VF was: spr┚‱ */(sprtzd)) == null) {
         if ((s = sprsie.spr_u251A__u2031_/* $VF was: spr┚‱ */(sprtzd)) == null) {
            s = sprnae.spr_u251A__u2031_/* $VF was: spr┚‱ */(sprtzd);
         }

         if (s == null) {
            s = sprcfe.spr_u251A__u2031_/* $VF was: spr┚‱ */(sprtzd);
         }

         if (s == null) {
            s = sprste.spr_u251A__u2031_/* $VF was: spr┚‱ */(sprtzd);
         }
      }

      return s;
   }

   public static sprhgb spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprvb) {
         sprvb sprvb;
         sprlpb sprlpb;
         if ((sprlpb = (sprvb = (sprvb)publickey).spr_u25D1_/* $VF was: spr◑ */()) == null) {
            sprlpb = sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
            return new sprwmd(
               ((sprohc)sprvb).spr_u2020__u2030_/* $VF was: spr†‰ */(),
               new sprqid(
                  sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                  sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */(),
                  sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                  sprlpb.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
                  sprlpb.spr_u222E__u2031_/* $VF was: spr∮‱ */()
               )
            );
         } else {
            return new sprwmd(
               sprvb.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
               new sprqid(
                  sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                  sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */(),
                  sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                  sprlpb.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
                  sprlpb.spr_u222E__u2031_/* $VF was: spr∮‱ */()
               )
            );
         }
      } else {
         if (publickey instanceof ECPublicKey) {
            ECPublicKey ecpublickey;
            sprlpb sprlpbx = sprijc.spr_u252B__u2022_/* $VF was: spr┫• */((ecpublickey = (ECPublicKey)publickey).getParams(), false);
            return new sprwmd(
               sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(ecpublickey.getParams(), ecpublickey.getW(), false),
               new sprqid(
                  sprlpbx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                  sprlpbx.spr_u2584__u2020_/* $VF was: spr▄† */(),
                  sprlpbx.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                  sprlpbx.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
                  sprlpbx.spr_u222E__u2031_/* $VF was: spr∮‱ */()
               )
            );
         }

         try {
            byte[] abyte;
            if ((abyte = publickey.getEncoded()) == null) {
               throw new InvalidKeyException(sprfmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("AV\u000f\\AZ@]FWH\u0019IV]\u0019jz\u000fIZ[CPL\u0019D\\V"));
            }

            PublicKey publickey1;
            if ((publickey1 = sprbrb.spr_u322E__u20DE__u2046_/* $VF was: spr㈮⃞⁆ */(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte))) instanceof ECPublicKey) {
               return spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey1);
            }
         } catch (Exception exception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(
                     0, sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fw\u0002x\u0003bL\u007f\bs\u0002b\u0005p\u00156)ULf\u0019t\u0000\u007f\u000f6\u0007s\u0015,L")
                  )
                  .append(exception.toString())
                  .toString()
            );
         }

         throw new InvalidKeyException(sprfmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZNWAV[\u0019F]JW[PI@\u000f|l\u0019_LMUFZ\u000fRJ@\u0001"));
      }
   }
}
