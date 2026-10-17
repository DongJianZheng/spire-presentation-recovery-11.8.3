package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartTextArea;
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

public class sprumf extends CipherSpi {
   private final String spr_u2018_;
   private AlgorithmParameters spr_u2020_;
   private sprwnf spr_u2026_;
   private sprsbi spr_u203C_;
   private sprbag spr_u201D_;
   private sprwpf spr_u2031_;

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?\u0013p\u0014%\u0017 \b\"\u00135\u0003p\u000e>G1G'\u00151\u0017 \u000e>\u0000p\n?\u00035")
      );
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
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      if (i != 3) {
         throw new InvalidKeyException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014l\u0017{[Q>A)G/]0G\"\"\bw\u000br\u0014p\u000fg\u001f"));
      }

      try {
         sprmyf sprmyf = new sprmyf(this.spr_u2031_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte1 = sprmyf.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, sprmyf.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */()));
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u203C_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
         sprtpk sprtpk = new sprtpk(abyte1);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtpk);
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, sprmyf.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */(), abyte.length);
         SecretKeySpec secretkeyspec = new SecretKeySpec(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte2, 0, abyte2.length), s);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
         return secretkeyspec;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012>\u00062\u000b5G$\bp\u0002(\u0013\"\u00063\u0013p,\u00044p\u00145\u0004\"\u0002$]p"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (sprull sprull) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0015c\u0019n\u001e\"\u000fm[g\u0003v\tc\u0018v[I/Q[q\u001ea\tg\u000f8["))
               .append(sprull.getMessage())
               .toString()
         );
      }
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new IllegalStateException(
         sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?\u0013p\u0014%\u0017 \b\"\u00135\u0003p\u000e>G1G'\u00151\u0017 \u000e>\u0000p\n?\u00035")
      );
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprumf sprumf;
      if (this.spr_u2020_ == null) {
         try {
            this.spr_u2020_ = AlgorithmParameters.getInstance(this.spr_u2018_, "BCPQC");
            this.spr_u2020_.init(this.spr_u203C_);
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(exception.toString(), exception);
         }

         sprumf = this;
      } else {
         sprumf = this;
      }

      return sprumf.spr_u2020_;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u203C_ = new sprsbi(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */(":G(/0U+"));
      } else {
         if (!(algorithmparameterspec instanceof sprsbi)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, this.spr_u2018_)
                  .append(sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u00041\tp\b>\u000b)G1\u00043\u0002 \u0013p,\u00044\u0000\u0006\"\u0006=\u0002$\u0002\"4 \u00023"))
                  .toString()
            );
         }

         this.spr_u203C_ = (sprsbi)algorithmparameterspec;
         j = i;
      }

      if (j == 3) {
         if (key instanceof sprwnf) {
            this.spr_u2026_ = (sprwnf)key;
            this.spr_u201D_ = new sprbag(sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom));
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("4l\u0017{[c["))
                  .append(this.spr_u2018_)
                  .append(
                     sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "G \u00122\u000b9\u0004p\f5\u001ep\u00041\tp\u00055G%\u00145\u0003p\u0001?\u0015p\u0010\"\u0006 \u00179\t7"
                     )
                  )
                  .toString()
            );
         }
      } else if (i == 4) {
         if (key instanceof sprwpf) {
            this.spr_u2031_ = (sprwpf)key;
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("4l\u0017{[c["))
                  .append(this.spr_u2018_)
                  .append(
                     sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "p\u0017\"\u000e&\u0006$\u0002p\f5\u001ep\u00041\tp\u00055G%\u00145\u0003p\u0001?\u0015p\u0012>\u0010\"\u0006 \u00179\t7"
                     )
                  )
                  .toString()
            );
         }
      } else {
         throw new InvalidParameterException(
            ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8k\u000bj\u001ep[m\u0015n\u0002\"\rc\u0017k\u001f\"\u001dm\t\"\fp\u001ar\u000bk\u0015eTw\u0015u\tc\u000br\u0012l\u001c"
            )
         );
      }
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      if (key.getEncoded() == null) {
         throw new InvalidKeyException(sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0006>\t?\u0013p\u0010\"\u0006 G;\u0002)Kp\t%\u000b<G5\t3\b4\u000e>\u0000~"));
      }

      try {
         sprki sprki = this.spr_u201D_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u2026_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u203C_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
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
               .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000el\u001a`\u0017g[v\u0014\"\u001cg\u0015g\tc\u000fg[I/Q[q\u001ea\tg\u000f8["))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (DestroyFailedException destroyfailedexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(
                  0, sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012>\u00062\u000b5G$\bp\u00035\u0014$\u0015?\u001ep\u000e>\u00135\u00159\np\u00111\u000b%\u0002#]p")
               )
               .append(destroyfailedexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   public sprumf(String s) throws NoSuchAlgorithmException {
      this.spr_u2018_ = s;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001af\u001fk\u0015e["))
            .append(s)
            .append(sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */("G%\t;\t?\u0010>"))
            .toString()
      );
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprumf sprumf;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprsbi.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018c\u0015%\u000f\"\u0013c\u0015f\u0017g[r\u001ap\u001ao\u001ev\u001ep["))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }

         sprumf = this;
      } else {
         sprumf = this;
      }

      sprumf.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder().insert(0, sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */("$1\t>\b$G#\u0012 \u0017?\u0015$G=\b4\u0002p")).append(s).toString()
      );
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0014v[q\u000er\u000bm\tv\u001ef[k\u0015\"\u001a\"\fp\u001ar\u000bk\u0015e[o\u0014f\u001e")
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

   @Override
   public int engineGetKeySize(Key key) {
      return 2048;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new IllegalStateException(
         sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?\u0013p\u0014%\u0017 \b\"\u00135\u0003p\u000e>G1G'\u00151\u0017 \u000e>\u0000p\n?\u00035")
      );
   }
}
