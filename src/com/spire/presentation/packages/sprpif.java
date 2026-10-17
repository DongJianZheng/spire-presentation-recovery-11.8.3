package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;

public class sprpif extends CipherSpi {
   private AlgorithmParameters spr_u2018_;
   private sprnlf spr_u2020_;
   private sprsbi spr_u2026_;
   private sprhrf spr_u203C_;
   private sprueg spr_u201D_;
   private final String spr_u2031_;

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw sprvhf.spr_u250C__u222C_/* $VF was: spr┌∬ */(invalidalgorithmparameterexception.getMessage(), invalidalgorithmparameterexception);
      }
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new IllegalStateException(
         sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\nAEF\u0010E\u0015Z\u0017A\u0000QE\\\u000b\u0015\u0004\u0015\u0012G\u0004E\u0015\\\u000bREX\nQ\u0000")
      );
   }

   @Override
   public int engineGetKeySize(Key key) {
      return 2048;
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder()
            .insert(0, sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0017z\u0018{\u00024\u0005a\u0006d\u0019f\u00024\u001b{\u0012qV"))
            .append(s)
            .toString()
      );
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprpif sprpif;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprsbi.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006T\u000b\u0012\u0011\u0015\rT\u000bQ\tPEE\u0004G\u0004X\u0000A\u0000GE"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }

         sprpif = this;
      } else {
         sprpif = this;
      }

      sprpif.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u2026_ = new sprsbi(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("7Q%9=C&"));
      } else {
         if (!(algorithmparameterspec instanceof sprsbi)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, this.spr_u2031_)
                  .append(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("EV\u0004[EZ\u000bY\u001c\u0015\u0004V\u0006P\u0015AE~1f5T\u0017T\bP\u0011P\u0017f\u0015P\u0006"))
                  .toString()
            );
         }

         this.spr_u2026_ = (sprsbi)algorithmparameterspec;
         j = i;
      }

      if (j == 3) {
         if (key instanceof sprhrf) {
            this.spr_u203C_ = (sprhrf)key;
            this.spr_u201D_ = new sprueg(sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom));
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9z\u001amVuV"))
                  .append(this.spr_u2031_)
                  .append(
                     sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0015@\u0007Y\fVE^\u0000LEV\u0004[EW\u0000\u0015\u0010F\u0000QES\nGEB\u0017T\u0015E\f[\u0002")
                  )
                  .toString()
            );
         }
      } else if (i == 4) {
         if (key instanceof sprnlf) {
            this.spr_u2020_ = (sprnlf)key;
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9z\u001amVuV"))
                  .append(this.spr_u2031_)
                  .append(
                     sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "EE\u0017\\\u0013T\u0011PE^\u0000LEV\u0004[EW\u0000\u0015\u0010F\u0000QES\nGE@\u000bB\u0017T\u0015E\f[\u0002"
                     )
                  )
                  .toString()
            );
         }
      } else {
         throw new InvalidParameterException(
            sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5}\u0006|\u0013fV{\u0018x\u000f4\u0000u\u001a}\u00124\u0010{\u00044\u0001f\u0017d\u0006}\u0018sYa\u0018c\u0004u\u0006d\u001fz\u0011"
            )
         );
      }
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      if (key.getEncoded() == null) {
         throw new InvalidKeyException(
            sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("&T\u000b[\nAEB\u0017T\u0015\u0015\u000eP\u001c\u0019E[\u0010Y\t\u0015\u0000[\u0006Z\u0001\\\u000bRK")
         );
      }

      try {
         sprki sprki = this.spr_u201D_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u203C_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u2026_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
         sprtpk sprtpk = new sprtpk(sprki.spr_u2519__u2013_/* $VF was: spr┙– */());
         spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprtpk);
         byte[] abyte = sprki.spr_u2525__u2013_/* $VF was: spr┥– */();
         sprki.destroy();
         byte[] abyte1 = key.getEncoded();
         byte[] abyte2 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, spryy.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte1, 0, abyte1.length));
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return abyte2;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(0, sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003z\u0017v\u001aqV`\u00194\u0011q\u0018q\u0004u\u0002qV_\"GVg\u0013w\u0004q\u0002.V"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (DestroyFailedException destroyfailedexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(
                  0, sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u000bT\u0007Y\u0000\u0015\u0011ZEQ\u0000F\u0011G\nLE\\\u000bA\u0000G\fXEC\u0004Y\u0010P\u0016\u000fE")
               )
               .append(destroyfailedexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new IllegalStateException(
         sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0019`Vg\u0003d\u0006{\u0004`\u0013pV}\u00184\u00174\u0001f\u0017d\u0006}\u0018sVy\u0019p\u0013")
      );
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprpif sprpif;
      if (this.spr_u2018_ == null) {
         try {
            this.spr_u2018_ = AlgorithmParameters.getInstance(this.spr_u2031_, "BCPQC");
            this.spr_u2018_.init(this.spr_u2026_);
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(exception.toString(), exception);
         }

         sprpif = this;
      } else {
         sprpif = this;
      }

      return sprpif.spr_u2018_;
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0004Q\u0001\\\u000bRE"))
            .append(s)
            .append(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0003z\u001dz\u0019c\u0018"))
            .toString()
      );
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\nAEF\u0010E\u0015Z\u0017A\u0000QE\\\u000b\u0015\u0004\u0015\u0012G\u0004E\u0015\\\u000bREX\nQ\u0000")
      );
   }

   public sprpif(String s) throws NoSuchAlgorithmException {
      this.spr_u2031_ = s;
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0019`Vg\u0003d\u0006{\u0004`\u0013pV}\u00184\u00174\u0001f\u0017d\u0006}\u0018sVy\u0019p\u0013")
      );
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      if (i != 3) {
         throw new InvalidKeyException(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n[\tLEf v7p1j.p<\u0015\u0016@\u0015E\nG\u0011P\u0001"));
      }

      try {
         sprwdg sprwdg = new sprwdg(this.spr_u2020_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte1 = sprwdg.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, sprwdg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */()));
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u2026_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
         sprtpk sprtpk = new sprtpk(abyte1);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtpk);
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, sprwdg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */(), abyte.length);
         SecretKeySpec secretkeyspec = new SecretKeySpec(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte2, 0, abyte2.length), s);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
         return secretkeyspec;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0018u\u0014x\u00134\u0002{Vq\u000e`\u0004u\u0015`V_\"GVg\u0013w\u0004q\u0002.V"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (sprull sprull) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u000bT\u0007Y\u0000\u0015\u0011ZEP\u001dA\u0017T\u0006AE~1fEF\u0000V\u0017P\u0011\u000fE"))
               .append(sprull.getMessage())
               .toString()
         );
      }
   }
}
