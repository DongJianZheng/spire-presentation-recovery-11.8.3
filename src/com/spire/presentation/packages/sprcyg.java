package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprcyg {
   private sprrr spr_u2031_;

   public KeyFactory spr_u2158_/* $VF was: spr⅘ */(String s) throws GeneralSecurityException, sprtqg {
      return this.spr_u2031_.spr_u2158_/* $VF was: spr⅘ */(s);
   }

   public Cipher spr_u233E__u232B_/* $VF was: spr⌾⌫ */(int i, boolean j) throws sprtqg {
      String s = j ? spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r/\f") : sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0015S\u000bf\"f&p'");
      String s1 = new StringBuilder()
         .insert(0, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(i))
         .append("/")
         .append(s)
         .append(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0000\u0006\u001e\b*\r'\u0007)"))
         .toString();
      return this.spr_u2121_/* $VF was: spr℡ */(s1);
   }

   public MessageDigest spr_u254B__u2326_/* $VF was: spr╋⌦ */(int i) throws GeneralSecurityException, sprtqg {
      String s = this.spr_u2535__u2326_/* $VF was: spr┵⌦ */(i);

      try {
         return this.spr_u2031_.spr_u25A8__u2013_/* $VF was: spr▨– */(s);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         if (i >= 8 && i <= 11) {
            return this.spr_u2031_.spr_u25A8__u2013_/* $VF was: spr▨– */(new StringBuilder().insert(0, "SHA").append(s.substring(4)).toString());
         } else {
            throw nosuchalgorithmexception;
         }
      }
   }

   public sprbg spr_u233C__u00AC_/* $VF was: spr⌼¬ */(boolean i, int j, byte[] abyte) throws sprtqg {
      try {
         SecretKeySpec secretkeyspec = new SecretKeySpec(abyte, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(j));
         Cipher cipher = this.spr_u233E__u232B_/* $VF was: spr⌾⌫ */(j, (boolean)i);
         if (i) {
            byte[] abyte2 = new byte[cipher.getBlockSize()];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            cipher.init(2, secretkeyspec, new IvParameterSpec(abyte1));
         } else {
            cipher.init(2, secretkeyspec);
         }

         return new sprlvg(this, cipher);
      } catch (sprtqg sprtqg) {
         throw sprtqg;
      } catch (Exception exception) {
         throw new sprtqg(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" N\u0006S\u0015B\fY\u000b\u0016\u0006D\u0000W\u0011_\u000bQEU\fF\rS\u0017"), exception);
      }
   }

   public KeyAgreement spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(String s) throws GeneralSecurityException {
      return this.spr_u2031_.spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(s);
   }

   public Cipher spr_u2121_/* $VF was: spr℡ */(String s) throws sprtqg {
      try {
         return this.spr_u2031_.spr_u2121_/* $VF was: spr℡ */(s);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n/\u0007 \u0006:I-\u001b+\b:\fn\n'\u0019&\f<Sn"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public AlgorithmParameters spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(String s) throws NoSuchProviderException, NoSuchAlgorithmException {
      return this.spr_u2031_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
   }

   public KeyPairGenerator spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */(String s) throws GeneralSecurityException {
      return this.spr_u2031_.spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */(s);
   }

   public Cipher spr_u2591__u2326_/* $VF was: spr░⌦ */(int i) throws sprtqg {
      try {
         switch (i) {
            case 7:
            case 8:
            case 9:

               return this.spr_u2031_.spr_u2121_/* $VF was: spr℡ */(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$s6a\u0017W\u0015"));
            case 10:
            default:
               throw new sprtqg(
                  new StringBuilder()
                     .insert(0, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u000b]\u000bY\u0012XEA\u0017W\u0015\u0016\u0004Z\u0002Y\u0017_\u0011^\b\fE"))
                     .append(i)
                     .toString()
               );
            case 11:
            case 12:
            case 13:
               return this.spr_u2031_.spr_u2121_/* $VF was: spr℡ */(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("*/\u0004+\u0005\"\u0000/><\b>"));
         }
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n/\u0007 \u0006:I-\u001b+\b:\fn\n'\u0019&\f<Sn"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprcyg(sprrr sprrr) {
      this.spr_u2031_ = sprrr;
   }

   public Signature spr_u2155__u2326_/* $VF was: spr⅕⌦ */(int i, int j) throws sprtqg {
      String s;
      sprcyg sprcyg;
      switch (i) {
         case 1:
         case 3:

            s = "RSA";
            sprcyg = this;
            break;
         case 2:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 18:
         case 21:
         default:
            throw new sprtqg(
               new StringBuilder()
                  .insert(
                     0,
                     sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0010X\u000eX\nA\u000b\u0016\u0004Z\u0002Y\u0017_\u0011^\b\u0016\u0011W\u0002\u0016\fXEE\fQ\u000bW\u0011C\u0017S_"
                     )
                  )
                  .append(i)
                  .toString()
            );
         case 16:
         case 20:
            s = sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" Z\"W\bW\t");
            sprcyg = this;
            break;
         case 17:
            s = "DSA";
            sprcyg = this;
            break;
         case 19:
            s = spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b*\n:\u000f");
            sprcyg = this;
            break;
         case 22:
            return this.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */("Ed25519");
      }

      return sprcyg.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(
         new StringBuilder().insert(0, sprmxg.spr_u2535__u2326_/* $VF was: spr┵⌦ */(j)).append(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e'\u001d&")).append(s).toString()
      );
   }

   public String spr_u2535__u2326_/* $VF was: spr┵⌦ */(int i) throws sprtqg {
      switch (i) {
         case 1:

            return "MD5";
         case 2:
            return "SHA-1";
         case 3:
            return "RIPEMD160";
         case 4:
         case 7:
         default:
            throw new sprtqg(
               new StringBuilder()
                  .insert(
                     0,
                     sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0010X\u000eX\nA\u000b\u0016\rW\u0016^EW\tQ\nD\fB\r[EB\u0004QE_\u000b\u0016\u0002S\u0011r\fQ\u0000E\u0011x\u0004[\u0000\fE"
                     )
                  )
                  .append(i)
                  .toString()
            );
         case 5:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("(rW");
         case 6:
            return spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a \t,\u001c");
         case 8:
            return "SHA-256";
         case 9:
            return "SHA-384";
         case 10:
            return "SHA-512";
         case 11:
            return "SHA-224";
      }
   }

   public Cipher spr_u2515__u2326_/* $VF was: spr┕⌦ */(int i) throws sprtqg {
      switch (i) {
         case 1:
         case 2:

            return this.spr_u2121_/* $VF was: spr℡ */(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u001d(a,\r+a9\u0005*\u001dX\u001e\b*\r'\u0007)"));
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 18:
         case 21:
         default:
            throw new sprtqg(
               new StringBuilder()
                  .insert(0, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u000b]\u000bY\u0012XEW\u0016O\b[\u0000B\u0017_\u0006\u0016\u0004Z\u0002Y\u0017_\u0011^\b\fE"))
                  .append(i)
                  .toString()
            );
         case 16:
         case 20:
            return this.spr_u2121_/* $VF was: spr℡ */(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\tq\u0004[\u0004ZJs&tJf.u6\u00075W\u0001R\fX\u0002"));
         case 17:
            throw new sprtqg(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\b N:I;\u001a+I\n:\u000fI(\u0006<I+\u0007-\u001b7\u0019:\u0000!\u0007`"));
         case 19:
            throw new sprtqg(
               sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&W\u000b\u0011\u0011\u0016\u0010E\u0000\u0016 u!e$\u0016\u0003Y\u0017\u0016\u0000X\u0006D\u001cF\u0011_\nXK")
            );
         case 22:
            throw new sprtqg(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\b N:I;\u001a+I\u000b-\n:\u000fI(\u0006<I+\u0007-\u001b7\u0019:\u0000!\u0007`"));
      }
   }

   private java.security.Signature spr_u2588__uFEFF__u2014_(java.lang.String arg0) throws com.spire.presentation.packages.sprtqg {
      try {
         com.spire.presentation.packages.sprrr recoveredValue0 = ((com.spire.presentation.packages.sprcyg)(this)).spr_u2031_;
         java.security.Signature recoveredValue1 = ((com.spire.presentation.packages.sprrr)(recoveredValue0)).spr_u2588__uFEFF__u2014_((java.lang.String)(arg0));
         return (java.security.Signature)(recoveredValue1);
      } catch (java.security.GeneralSecurityException recoveredValue2) {
         com.spire.presentation.packages.sprtqg recoveredValue12 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlwy.spr_u2156__u201C_((java.lang.String)(("\u0006W\u000bX\nBEU\u0017S\u0004B\u0000\u0016\u0016_\u0002X\u0004B\u0010D\u0000\fE"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue2)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue2));
         throw recoveredValue12;
      }
   }
}
