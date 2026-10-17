package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;

public class sprfuj extends CipherSpi {
   private sprydk spr_u2018_;
   private spryye spr_u2020_;
   private SecureRandom spr_u2026_;
   private sprntk spr_u203C_;
   private int spr_u201D_;
   private final sprrr spr_u2031_ = new sprdki();

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("KMFBGX\bDIBL@M\f[YX\\DEMH\b\\I^IAMXM^\b_XIK\u0016\b"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      byte[] abyte2;
      System.arraycopy(abyte2 = this.engineDoFinal(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u2018_.write(abyte, i, j);
      return null;
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   public sprfuj(sprntk sprntk) {
      this.spr_u201D_ = -1;
      this.spr_u2018_ = new sprydk();
      this.spr_u203C_ = sprntk;
   }

   @Override
   public int engineGetOutputSize(int i) {
      if (this.spr_u201D_ == 1 || this.spr_u201D_ == 3) {
         return this.spr_u203C_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
      } else if (this.spr_u201D_ != 2 && this.spr_u201D_ != 4) {
         throw new IllegalStateException(sprevc.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0003x\u0002m\u0018(\u0004g\u001e(\u0003f\u0003|\u0003i\u0006a\u0019m\u000e"));
      } else {
         return this.spr_u203C_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
      }
   }

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof sprzg) {
         return ((sprzg)key).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */();
      } else {
         throw new IllegalArgumentException(sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("FC\\\fIB\bik\fCIQ"));
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      if (!sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s).equals(sprevc.spr_u2156__u201C_/* $VF was: spr⅖“ */("F%F/"))) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("KMF\u000b\\\f[YX\\G^\\\fECLI\b")).append(s).toString()
         );
      }
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u2018_.write(abyte, i, j);
      return 0;
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      Object object = null;
      if (algorithmparameters != null) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprevc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0004f\u0005|Jz\u000fk\u0005o\u0004a\u0019mJx\u000bz\u000be\u000f|\u000fz\u00192J"))
               .append(algorithmparameters.getClass().getName())
               .toString()
         );
      }

      this.engineInit(i, key, (AlgorithmParameterSpec)object, securerandom);
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (j != 0) {
         this.spr_u2018_.write(abyte, i, j);
      }

      byte[] abyte1;
      label64: {
         try {
            if (this.spr_u201D_ == 1 || this.spr_u201D_ == 3) {
               try {
                  boolean flag = true;
                  this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(this.spr_u2020_, this.spr_u2026_));
                  abyte1 = this.spr_u203C_.spr_u250A_/* $VF was: spr┊ */(this.spr_u2018_.spr_u322B__u20E1__u232C_/* $VF was: spr㈫⃡⌬ */(), 0, this.spr_u2018_.size());
                  break label64;
               } catch (Exception exception1) {
                  throw new sprazh(sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("]BINDI\bXG\fX^GOM_[\fJ@GOC"), exception1);
               }
            }

            if (this.spr_u201D_ != 2 && this.spr_u201D_ != 4) {
               throw new IllegalStateException(sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("OA\\@IZ\fFC\\\fABAXAMDE[IL"));
            }

            try {
               this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u2020_);
               abyte1 = this.spr_u203C_.spr_u250A_/* $VF was: spr┊ */(this.spr_u2018_.spr_u322B__u20E1__u232C_/* $VF was: spr㈫⃡⌬ */(), 0, this.spr_u2018_.size());
            } catch (Exception exception) {
               throw new sprazh(sprevc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ff\u000bj\u0006mJ|\u0005(\u001az\u0005k\u000f{\u0019(\bd\u0005k\u0001"), exception);
            }
         } catch (Throwable throwable) {
            this.spr_u2018_.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
            throw throwable;
         }

         this.spr_u2018_.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
         return abyte1;
      }

      this.spr_u2018_.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
      return abyte1;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      if (!sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s).equals(sprevc.spr_u2156__u201C_/* $VF was: spr⅖“ */("$G:I.L#F-"))) {
         throw new NoSuchPaddingException(sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\IHLEFK\bBGX\bM^MA@INDI\b[AX@\fai{oA\\@IZ"));
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
      SecureRandom securerandom1;
      if (i != 1 && i != 3) {
         if (i != 2 && i != 4) {
            throw new InvalidKeyException(sprevc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007}\u0019|Jj\u000f(\u001ai\u0019{\u000flJM)(\u0001m\u0013"));
         }

         if (!(key instanceof PrivateKey)) {
            throw new InvalidKeyException(sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("A]_\\\fJI\b\\I_[IL\fX^AZIXM\fmo\bGMU\bJG^\bHMOZUXXACF"));
         }

         this.spr_u2020_ = sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         securerandom1 = securerandom;
      } else {
         if (!(key instanceof PublicKey)) {
            throw new InvalidKeyException(
               sprevc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0007}\u0019|Jj\u000f(\u001ai\u0019{\u000flJx\u001fj\u0006a\t(/KJc\u000fqJn\u0005zJm\u0004k\u0018q\u001a|\u0003g\u0004"
               )
            );
         }

         this.spr_u2020_ = sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         securerandom1 = securerandom;
      }

      sprfuj sprfuj;
      if (securerandom1 != null) {
         sprfuj = this;
         this.spr_u2026_ = securerandom;
      } else {
         sprfuj = this;
         this.spr_u2026_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      sprfuj.spr_u201D_ = i;
      this.spr_u2018_.reset();
   }
}
