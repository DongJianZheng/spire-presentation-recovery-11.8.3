package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;

public abstract class sprkcb extends spregb {
   public int spr_u2020_;
   public int spr_u2026_;
   public ByteArrayOutputStream spr_u201D_ = new ByteArrayOutputStream();
   public AlgorithmParameterSpec spr_u2031_;

   @Override
   public final AlgorithmParameterSpec spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   public abstract void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException;

   @Override
   public final void spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u203C_ = 1;
      this.spr_u2328__u2046_/* $VF was: spr⌨⁆ */(key, algorithmparameterspec, securerandom);
   }

   public abstract byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException;

   public final void spr_u2122__u2020_/* $VF was: spr™† */(Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "&\u001f\u001b\u0004R\u0014\u001b\u0007\u001a\u0012\u0000W\u001c\u0012\u0017\u0013\u0001W\u0013\u001b\u0015\u0018\u0000\u001e\u0006\u001f\u001fW\u0002\u0016\u0000\u0016\u001f\u0012\u0006\u0012\u0000\u0004R\u0011\u001d\u0005R\u001e\u001c\u001e\u0006\u001e\u0013\u001b\u001b\r\u0013\u0003\u001b\u0018\u001cWZ\u0014\u0013\u0019\u001c\u0018\u0006W\u0010\u0012R\u0019\u0007\u001b\u001e^\\"
            )
         );
      }
   }

   @Override
   public final int spr_u3004__u2046_/* $VF was: spr〄⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      if (abyte1.length < this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j)) {
         throw new ShortBufferException(sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("bqYtXp\rfXbKa_$YkB$^lBvY*"));
      }

      byte[] abyte2;
      System.arraycopy(abyte2 = this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   public void spr_u222F__u2042_/* $VF was: spr∯⁂ */(int i) throws IllegalBlockSizeException {
      int j = i + this.spr_u201D_.size();
      if (this.spr_u203C_ == 1) {
         if (j > this.spr_u2020_) {
            throw new IllegalBlockSizeException(
               new StringBuilder()
                  .insert(
                     0,
                     sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "&\u001f\u0017W\u001e\u0012\u001c\u0010\u0006\u001fR\u0018\u0014W\u0006\u001f\u0017W\u0002\u001b\u0013\u001e\u001c\u0003\u0017\u000f\u0006WZ"
                     )
                  )
                  .append(j)
                  .append(sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rfTpHw\u0004$Dw\rjBp\rwXt]k_pH`\rfT$"))
                  .append(sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u001f\u0017W\u0011\u001e\u0002\u001f\u0017\u0005R_\u001f\u0016\nYR"))
                  .append(this.spr_u2020_)
                  .append(sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rfTpHw\u0004*"))
                  .toString()
            );
         }
      } else if (this.spr_u203C_ == 2 && j != this.spr_u2026_) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(
                  0,
                  sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     ">\u001e\u001b\u0017\u0010\u0013\u001bR\u0014\u001b\u0007\u001a\u0012\u0000\u0003\u0017\u000f\u0006W\u001e\u0012\u001c\u0010\u0006\u001fR_\u0017\u000f\u0002\u0012\u0011\u0003\u0017\u0013R"
                  )
               )
               .append(this.spr_u2026_)
               .append(sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rfTpHw\u0001$Ze^$"))
               .append(j)
               .append(sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0010\u000e\u0006\u0012\u0001^\\"))
               .toString()
         );
      }
   }

   @Override
   public final void spr_u252C__u2046_/* $VF was: spr┬⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u203C_ = 2;
      this.spr_u3004__u2020_/* $VF was: spr〄† */(key, algorithmparameterspec);
   }

   public abstract void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException;

   @Override
   public final int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u201D_.size();
      int k = this.spr_u257C_/* $VF was: spr╼ */();
      return j > k ? 0 : k;
   }

   @Override
   public final byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j != 0) {
         this.spr_u201D_.write(abyte, i, j);
      }

      byte[] abyte1 = new byte[0];
      boolean flag = true;
      return abyte1;
   }

   @Override
   public final int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u203C_ == 1 ? this.spr_u2020_ : this.spr_u2026_;
   }

   public final void spr_u21C6__u2046_/* $VF was: spr⇆⁆ */(Key key) throws InvalidKeyException {
      try {
         this.spr_u252C__u2046_/* $VF was: spr┬⁆ */(key, null);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("PEm^$Nm]lHv\rjHaIw\reAcBvDpEi\rtLvLiHpHv^$Kk_$DjDpDeAmWeYmBj\r,NeCjBp\rfH$CqAh\u0004*")
         );
      }
   }

   @Override
   public final int spr_u2586__u2046_/* $VF was: spr▆⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      return 0;
   }

   public abstract byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException;

   @Override
   public final byte[] spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      this.spr_u222F__u2042_/* $VF was: spr∯⁂ */(j);
      this.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      byte[] abyte1 = this.spr_u201D_.toByteArray();
      this.spr_u201D_.reset();
      switch (this.spr_u203C_) {
         case 1:

            return this.spr_u250B_/* $VF was: spr┋ */(abyte1);
         case 2:
            return this.spr_u2509_/* $VF was: spr┉ */(abyte1);
         default:
            return null;
      }
   }

   public final void spr_u222F__u2046_/* $VF was: spr∯⁆ */(Key key) throws InvalidKeyException {
      try {
         Object object = null;
         this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, null, new SecureRandom());
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "&\u001f\u001b\u0004R\u0014\u001b\u0007\u001a\u0012\u0000W\u001c\u0012\u0017\u0013\u0001W\u0013\u001b\u0015\u0018\u0000\u001e\u0006\u001f\u001fW\u0002\u0016\u0000\u0016\u001f\u0012\u0006\u0012\u0000\u0004R\u0011\u001d\u0005R\u001e\u001c\u001e\u0006\u001e\u0013\u001b\u001b\r\u0013\u0003\u001b\u0018\u001cWZ\u0014\u0013\u0019\u001c\u0018\u0006W\u0010\u0012R\u0019\u0007\u001b\u001e^\\"
            )
         );
      }
   }

   @Override
   public final byte[] spr_u252A_/* $VF was: spr┪ */() {
      return null;
   }

   @Override
   public final void spr_u251A__u2046_/* $VF was: spr┚⁆ */(String s) {
   }

   @Override
   public final void spr_u3181__u2046_/* $VF was: sprㆁ⁆ */(String s) {
   }

   public final void spr_u2555__u2046_/* $VF was: spr╕⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, algorithmparameterspec, new SecureRandom());
   }
}
