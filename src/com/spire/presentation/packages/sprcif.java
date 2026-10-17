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

public class sprcif extends CipherSpi {
   private sprbpf spr_u2018_;
   private sprzvf spr_u2020_;
   private final String spr_u2026_;
   private sprzsf spr_u203C_;
   private sprsbi spr_u201D_;
   private AlgorithmParameters spr_u2031_;

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprcif sprcif;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprsbi.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00132\u001et\u0004s\u00182\u001e7\u001c6P#\u0011!\u0011>\u0015'\u0015!P"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }

         sprcif = this;
      } else {
         sprcif = this;
      }

      sprcif.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u001cW\u0019Z\u0013T]"))
            .append(s)
            .append(sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0005=\u001b=\u001f$\u001e"))
            .toString()
      );
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new IllegalStateException(
         sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0012G]@\bC\r\\\u000fG\u0018W]Z\u0013\u0013\u001c\u0013\nA\u001cC\rZ\u0013T]^\u0012W\u0018")
      );
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public int engineGetKeySize(Key key) {
      return 2048;
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder()
            .insert(0, sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u0011=\u001e<\u0004s\u0003&\u0000#\u001f!\u0004s\u001d<\u00146P"))
            .append(s)
            .toString()
      );
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0012G]@\bC\r\\\u000fG\u0018W]Z\u0013\u0013\u001c\u0013\nA\u001cC\rZ\u0013T]^\u0012W\u0018")
      );
   }

   public sprcif(String s) throws NoSuchAlgorithmException {
      this.spr_u2026_ = s;
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      if (i != 3) {
         throw new InvalidKeyException(sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f=\u001c*P\u00005\u0010\"\u0016$\f;\u0016)s\u0003&\u0000#\u001f!\u00046\u0014"));
      }

      try {
         sprdvf sprdvf = new sprdvf(this.spr_u2018_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte1 = sprdvf.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, sprdvf.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */()));
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u201D_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
         sprtpk sprtpk = new sprtpk(abyte1);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtpk);
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, sprdvf.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */(), abyte.length);
         SecretKeySpec secretkeyspec = new SecretKeySpec(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte2, 0, abyte2.length), s);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
         return secretkeyspec;
      } catch (IllegalArgumentException illegalargumentexception) {
         illegalargumentexception.printStackTrace();
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0013R\u001f_\u0018\u0013\t\\]V\u0005G\u000fR\u001eG]x)`]@\u0018P\u000fV\t\t]"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (sprull sprull) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u001e2\u0012?\u0015s\u0004<P6\b'\u00022\u0013'P\u0018$\u0000P \u00150\u00026\u0004iP"))
               .append(sprull.getMessage())
               .toString()
         );
      }
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw sprvhf.spr_u250C__u222C_/* $VF was: spr┌∬ */(invalidalgorithmparameterexception.getMessage(), invalidalgorithmparameterexception);
      }
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      if (key.getEncoded() == null) {
         throw new InvalidKeyException(
            sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(">R\u0013]\u0012G]D\u000fR\r\u0013\u0016V\u0004\u001f]]\b_\u0011\u0013\u0018]\u001e\\\u0019Z\u0013TS")
         );
      }

      try {
         sprki sprki = this.spr_u2020_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u203C_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u201D_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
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
               .insert(0, sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005=\u00111\u001c6P'\u001fs\u00176\u001e6\u00022\u00046P\u0018$\u0000P \u00150\u00026\u0004iP"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (DestroyFailedException destroyfailedexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(0, sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0013R\u001f_\u0018\u0013\t\\]W\u0018@\tA\u0012J]Z\u0013G\u0018A\u0014^]E\u001c_\bV\u000e\t]"))
               .append(destroyfailedexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprcif sprcif;
      if (this.spr_u2031_ == null) {
         try {
            this.spr_u2031_ = AlgorithmParameters.getInstance(this.spr_u2026_, "BCPQC");
            this.spr_u2031_.init(this.spr_u201D_);
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(exception.toString(), exception);
         }

         sprcif = this;
      } else {
         sprcif = this;
      }

      return sprcif.spr_u2031_;
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u001f'P \u0005#\u0000<\u0002'\u00157P:\u001es\u0011s\u0007!\u0011#\u0000:\u001e4P>\u001f7\u0015")
      );
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new IllegalStateException(
         sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0012G]@\bC\r\\\u000fG\u0018W]Z\u0013\u0013\u001c\u0013\nA\u001cC\rZ\u0013T]^\u0012W\u0018")
      );
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u201D_ = new sprsbi(sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0016#~;\u0004 "));
      } else {
         if (!(algorithmparameterspec instanceof sprsbi)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, this.spr_u2026_)
                  .append(sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("]P\u001c]]\\\u0013_\u0004\u0013\u001cP\u001eV\rG]x)`-R\u000fR\u0010V\tV\u000f`\rV\u001e"))
                  .toString()
            );
         }

         this.spr_u201D_ = (sprsbi)algorithmparameterspec;
         j = i;
      }

      if (j == 3) {
         if (key instanceof sprzsf) {
            this.spr_u203C_ = (sprzsf)key;
            this.spr_u2020_ = new sprzvf(sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom));
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("?=\u001c*P2P"))
                  .append(this.spr_u2026_)
                  .append(
                     sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\rF\u001f_\u0014P]X\u0018J]P\u001c]]Q\u0018\u0013\b@\u0018W]U\u0012A]D\u000fR\rC\u0014]\u001a")
                  )
                  .toString()
            );
         }
      } else if (i == 4) {
         if (key instanceof sprbpf) {
            this.spr_u2018_ = (sprbpf)key;
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("?=\u001c*P2P"))
                  .append(this.spr_u2026_)
                  .append(
                     sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("]C\u000fZ\u000bR\tV]X\u0018J]P\u001c]]Q\u0018\u0013\b@\u0018W]U\u0012A]F\u0013D\u000fR\rC\u0014]\u001a")
                  )
                  .toString()
            );
         }
      } else {
         throw new InvalidParameterException(
            sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "3:\u0000;\u0015!P<\u001e?\ts\u00062\u001c:\u0014s\u0016<\u0002s\u0007!\u0011#\u0000:\u001e4_&\u001e$\u00022\u0000#\u0019=\u0017"
            )
         );
      }
   }
}
