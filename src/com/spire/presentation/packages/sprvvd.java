package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.X509CertSelector;

public class sprvvd {
   public X509CertSelector spr_u257A__u21A1_/* $VF was: spr╺↡ */(sprntd sprntd) {
      return this.spr_u2553__u21A0_/* $VF was: spr╓↠ */(sprntd.spr_u2022_/* $VF was: spr• */(), sprntd.spr_u00AC_/* $VF was: spr¬ */(), sprntd.spr_u2509__u21A0_/* $VF was: spr┉↠ */());
   }

   public X509CertSelector spr_u2553__u21A0_/* $VF was: spr╓↠ */(spruhe spruhe, BigInteger biginteger, byte[] abyte) {
      X509CertSelector x509certselector = new X509CertSelector();
      BigInteger biginteger1;
      if (spruhe != null) {
         try {
            x509certselector.setIssuer(spruhe.spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception1) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001fk\u0013f\u0014*\u0005eQi\u001ed\u0007o\u0003~Qc\u0002y\u0004o\u00030Q"))
                  .append(ioexception1.getMessage())
                  .toString()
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
            x509certselector.setSubjectKeyIdentifier(new sprlqe(abyte).spr_u2018_/* $VF was: spr‘ */());
            return x509certselector;
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprksz.spr_u2156__u201C_/* $VF was: spr⅖“ */("NpZ|W{\u001bjT>XqUh^lO>RmHk^l\u0001>"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         return x509certselector;
      }
   }
}
