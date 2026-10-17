package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;

public class sprrkf extends Signature {
   private ByteArrayOutputStream spr_u2026_;
   private sprbbg spr_u203C_;
   private sprhuf spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u2031_ = securerandom;
      this.engineInitSign(privatekey);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 3;
      int l1 = (2 ^ 5) << 4 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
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

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2026_.write(i);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprpjf) {
         sprpjf sprpjf;
         sprdwf sprdwf = (sprpjf = (sprpjf)privatekey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         String s;
         if (this.spr_u203C_ != null && !(s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).equals(sprpjf.getAlgorithm())) {
            throw new InvalidKeyException(
               new StringBuilder().insert(0, sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("y`mgk}\u007f{o)ifdocn\u007f{om*oe{*")).append(s).toString()
            );
         }

         if (this.spr_u2031_ != null) {
            boolean flag = true;
            this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(sprdwf, this.spr_u2031_));
         } else {
            this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprdwf);
         }
      } else {
         throw new InvalidKeyException(sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("wWiWmNl\u0019rKkOcMg\u0019i\\{\u0019rXqJg]\"Mm\u0019DXnZmW"));
      }
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2026_.write(abyte, i, j);
   }

   public sprrkf(sprhuf sprhuf, sprbbg sprbbg) {
      super(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(sprbbg.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
      this.spr_u203C_ = sprbbg;
      this.spr_u2026_ = new ByteArrayOutputStream();
      this.spr_u201D_ = sprhuf;
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      try {
         byte[] abyte = this.spr_u2026_.toByteArray();
         this.spr_u2026_.reset();
         return this.spr_u201D_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte1 = this.spr_u2026_.toByteArray();
      this.spr_u2026_.reset();
      return this.spr_u201D_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   public sprrkf(sprhuf sprhuf) {
      super(sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("OKEIFD"));
      this.spr_u2026_ = new ByteArrayOutputStream();
      this.spr_u201D_ = sprhuf;
      this.spr_u203C_ = null;
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      PublicKey publickey1;
      if (!(publickey instanceof sprkif)) {
         try {
            publickey = new sprkif(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()));
         } catch (Exception exception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("LlRlVuW\"Iw[nPa\u0019i\\{\u0019rXqJg]\"Mm\u0019DXnZmW8\u0019"))
                  .append(exception.getMessage())
                  .toString(),
               exception
            );
         }

         publickey1 = publickey;
      } else {
         publickey1 = publickey;
      }

      sprkif sprkif = (sprkif)publickey1;
      String s;
      if (this.spr_u203C_ != null && !(s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).equals(sprkif.getAlgorithm())) {
         throw new InvalidKeyException(
            new StringBuilder().insert(0, sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("y`mgk}\u007f{o)ifdocn\u007f{om*oe{*")).append(s).toString()
         );
      }

      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprkif.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("gWePl\\Q\\vicKcTgMgK\"LlJwIrVpMg]"));
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("ldncgoZo}Zhxhgl~lx)\u007fgy|zye{~ln"));
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("gWePl\\Q\\vicKcTgMgK\"LlJwIrVpMg]"));
   }
}
