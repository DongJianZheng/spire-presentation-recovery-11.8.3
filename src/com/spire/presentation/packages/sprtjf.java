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

public class sprtjf extends CipherSpi {
   private sprmxf spr_u2018_;
   private final String spr_u2020_;
   private AlgorithmParameters spr_u2026_;
   private sprgrf spr_u203C_;
   private sprvei spr_u201D_;
   private sprukf spr_u2031_;

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   public sprtjf(String s) throws NoSuchAlgorithmException {
      this.spr_u2020_ = s;
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\"\u0007\u0018H\u001f\u001d\u001c\u0018\u0003\u001a\u0018\r\bH\u0005\u0006L\tL\u001f\u001e\t\u001c\u0018\u0005\u0006\u000bH\u0001\u0007\b\r"
         )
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
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u00046\u0001;\u000b5E"))
            .append(s)
            .append(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u001d\u0002\u0003\u0002\u0007\u001b\u0006"))
            .toString()
      );
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder()
            .insert(0, sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0004<\u000b=\u0011r\u0016'\u0015\"\n \u0011r\b=\u00017E"))
            .append(s)
            .toString()
      );
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprtjf sprtjf;
      if (this.spr_u2026_ == null) {
         try {
            this.spr_u2026_ = AlgorithmParameters.getInstance(this.spr_u2020_, "BCPQC");
            this.spr_u2026_.init(this.spr_u201D_);
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(exception.toString(), exception);
         }

         sprtjf = this;
      } else {
         sprtjf = this;
      }

      return sprtjf.spr_u2026_;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new IllegalStateException(
         sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\"\u0007\u0018H\u001f\u001d\u001c\u0018\u0003\u001a\u0018\r\bH\u0005\u0006L\tL\u001f\u001e\t\u001c\u0018\u0005\u0006\u000bH\u0001\u0007\b\r"
         )
      );
   }

   @Override
   public int engineGetKeySize(Key key) {
      return 2048;
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      if (i != 3) {
         throw new InvalidKeyException(sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n<\t+E\u0001 \u00117\u00171\r.\u0017<r\u0016'\u0015\"\n \u00117\u0001"));
      }

      try {
         sprlcg sprlcg = new sprlcg(this.spr_u2031_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte1 = sprlcg.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, sprlcg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */()));
         spryy spryy = sprqye.spr_u2532__u222F_/* $VF was: spr┲∯ */(this.spr_u201D_, abyte1);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, sprlcg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */(), abyte.length);
         return new SecretKeySpec(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte2, 0, abyte2.length), s);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(
                  0,
                  sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0019\u0006\r\n\u0000\rL\u001c\u0003H\t\u0010\u0018\u001a\r\u000b\u0018H'<?H\u001f\r\u000f\u001a\t\u001cVH"
                  )
               )
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (sprull sprull) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u000b3\u0007>\u0000r\u0011=E7\u001d&\u00173\u0006&E\u00191\u0001E!\u00001\u00177\u0011hE"))
               .append(sprull.getMessage())
               .toString()
         );
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u201D_ = new sprsbi(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("));A#;8"));
      } else {
         if (!(algorithmparameterspec instanceof sprvei)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, this.spr_u2020_)
                  .append(
                     sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "E1\u0004<E=\u000b>\u001cr\u00041\u00067\u0015&E\u00191\u000153\u00173\b7\u00117\u0017\u0001\u00157\u0006"
                     )
                  )
                  .toString()
            );
         }

         this.spr_u201D_ = (sprvei)algorithmparameterspec;
         j = i;
      }

      if (j == 3) {
         if (key instanceof sprgrf) {
            this.spr_u203C_ = (sprgrf)key;
            this.spr_u2018_ = new sprmxf(sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom));
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0002\u0004\u0015H\rH"))
                  .append(this.spr_u2020_)
                  .append(sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0015'\u0007>\f1E9\u0000+E1\u0004<E0\u0000r\u0010!\u00006E4\n E%\u00173\u0015\"\f<\u0002"))
                  .toString()
            );
         }
      } else if (i == 4) {
         if (key instanceof sprukf) {
            this.spr_u2031_ = (sprukf)key;
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0002\u0004\u0015H\rH"))
                  .append(this.spr_u2020_)
                  .append(
                     sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\"\u0017;\u00133\u00117E9\u0000+E1\u0004<E0\u0000r\u0010!\u00006E4\n E'\u000b%\u00173\u0015\"\f<\u0002")
                  )
                  .toString()
            );
         }
      } else {
         throw new InvalidParameterException(
            sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+\u0005\u0018\u0004\r\u001eH\u0003\u0006\u0000\u0011L\u001e\r\u0004\u0005\fL\u000e\u0003\u001aL\u001f\u001e\t\u001c\u0018\u0005\u0006\u000bG\u0019\u0006\u001b\u001a\r\u0018\u001c\u0001\u0002\u000f"
            )
         );
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\n&E!\u0010\"\u0015=\u0017&\u00006E;\u000br\u0004r\u0012 \u0004\"\u0015;\u000b5E?\n6\u0000")
      );
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      if (key.getEncoded() == null) {
         throw new InvalidKeyException(
            sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+\r\u0006\u0002\u0007\u0018H\u001b\u001a\r\u0018L\u0003\t\u0011@H\u0002\u001d\u0000\u0004L\r\u0002\u000b\u0003\f\u0005\u0006\u000bF"
            )
         );
      }

      try {
         sprki sprki = this.spr_u2018_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u203C_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         spryy spryy = sprqye.spr_u2507__u222F_/* $VF was: spr┇∯ */(this.spr_u201D_, sprki.spr_u2519__u2013_/* $VF was: spr┙– */());
         byte[] abyte = sprki.spr_u2525__u2013_/* $VF was: spr┥– */();
         sprki.destroy();
         byte[] abyte1 = key.getEncoded();
         byte[] abyte2 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, spryy.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte1, 0, abyte1.length));
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return abyte2;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(0, sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010<\u00040\t7E&\nr\u00027\u000b7\u00173\u00117E\u00191\u0001E!\u00001\u00177\u0011hE"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (DestroyFailedException destroyfailedexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(
                  0,
                  sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0019\u0006\r\n\u0000\rL\u001c\u0003H\b\r\u001f\u001c\u001e\u0007\u0015H\u0005\u0006\u0018\r\u001e\u0001\u0001H\u001a\t\u0000\u001d\t\u001bVH"
                  )
               )
               .append(destroyfailedexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new IllegalStateException(
         sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\n&E!\u0010\"\u0015=\u0017&\u00006E;\u000br\u0004r\u0012 \u0004\"\u0015;\u000b5E?\n6\u0000")
      );
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprtjf sprtjf;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprsbi.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\r\u0006K\u001cL\u0000\r\u0006\b\u0004\tH\u001c\t\u001e\t\u0001\r\u0018\r\u001eH"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }

         sprtjf = this;
      } else {
         sprtjf = this;
      }

      sprtjf.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }
}
