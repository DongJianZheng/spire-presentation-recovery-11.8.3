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

public class sprhgi implements sprnw {
   private int spr_u2046_;
   private sprkpk spr_u2122_;
   private int spr_u2021_;
   private Class[] spr_u2022_;
   private AlgorithmParameters spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private sprirk spr_u2031_;

   public sprhgi(sprmr sprmr, int i, int j, int k, int l) {
      Class[] aclass = new Class[4];
      boolean flag = true;
      aclass[0] = IvParameterSpec.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      this.spr_u2022_ = aclass;
      this.spr_u2046_ = 2;
      this.spr_u00A9_ = 1;
      this.spr_u2021_ = 0;
      this.spr_u00AE_ = null;
      this.spr_u2031_ = new sprgrk(sprmr);
      this.spr_u2046_ = i;
      this.spr_u00A9_ = j;
      this.spr_u00B6_ = k;
      this.spr_u2019_ = l;
   }

   public int spr_u233B__u2031_/* $VF was: spr⌻‱ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      return this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
   }

   public byte[] spr_u222F__u2031_/* $VF was: spr∯‱ */(byte[] abyte, int i, int j) {
      int k;
      if ((k = this.spr_u2031_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0) {
         byte[] abyte2 = new byte[k];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
         return abyte2;
      } else {
         this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, null, 0);
         return null;
      }
   }

   public void spr_u257B__u2030_/* $VF was: spr╻‰ */(String s) {
      String s1;
      if ((s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00076\u0000"))) {
         this.spr_u2021_ = 0;
         this.spr_u2031_ = new sprgrk(this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
      } else if (s1.equals(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("%.%"))) {
         this.spr_u2021_ = this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */();
         this.spr_u2031_ = new sprgrk(new sprhqk(this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */()));
      } else if (s1.startsWith(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r3\u0000"))) {
         this.spr_u2021_ = this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */();
         if (s1.length() != 3) {
            int j = Integer.parseInt(s1.substring(3));
            this.spr_u2031_ = new sprgrk(new sprbwk(this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), j));
         } else {
            this.spr_u2031_ = new sprgrk(new sprbwk(this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), 8 * this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */()));
         }
      } else if (s1.startsWith(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("%*$"))) {
         this.spr_u2021_ = this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */();
         if (s1.length() != 3) {
            int i = Integer.parseInt(s1.substring(3));
            this.spr_u2031_ = new sprgrk(new spretk(this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), i));
         } else {
            this.spr_u2031_ = new sprgrk(new spretk(this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), 8 * this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */()));
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0014,R6U1\u00002\u0005-\u00076U/\u001a&\u0010b")).append(s).toString()
         );
      }
   }

   public AlgorithmParameters spr_u250F__u2030_/* $VF was: spr┏‰ */() {
      sprhgi sprhgi;
      if (this.spr_u00AE_ == null && this.spr_u2122_ != null) {
         String s;
         if ((s = this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */()).indexOf(47) >= 0) {
            s = s.substring(0, s.indexOf(47));
         }

         try {
            this.spr_u00AE_ = AlgorithmParameters.getInstance(s, "BC");
            this.spr_u00AE_.init(this.spr_u2122_.spr_u252A_/* $VF was: spr┪ */());
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprhgi = this;
      } else {
         sprhgi = this;
      }

      return sprhgi.spr_u00AE_;
   }

   public int spr_u06E9__u2031_/* $VF was: spr۩‱ */(Key key) {
      return key.getEncoded().length;
   }

   public byte[] spr_u2103__u2030_/* $VF was: spr℃‰ */(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      int k = 0;
      byte[] abyte3 = new byte[this.spr_u3181__u2030_/* $VF was: sprㆁ‰ */(j)];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      if (j != 0) {
         k = this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
      }

      try {
         k += this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, k);
      } catch (sprddl sprddl) {
         throw new IllegalBlockSizeException(sprddl.getMessage());
      } catch (sprull sprull) {
         throw new BadPaddingException(sprull.getMessage());
      }

      abyte3 = new byte[k];
      flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte1, 0, abyte2, 0, k);
      return abyte2;
   }

   public int spr_u3181__u2030_/* $VF was: sprㆁ‰ */(int i) {
      return this.spr_u2031_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
   }

   public void spr_u215D__u2030_/* $VF was: spr⅝‰ */(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.spr_u3180__u2030_/* $VF was: sprㆀ‰ */(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(invalidalgorithmparameterexception.getMessage());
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
               .insert(0, sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002\r\u0002\t\u001b\bL\r\t\u001fL\u0012\u0015\u0016\tF"))
               .append(nosuchproviderexception.getMessage())
               .toString()
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001b)\u001b-\u0002,U)\u0010;U6\f2\u0010b"))
               .append(nosuchalgorithmexception.getMessage())
               .toString()
         );
      } catch (InvalidKeySpecException invalidkeyspecexception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002\r\u0002\t\u001b\bL\r\t\u001fL\u0012\u0015\u0016\tF"))
               .append(invalidkeyspecexception.getMessage())
               .toString()
         );
      }

      throw new InvalidKeyException(
         new StringBuilder().insert(0, sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001b)\u001b-\u0002,U)\u0010;U6\f2\u0010b")).append(i).toString()
      );
   }

   public byte[] spr_u215B__u2030_/* $VF was: spr⅛‰ */() {
      return this.spr_u2122_ != null ? this.spr_u2122_.spr_u252A_/* $VF was: spr┪ */() : null;
   }

   public void spr_u2555__u2030_/* $VF was: spr╕‰ */(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null) {
         int j;
         int k = j = 0;

         while (true) {
            if (k != this.spr_u2022_.length) {
               try {
                  algorithmparameterspec = algorithmparameters.getParameterSpec(this.spr_u2022_[j]);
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
                  .insert(0, sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\r\bK\u0012L\u000e\r\b\b\n\tF\u001c\u0007\u001e\u0007\u0001\u0003\u0018\u0003\u001eF"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }
      }

      this.spr_u00AE_ = algorithmparameters;
      this.spr_u3180__u2030_/* $VF was: sprㆀ‰ */(i, key, algorithmparameterspec, securerandom);
   }

   public int spr_u2588__u2030_/* $VF was: spr█‰ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException {
      int l = 0;
      if (j != 0) {
         l = this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
      }

      try {
         return l + this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, k + l);
      } catch (sprddl sprddl) {
         throw new IllegalBlockSizeException(sprddl.getMessage());
      } catch (sprull sprull) {
         throw new BadPaddingException(sprull.getMessage());
      }
   }

   public void spr_u3180__u2030_/* $VF was: sprㆀ‰ */(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      sprbj sprbj;
      sprhgi sprhgi;
      label76: {
         if (key instanceof sprgbi) {
            sprbj = sprdfi.spr_u2584__u233E_/* $VF was: spr▄⌾ */(
               (sprgbi)key,
               algorithmparameterspec,
               this.spr_u2046_,
               this.spr_u00A9_,
               this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */(),
               this.spr_u00B6_,
               this.spr_u2019_
            );
            if (this.spr_u2019_ != 0) {
               this.spr_u2122_ = (sprkpk)sprbj;
               sprhgi = this;
               break label76;
            }
         } else {
            if (algorithmparameterspec == null) {
               sprbj = new sprtpk(key.getEncoded());
               sprhgi = this;
               break label76;
            }

            if (algorithmparameterspec instanceof IvParameterSpec) {
               if (this.spr_u2021_ != 0) {
                  sprbj = new sprkpk(new sprtpk(key.getEncoded()), ((IvParameterSpec)algorithmparameterspec).getIV());
                  this.spr_u2122_ = (sprkpk)sprbj;
                  sprhgi = this;
               } else {
                  sprbj = new sprtpk(key.getEncoded());
                  sprhgi = this;
               }
               break label76;
            }

            if (algorithmparameterspec instanceof RC2ParameterSpec) {
               RC2ParameterSpec rc2parameterspec = (RC2ParameterSpec)algorithmparameterspec;
               sprbj = new sprhok(key.getEncoded(), ((RC2ParameterSpec)algorithmparameterspec).getEffectiveKeyBits());
               if (rc2parameterspec.getIV() != null && this.spr_u2021_ != 0) {
                  sprbj = new sprkpk(sprbj, rc2parameterspec.getIV());
                  this.spr_u2122_ = (sprkpk)sprbj;
               }
            } else {
               if (!(algorithmparameterspec instanceof RC5ParameterSpec)) {
                  throw new InvalidAlgorithmParameterException(
                     sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0002\r\u0002\t\u001b\bL\u0016\r\u0014\r\u000b\t\u0012\t\u0014L\u0012\u0015\u0016\tH")
                  );
               }

               RC5ParameterSpec rc5parameterspec = (RC5ParameterSpec)algorithmparameterspec;
               sprbj = new sprmik(key.getEncoded(), ((RC5ParameterSpec)algorithmparameterspec).getRounds());
               if (rc5parameterspec.getWordSize() != 32) {
                  throw new IllegalArgumentException(
                     sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "!\u0014,U-\u001b.\fb\u0014!\u0016'\u00056U\u00106wU5\u001a0\u0011b\u0006+\u000f'UqGb]#\u0001b\u0001*\u0010b\u0018-\u0018'\u001b6[l[k"
                     )
                  );
               }

               if (rc5parameterspec.getIV() != null && this.spr_u2021_ != 0) {
                  sprbj = new sprkpk(sprbj, rc5parameterspec.getIV());
                  this.spr_u2122_ = (sprkpk)sprbj;
               }
            }
         }

         sprhgi = this;
      }

      int j;
      if (sprhgi.spr_u2021_ != 0 && !(sprbj instanceof sprkpk)) {
         if (securerandom == null) {
            securerandom = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         }

         if (i != 1 && i != 3) {
            throw new InvalidAlgorithmParameterException(
               sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u001ab<\u0014U1\u00106U5\u001d'\u001bb\u001a,\u0010b\u0010:\u0005'\u00166\u0010&")
            );
         }

         byte[] abyte1 = new byte[this.spr_u2021_];
         boolean flag = true;
         byte[] abyte = abyte1;
         securerandom.nextBytes(abyte);
         this.spr_u2122_ = (sprkpk)(sprbj = new sprkpk(sprbj, abyte));
         j = i;
      } else {
         j = i;
      }

      switch (j) {
         case 1:
         case 3:

            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
            return;
         case 2:
         case 4:
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
            return;
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\b\u0007\b\u0003\u0011\u0002F\u0003\u0016\u0001\t\b\u0003VF"))
                  .append(i)
                  .toString()
            );
      }
   }

   public sprhgi(sprmr sprmr) {
      Class[] aclass = new Class[4];
      boolean flag = true;
      aclass[0] = IvParameterSpec.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      this.spr_u2022_ = aclass;
      this.spr_u2046_ = 2;
      this.spr_u00A9_ = 1;
      this.spr_u2021_ = 0;
      this.spr_u00AE_ = null;
      this.spr_u2031_ = new sprgrk(sprmr);
   }

   public void spr_u2581__u2030_/* $VF was: spr▁‰ */(String s) throws NoSuchPaddingException {
      String s1;
      if ((s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f:\u00124\u00061\u000b;\u0005"))) {
         this.spr_u2031_ = new sprirk(this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
      } else if (s1.equals(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("<-/5Y6-\"(/\"!"))
         || s1.equals(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\t6\u0011B\u00124\u00061\u000b;\u0005"))
         || s1.equals(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("/?)]V]TZ6-\"(/\"!"))) {
         this.spr_u2031_ = new sprgrk(this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
      } else if (s1.equals(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015<\u0016=\u0001!\u0011"))) {
         this.spr_u2031_ = new sproyk(this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
      } else {
         throw new NoSuchPaddingException(
            new StringBuilder()
               .insert(0, sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0007\b\u0002\u0005\b\u000bF"))
               .append(s)
               .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0000,\u001e,\u001a5\u001bl"))
               .toString()
         );
      }
   }

   public byte[] spr_u2020__u2031_/* $VF was: spr†‱ */(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      byte[] abyte;
      if ((abyte = key.getEncoded()) == null) {
         throw new InvalidKeyException(
            sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%\r\b\u0002\t\u0018F\u001b\u0014\r\u0016L\r\t\u001f@F\u0002\u0013\u0000\nL\u0003\u0002\u0005\u0003\u0002\u0005\b\u000bH"
            )
         );
      }

      try {
         return this.spr_u2103__u2030_/* $VF was: spr℃‰ */(abyte, 0, abyte.length);
      } catch (BadPaddingException badpaddingexception) {
         throw new IllegalBlockSizeException(badpaddingexception.getMessage());
      }
   }

   public int spr_u2519__u2031_/* $VF was: spr┙‱ */() {
      return this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
   }
}
