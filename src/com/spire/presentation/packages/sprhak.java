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
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;

public class sprhak extends sprcqj {
   private sprvsk spr_u203B_;
   private ByteArrayOutputStream spr_u00A7_;
   private int spr_u2046_;
   private final sprduk spr_u2122_;
   private sprzgi spr_u2021_;
   private int spr_u2022_;
   private final sprrr spr_u00AE_ = new sprdki();
   private boolean spr_u00A9_;
   private spryye spr_u2019_;
   private final int spr_u00B6_;
   private static final sprqjm spr_u201C_ = new sprqjm();
   private final spraq spr_u2018_;
   private spryye spr_u2020_;
   private final int spr_u2026_;
   private final sprvhl spr_u203C_;
   private SecureRandom spr_u201D_;
   private AlgorithmParameters spr_u2031_;

   @Override
   public int engineGetOutputSize(int i) {
      if (this.spr_u2020_ == null) {
         throw new IllegalStateException(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00041\u00170\u0002*G6\b,G1\t1\u00131\u00064\u000e+\u0002<"));
      }

      int j = this.spr_u203B_.spr_u2444_/* $VF was: spr⑄ */().spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      int k;
      sprhak sprhak;
      if (this.spr_u2019_ == null) {
         sprgxh sprgxh = ((sprmuk)this.spr_u2020_).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */();
         sprhak = this;
         int i1 = (sprgxh.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
         k = 2 * i1;
      } else {
         k = 0;
         sprhak = this;
      }

      int j1 = sprhak.spr_u00A7_.size() + i;
      int l;
      if (this.spr_u203B_.spr_u2531_/* $VF was: spr┱ */() == null) {
         l = j1;
         sprhak = this;
      } else if (this.spr_u2022_ != 1 && this.spr_u2022_ != 3) {
         if (this.spr_u2022_ != 2 && this.spr_u2022_ != 4) {
            throw new IllegalStateException(
               sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0019j\u0018\u007f\u0002:\u001eu\u0004:\u0019t\u0019n\u0019{\u001cs\u0003\u007f\u0014")
            );
         }

         sprhak = this;
         l = this.spr_u203B_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j1 - j - k);
      } else {
         sprhak = this;
         l = this.spr_u203B_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j1);
      }

      if (sprhak.spr_u2022_ == 1 || this.spr_u2022_ == 3) {
         return j + k + l;
      } else if (this.spr_u2022_ != 2 && this.spr_u2022_ != 4) {
         throw new IllegalStateException(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00041\u00170\u0002*G6\b,G1\t1\u00131\u00064\u000e+\u0002<"));
      } else {
         return l;
      }
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u00A7_.write(abyte, i, j);
      return null;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0013{\u001et\u001fnPr\u0011t\u0014v\u0015:\u0003o\u0000j\u001cs\u0015~Pj\u0011h\u0011w\u0015n\u0015hPi\u0000\u007f\u0013 P"
                  )
               )
               .append(invalidalgorithmparameterexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (j != 0) {
         this.spr_u00A7_.write(abyte, i, j);
      }

      byte[] abyte1 = this.spr_u00A7_.toByteArray();
      this.spr_u00A7_.reset();
      sprqxk sprqxk = ((sprmuk)this.spr_u2020_).spr_u25D1_/* $VF was: spr◑ */();
      if (this.spr_u2022_ == 1 || this.spr_u2022_ == 3) {
         sprqal sprqal = new sprqal();
         sprqal.spr_u253A_/* $VF was: spr┺ */(new sprftk(sprqxk, this.spr_u201D_));
         boolean flag = this.spr_u2021_.spr_u2594__u233E_/* $VF was: spr▔⌾ */();
         sprhml sprhml = new sprpyk(sprqal, new sprxvj(this, flag)).spr_u2023_/* $VF was: spr‣ */();
         this.spr_u203C_.spr_u2547__u2013_/* $VF was: spr╇– */(sprhml.spr_u2542__u21A1_/* $VF was: spr╂↡ */().spr_u252B_/* $VF was: spr┫ */());
         byte[] abyte6 = spr_u201C_.spr_u250D__u21AE_/* $VF was: spr┍↮ */(
            this.spr_u203C_.spr_u2531__u2013_/* $VF was: spr┱– */(this.spr_u2020_), spr_u201C_.spr_u254B__u2500_/* $VF was: spr╋─ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */())
         );
         byte[] abyte11 = new byte[j + this.spr_u2026_];
         boolean flag2 = true;
         byte[] abyte7 = abyte11;
         this.spr_u2122_.spr_u2590__u2013_/* $VF was: spr▐– */(new sprook(abyte6, this.spr_u2021_.spr_u2529__u232D_/* $VF was: spr┩⌭ */()));
         this.spr_u2122_.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte7, 0, abyte7.length);
         byte[] abyte10 = new byte[j + this.spr_u00B6_];
         boolean flag1 = true;
         byte[] abyte8 = abyte10;
         int j1 = 0;

         for (int l1 = j1; l1 != j; l1 = j1) {
            int j2 = j1;
            byte b1 = (byte)(abyte[i + j1] ^ abyte7[j1]);
            j1++;
            abyte8[j2] = b1;
         }

         sprtpk sprtpkx = new sprtpk(abyte7, j, abyte7.length - j);
         this.spr_u2018_.spr_u2547__u2013_/* $VF was: spr╇– */(sprtpkx);
         this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(abyte8, 0, j);
         abyte10 = new byte[this.spr_u2018_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
         flag1 = true;
         byte[] abyte9 = abyte10;
         this.spr_u2018_.spr_u257E_/* $VF was: spr╾ */(abyte9, 0);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(sprtpkx.spr_u2447_/* $VF was: spr⑇ */());
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte7);
         System.arraycopy(abyte9, 0, abyte8, j, this.spr_u00B6_);
         return sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(sprhml.spr_u3020__u21A1_/* $VF was: spr〠↡ */(), abyte8);
      } else {
         if (this.spr_u2022_ != 2 && this.spr_u2022_ != 4) {
            throw new IllegalStateException(
               sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0019j\u0018\u007f\u0002:\u001eu\u0004:\u0019t\u0019n\u0019{\u001cs\u0003\u007f\u0014")
            );
         }

         sprzuk sprzuk;
         sprgxh sprgxh = (sprzuk = (sprzuk)this.spr_u2020_).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */();
         int k = (sprgxh.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
         int k2;
         if (abyte[i] == 4) {
            k = 1 + 2 * k;
            k2 = j;
         } else {
            k++;
            k2 = j;
         }

         int l = k2 - (k + this.spr_u00B6_);
         spreuh spreuh = sprgxh.spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + k));
         this.spr_u203C_.spr_u2547__u2013_/* $VF was: spr╇– */(this.spr_u2020_);
         byte[] abyte2 = spr_u201C_.spr_u250D__u21AE_/* $VF was: spr┍↮ */(
            this.spr_u203C_.spr_u2531__u2013_/* $VF was: spr┱– */(new sprnzk(spreuh, sprzuk.spr_u25D1_/* $VF was: spr◑ */())),
            spr_u201C_.spr_u254B__u2500_/* $VF was: spr╋─ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */())
         );
         byte[] abyte13 = new byte[l + this.spr_u2026_];
         boolean flag3 = true;
         byte[] abyte3 = abyte13;
         this.spr_u2122_.spr_u2590__u2013_/* $VF was: spr▐– */(new sprook(abyte2, this.spr_u2021_.spr_u2529__u232D_/* $VF was: spr┩⌭ */()));
         this.spr_u2122_.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte3, 0, abyte3.length);
         byte[] abyte12 = new byte[l];
         int l2 = 1;
         byte[] abyte4 = abyte12;
         int i1 = 0;

         for (int k1 = i1; k1 != abyte4.length; k1 = i1) {
            l2 = i + k;
            int i2 = i1;
            byte b0 = (byte)(abyte[l2 + i1] ^ abyte3[i1]);
            i1++;
            abyte4[i2] = b0;
         }

         sprtpk sprtpk = new sprtpk(abyte3, l, abyte3.length - l);
         this.spr_u2018_.spr_u2547__u2013_/* $VF was: spr╇– */(sprtpk);
         this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(abyte, i + k, abyte4.length);
         abyte13 = new byte[this.spr_u2018_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
         flag3 = true;
         byte[] abyte5 = abyte13;
         this.spr_u2018_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte3);
         if (!sproze.spr_u224C__u222D_/* $VF was: spr≌∭ */(this.spr_u00B6_, abyte5, 0, abyte, i + (j - this.spr_u00B6_))) {
            throw new BadPaddingException(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0006;G>\u000e=\u000b<"));
         } else {
            return abyte4;
         }
      }
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder().insert(0, sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u00066@,G+\u0012(\u00177\u0015,G5\b<\u0002x")).append(s).toString()
      );
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      byte[] abyte2;
      System.arraycopy(abyte2 = this.engineDoFinal(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0011~\u0014s\u001e}Pt\u001fnP{\u0006{\u0019v\u0011x\u001c\u007fPm\u0019n\u0018:9_#Y\u0019j\u0018\u007f\u0002")
      );
   }

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof sprzg) {
         return ((sprzg)key).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */();
      } else {
         throw new IllegalArgumentException(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\b,G9\tx\"\u001bG3\u0002!"));
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprhak sprhak;
      if (this.spr_u2031_ == null && this.spr_u2021_ != null) {
         try {
            this.spr_u2031_ = this.spr_u00AE_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("9_#"));
            this.spr_u2031_.init(this.spr_u2021_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprhak = this;
      } else {
         sprhak = this;
      }

      return sprhak.spr_u2031_;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
      this.spr_u2019_ = null;
      this.spr_u2021_ = (sprzgi)algorithmparameterspec;
      sprhak sprhak;
      if (i != 1 && i != 3) {
         if (i != 2 && i != 4) {
            throw new InvalidKeyException(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0012+\u0013x\u0005=G(\u0006+\u0014=\u0003x\"\u001bG3\u0002!"));
         }

         if (!(key instanceof PrivateKey)) {
            throw new InvalidKeyException(
               sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "w\u0005i\u0004:\u0012\u007fPj\u0011i\u0003\u007f\u0014:\u0002\u007f\u0013s\u0000s\u0015t\u0004=\u0003:\u0000h\u0019l\u0011n\u0015:5YPq\u0015cP|\u001fhP~\u0015y\u0002c\u0000n\u0019u\u001e"
               )
            );
         }

         this.spr_u2020_ = sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         sprhak = this;
      } else {
         if (!(key instanceof PublicKey)) {
            throw new InvalidKeyException(
               sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "5\u0012+\u0013x\u0005=G(\u0006+\u0014=\u0003x\u0015=\u00041\u00171\u00026\u0013\u007f\u0014x\u0017-\u00054\u000e;G\u001d$x\f=\u001ex\u00017\u0015x\u00026\u0004*\u001e(\u00131\b6"
               )
            );
         }

         this.spr_u2020_ = sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprhak = this;
      }

      sprhak.spr_u201D_ = securerandom;
      this.spr_u2022_ = i;
      this.spr_u00A7_.reset();
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u00A7_.write(abyte, i, j);
      return 0;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprhak sprhak;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprcsh.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(
                     0, sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013{\u001et\u001fnPh\u0015y\u001f}\u001es\u0003\u007fPj\u0011h\u0011w\u0015n\u0015h\u0003 P")
                  )
                  .append(exception.toString())
                  .toString()
            );
         }

         sprhak = this;
      } else {
         sprhak = this;
      }

      sprhak.spr_u2031_ = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   public sprhak(sprvhl sprvhl, sprduk sprduk, spraq spraq, int i, int j) {
      this.spr_u2022_ = -1;
      this.spr_u00A7_ = new ByteArrayOutputStream();
      this.spr_u2031_ = null;
      this.spr_u2021_ = null;
      this.spr_u00A9_ = false;
      this.spr_u2019_ = null;
      this.spr_u203C_ = sprvhl;
      this.spr_u2122_ = sprduk;
      this.spr_u2018_ = spraq;
      this.spr_u2026_ = i;
      this.spr_u00B6_ = j;
   }
}
