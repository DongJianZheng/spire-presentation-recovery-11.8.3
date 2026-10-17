package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public abstract class sprcqc extends CipherSpi {
   private Class[] spr_u2020_;
   public AlgorithmParameters spr_u2026_;
   public spryn spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public int engineGetKeySize(Key key) {
      return key.getEncoded().length;
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException {
      byte[] abyte1;
      try {
         if (this.spr_u203C_ == null) {
            abyte1 = this.engineDoFinal(abyte, 0, abyte.length);
         } else {
            abyte1 = this.spr_u203C_.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte, 0, abyte.length);
         }
      } catch (sprpjd sprpjd) {
         throw new InvalidKeyException(sprpjd.getMessage());
      } catch (BadPaddingException badpaddingexception) {
         throw new InvalidKeyException(badpaddingexception.getMessage());
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new InvalidKeyException(illegalblocksizeexception.getMessage());
      }

      if (i == 3) {
         return new SecretKeySpec(abyte1, s);
      }

      if (s.equals("") && i == 2) {
         try {
            PrivateKey privatekey;
            sprmke sprmke;
            if ((privatekey = sprbrb.spr_u2018__u2046_/* $VF was: spr‘⁆ */(sprmke = com.spire.presentation.packages.sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1))) != null) {
               return privatekey;
            } else {
               throw new InvalidKeyException(
                  new StringBuilder()
                     .insert(0, sprtcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("u;s8f>`?yw"))
                     .append(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())
                     .append(sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("C6\f,C+\u0016(\u00137\u0011,\u0006<"))
                     .toString()
               );
            }
         } catch (Exception exception) {
            throw new InvalidKeyException(sprtcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ez!u;}34<q.42z4{3}9sy"));
         }
      } else {
         try {
            KeyFactory keyfactory = KeyFactory.getInstance(s, "BC");
            if (i == 1) {
               return keyfactory.generatePublic(new X509EncodedKeySpec(abyte1));
            }

            if (i == 2) {
               return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(abyte1));
            }
         } catch (NoSuchProviderException nosuchproviderexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\r3\r7\u00146C3\u0006!C,\u001a(\u0006x"))
                  .append(nosuchproviderexception.getMessage())
                  .toString()
            );
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprtcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002z<z8c94<q.4#m'qw"))
                  .append(nosuchalgorithmexception.getMessage())
                  .toString()
            );
         } catch (InvalidKeySpecException invalidkeyspecexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\r3\r7\u00146C3\u0006!C,\u001a(\u0006x"))
                  .append(invalidkeyspecexception.getMessage())
                  .toString()
            );
         }

         throw new InvalidKeyException(new StringBuilder().insert(0, sprtcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002z<z8c94<q.4#m'qw")).append(i).toString());
      }
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      byte[] abyte;
      if ((abyte = key.getEncoded()) == null) {
         throw new InvalidKeyException(sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u00026\r7\u0017x\u0014*\u0002(C3\u0006!Ox\r-\u000f4C=\r;\f<\n6\u0004v"));
      }

      try {
         return this.spr_u203C_ == null ? this.engineDoFinal(abyte, 0, abyte.length) : this.spr_u203C_.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte, 0, abyte.length);
      } catch (BadPaddingException badpaddingexception) {
         throw new IllegalBlockSizeException(badpaddingexception.getMessage());
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(new StringBuilder().insert(0, sprtcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("4u93#4$a'd8f#4:{3qw")).append(s).toString());
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   public sprcqc() {
      Class[] aclass = new Class[4];
      boolean flag = true;
      aclass[0] = IvParameterSpec.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      this.spr_u2020_ = aclass;
      this.spr_u2026_ = null;
      this.spr_u203C_ = null;
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("39\u0007<\n6\u0004x"))
            .append(s)
            .append(sprtcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("wa9\u007f9{ zy"))
            .toString()
      );
   }
}
