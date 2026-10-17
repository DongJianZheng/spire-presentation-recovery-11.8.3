package com.spire.presentation.packages;

import java.util.Map;

import java.util.Hashtable;
import java.util.Iterator;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.MacSpi;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;

public class sprcji extends MacSpi implements sprjy {
   private spraq spr_u2042_;
   private int spr_u2030_;
   private int spr_uFE3C_ = 2;
   private int spr_u2023_ = 1;

   @Override
   public void engineReset() {
      this.spr_u2042_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int engineGetMacLength() {
      return this.spr_u2042_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
   }

   @Override
   public byte[] engineDoFinal() {
      byte[] abyte1 = new byte[this.engineGetMacLength()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2042_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return abyte;
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u2042_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void engineUpdate(byte i) {
      this.spr_u2042_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprcji(spraq spraq, int i, int j, int k) {
      this.spr_u2030_ = 160;
      this.spr_u2042_ = spraq;
      this.spr_uFE3C_ = i;
      this.spr_u2023_ = j;
      this.spr_u2030_ = k;
   }

   public sprcji(spraq spraq) {
      this.spr_u2030_ = 160;
      this.spr_u2042_ = spraq;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void engineInit(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (key == null) {
         throw new InvalidKeyException(sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("H$ZaJ2\u0003/V-O"));
      }

      sprbj sprbjx;
      sprbj sprbjx__local71_13;
      if (key instanceof spruck) {
         SecretKey secretkey;
         try {
            secretkey = (SecretKey)key;
         } catch (Exception exception3) {
            throw new InvalidKeyException(sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("D,W4%U4\u0015q\u0016a\u000ef\u0002gGuGG\u0002w\u0015q\u0013_\u0002mHD%Q,q\u001e"));
         }

         AlgorithmParameterSpec algorithmparameterspec2 = algorithmparameterspec;

         PBEParameterSpec pbeparameterspec;
         try {
            pbeparameterspec = (PBEParameterSpec)algorithmparameterspec2;
         } catch (Exception exception2) {
            throw new InvalidAlgorithmParameterException(
               sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011h\u0002pp\u0011aQ$R4J3F2\u0003 \u0003\u0011a\u0004s Q N$W$Q\u0012S$@")
            );
         }

         if (secretkey instanceof PBEKey && pbeparameterspec == null) {
            pbeparameterspec = new PBEParameterSpec(((PBEKey)secretkey).getSalt(), ((PBEKey)secretkey).getIterationCount());
         }

         byte b0 = 1;
         short short1 = 160;
         SecretKey secretkey1;
         if (this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().startsWith(sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("S(G3"))) {
            b0 = 6;
            short1 = 256;
            secretkey1 = secretkey;
         } else if (!(this.spr_u2042_ instanceof sprfwk) || this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().startsWith("SHA-1")) {
            secretkey1 = secretkey;
         } else if (this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().startsWith("SHA-224")) {
            b0 = 7;
            short1 = 224;
            secretkey1 = secretkey;
         } else if (this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().startsWith("SHA-256")) {
            b0 = 4;
            short1 = 256;
            secretkey1 = secretkey;
         } else if (this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().startsWith("SHA-384")) {
            b0 = 8;
            short1 = 384;
            secretkey1 = secretkey;
         } else if (this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().startsWith("SHA-512")) {
            b0 = 9;
            short1 = 512;
            secretkey1 = secretkey;
         } else {
            if (!this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().startsWith("RIPEMD160")) {
               throw new InvalidAlgorithmParameterException(
                  new StringBuilder()
                     .insert(0, sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("/Las\n`\u0012\u0012s\u0003,B1S(M&\u0003'L3\u0003\tn\u0000`{\u0003"))
                     .append(this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */())
                     .toString()
               );
            }

            b0 = 2;
            short1 = 160;
            secretkey1 = secretkey;
         }

         sprbjx__local71_13 = sprbjx__local71_13 = sprjdi.spr_u2339__u233E_/* $VF was: spr⌹⌾ */(secretkey1, 2, b0, short1, pbeparameterspec);
      } else {
         if (key instanceof sprgbi) {
            sprgbi sprgbi;
            if ((sprgbi = (sprgbi)key).spr_u2544__u2022_/* $VF was: spr╄• */() != null) {
               sprbjx__local71_13 = sprgbi.spr_u2544__u2022_/* $VF was: spr╄• */();
            } else {
               if (!(algorithmparameterspec instanceof PBEParameterSpec)) {
                  throw new InvalidAlgorithmParameterException(
                     sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("D%QGf\u0002e\u0012}\u0015q\u001447V\"4\u0017u\u0015u\nq\u0013q\u0015gG`\b4\u0005qGg\u0002`I")
                  );
               }

               sprbjx__local71_13 = sprjdi.spr_u322E__u20DE__u233E_/* $VF was: spr㈮⃞⌾ */(sprgbi, algorithmparameterspec);
            }
         } else {
            if (algorithmparameterspec instanceof PBEParameterSpec) {
               throw new InvalidAlgorithmParameterException(
                  new StringBuilder()
                     .insert(0, sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("(M S1Q.S3J W$\u00031B3B,F5F3\u00035Z1F{\u0003"))
                     .append(algorithmparameterspec.getClass().getName())
                     .toString()
               );
            }

            sprbjx__local71_13 = new sprtpk(key.getEncoded());
         }

         sprbjx__local71_13 = sprbjx__local71_13;
      }

      sprtpk sprtpk;
      AlgorithmParameterSpec algorithmparameterspec1;
      if (sprbjx__local71_13 instanceof sprkpk) {
         sprtpk = (sprtpk)((sprkpk)sprbjx__local71_13).spr_u25D1_/* $VF was: spr◑ */();
         algorithmparameterspec1 = algorithmparameterspec;
      } else {
         sprtpk = (sprtpk)sprbjx__local71_13;
         algorithmparameterspec1 = algorithmparameterspec;
      }

      sprcji sprcji;
      if (algorithmparameterspec1 instanceof sprnji) {
         sprnji sprnji = (sprnji)algorithmparameterspec;
         sprbjx__local71_13 = new sprtxk(sprtpk, sprnji.spr_u3004__u233E_/* $VF was: spr〄⌾ */(), sprnji.spr_u2587__u2013_/* $VF was: spr▇– */(), sprnji.spr_u2523__u233E_/* $VF was: spr┣⌾ */());
         sprcji = this;
      } else if (algorithmparameterspec instanceof IvParameterSpec) {
         sprbjx__local71_13 = new sprkpk(sprtpk, ((IvParameterSpec)algorithmparameterspec).getIV());
         sprcji = this;
      } else if (algorithmparameterspec instanceof RC2ParameterSpec) {
         sprbjx__local71_13 = new sprkpk(
            new sprhok(sprtpk.spr_u2447_/* $VF was: spr⑇ */(), ((RC2ParameterSpec)algorithmparameterspec).getEffectiveKeyBits()),
            ((RC2ParameterSpec)algorithmparameterspec).getIV()
         );
         sprcji = this;
      } else if (algorithmparameterspec instanceof sprezh) {
         sprbjx__local71_13 = new sprwlk(spr_u3004__u2031_/* $VF was: spr〄‱ */(((sprezh)algorithmparameterspec).spr_u25D1_/* $VF was: spr◑ */()))
            .spr_u2501__u2022_/* $VF was: spr━• */(sprtpk.spr_u2447_/* $VF was: spr⑇ */())
            .spr_u2535__u2013_/* $VF was: spr┵– */();
         sprcji = this;
      } else if (algorithmparameterspec == null) {
         sprbjx__local71_13 = new sprtpk(key.getEncoded());
         sprcji = this;
      } else if (spruji.spr_u25A4__u233E_/* $VF was: spr▤⌾ */(algorithmparameterspec)) {
         sprbjx__local71_13 = spruji.spr_u2102__u233E_/* $VF was: sprℂ⌾ */(sprtpk, algorithmparameterspec);
         sprcji = this;
      } else {
         if (!(algorithmparameterspec instanceof PBEParameterSpec)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\t\u007f\t{\u0010zGd\u0006f\u0006y\u0002`\u0002fG`\u001ed\u0002.G"))
                  .append(algorithmparameterspec.getClass().getName())
                  .toString()
            );
         }

         try {
            sprcji = this;
         } catch (Exception exception1) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("@ M/L5\u0003(M(W(B-J;Fan\u0000`{\u0003"))
                  .append(exception1.getMessage())
                  .toString()
            );
         }
      }

      try {
         sprcji.spr_u2042_.spr_u2547__u2013_/* $VF was: spr╇– */(sprbjx__local71_13);
      } catch (Exception exception) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("@ M/L5\u0003(M(W(B-J;Fan\u0000`{\u0003")).append(exception.getMessage()).toString()
         );
      }
   }


    private static  Hashtable spr_u3004__u2031_(Map arg0) {
        Iterator iterator;
        Hashtable hashtable = new Hashtable();
        Iterator iterator2 = iterator = arg0.keySet().iterator();
        while (iterator2.hasNext()) {
            Object k;
            Iterator iterator3 = iterator;
            iterator2 = iterator3;
            Object k2 = k = iterator3.next();
            hashtable.put(k2, arg0.get(k2));
        }
        return hashtable;
    }
}
