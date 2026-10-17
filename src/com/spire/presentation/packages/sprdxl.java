package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.X509CertSelector;

public class sprdxl {
   public X509CertSelector spr_u2589__u246B_/* $VF was: spr▉⑫ */(sprnbm sprnbm, BigInteger biginteger, byte[] abyte) {
      X509CertSelector x509certselector = new X509CertSelector();
      BigInteger biginteger1;
      if (sprnbm != null) {
         try {
            x509certselector.setIssuer(sprnbm.spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception1) {
            throw sprvhf.spr_u250C__u222C_/* $VF was: spr┌∬ */(
               new StringBuilder()
                  .insert(0, sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("dsp\u007f}x1i~=rr\u007fktoe=xnbhto+="))
                  .append(ioexception1.getMessage())
                  .toString(),
               ioexception1
            );
         }

         biginteger1 = biginteger;
      } else {
         biginteger1 = biginteger;
      }

      if (biginteger1 != null) {
         x509certselector.setSerialNumber(biginteger);
      }

      if (abyte != null) {
         try {
            x509certselector.setSubjectKeyIdentifier(new sprfvg(abyte).spr_u2018_/* $VF was: spr‘ */());
            return x509certselector;
         } catch (IOException ioexception) {
            throw sprvhf.spr_u250C__u222C_/* $VF was: spr┌∬ */(
               new StringBuilder()
                  .insert(
                     0,
                     sprzzz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u001b1\u000f=\u0002:N+\u0001\u007f\r0\u0000)\u000b-\u001a\u007f\u001d*\f5\u000b<\u001a\u0014\u000b&';\u000b1\u001a6\b6\u000b-T\u007f"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      } else {
         return x509certselector;
      }
   }

   public X509CertSelector spr_uFEFF__u2014__u246B_/* $VF was: spr﻿—⑫ */(sprcyl sprcyl) {
      return this.spr_u2589__u246B_/* $VF was: spr▉⑫ */(sprcyl.spr_u2022_/* $VF was: spr• */(), sprcyl.spr_u00AC_/* $VF was: spr¬ */(), sprcyl.spr_u2509__u21A0_/* $VF was: spr┉↠ */());
   }
}
