package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.util.HashMap;
import java.util.Map;

public class sprvyi extends sprcej implements sprdl, sprhl {
   private final byte[] spr_u201D_;
   private final Map<String, byte[]> spr_u2031_;

   @Override
   public void engineDeleteEntry(String s) throws KeyStoreException {
      throw new KeyStoreException(
         sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\r5\u00055\u001d5I?\u00195\u001b1\u001d9\u0006>I>\u0006$I#\u001c \u0019?\u001b$\f4I9\u0007p\u001a8\b\"\f4I=\u00064\f"
         )
      );
   }

   @Override
   public void engineSetCertificateEntry(String s, Certificate certificate) throws KeyStoreException {
      throw new KeyStoreException(
         sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\n:\r\u007f\u0016/\u001c-\u0018+\u00100\u0017\u007f\u00170\r\u007f\n*\t/\u0016-\r:\u001d\u007f\u00101Y,\u0011>\u000b:\u001d\u007f\u00140\u001d:"
         )
      );
   }

   @Override
   public void engineSetKeyEntry(String s, Key key, char[] achar, Certificate[] acertificate) throws KeyStoreException {
      throw new KeyStoreException(
         sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\f$I?\u00195\u001b1\u001d9\u0006>I>\u0006$I#\u001c \u0019?\u001b$\f4I9\u0007p\u001a8\b\"\f4I=\u00064\f")
      );
   }

   public sprvyi(sprrr sprrr) {
      super(sprrr);

      try {
         byte[] abyte = new byte[32];
         boolean flag = true;
         this.spr_u201D_ = abyte;
         sprrr.spr_u2538__u2013_/* $VF was: spr┸– */(sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b<\u00198\n5\u000b")).nextBytes(this.spr_u201D_);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\b>N$I3\u001b5\b$\fp\u001b1\u00074\u0006=I}I"))
               .append(generalsecurityexception.toString())
               .toString()
         );
      }

      this.spr_u2031_ = new HashMap<>();
   }

   @Override
   public void engineSetKeyEntry(String s, byte[] abyte, Certificate[] acertificate) throws KeyStoreException {
      throw new KeyStoreException(
         sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\n:\r\u007f\u0016/\u001c-\u0018+\u00100\u0017\u007f\u00170\r\u007f\n*\t/\u0016-\r:\u001d\u007f\u00101Y,\u0011>\u000b:\u001d\u007f\u00140\u001d:"
         )
      );
   }

   @Override
   public Key engineGetKey(String s, char[] achar) throws NoSuchAlgorithmException, UnrecoverableKeyException {
      byte[] abyte;
      try {
         abyte = this.spr_u2579__u233C_/* $VF was: spr╹⌼ */(s, achar);
      } catch (InvalidKeyException invalidkeyexception) {
         throw new UnrecoverableKeyException(
            new StringBuilder()
               .insert(0, sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c>\b2\u00055I$\u0006p\u001b5\n?\u001f5\u001bp\u00025\u0010pA"))
               .append(s)
               .append(sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */("vC\u007f"))
               .append(invalidkeyexception.getMessage())
               .toString()
         );
      }

      if (this.spr_u2031_.containsKey(s) && !sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u2031_.get(s), abyte)) {
         throw new UnrecoverableKeyException(
            new StringBuilder()
               .insert(0, sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c>\b2\u00055I$\u0006p\u001b5\n?\u001f5\u001bp\u00025\u0010pA"))
               .append(s)
               .append(")")
               .toString()
         );
      }

      Key key;
      if ((key = super.engineGetKey(s, achar)) != null && !this.spr_u2031_.containsKey(s)) {
         this.spr_u2031_.put(s, abyte);
      }

      return key;
   }

   private byte[] spr_u2579__u233C_(java.lang.String arg0, char[] arg1) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
      if (arg1 == null) {
         byte[] recoveredValue0 = this.spr_u201D_;
         byte[] recoveredValue1 = com.spire.presentation.packages.sprkoe.spr_u2026__u2021_((java.lang.String)(arg0));
         byte[] recoveredValue2 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue0), (byte[])(recoveredValue1));
         byte[] recoveredValue3 = recoveredValue2;
         byte[] recoveredValue4 = this.spr_u201D_;
         byte[] recoveredValue5 = com.spire.presentation.packages.sprlxk.spr_u2102__uFE3B_((byte[])(recoveredValue2), (byte[])(recoveredValue4), (int)(16384), (int)(8), (int)(1), (int)(32));
         return (byte[])(recoveredValue5);
      } else {
         byte[] recoveredValue6 = com.spire.presentation.packages.sprkoe.spr_u25A8__u201D_((char[])(arg1));
         byte[] recoveredValue7 = com.spire.presentation.packages.sprkoe.spr_u2026__u2021_((java.lang.String)(arg0));
         byte[] recoveredValue8 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue6), (byte[])(recoveredValue7));
         byte[] recoveredValue9 = recoveredValue8;
         byte[] recoveredValue10 = this.spr_u201D_;
         byte[] recoveredValue11 = com.spire.presentation.packages.sprlxk.spr_u2102__uFE3B_((byte[])(recoveredValue8), (byte[])(recoveredValue10), (int)(16384), (int)(8), (int)(1), (int)(32));
         return (byte[])(recoveredValue11);
      }
   }
}
