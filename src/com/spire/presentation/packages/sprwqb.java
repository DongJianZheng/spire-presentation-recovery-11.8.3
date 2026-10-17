package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprwqb implements sprfb {
   private AlgorithmParameters spr_u00A7_;
   private sprxdd spr_u2046_;
   private int spr_u2122_;
   private int spr_u2021_;
   private sprnjd spr_u2022_;
   private Class[] spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;

   public byte[] spr_u222F__u2031_/* $VF was: spr∯‱ */(byte[] abyte, int i, int j) {
      int k;
      if ((k = this.spr_u2046_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0) {
         byte[] abyte2 = new byte[k];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         this.spr_u2046_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
         return abyte2;
      } else {
         this.spr_u2046_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, null, 0);
         return null;
      }
   }

   public void spr_u215D__u2030_/* $VF was: spr⅝‰ */(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.spr_u3180__u2030_/* $VF was: sprㆀ‰ */(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(invalidalgorithmparameterexception.getMessage());
      }
   }

   public sprwqb(sprff sprff) {
      Class[] aclass = new Class[4];
      boolean flag = true;
      aclass[0] = IvParameterSpec.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      this.spr_u00AE_ = aclass;
      this.spr_u2122_ = 2;
      this.spr_u2021_ = 1;
      this.spr_u2019_ = 0;
      this.spr_u00A7_ = null;
      this.spr_u2046_ = new sprknd(sprff);
   }

   public void spr_u2581__u2030_/* $VF was: spr▁‰ */(String s) throws NoSuchPaddingException {
      String s1;
      if ((s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("+z5t!q,{\""))) {
         this.spr_u2046_ = new sprxdd(this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
      } else if (s1.equals(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F6U.#-W9R4X:"))
         || s1.equals(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("e.v6\u00025t!q,{\""))
         || s1.equals(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4E2'M'O -W9R4X:"))) {
         this.spr_u2046_ = new sprknd(this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
      } else if (s1.equals(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("2|1}&a6"))) {
         this.spr_u2046_ = new sprhkd(this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
      } else {
         throw new NoSuchPaddingException(
            new StringBuilder()
               .insert(0, spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u001cr\u0019\u007f\u0013q]"))
               .append(s)
               .append(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("E@\u000b^\u000bZ\u0012[K"))
               .toString()
         );
      }
   }

   public byte[] spr_u2103__u2030_/* $VF was: spr℃‰ */(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      int k = 0;
      byte[] abyte3 = new byte[this.spr_u3181__u2030_/* $VF was: sprㆁ‰ */(j)];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      if (j != 0) {
         k = this.spr_u2046_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
      }

      try {
         k += this.spr_u2046_.spr_u257E_/* $VF was: spr╾ */(abyte1, k);
      } catch (sprjkd sprjkd) {
         throw new IllegalBlockSizeException(sprjkd.getMessage());
      } catch (sprpjd sprpjd) {
         throw new BadPaddingException(sprpjd.getMessage());
      }

      abyte3 = new byte[k];
      flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte1, 0, abyte2, 0, k);
      return abyte2;
   }

   public void spr_u2555__u2030_/* $VF was: spr╕‰ */(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null) {
         int j;
         int k = j = 0;

         while (true) {
            if (k != this.spr_u00AE_.length) {
               try {
                  algorithmparameterspec = algorithmparameters.getParameterSpec(this.spr_u00AE_[j]);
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
               new StringBuilder()
                  .insert(0, spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ew\u00131\t6\u0015w\u0013r\u0011s]f\u001cd\u001c{\u0018b\u0018d]"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }
      }

      this.spr_u00A7_ = algorithmparameters;
      this.spr_u3180__u2030_/* $VF was: sprㆀ‰ */(i, key, algorithmparameterspec, securerandom);
   }

   public void spr_u257B__u2030_/* $VF was: spr╻‰ */(String s) {
      String s1;
      if ((s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */(" v'"))) {
         this.spr_u2019_ = 0;
         this.spr_u2046_ = new sprknd(this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
      } else if (s1.equals(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">T>"))) {
         this.spr_u2019_ = this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */();
         this.spr_u2046_ = new sprknd(new sprgnd(this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */()));
      } else if (s1.startsWith(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("*s'"))) {
         this.spr_u2019_ = this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */();
         if (s1.length() != 3) {
            int j = Integer.parseInt(s1.substring(3));
            this.spr_u2046_ = new sprknd(new sprwid(this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), j));
         } else {
            this.spr_u2046_ = new sprknd(new sprwid(this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), 8 * this.spr_u2046_.spr_u257C_/* $VF was: spr╼ */()));
         }
      } else if (s1.startsWith(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">P?"))) {
         this.spr_u2019_ = this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */();
         if (s1.length() != 3) {
            int i = Integer.parseInt(s1.substring(3));
            this.spr_u2046_ = new sprknd(new sprcgd(this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), i));
         } else {
            this.spr_u2046_ = new sprknd(new sprcgd(this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), 8 * this.spr_u2046_.spr_u257C_/* $VF was: spr╼ */()));
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006T\u000b\u0012\u0011\u0015\u0016@\u0015E\nG\u0011\u0015\bZ\u0001PE"))
               .append(s)
               .toString()
         );
      }
   }

   public Key spr_u2556__u2030_/* $VF was: spr╖‰ */(byte[] abyte, String s, int i) throws InvalidKeyException {
      byte[] abyte1 = null;

      try {
         abyte1 = this.spr_u2103__u2030_/* $VF was: spr℃‰ */(abyte, 0, abyte.length);
      } catch (BadPaddingException badpaddingexception) {
         throw new InvalidKeyException(badpaddingexception.getMessage());
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new InvalidKeyException(illegalblocksizeexception.getMessage());
      }

      if (i == 3) {
         return new SecretKeySpec(abyte1, s);
      }

      try {
         KeyFactory keyfactory = KeyFactory.getInstance(s, "BC");
         if (i == 1) {
            return keyfactory.generatePublic(new X509EncodedKeySpec(abyte1));
         }

         if (i == 2) {
            return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(abyte1));
         }
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(x\u0016x\u0012a\u00136\u0016s\u00046\to\rs]"))
               .append(nosuchproviderexception.getMessage())
               .toString()
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("0[\u000e[\nB\u000b\u0015\u000eP\u001c\u0015\u0011L\u0015PE"))
               .append(nosuchalgorithmexception.getMessage())
               .toString()
         );
      } catch (InvalidKeySpecException invalidkeyspecexception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(x\u0016x\u0012a\u00136\u0016s\u00046\to\rs]"))
               .append(invalidkeyspecexception.getMessage())
               .toString()
         );
      }

      throw new InvalidKeyException(
         new StringBuilder().insert(0, sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("0[\u000e[\nB\u000b\u0015\u000eP\u001c\u0015\u0011L\u0015PE")).append(i).toString()
      );
   }

   public sprwqb(sprff sprff, int i, int j, int k, int l) {
      Class[] aclass = new Class[4];
      boolean flag = true;
      aclass[0] = IvParameterSpec.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      this.spr_u00AE_ = aclass;
      this.spr_u2122_ = 2;
      this.spr_u2021_ = 1;
      this.spr_u2019_ = 0;
      this.spr_u00A7_ = null;
      this.spr_u2046_ = new sprknd(sprff);
      this.spr_u2122_ = i;
      this.spr_u2021_ = j;
      this.spr_u00B6_ = k;
      this.spr_u00A9_ = l;
   }

   public int spr_u2519__u2031_/* $VF was: spr┙‱ */() {
      return this.spr_u2046_.spr_u257C_/* $VF was: spr╼ */();
   }

   public void spr_u3180__u2030_/* $VF was: sprㆀ‰ */(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      sprt sprt;
      sprwqb sprwqb;
      label76: {
         if (key instanceof sprmpb) {
            sprt = sprjjb.spr_u2502__u2031_/* $VF was: spr│‱ */(
               (sprmpb)key,
               algorithmparameterspec,
               this.spr_u2122_,
               this.spr_u2021_,
               this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */(),
               this.spr_u00B6_,
               this.spr_u00A9_
            );
            if (this.spr_u00A9_ != 0) {
               this.spr_u2022_ = (sprnjd)sprt;
               sprwqb = this;
               break label76;
            }
         } else {
            if (algorithmparameterspec == null) {
               sprt = new sprnld(key.getEncoded());
               sprwqb = this;
               break label76;
            }

            if (algorithmparameterspec instanceof IvParameterSpec) {
               if (this.spr_u2019_ != 0) {
                  sprt = new sprnjd(new sprnld(key.getEncoded()), ((IvParameterSpec)algorithmparameterspec).getIV());
                  this.spr_u2022_ = (sprnjd)sprt;
                  sprwqb = this;
               } else {
                  sprt = new sprnld(key.getEncoded());
                  sprwqb = this;
               }
               break label76;
            }

            if (algorithmparameterspec instanceof RC2ParameterSpec) {
               RC2ParameterSpec rc2parameterspec = (RC2ParameterSpec)algorithmparameterspec;
               sprt = new sprkkd(key.getEncoded(), ((RC2ParameterSpec)algorithmparameterspec).getEffectiveKeyBits());
               if (rc2parameterspec.getIV() != null && this.spr_u2019_ != 0) {
                  sprt = new sprnjd(sprt, rc2parameterspec.getIV());
                  this.spr_u2022_ = (sprnjd)sprt;
               }
            } else {
               if (!(algorithmparameterspec instanceof RC5ParameterSpec)) {
                  throw new InvalidAlgorithmParameterException(
                     sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010[\u000e[\nB\u000b\u0015\u0015T\u0017T\bP\u0011P\u0017\u0015\u0011L\u0015PK")
                  );
               }

               RC5ParameterSpec rc5parameterspec = (RC5ParameterSpec)algorithmparameterspec;
               sprt = new sprild(key.getEncoded(), ((RC5ParameterSpec)algorithmparameterspec).getRounds());
               if (rc5parameterspec.getWordSize() != 32) {
                  throw new IllegalArgumentException(
                     spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u001ew\u00136\u0012x\u0011o]w\u001eu\u0018f\t6/UH6\ny\u000fr]e\u0014l\u00186N$]>\u001cb]b\u0015s]{\u0012{\u0018x\t8S8T"
                     )
                  );
               }

               if (rc5parameterspec.getIV() != null && this.spr_u2019_ != 0) {
                  sprt = new sprnjd(sprt, rc5parameterspec.getIV());
                  this.spr_u2022_ = (sprnjd)sprt;
               }
            }
         }

         sprwqb = this;
      }

      int j;
      if (sprwqb.spr_u2019_ != 0 && !(sprt instanceof sprnjd)) {
         if (securerandom == null) {
            securerandom = new SecureRandom();
         }

         if (i != 1 && i != 3) {
            throw new InvalidAlgorithmParameterException(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013y]_+6\u000es\t6\n~\u0018x]y\u0013s]s\u0005f\u0018u\ts\u0019"));
         }

         byte[] abyte1 = new byte[this.spr_u2019_];
         boolean flag = true;
         byte[] abyte = abyte1;
         securerandom.nextBytes(abyte);
         this.spr_u2022_ = (sprnjd)(sprt = new sprnjd(sprt, abyte));
         j = i;
      } else {
         j = i;
      }

      switch (j) {
         case 1:
         case 3:

            this.spr_u2046_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
            return;
         case 2:
         case 4:
            this.spr_u2046_.spr_u2510_/* $VF was: spr┐ */(false, sprt);
            return;
         default:
            System.out.println(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000P\u0000^D"));
      }
   }

   public int spr_u233B__u2031_/* $VF was: spr⌻‱ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      return this.spr_u2046_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
   }

   public int spr_u2588__u2030_/* $VF was: spr█‰ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException {
      int l = 0;
      if (j != 0) {
         l = this.spr_u2046_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
      }

      try {
         return l + this.spr_u2046_.spr_u257E_/* $VF was: spr╾ */(abyte1, k + l);
      } catch (sprjkd sprjkd) {
         throw new IllegalBlockSizeException(sprjkd.getMessage());
      } catch (sprpjd sprpjd) {
         throw new BadPaddingException(sprpjd.getMessage());
      }
   }

   public int spr_u3181__u2030_/* $VF was: sprㆁ‰ */(int i) {
      return this.spr_u2046_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
   }

   public byte[] spr_u2020__u2031_/* $VF was: spr†‱ */(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      byte[] abyte;
      if ((abyte = key.getEncoded()) == null) {
         throw new InvalidKeyException(
            spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">w\u0013x\u0012b]a\u000fw\r6\u0016s\u0004:]x\bz\u00116\u0018x\u001ey\u0019\u007f\u0013qS")
         );
      }

      try {
         return this.spr_u2103__u2030_/* $VF was: spr℃‰ */(abyte, 0, abyte.length);
      } catch (BadPaddingException badpaddingexception) {
         throw new IllegalBlockSizeException(badpaddingexception.getMessage());
      }
   }

   public int spr_u06E9__u2031_/* $VF was: spr۩‱ */(Key key) {
      return key.getEncoded().length;
   }

   public byte[] spr_u215B__u2030_/* $VF was: spr⅛‰ */() {
      return this.spr_u2022_ != null ? this.spr_u2022_.spr_u252A_/* $VF was: spr┪ */() : null;
   }

   public AlgorithmParameters spr_u250F__u2030_/* $VF was: spr┏‰ */() {
      sprwqb sprwqb;
      if (this.spr_u00A7_ == null && this.spr_u2022_ != null) {
         String s;
         if ((s = this.spr_u2046_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */()).indexOf(47) >= 0) {
            s = s.substring(0, s.indexOf(47));
         }

         try {
            this.spr_u00A7_ = AlgorithmParameters.getInstance(s, "BC");
            this.spr_u00A7_.init(this.spr_u2022_.spr_u252A_/* $VF was: spr┪ */());
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprwqb = this;
      } else {
         sprwqb = this;
      }

      return sprwqb.spr_u00A7_;
   }
}
