package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.spremc;
import com.spire.presentation.packages.sprh;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprkwe;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprmtc;
import com.spire.presentation.packages.sprnje;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.sprwgo;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;

public class sprjqc extends SignatureSpi {
   private sprije spr_u203C_;
   private sprlc spr_u201D_;
   private sprh spr_u2031_;

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("xlzksgNgiR|p|oxvxp=wsqhrmmovxf"));
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte2;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         byte[] abyte1 = this.spr_u2519__u2022_/* $VF was: spr┙• */(abyte);
         return this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new SignatureException(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("w%e`h/s`o-},p`z/n`o){.}4i2y`h9l%"));
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("xlzksgNgiR|p|oxvxp=wsqhrmmovxf"));
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (!(publickey instanceof RSAPublicKey)) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("O5l0p)y$<+y9<h"))
               .append(this.spr_u233E__u2022_/* $VF was: spr⌾• */(publickey))
               .append(sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\"tq=lrv=c=PNCMw\u007fntaVgd\"tlnv|l~g"))
               .toString()
         );
      }

      sprmtc sprmtc = spremc.spr_u233A__u2022_/* $VF was: spr⌺• */((RSAPublicKey)publickey);
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(false, sprmtc);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      return null;
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (!(privatekey instanceof RSAPrivateKey)) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("O5l0p)y$<+y9<h"))
               .append(this.spr_u233E__u2022_/* $VF was: spr⌾• */(privatekey))
               .append(sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("+=kn\"smi\"|\"OQ\\RokkcigVgd\"tlnv|l~g"))
               .toString()
         );
      }

      sprmtc sprmtc = spremc.spr_u25D1__u2031_/* $VF was: spr◑‱ */((RSAPrivateKey)privatekey);
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, sprmtc);
   }

   public sprjqc(sprlc sprlc, sprh sprh) {
      this.spr_u201D_ = sprlc;
      this.spr_u2031_ = sprh;
      this.spr_u203C_ = null;
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte4 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      byte[] abyte2;
      byte[] abyte3;
      try {
         abyte2 = this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
         abyte3 = this.spr_u2519__u2022_/* $VF was: spr┙• */(abyte1);
      } catch (Exception exception) {
         return false;
      }

      int i;
      if (abyte2.length == abyte3.length) {
         for (int k1 = i = 0; k1 < abyte2.length; k1 = ++i) {
            if (abyte2[i] != abyte3[i]) {
               return false;
            }
         }
      } else {
         if (abyte2.length != abyte3.length - 2) {
            return false;
         }

         i = abyte2.length - abyte1.length - 2;
         int j = abyte3.length - abyte1.length - 2;
         int i1 = 0;
         abyte3[1] = (byte)(abyte3[1] - 2);
         abyte3[3] = (byte)(abyte3[3] - 2);

         for (int k = 0; i1 < abyte1.length; i1 = ++k) {
            if (abyte2[i + k] != abyte3[j + k]) {
               return false;
            }
         }

         int l;
         for (int j1 = l = 0; j1 < i; j1 = ++l) {
            if (abyte2[l] != abyte3[l]) {
               return false;
            }
         }
      }

      return true;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag1 = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      boolean flag = true;
      int j1 = l;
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

   public sprjqc(sprtzd sprtzd, sprlc sprlc, sprh sprh) {
      this.spr_u201D_ = sprlc;
      this.spr_u2031_ = sprh;
      this.spr_u203C_ = new sprije(sprtzd, sprume.spr_u201D_);
   }

   private /* synthetic */ byte[] spr_u2519__u2022_(byte[] arg0) throws IOException {
        if (this.spr_u203C_ == null) {
            return arg0;
        }
        return new sprnje(this.spr_u203C_, arg0).spr_u2339__u201C_("DER");
    }

   private /* synthetic */ String spr_u233E__u2022_(Object arg0) {
        if (arg0 == null) {
            return null;
        }
        return arg0.getClass().getName();
    }
}
