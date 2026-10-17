package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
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
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;

public class spruad extends CipherSpi {
   private boolean spr_u2019_;
   private sprhfd spr_u00B6_;
   private sprpmb spr_u201C_;
   private sprhgb spr_u2018_;
   private int spr_u2020_ = -1;
   private sprhgb spr_u2026_;
   private ByteArrayOutputStream spr_u203C_ = new ByteArrayOutputStream();
   private AlgorithmParameters spr_u201D_ = null;
   private SecureRandom spr_u2031_;

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof DHKey) {
         return ((DHKey)key).getParams().getP().bitLength();
      } else {
         throw new IllegalArgumentException(sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d-\u0007b\u0012b7\nS)\u0016;"));
      }
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if (!(s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("6/(!<$1.?"))) {
         if (!s1.equals(sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\t0\u0011F\u00122\u00067\u000b=\u0005"))) {
            if (!s1.equals(sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("03#+W(!<$1.?"))) {
               throw new NoSuchPaddingException(
                  sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0003#\u0017&\u001a,\u0014b\u001d-\u0007b\u00124\u0012+\u001f#\u0011.\u0016b\u0004+\u0007*S\u000b6\u00110+\u0003*\u00160"
                  )
               );
            }
         }
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      spruad spruad;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprpmb.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(
                     0,
                     sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u001b\u0001\u0016\u000e\u0017\u0014X\u0012\u001d\u0003\u0017\u0007\u0016\t\u000b\u0005X\u0010\u0019\u0012\u0019\r\u001d\u0014\u001d\u0012\u000bZX"
                     )
                  )
                  .append(exception.toString())
                  .toString()
            );
         }

         spruad = this;
      } else {
         spruad = this;
      }

      spruad.spr_u201D_ = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u203C_.write(abyte, i, j);
      return 0;
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      spruad spruad;
      if (this.spr_u201D_ == null && this.spr_u201C_ != null) {
         try {
            this.spr_u201D_ = AlgorithmParameters.getInstance(sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b6\u0011"), "BC");
            this.spr_u201D_.init(this.spr_u201C_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         spruad = this;
      } else {
         spruad = this;
      }

      return spruad.spr_u201D_;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u201C_ = sprlqc.spr_u25A6__u2031_/* $VF was: spr▦‱ */(this.spr_u00B6_);
      } else {
         if (!(algorithmparameterspec instanceof sprpmb)) {
            throw new InvalidAlgorithmParameterException(
               sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0015\u0015\u000b\u0014X\u0002\u001d@\b\u0001\u000b\u0013\u001d\u0004X)=3X\u0010\u0019\u0012\u0019\r\u001d\u0014\u001d\u0012\u000b"
               )
            );
         }

         this.spr_u201C_ = (sprpmb)algorithmparameterspec;
         j = i;
      }

      spruad spruad;
      if (j != 1 && i != 3) {
         if (i != 2 && i != 4) {
            throw new InvalidKeyException(sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u00061\u0007b\u0011'S2\u00121\u0000'\u0017b6\u0001S)\u0016;"));
         }

         if (key instanceof DHPrivateKey) {
            this.spr_u2026_ = sprxnc.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
            spruad = this;
         } else {
            if (!(key instanceof sprob)) {
               throw new InvalidKeyException(
                  sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\r\r\u0013\f@\u001a\u0005X\u0010\u0019\u0013\u000b\u0005\u001c@\n\u0005\u001b\t\b\t\u001d\u000e\fG\u000b@\b\u0012\u0011\u0016\u0019\u0014\u001d@<(X\u000b\u001d\u0019X\u0006\u0017\u0012X\u0004\u001d\u0003\n\u0019\b\u0014\u0011\u000f\u0016"
                  )
               );
            }

            sprob sprobxx;
            sprob sprobx = sprobxx = (sprob)key;
            spruad = this;
            this.spr_u2018_ = sprxnc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprobxx.spr_u2155_/* $VF was: spr⅕ */());
            this.spr_u2026_ = sprxnc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprobx.spr_u252B_/* $VF was: spr┫ */());
         }
      } else if (key instanceof DHPublicKey) {
         this.spr_u2026_ = sprxnc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         spruad = this;
      } else {
         if (!(key instanceof sprob)) {
            throw new InvalidKeyException(
               sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "/\u00061\u0007b\u0011'S2\u00121\u0000'\u0017b\u0001'\u0010+\u0003+\u0016,\u0007e\u0000b\u00037\u0011.\u001a!S\u0006;b\u0018'\nb\u0015-\u0001b\u0016,\u00100\n2\u0007+\u001c,"
               )
            );
         }

         sprob sprobxxx;
         sprob sprobx = sprobxxx = (sprob)key;
         spruad = this;
         this.spr_u2026_ = sprxnc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprobxxx.spr_u2155_/* $VF was: spr⅕ */());
         this.spr_u2018_ = sprxnc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprobx.spr_u252B_/* $VF was: spr┫ */());
      }

      spruad.spr_u2031_ = securerandom;
      this.spr_u2020_ = i;
      this.spr_u203C_.reset();
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      byte[] abyte2;
      System.arraycopy(abyte2 = this.engineDoFinal(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   @Override
   public int engineGetBlockSize() {
      return this.spr_u00B6_.spr_u2531_/* $VF was: spr┱ */() != null ? this.spr_u00B6_.spr_u2531_/* $VF was: spr┱ */().spr_u257C_/* $VF was: spr╼ */() : 0;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(
            sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0003\u0019\u000e_\u0014X\b\u0019\u000e\u001c\f\u001d@\u000b\u0015\b\u0010\u0014\t\u001d\u0004X\u0010\u0019\u0012\u0019\r\u001d\u0014\u001d\u0012X\u0013\b\u0005\u001b"
            )
         );
      }
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u203C_.write(abyte, i, j);
      return null;
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (j != 0) {
         this.spr_u203C_.write(abyte, i, j);
      }

      byte[] abyte1 = this.spr_u203C_.toByteArray();
      this.spr_u203C_.reset();
      sprxcd sprxcd = new sprxcd(
         this.spr_u201C_.spr_u2527__u2030_/* $VF was: spr┧‰ */(),
         this.spr_u201C_.spr_u2529__u2030_/* $VF was: spr┩‰ */(),
         this.spr_u201C_.spr_u2506__u2031_/* $VF was: spr┆‱ */(),
         this.spr_u201C_.spr_u2539__u2030_/* $VF was: spr┹‰ */()
      );
      sprzmd sprzmd = ((sprnid)this.spr_u2026_).spr_u25D1_/* $VF was: spr◑ */();
      if (this.spr_u2018_ == null) {
         if (this.spr_u2020_ == 1 || this.spr_u2020_ == 3) {
            sprkfd sprkfd = new sprkfd();
            sprkfd.spr_u250D_/* $VF was: spr┍ */(new sprjid(this.spr_u2031_, sprzmd));
            sprejd sprejd = new sprejd(sprkfd, new sprlvc(this));

            try {
               this.spr_u00B6_.spr_u2593__uFE3C_/* $VF was: spr▓︼ */(this.spr_u2026_, sprxcd, sprejd);
               return this.spr_u00B6_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (Exception exception) {
               throw new BadPaddingException(exception.getMessage());
            }
         } else {
            if (this.spr_u2020_ != 2 && this.spr_u2020_ != 4) {
               throw new IllegalStateException(sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b6\u00110+\u0003*\u00160S,\u001c6S+\u001d+\u0007+\u0012.\u001a1\u0016&"));
            }

            try {
               this.spr_u00B6_.spr_u3028__uFE3C_/* $VF was: spr〨︼ */(this.spr_u2026_, sprxcd, new sprrzc(((sprnid)this.spr_u2026_).spr_u25D1_/* $VF was: spr◑ */()));
               return this.spr_u00B6_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (sprpjd sprpjd) {
               throw new BadPaddingException(sprpjd.getMessage());
            }
         }
      } else {
         try {
            spruad spruad;
            if (this.spr_u2020_ != 1 && this.spr_u2020_ != 3) {
               spruad = this;
               this.spr_u00B6_.spr_u2536__uFE3C_/* $VF was: spr┶︼ */(false, this.spr_u2026_, this.spr_u2018_, sprxcd);
            } else {
               spruad = this;
               this.spr_u00B6_.spr_u2536__uFE3C_/* $VF was: spr┶︼ */(true, this.spr_u2018_, this.spr_u2026_, sprxcd);
            }

            return spruad.spr_u00B6_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
         } catch (Exception exception1) {
            throw new BadPaddingException(exception1.getMessage());
         }
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      String s1;
      if ((s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(".7.="))) {
         this.spr_u2019_ = false;
      } else if (s1.equals(sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006;\u00036\u0011"))) {
         this.spr_u2019_ = true;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0001\u0016G\f@\u000b\u0015\b\u0010\u0017\u0012\f@\u0015\u000f\u001c\u0005X"))
               .append(s)
               .toString()
         );
      }
   }

   @Override
   public int engineGetOutputSize(int i) {
      int j = this.spr_u00B6_.spr_u2444_/* $VF was: spr⑄ */().spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+\u0003*\u00160S,\u001c6S+\u001d+\u0007+\u0012.\u001a1\u0016&"));
      }

      int k = ((DHKey)this.spr_u2026_).getParams().getP().bitLength() / 8 + 1;
      int l;
      spruad spruad;
      if (this.spr_u00B6_.spr_u2531_/* $VF was: spr┱ */() == null) {
         l = i;
         spruad = this;
      } else if (this.spr_u2020_ != 1 && this.spr_u2020_ != 3) {
         if (this.spr_u2020_ != 2 && this.spr_u2020_ != 4) {
            throw new IllegalStateException(
               sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0003\u0011\u0010\u0010\u0005\n@\u0016\u000f\f@\u0011\u000e\u0011\u0014\u0011\u0001\u0014\t\u000b\u0005\u001c"
               )
            );
         }

         spruad = this;
         l = this.spr_u00B6_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i - j - k);
      } else {
         spruad = this;
         l = this.spr_u00B6_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
      }

      if (spruad.spr_u2020_ == 1 || this.spr_u2020_ == 3) {
         return this.spr_u203C_.size() + j + k + l;
      } else if (this.spr_u2020_ != 2 && this.spr_u2020_ != 4) {
         throw new IllegalStateException(sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b6\u00110+\u0003*\u00160S,\u001c6S+\u001d+\u0007+\u0012.\u001a1\u0016&"));
      } else {
         return this.spr_u203C_.size() - j - k + l;
      }
   }

   public spruad(sprhfd sprhfd) {
      this.spr_u201C_ = null;
      this.spr_u2019_ = false;
      this.spr_u2018_ = null;
      this.spr_u00B6_ = sprhfd;
   }
}
