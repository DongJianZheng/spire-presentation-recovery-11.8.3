package com.spire.presentation.packages;

import com.spire.presentation.SaveToHtmlOption;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.interfaces.DHPrivateKey;

public class sprnkc extends CipherSpi {
   private AlgorithmParameters spr_u2018_;
   private Class[] spr_u2020_;
   private int spr_u2026_ = -1;
   private sprpmb spr_u203C_;
   private ByteArrayOutputStream spr_u201D_ = new ByteArrayOutputStream();
   private sprhfd spr_u2031_;

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (j != 0) {
         this.spr_u201D_.write(abyte, i, j);
      }

      try {
         byte[] abyte1 = this.spr_u201D_.toByteArray();
         this.spr_u201D_.reset();
         return this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
      } catch (sprpjd sprpjd) {
         throw new BadPaddingException(sprpjd.getMessage());
      }
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException {
      if (j != 0) {
         this.spr_u201D_.write(abyte, i, j);
      }

      try {
         byte[] abyte2 = this.spr_u201D_.toByteArray();
         this.spr_u201D_.reset();
         byte[] abyte3;
         System.arraycopy(abyte3 = this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte2, 0, abyte2.length), 0, abyte1, k, abyte3.length);
         return abyte3.length;
      } catch (sprpjd sprpjd) {
         throw new BadPaddingException(sprpjd.getMessage());
      }
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      if (i == 1 || i == 3) {
         try {
            this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
            return;
         } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         }
      }

      throw new IllegalArgumentException(
         SaveToHtmlOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\f\u000e\u0001H\u001bO\u0007\u000e\u0001\u000b\u0003\nO\u0001\u001a\u0003\u0003O\u001f\u000e\u001d\u000e\u0002\n\u001b\n\u001dO\u001c\u001f\n\fO\u0006\u0001O&*<"
         )
      );
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null) {
         int j;
         int k = j = 0;

         while (true) {
            if (k != this.spr_u2020_.length) {
               try {
                  algorithmparameterspec = algorithmparameters.getParameterSpec(this.spr_u2020_[j]);
               } catch (Exception exception) {
                  k = ++j;
                  continue;
               }

               break;
            }

            break;
         }

         if (algorithmparameterspec == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("):$|>{\":$?&>j++)+6///)j")).append(algorithmparameters.toString()).toString()
            );
         }
      }

      this.spr_u2018_ = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u201D_.write(abyte, i, j);
      return null;
   }

   @Override
   public int engineGetKeySize(Key key) {
      if (!(key instanceof sprob)) {
         throw new IllegalArgumentException(
            SaveToHtmlOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u001a\u001c\u001bO\r\nO\u001f\u000e\u001c\u001c\n\u000bO&*O\u0004\n\u0016")
         );
      } else {
         sprob sprob;
         if ((sprob = (sprob)key).spr_u252B_/* $VF was: spr┫ */() instanceof DHPrivateKey) {
            return ((DHPrivateKey)sprob.spr_u252B_/* $VF was: spr┫ */()).getX().bitLength();
         } else if (sprob.spr_u252B_/* $VF was: spr┫ */() instanceof sprab) {
            return ((sprab)sprob.spr_u252B_/* $VF was: spr┫ */()).spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().bitLength();
         } else {
            throw new IllegalArgumentException(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("5%/j:${\u0003\u001ej0/\"k"));
         }
      }
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   public sprnkc(sprhfd sprhfd) {
      this.spr_u2018_ = null;
      this.spr_u203C_ = null;
      Class[] aclass = new Class[1];
      boolean flag = true;
      aclass[0] = sprpmb.class;
      this.spr_u2020_ = aclass;
      this.spr_u2031_ = sprhfd;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, s)
            .append(SaveToHtmlOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u001a\u0001\u000e\u0019\u000e\u0006\u0003\u000e\r\u0003\nO\u0018\u0006\u001b\u0007O=<.A"))
            .toString()
      );
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u201D_.write(abyte, i, j);
      return 0;
   }

   @Override
   public void engineSetMode(String s) {
      throw new IllegalArgumentException(new StringBuilder().insert(0, spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("):$|>{9.:+%)>{'4.>j")).append(s).toString());
   }

   @Override
   public int engineGetOutputSize(int i) {
      if (this.spr_u2026_ == 1 || this.spr_u2026_ == 3) {
         return this.spr_u201D_.size() + i + 20;
      } else if (this.spr_u2026_ != 2 && this.spr_u2026_ != 4) {
         throw new IllegalStateException(
            SaveToHtmlOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\f\u0006\u001f\u0007\n\u001dO\u0001\u0000\u001bO\u0006\u0001\u0006\u001b\u0006\u000e\u0003\u0006\u001c\n\u000b"
            )
         );
      } else {
         return this.spr_u201D_.size() + i - 20;
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprnkc sprnkc;
      if (this.spr_u2018_ == null && this.spr_u203C_ != null) {
         String s = spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u001e\u0019");

         try {
            this.spr_u2018_ = AlgorithmParameters.getInstance(s, "BC");
            this.spr_u2018_.init(this.spr_u203C_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprnkc = this;
      } else {
         sprnkc = this;
      }

      return sprnkc.spr_u2018_;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (!(key instanceof sprob)) {
         throw new InvalidKeyException(
            SaveToHtmlOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u001a\u001c\u001bO\r\nO\u001f\u000e\u001c\u001c\n\u000bO&*<O\u0004\n\u0016")
         );
      }

      Key key1;
      if (algorithmparameterspec == null && (i == 1 || i == 3)) {
         byte[] abyte2 = new byte[16];
         boolean flag = true;
         byte[] abyte = abyte2;
         byte[] abyte3 = new byte[16];
         flag = true;
         byte[] abyte1 = abyte3;
         if (securerandom == null) {
            securerandom = new SecureRandom();
         }

         securerandom.nextBytes(abyte);
         securerandom.nextBytes(abyte1);
         algorithmparameterspec = new sprpmb(abyte, abyte1, 128);
         key1 = key;
      } else {
         if (!(algorithmparameterspec instanceof sprpmb)) {
            throw new InvalidAlgorithmParameterException(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("'.9/j9/{::9(/?j\u0012\u000f\bj++)+6///)9"));
         }

         key1 = key;
      }

      sprhgb sprhgbx;
      sprob sprob;
      sprhgb sprhgbx__local244_14;
      sprnkc sprnkc;
      if ((sprob = (sprob)key1).spr_u2155_/* $VF was: spr⅕ */() instanceof sprvb) {
         sprhgbx__local244_14 = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprob.spr_u2155_/* $VF was: spr⅕ */());
         sprhgbx__local244_14 = sprjkc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprob.spr_u252B_/* $VF was: spr┫ */());
         sprnkc = this;
      } else {
         sprhgbx__local244_14 = sprxnc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprob.spr_u2155_/* $VF was: spr⅕ */());
         sprhgbx__local244_14 = sprxnc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprob.spr_u252B_/* $VF was: spr┫ */());
         sprnkc = this;
      }

      sprnkc.spr_u203C_ = (sprpmb)algorithmparameterspec;
      sprbmd sprbmd = new sprbmd(this.spr_u203C_.spr_u2527__u2030_/* $VF was: spr┧‰ */(), this.spr_u203C_.spr_u2529__u2030_/* $VF was: spr┩‰ */(), this.spr_u203C_.spr_u2506__u2031_/* $VF was: spr┆‱ */());
      int j = this.spr_u2026_ = i;
      this.spr_u201D_.reset();
      switch (j) {
         case 1:
         case 3:

            this.spr_u2031_.spr_u2536__uFE3C_/* $VF was: spr┶︼ */(true, sprhgbx__local244_14, sprhgbx__local244_14, sprbmd);
            return;
         case 2:
         case 4:
            this.spr_u2031_.spr_u2536__uFE3C_/* $VF was: spr┶︼ */(false, sprhgbx__local244_14, sprhgbx__local244_14, sprbmd);
            return;
         default:
            System.out.println(SaveToHtmlOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\n\n\u0004N"));
      }
   }
}
