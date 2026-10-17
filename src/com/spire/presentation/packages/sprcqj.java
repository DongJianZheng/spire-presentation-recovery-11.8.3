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

public abstract class sprcqj extends CipherSpi {
   private int spr_u2018_;
   private Class[] spr_u2020_;
   public spryy spr_u2026_;
   public AlgorithmParameters spr_u203C_;
   private byte[] spr_u201D_;
   private final sprrr spr_u2031_;

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public int engineGetKeySize(Key key) {
      return key.getEncoded().length;
   }

   public sprcqj() {
      Class[] aclass = new Class[4];
      boolean flag = true;
      aclass[0] = IvParameterSpec.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      this.spr_u2020_ = aclass;
      this.spr_u2031_ = new sprdki();
      this.spr_u203C_ = null;
      this.spr_u2026_ = null;
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      byte[] abyte;
      if ((abyte = key.getEncoded()) == null) {
         throw new InvalidKeyException(
            sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u001bF\u0014G\u000e\b\rZ\u001bXZC\u001fQV\b\u0014]\u0016DZM\u0014K\u0015L\u0013F\u001d\u0006")
         );
      }

      try {
         return this.spr_u2026_ == null ? this.engineDoFinal(abyte, 0, abyte.length) : this.spr_u2026_.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte, 0, abyte.length);
      } catch (BadPaddingException badpaddingexception) {
         throw new IllegalBlockSizeException(badpaddingexception.getMessage());
      }
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprjfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aH.M#G-\t"))
            .append(s)
            .append(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u000fF\u0011F\u0015_\u0014\u0006"))
            .toString()
      );
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(new StringBuilder().insert(0, sprjfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("J+Gm]jZ?Y:F8]jD%M/\t")).append(s).toString());
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException {
      byte[] abyte1;
      try {
         if (this.spr_u2026_ == null) {
            abyte1 = this.engineDoFinal(abyte, 0, abyte.length);
         } else {
            abyte1 = this.spr_u2026_.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte, 0, abyte.length);
         }
      } catch (sprull sprull) {
         throw new InvalidKeyException(sprull.getMessage());
      } catch (BadPaddingException badpaddingexception) {
         throw new sprrkj(this, sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fF\u001bJ\u0016MZ\\\u0015\b\u000fF\rZ\u001bX"), badpaddingexception);
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new InvalidKeyException(illegalblocksizeexception.getMessage());
      }

      if (i == 3) {
         return new SecretKeySpec(abyte1, s);
      }

      if (s.equals("") && i == 2) {
         try {
            PrivateKey privatekey;
            sprcom sprcom;
            if ((privatekey = sprsci.spr_u2590__u222F_/* $VF was: spr▐∯ */(sprcom = com.spire.presentation.packages.sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1))) != null) {
               return privatekey;
            } else {
               throw new InvalidKeyException(
                  new StringBuilder()
                     .insert(0, sprjfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("+E-F8@>A'\t"))
                     .append(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())
                     .append(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZF\u0015\\Z[\u000fX\nG\b\\\u001fL"))
                     .toString()
               );
            }
         } catch (Exception exception) {
            throw new InvalidKeyException(sprjfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("`$_+E#MjB/PjL$J%M#G-\u0007"));
         }
      } else {
         try {
            KeyFactory keyfactory = this.spr_u2031_.spr_u2158_/* $VF was: spr⅘ */(s);
            if (i == 1) {
               return keyfactory.generatePublic(new X509EncodedKeySpec(abyte1));
            }

            if (i == 2) {
               return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(abyte1));
            }
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0014C\u0014G\rFZC\u001fQZ\\\u0003X\u001f\b"))
                  .append(nosuchalgorithmexception.getMessage())
                  .toString()
            );
         } catch (InvalidKeySpecException invalidkeyspecexception) {
            throw new InvalidKeyException(
               new StringBuilder().insert(0, sprjfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("|$B$F=GjB/Pj]3Y/\t")).append(invalidkeyspecexception.getMessage()).toString()
            );
         } catch (NoSuchProviderException nosuchproviderexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0014C\u0014G\rFZC\u001fQZ\\\u0003X\u001f\b"))
                  .append(nosuchproviderexception.getMessage())
                  .toString()
            );
         }

         throw new InvalidKeyException(new StringBuilder().insert(0, sprjfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("|$B$F=GjB/Pj]3Y/\t")).append(i).toString());
      }
   }

   public final AlgorithmParameters spr_u2157__u233C_/* $VF was: spr⅗⌼ */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return this.spr_u2031_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
   }
}
