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

public class sprlxe extends CipherSpi {
   private AlgorithmParameters spr_u2018_;
   private sprseg spr_u2020_;
   private sprsbi spr_u2026_;
   private sprxze spr_u203C_;
   private final String spr_u201D_;
   private sprlbf spr_u2031_;

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */("3n\u0007k\na\u0004/"))
            .append(s)
            .append(sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("If\u0007x\u0007|\u001e}"))
            .toString()
      );
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprlxe sprlxe;
      if (this.spr_u2018_ == null) {
         try {
            this.spr_u2018_ = AlgorithmParameters.getInstance(this.spr_u201D_, "BCPQC");
            this.spr_u2018_.init(this.spr_u2026_);
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(exception.toString(), exception);
         }

         sprlxe = this;
      } else {
         sprlxe = this;
      }

      return sprlxe.spr_u2018_;
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      if (key.getEncoded() == null) {
         throw new InvalidKeyException(sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0002a\r`\u0017/\u0014}\u0002\u007fCd\u0006vO/\rz\u000fcCj\rl\fk\na\u0004!"));
      }

      try {
         sprki sprki = this.spr_u2020_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u2031_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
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
               .insert(0, sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0007r\u000b\u007f\f3\u001d|It\f}\fa\bg\f3\"G:3\u001av\na\fgS3"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (DestroyFailedException destroyfailedexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(
                  0, sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016a\u0002m\u000fjC{\f/\u0007j\u0010{\u0011`\u001a/\na\u0017j\u0011f\u000e/\u0015n\u000fz\u0006|Y/")
               )
               .append(destroyfailedexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      if (i != 3) {
         throw new InvalidKeyException(sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0007\u007f\u00103:V*A,G6X,JI`\u001cc\u0019|\u001bg\fw"));
      }

      try {
         sprotf sprotf = new sprotf(this.spr_u203C_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte1 = sprotf.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, sprotf.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */()));
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u2026_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
         sprtpk sprtpk = new sprtpk(abyte1);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtpk);
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, sprotf.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */(), abyte.length);
         SecretKeySpec secretkeyspec = new SecretKeySpec(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte2, 0, abyte2.length), s);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
         return secretkeyspec;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016a\u0002m\u000fjC{\f/\u0006w\u0017}\u0002l\u0017/([0/\u0010j\u0000}\u0006{Y/"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (sprull sprull) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c}\bq\u0005vIg\u00063\fk\u001da\bp\u001d3\"G:3\u001av\na\fgS3"))
               .append(sprull.getMessage())
               .toString()
         );
      }
   }

   @Override
   public int engineGetKeySize(Key key) {
      return 2048;
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder().insert(0, sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */(" n\ra\f{C|\u0016\u007f\u0013`\u0011{Cb\fk\u0006/")).append(s).toString()
      );
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u2026_ = new sprsbi(sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("R,@DX>C"));
      } else {
         if (!(algorithmparameterspec instanceof sprsbi)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, this.spr_u201D_)
                  .append(sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0000n\r/\fa\u000fvCn\u0000l\u0006\u007f\u0017/([0_\u0002}\u0002b\u0006{\u0006}0\u007f\u0006l"))
                  .toString()
            );
         }

         this.spr_u2026_ = (sprsbi)algorithmparameterspec;
         j = i;
      }

      if (j == 3) {
         if (key instanceof sprlbf) {
            this.spr_u2031_ = (sprlbf)key;
            this.spr_u2020_ = new sprseg(sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom));
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0007\u007f\u00103\b3"))
                  .append(this.spr_u201D_)
                  .append(
                     sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "C\u007f\u0016m\u000ff\u0000/\bj\u001a/\u0000n\r/\u0001jCz\u0010j\u0007/\u0005`\u0011/\u0014}\u0002\u007f\u0013f\rh"
                     )
                  )
                  .toString()
            );
         }
      } else if (i == 4) {
         if (key instanceof sprxze) {
            this.spr_u203C_ = (sprxze)key;
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0007\u007f\u00103\b3"))
                  .append(this.spr_u201D_)
                  .append(
                     sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "/\u0013}\ny\u0002{\u0006/\bj\u001a/\u0000n\r/\u0001jCz\u0010j\u0007/\u0005`\u0011/\u0016a\u0014}\u0002\u007f\u0013f\rh"
                     )
                  )
                  .toString()
            );
         }
      } else {
         throw new InvalidParameterException(
            sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "P\u0000c\u0001v\u001b3\u0006}\u0005jIe\b\u007f\u0000wIu\u0006aId\u001br\u0019c\u0000}\u000e<\u001c}\u001ea\bc\u0019z\u0007t"
            )
         );
      }
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */("-`\u0017/\u0010z\u0013\u007f\f}\u0017j\u0007/\naCnCx\u0011n\u0013\u007f\na\u0004/\u000e`\u0007j")
      );
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new IllegalStateException(
         sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'|\u001d3\u001af\u0019c\u0006a\u001dv\r3\u0000}IrId\u001br\u0019c\u0000}\u000e3\u0004|\rv")
      );
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new IllegalStateException(
         sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */("-`\u0017/\u0010z\u0013\u007f\f}\u0017j\u0007/\naCnCx\u0011n\u0013\u007f\na\u0004/\u000e`\u0007j")
      );
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw sprvhf.spr_u250C__u222C_/* $VF was: spr┌∬ */(invalidalgorithmparameterexception.getMessage(), invalidalgorithmparameterexception);
      }
   }

   public sprlxe(String s) throws NoSuchAlgorithmException {
      this.spr_u201D_ = s;
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'|\u001d3\u001af\u0019c\u0006a\u001dv\r3\u0000}IrId\u001br\u0019c\u0000}\u000e3\u0004|\rv")
      );
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprlxe sprlxe;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprsbi.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprvir.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0002aD{Cg\u0002a\u0007c\u0006/\u0013n\u0011n\u000ej\u0017j\u0011/"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }

         sprlxe = this;
      } else {
         sprlxe = this;
      }

      sprlxe.engineInit(i, key, algorithmparameterspec, securerandom);
   }
}
