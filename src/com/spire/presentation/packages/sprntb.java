package com.spire.presentation.packages;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;

public class sprntb extends sprhrb implements sprgb {
   private Class[] spr_u00AC_;
   private sprnjd spr_uFE3B_;
   private sprac spr_u203B_;
   private sprff spr_u00A7_;
   private int spr_u2046_;
   private sprjc spr_u201C_;
   private boolean spr_u2018_;
   private String spr_u2020_;
   private static final Class spr_u2026_ = spr_u2121__u00A9_/* $VF was: spr℡© */(
      sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f9\u00109\u001ev\u0005*\u001f(\u00127H+\u0016=\u0005v!\u001b+\b\u0007*\u00075\u0003,\u0003*5(\u0003;")
   );
   private String spr_u203C_;
   private PBEParameterSpec spr_u201D_;
   private sprxfd spr_u2031_;

   @Override
   public byte[] engineGetIV() {
      if (this.spr_u2031_ != null) {
         return this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */();
      } else {
         return this.spr_uFE3B_ != null ? this.spr_uFE3B_.spr_u252A_/* $VF was: spr┪ */() : null;
      }
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidKeyException(invalidalgorithmparameterexception.getMessage());
      }
   }

   

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null) {
         int j;
         int k = j = 0;

         label32: {
            while (true) {
               if (k == this.spr_u00AC_.length) {
                  break label32;
               }

               if (this.spr_u00AC_[j] != null) {
                  try {
                     algorithmparameterspec = algorithmparameters.getParameterSpec(this.spr_u00AC_[j]);
                     break;
                  } catch (Exception exception) {
                  }
               }

               k = ++j;
            }

         }

         if (algorithmparameterspec == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u00076A,F0\u00076\u00024\u0003x\u00169\u00149\u000b=\u0012=\u0014x"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }
      }

      this.engineInit(i, key, algorithmparameterspec, securerandom);
      this.spr_uFEFF__u2014_ = algorithmparameters;
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
      try {
         int l = 0;
         if (j != 0) {
            l = this.spr_u201C_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
         }

         return l + this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte1, k + l);
      } catch (spreid spreid) {
         throw new ShortBufferException(spreid.getMessage());
      } catch (sprjkd sprjkd) {
         throw new IllegalBlockSizeException(sprjkd.getMessage());
      }
   }

   

   @Override
   public int engineGetOutputSize(int i) {
      return this.spr_u201C_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if ((s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n6p8d=i7g"))) {
         if (this.spr_u201C_.spr_u253D__uFEFF__u2014_/* $VF was: spr┽﻿— */()) {
            this.spr_u201C_ = new sprdrb(new sprxdd(this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */()));
         }
      } else if (s1.equals(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f/\f.\u001b2\u000b"))) {
         this.spr_u201C_ = new sprdrb(new sprhkd(this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */()));
      } else {
         this.spr_u2018_ = true;
         if (this.spr_u257B__u2031_/* $VF was: spr╻‱ */(this.spr_u2020_)) {
            throw new NoSuchPaddingException(
               sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "o\u0017L\u0000\u00007O)A\u001dD\u0010N\u001e\u0000\u001aA\u0017\u0000\u001bEYU\nE\u001d\u0000\u000eI\rHYa<a=\u0000\u0014O\u001dE\n\u000e"
               )
            );
         }

         if (s1.equals(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0013%\u000bS\b'\u001c\"\u0011(\u001f"))
            || s1.equals(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")k:sNp8d=i7g"))) {
            this.spr_u201C_ = new sprdrb(this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
         } else if (s1.equals(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002#\n)\u001a?\f#\b'\u001c\"\u0011(\u001f"))) {
            this.spr_u201C_ = new sprdrb(this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprzcd());
         } else if (s1.equals(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("i*oH\u0010H\u0012Op8d=i7g"))
            || s1.equals(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00115\u0017WhWjPuT\b'\u001c\"\u0011(\u001f"))) {
            this.spr_u201C_ = new sprdrb(this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprsdd());
         } else if (s1.equals(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0019W\u0012Jp8d=i7g"))
            || s1.equals(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000_jU\b'\u001c\"\u0011(\u001f"))) {
            this.spr_u201C_ = new sprdrb(this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprpid());
         } else if (s1.equals(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0s6\u0017A\u0011O\rMp8d=i7g"))
            || s1.equals(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u000b)aQaQuW\b'\u001c\"\u0011(\u001f"))) {
            this.spr_u201C_ = new sprdrb(this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprigd());
         } else if (s1.equals(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-b:p8d=i7g"))) {
            this.spr_u201C_ = new sprdrb(this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprlfd());
         } else {
            throw new NoSuchPaddingException(
               new StringBuilder()
                  .insert(0, sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("69\u0002<\u000f6\u0001x"))
                  .append(s)
                  .append(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\fN\u0012N\u0016W\u0017\u000e"))
                  .toString()
            );
         }
      }
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      int k;
      if ((k = this.spr_u201C_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0) {
         byte[] abyte3 = new byte[k];
         boolean flag = true;
         byte[] abyte1 = abyte3;
         int l;
         if ((l = this.spr_u201C_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0)) == 0) {
            return null;
         } else if (l != abyte1.length) {
            abyte3 = new byte[l];
            flag = true;
            byte[] abyte2 = abyte3;
            System.arraycopy(abyte1, 0, abyte2, 0, l);
            return abyte2;
         } else {
            return abyte1;
         }
      } else {
         this.spr_u201C_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, null, 0);
         return null;
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      int k = 0;
      byte[] abyte3 = new byte[this.engineGetOutputSize(j)];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      if (j != 0) {
         k = this.spr_u201C_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
      }

      try {
         k += this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte1, k);
      } catch (sprjkd sprjkd) {
         throw new IllegalBlockSizeException(sprjkd.getMessage());
      }

      if (k == abyte1.length) {
         return abyte1;
      }

      abyte3 = new byte[k];
      flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte1, 0, abyte2, 0, k);
      return abyte2;
   }

   @Override
   public void engineInit(int arg0, java.security.Key arg1, java.security.spec.AlgorithmParameterSpec arg2, java.security.SecureRandom arg3) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      ((com.spire.presentation.packages.sprntb)(this)).spr_u201D_ = null;
      ((com.spire.presentation.packages.sprntb)(this)).spr_u203C_ = null;
      ((com.spire.presentation.packages.sprhrb)(this)).spr_uFEFF__u2014_ = null;
      ((com.spire.presentation.packages.sprntb)(this)).spr_u2031_ = null;
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof javax.crypto.SecretKey);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.security.InvalidKeyException recoveredValue13 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("-=\u001fx\u00007\u0014x\u00074\u00017\u00141\u00120\u000bx"))))))))).append((java.lang.String)((((java.security.Key)(arg1)).getAlgorithm())))))).append((java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(("YN\u0016TYS\fI\rA\u001bL\u001c\u0000\u001fO\u000b\u0000\nY\u0014M\u001cT\u000bI\u001a\u0000\u001cN\u000bY\tT\u0010O\u0017\u000e"))))))))).toString())));
         throw recoveredValue13;
      }
      joinrecoveredValue14: {
if (arg2 != null) {
         
         break joinrecoveredValue14;
      } else {
         com.spire.presentation.packages.sprff recoveredValue16 = ((com.spire.presentation.packages.sprntb)(this)).spr_u00A7_;
         java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprff)(recoveredValue16)).spr_u2589_();
         java.lang.String recoveredValue18 = "4\u001bSuPl";
         java.lang.String recoveredValue19 = com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
         boolean recoveredValue20 = ((java.lang.String)(recoveredValue17)).startsWith((java.lang.String)(recoveredValue19));
         if (!((recoveredValue20 ? 1 : 0) == 0)) {
            java.security.InvalidAlgorithmParameterException recoveredValue24 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(("+cL\u0000\u000bE\bU\u0010R\u001cSYA\u0017\u0000+cLp\u0018R\u0018M\u001cT\u001cR\ns\tE\u001a\u0000\rOYB\u001c\u0000\tA\nS\u001cDYI\u0017\u000e"))))));
            throw recoveredValue24;
         }
         
         break joinrecoveredValue14;
      }
      }
      boolean recoveredValue26 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprmpb);
      java.lang.Object recoveredValue440;
      joinrecoveredValue27: {
if ((recoveredValue26 ? 1 : 0) == 0) {
         if (arg2 != null) {
            boolean recoveredValue28 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.IvParameterSpec);
            if ((recoveredValue28 ? 1 : 0) == 0) {
               boolean recoveredValue29 = ((java.lang.Object)(arg2) instanceof com.spire.presentation.packages.sprdob);
               if ((recoveredValue29 ? 1 : 0) == 0) {
                  boolean recoveredValue30 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.RC2ParameterSpec);
                  if ((recoveredValue30 ? 1 : 0) == 0) {
                     boolean recoveredValue31 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.RC5ParameterSpec);
                     if ((recoveredValue31 ? 1 : 0) == 0) {
                        java.lang.Class recoveredValue32 = com.spire.presentation.packages.sprntb.spr_u2026_;
                        if (recoveredValue32 == null) {
                           java.security.InvalidAlgorithmParameterException recoveredValue36 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(("U\u0017K\u0017O\u000eNYP\u0018R\u0018M\u001cT\u001cRYT\u0000P\u001c\u000e"))))));
                           throw recoveredValue36;
                        } else {
                           java.lang.Class recoveredValue37 = com.spire.presentation.packages.sprntb.spr_u2026_;
                           boolean recoveredValue38 = ((java.lang.Class)(recoveredValue37)).isInstance((java.lang.Object)(arg2));
                           if ((recoveredValue38 ? 1 : 0) == 0) {
                              java.security.InvalidAlgorithmParameterException recoveredValue42 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(("U\u0017K\u0017O\u000eNYP\u0018R\u0018M\u001cT\u001cRYT\u0000P\u001c\u000e"))))));
                              throw recoveredValue42;
                           } else {
                              java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2020_;
                              boolean recoveredValue44 = this.spr_u257B__u2031_((java.lang.String)(recoveredValue43));
                              if ((recoveredValue44 ? 1 : 0) != 0) {
                                 com.spire.presentation.packages.sprxfd recoveredValue92;
                                 java.lang.reflect.Method recoveredValue93;
                                 java.lang.reflect.Method recoveredValue94;
                                 java.lang.Object recoveredValue95;
                                 java.lang.Object recoveredValue96;
                                 tryExitrecoveredValue45: {
                           tryExitrecoveredValue46: {
                           try {
                                    java.lang.Class recoveredValue47 = com.spire.presentation.packages.sprntb.spr_u2026_;
                                    java.lang.String recoveredValue48 = "?\u0003,2\u0014\u00036";
                                    java.lang.String recoveredValue49 = com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(recoveredValue48));
                                    java.lang.Class[] recoveredValue50 = new java.lang.Class[0];
                                    java.lang.reflect.Method recoveredValue51 = ((java.lang.Class)(recoveredValue47)).getDeclaredMethod((java.lang.String)(recoveredValue49), (java.lang.Class[])(recoveredValue50));
                                    java.lang.reflect.Method recoveredValue52 = recoveredValue51;
                                    java.lang.Class recoveredValue53 = com.spire.presentation.packages.sprntb.spr_u2026_;
                                    java.lang.String recoveredValue54 = "G\u001cT0v";
                                    java.lang.String recoveredValue55 = com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
                                    java.lang.Class[] recoveredValue56 = new java.lang.Class[0];
                                    java.lang.reflect.Method recoveredValue57 = ((java.lang.Class)(recoveredValue53)).getDeclaredMethod((java.lang.String)(recoveredValue55), (java.lang.Class[])(recoveredValue56));
                                    java.lang.reflect.Method recoveredValue58 = recoveredValue57;
                                    boolean recoveredValue59 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprpob);
                                    if ((recoveredValue59 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.sprxfd recoveredValue72 = new com.spire.presentation.packages.sprxfd((com.spire.presentation.packages.sprnld)((new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded()))))), (int)((((java.lang.Integer)(((java.lang.Integer)((java.lang.Object)((((java.lang.reflect.Method)(recoveredValue52)).invoke((java.lang.Object)(arg2), (java.lang.Object[])((new java.lang.Object[0]))))))))).intValue())), (byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((java.lang.reflect.Method)(recoveredValue58)).invoke((java.lang.Object)(arg2), (java.lang.Object[])((new java.lang.Object[0]))))))))))));
                                       ((com.spire.presentation.packages.sprntb)(this)).spr_u2031_ = recoveredValue72;
                                       com.spire.presentation.packages.sprxfd recoveredValue73 = recoveredValue72;
                                       recoveredValue92 = (com.spire.presentation.packages.sprxfd)(recoveredValue73);
                           recoveredValue93 = (java.lang.reflect.Method)(recoveredValue52);
                           recoveredValue94 = (java.lang.reflect.Method)(recoveredValue58);
                                       break tryExitrecoveredValue45;
                                    } else {
                                       com.spire.presentation.packages.sprxfd recoveredValue84 = new com.spire.presentation.packages.sprxfd((com.spire.presentation.packages.sprnld)(null), (int)((((java.lang.Integer)(((java.lang.Integer)((java.lang.Object)((((java.lang.reflect.Method)(recoveredValue52)).invoke((java.lang.Object)(arg2), (java.lang.Object[])((new java.lang.Object[0]))))))))).intValue())), (byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((java.lang.reflect.Method)(recoveredValue58)).invoke((java.lang.Object)(arg2), (java.lang.Object[])((new java.lang.Object[0]))))))))))));
                                       ((com.spire.presentation.packages.sprntb)(this)).spr_u2031_ = recoveredValue84;
                                       com.spire.presentation.packages.sprxfd recoveredValue85 = recoveredValue84;
                                       recoveredValue95 = (java.lang.Object)(recoveredValue85);
                           recoveredValue96 = (java.lang.Object)(recoveredValue52);
                                       break tryExitrecoveredValue46;
                                    }
                                 } catch (java.lang.Exception recoveredValue87) {
                                    java.security.InvalidAlgorithmParameterException recoveredValue91 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("%9\b6\t,F(\u00147\u0005=\u0015+F\u001f%\u001569\u00149\u000b=\u0012=\u0014\u000b\u0016=\u0005v"))))));
                                    throw recoveredValue91;
                                 }
                                 }
                                 recoveredValue440 = (java.lang.Object)(recoveredValue95);
                                 break joinrecoveredValue27;
                           
                                 }
                                 recoveredValue440 = (java.lang.Object)(recoveredValue92);
                                 break joinrecoveredValue27;
                              } else {
                                 com.spire.presentation.packages.sprjc recoveredValue99 = ((com.spire.presentation.packages.sprntb)(this)).spr_u201C_;
                                 boolean recoveredValue100 = ((java.lang.Object)(recoveredValue99) instanceof com.spire.presentation.packages.sprnob);
                                 if (!((recoveredValue100 ? 1 : 0) != 0)) {
                                    java.security.InvalidAlgorithmParameterException recoveredValue104 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)((">c4p\u0018R\u0018M\u001cT\u001cR*P\u001cCYC\u0018NYO\u0017L\u0000\u0000\u001bEYU\nE\u001d\u0000\u000eI\rHYa<a=\u0000\u0014O\u001dE\n\u000e"))))));
                                    throw recoveredValue104;
                                 }
                                 com.spire.presentation.packages.sprxfd recoveredValue152;
                                 java.lang.reflect.Method recoveredValue153;
                                 java.lang.reflect.Method recoveredValue154;
                                 java.lang.Object recoveredValue155;
                                 java.lang.Object recoveredValue156;
                                 tryExitrecoveredValue105: {
                           tryExitrecoveredValue106: {
                           try {
                                    java.lang.Class recoveredValue107 = com.spire.presentation.packages.sprntb.spr_u2026_;
                                    java.lang.String recoveredValue108 = "?\u0003,2\u0014\u00036";
                                    java.lang.String recoveredValue109 = com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(recoveredValue108));
                                    java.lang.Class[] recoveredValue110 = new java.lang.Class[0];
                                    java.lang.reflect.Method recoveredValue111 = ((java.lang.Class)(recoveredValue107)).getDeclaredMethod((java.lang.String)(recoveredValue109), (java.lang.Class[])(recoveredValue110));
                                    java.lang.reflect.Method recoveredValue112 = recoveredValue111;
                                    java.lang.Class recoveredValue113 = com.spire.presentation.packages.sprntb.spr_u2026_;
                                    java.lang.String recoveredValue114 = "G\u001cT0v";
                                    java.lang.String recoveredValue115 = com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(recoveredValue114));
                                    java.lang.Class[] recoveredValue116 = new java.lang.Class[0];
                                    java.lang.reflect.Method recoveredValue117 = ((java.lang.Class)(recoveredValue113)).getDeclaredMethod((java.lang.String)(recoveredValue115), (java.lang.Class[])(recoveredValue116));
                                    java.lang.reflect.Method recoveredValue118 = recoveredValue117;
                                    boolean recoveredValue119 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprpob);
                                    if ((recoveredValue119 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.sprxfd recoveredValue132 = new com.spire.presentation.packages.sprxfd((com.spire.presentation.packages.sprnld)((new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded()))))), (int)((((java.lang.Integer)(((java.lang.Integer)((java.lang.Object)((((java.lang.reflect.Method)(recoveredValue112)).invoke((java.lang.Object)(arg2), (java.lang.Object[])((new java.lang.Object[0]))))))))).intValue())), (byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((java.lang.reflect.Method)(recoveredValue118)).invoke((java.lang.Object)(arg2), (java.lang.Object[])((new java.lang.Object[0]))))))))))));
                                       ((com.spire.presentation.packages.sprntb)(this)).spr_u2031_ = recoveredValue132;
                                       com.spire.presentation.packages.sprxfd recoveredValue133 = recoveredValue132;
                                       recoveredValue152 = (com.spire.presentation.packages.sprxfd)(recoveredValue133);
                           recoveredValue153 = (java.lang.reflect.Method)(recoveredValue112);
                           recoveredValue154 = (java.lang.reflect.Method)(recoveredValue118);
                                       break tryExitrecoveredValue105;
                                    } else {
                                       com.spire.presentation.packages.sprxfd recoveredValue144 = new com.spire.presentation.packages.sprxfd((com.spire.presentation.packages.sprnld)(null), (int)((((java.lang.Integer)(((java.lang.Integer)((java.lang.Object)((((java.lang.reflect.Method)(recoveredValue112)).invoke((java.lang.Object)(arg2), (java.lang.Object[])((new java.lang.Object[0]))))))))).intValue())), (byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((java.lang.reflect.Method)(recoveredValue118)).invoke((java.lang.Object)(arg2), (java.lang.Object[])((new java.lang.Object[0]))))))))))));
                                       ((com.spire.presentation.packages.sprntb)(this)).spr_u2031_ = recoveredValue144;
                                       com.spire.presentation.packages.sprxfd recoveredValue145 = recoveredValue144;
                                       recoveredValue155 = (java.lang.Object)(recoveredValue145);
                           recoveredValue156 = (java.lang.Object)(recoveredValue112);
                                       break tryExitrecoveredValue106;
                                    }
                                 } catch (java.lang.Exception recoveredValue147) {
                                    java.security.InvalidAlgorithmParameterException recoveredValue151 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("%9\b6\t,F(\u00147\u0005=\u0015+F\u001f%\u001569\u00149\u000b=\u0012=\u0014\u000b\u0016=\u0005v"))))));
                                    throw recoveredValue151;
                                 }
                                 }
                                 recoveredValue440 = (java.lang.Object)(recoveredValue155);
                                 break joinrecoveredValue27;
                           
                                 }
                                 recoveredValue440 = (java.lang.Object)(recoveredValue152);
                                 break joinrecoveredValue27;
                              }
                           }
                        }
                     } else {
                        javax.crypto.spec.RC5ParameterSpec recoveredValue159 = (javax.crypto.spec.RC5ParameterSpec)((java.lang.Object)(arg2));
                        javax.crypto.spec.RC5ParameterSpec recoveredValue160 = recoveredValue159;
                        com.spire.presentation.packages.sprild recoveredValue165 = new com.spire.presentation.packages.sprild((byte[])((((java.security.Key)(arg1)).getEncoded())), (int)((((javax.crypto.spec.RC5ParameterSpec)(((javax.crypto.spec.RC5ParameterSpec)((java.lang.Object)(arg2))))).getRounds())));
                        com.spire.presentation.packages.sprild recoveredValue166 = recoveredValue165;
                        com.spire.presentation.packages.sprff recoveredValue167 = ((com.spire.presentation.packages.sprntb)(this)).spr_u00A7_;
                        java.lang.String recoveredValue168 = ((com.spire.presentation.packages.sprff)(recoveredValue167)).spr_u2589_();
                        java.lang.String recoveredValue169 = "r:\u0015";
                        java.lang.String recoveredValue170 = com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(recoveredValue169));
                        boolean recoveredValue171 = ((java.lang.String)(recoveredValue168)).startsWith((java.lang.String)(recoveredValue170));
                        if ((recoveredValue171 ? 1 : 0) == 0) {
                           java.security.InvalidAlgorithmParameterException recoveredValue175 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("4\u001bSx\u00169\u00149\u000b=\u0012=\u0014+F(\u0007+\u0015=\u0002x\u00127F9F;\u000f(\u000e=\u0014x\u00120\u0007,F1\u0015x\b7\u0012x4\u001bSv"))))));
                           throw recoveredValue175;
                        } else {
                           com.spire.presentation.packages.sprff recoveredValue176 = ((com.spire.presentation.packages.sprntb)(this)).spr_u00A7_;
                           java.lang.String recoveredValue177 = ((com.spire.presentation.packages.sprff)(recoveredValue176)).spr_u2589_();
                           java.lang.String recoveredValue178 = "4\u001bSuUj";
                           java.lang.String recoveredValue179 = com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(recoveredValue178));
                           boolean recoveredValue180 = ((java.lang.String)(recoveredValue177)).equals((java.lang.Object)(recoveredValue179));
                           if ((recoveredValue180 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprff recoveredValue181 = ((com.spire.presentation.packages.sprntb)(this)).spr_u00A7_;
                              java.lang.String recoveredValue182 = ((com.spire.presentation.packages.sprff)(recoveredValue181)).spr_u2589_();
                              java.lang.String recoveredValue183 = "4\u001bSuPl";
                              java.lang.String recoveredValue184 = com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(recoveredValue183));
                              boolean recoveredValue185 = ((java.lang.String)(recoveredValue182)).equals((java.lang.Object)(recoveredValue184));
                              if ((recoveredValue185 ? 1 : 0) == 0) {
                                 byte[] recoveredValue186 = ((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getIV();
                                 java.lang.Object recoveredValue197;
                                 joinrecoveredValue187: {
                           if (recoveredValue186 == null) {
                                    recoveredValue197 = (java.lang.Object)(recoveredValue166);
                                    break joinrecoveredValue187;
                                 } else {
                                    int recoveredValue189 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
                                    if (recoveredValue189 == 0) {
                                       recoveredValue197 = (java.lang.Object)(recoveredValue166);
                                       break joinrecoveredValue187;
                                    } else {
                                       com.spire.presentation.packages.sprnjd recoveredValue193 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue166), (byte[])((((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getIV())));
                                       com.spire.presentation.packages.sprnjd recoveredValue194 = recoveredValue193;
                                       com.spire.presentation.packages.sprnjd recoveredValue195 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue194));
                                       ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue195;
                                       recoveredValue197 = (java.lang.Object)(recoveredValue194);
                                       break joinrecoveredValue187;
                                    }
                                 }
                                 }
                                 recoveredValue440 = (java.lang.Object)(recoveredValue197);
                                 break joinrecoveredValue27;
                              } else {
                                 int recoveredValue199 = ((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getWordSize();
                                 if (!(recoveredValue199 == 64)) {
                                    java.security.InvalidAlgorithmParameterException recoveredValue211 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(("r:\u0015YA\u0015R\u001cA\u001dYYS\u001cTYU\t\u0000\u001fO\u000b\u0000\u0018\u0000\u000eO\u000bDYS\u0010Z\u001c\u0000\u0016FY\u0016M\u0000\u0017O\r\u0000"))))))))).append((int)((((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getWordSize())))))).append((java.lang.String)((".")))))).toString())));
                                    throw recoveredValue211;
                                 }
                                 byte[] recoveredValue212 = ((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getIV();
                                 java.lang.Object recoveredValue223;
                                 joinrecoveredValue213: {
                           if (recoveredValue212 == null) {
                                    recoveredValue223 = (java.lang.Object)(recoveredValue166);
                                    break joinrecoveredValue213;
                                 } else {
                                    int recoveredValue215 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
                                    if (recoveredValue215 == 0) {
                                       recoveredValue223 = (java.lang.Object)(recoveredValue166);
                                       break joinrecoveredValue213;
                                    } else {
                                       com.spire.presentation.packages.sprnjd recoveredValue219 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue166), (byte[])((((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getIV())));
                                       com.spire.presentation.packages.sprnjd recoveredValue220 = recoveredValue219;
                                       com.spire.presentation.packages.sprnjd recoveredValue221 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue220));
                                       ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue221;
                                       recoveredValue223 = (java.lang.Object)(recoveredValue220);
                                       break joinrecoveredValue213;
                                    }
                                 }
                                 }
                                 recoveredValue440 = (java.lang.Object)(recoveredValue223);
                                 break joinrecoveredValue27;
                              }
                           } else {
                              int recoveredValue225 = ((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getWordSize();
                              if (!(recoveredValue225 == 32)) {
                                 java.security.InvalidAlgorithmParameterException recoveredValue237 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(("r:\u0015YA\u0015R\u001cA\u001dYYS\u001cTYU\t\u0000\u001fO\u000b\u0000\u0018\u0000\u000eO\u000bDYS\u0010Z\u001c\u0000\u0016FY\u0013K\u0000\u0017O\r\u0000"))))))))).append((int)((((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getWordSize())))))).append((java.lang.String)((".")))))).toString())));
                                 throw recoveredValue237;
                              }
                              byte[] recoveredValue238 = ((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getIV();
                              java.lang.Object recoveredValue249;
                              joinrecoveredValue239: {
                        if (recoveredValue238 == null) {
                                 recoveredValue249 = (java.lang.Object)(recoveredValue166);
                                 break joinrecoveredValue239;
                              } else {
                                 int recoveredValue241 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
                                 if (recoveredValue241 == 0) {
                                    recoveredValue249 = (java.lang.Object)(recoveredValue166);
                                    break joinrecoveredValue239;
                                 } else {
                                    com.spire.presentation.packages.sprnjd recoveredValue245 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue166), (byte[])((((javax.crypto.spec.RC5ParameterSpec)(recoveredValue160)).getIV())));
                                    com.spire.presentation.packages.sprnjd recoveredValue246 = recoveredValue245;
                                    com.spire.presentation.packages.sprnjd recoveredValue247 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue246));
                                    ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue247;
                                    recoveredValue249 = (java.lang.Object)(recoveredValue246);
                                    break joinrecoveredValue239;
                                 }
                              }
                              }
                              recoveredValue440 = (java.lang.Object)(recoveredValue249);
                              break joinrecoveredValue27;
                           }
                        }
                     }
                  } else {
                     javax.crypto.spec.RC2ParameterSpec recoveredValue251 = (javax.crypto.spec.RC2ParameterSpec)((java.lang.Object)(arg2));
                     javax.crypto.spec.RC2ParameterSpec recoveredValue252 = recoveredValue251;
                     com.spire.presentation.packages.sprkkd recoveredValue257 = new com.spire.presentation.packages.sprkkd((byte[])((((java.security.Key)(arg1)).getEncoded())), (int)((((javax.crypto.spec.RC2ParameterSpec)(((javax.crypto.spec.RC2ParameterSpec)((java.lang.Object)(arg2))))).getEffectiveKeyBits())));
                     com.spire.presentation.packages.sprkkd recoveredValue258 = recoveredValue257;
                     byte[] recoveredValue259 = ((javax.crypto.spec.RC2ParameterSpec)(recoveredValue252)).getIV();
                     java.lang.Object recoveredValue270;
                     joinrecoveredValue260: {
               if (recoveredValue259 == null) {
                        recoveredValue270 = (java.lang.Object)(recoveredValue258);
                        break joinrecoveredValue260;
                     } else {
                        int recoveredValue262 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
                        if (recoveredValue262 == 0) {
                           recoveredValue270 = (java.lang.Object)(recoveredValue258);
                           break joinrecoveredValue260;
                        } else {
                           com.spire.presentation.packages.sprnjd recoveredValue266 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue258), (byte[])((((javax.crypto.spec.RC2ParameterSpec)(recoveredValue252)).getIV())));
                           com.spire.presentation.packages.sprnjd recoveredValue267 = recoveredValue266;
                           com.spire.presentation.packages.sprnjd recoveredValue268 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue267));
                           ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue268;
                           recoveredValue270 = (java.lang.Object)(recoveredValue267);
                           break joinrecoveredValue260;
                        }
                     }
                     }
                     recoveredValue440 = (java.lang.Object)(recoveredValue270);
                     break joinrecoveredValue27;
                  }
               } else {
                  com.spire.presentation.packages.sprdob recoveredValue272 = (com.spire.presentation.packages.sprdob)((java.lang.Object)(arg2));
                  com.spire.presentation.packages.sprdob recoveredValue273 = recoveredValue272;
                  com.spire.presentation.packages.sprrfd recoveredValue280 = new com.spire.presentation.packages.sprrfd((com.spire.presentation.packages.sprt)((new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded()))))), (byte[])((((com.spire.presentation.packages.sprdob)(((com.spire.presentation.packages.sprdob)((java.lang.Object)(arg2))))).spr_u2528__u2030_())));
                  com.spire.presentation.packages.sprrfd recoveredValue281 = recoveredValue280;
                  byte[] recoveredValue282 = ((com.spire.presentation.packages.sprdob)(recoveredValue273)).spr_u252A_();
                  java.lang.Object recoveredValue293;
                  joinrecoveredValue283: {
            if (recoveredValue282 == null) {
                     recoveredValue293 = (java.lang.Object)(recoveredValue281);
                     break joinrecoveredValue283;
                  } else {
                     int recoveredValue285 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
                     if (recoveredValue285 == 0) {
                        recoveredValue293 = (java.lang.Object)(recoveredValue281);
                        break joinrecoveredValue283;
                     } else {
                        com.spire.presentation.packages.sprnjd recoveredValue289 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue281), (byte[])((((com.spire.presentation.packages.sprdob)(recoveredValue273)).spr_u252A_())));
                        com.spire.presentation.packages.sprnjd recoveredValue290 = recoveredValue289;
                        com.spire.presentation.packages.sprnjd recoveredValue291 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue290));
                        ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue291;
                        recoveredValue293 = (java.lang.Object)(recoveredValue290);
                        break joinrecoveredValue283;
                     }
                  }
                  }
                  recoveredValue440 = (java.lang.Object)(recoveredValue293);
                  break joinrecoveredValue27;
               }
            } else {
               int recoveredValue295 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
               if (recoveredValue295 == 0) {
                  java.lang.String recoveredValue296 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2020_;
                  joinrecoveredValue297: {
            if (recoveredValue296 == null) {
                     
                     break joinrecoveredValue297;
                  } else {
                     java.lang.String recoveredValue299 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2020_;
                     java.lang.String recoveredValue300 = "e:b";
                     java.lang.String recoveredValue301 = com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(recoveredValue300));
                     boolean recoveredValue302 = ((java.lang.String)(recoveredValue299)).equals((java.lang.Object)(recoveredValue301));
                     if (!((recoveredValue302 ? 1 : 0) == 0)) {
                        java.security.InvalidAlgorithmParameterException recoveredValue306 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("\u001d%\u001aF5\t<\u0003x\u00027\u0003+F6\t,F-\u0015=F9\bx/\u000e"))))));
                        throw recoveredValue306;
                     }
                     
                     break joinrecoveredValue297;
                  }
                  }
                  com.spire.presentation.packages.sprnld recoveredValue310 = new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded())));
                  com.spire.presentation.packages.sprnld recoveredValue311 = recoveredValue310;
                  recoveredValue440 = (java.lang.Object)(recoveredValue311);
                  break joinrecoveredValue27;
               } else {
                  javax.crypto.spec.IvParameterSpec recoveredValue313 = (javax.crypto.spec.IvParameterSpec)((java.lang.Object)(arg2));
                  javax.crypto.spec.IvParameterSpec recoveredValue314 = recoveredValue313;
                  byte[] recoveredValue315 = ((javax.crypto.spec.IvParameterSpec)(recoveredValue313)).getIV();
                  int recoveredValue316 = recoveredValue315.length;
                  int recoveredValue317 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
                  if (recoveredValue316 == recoveredValue317) {
                     boolean recoveredValue318 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprpob);
                     java.lang.Object recoveredValue334;
                     joinrecoveredValue320: {
               if ((recoveredValue318 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprnjd recoveredValue325 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)((new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded()))))), (byte[])((((javax.crypto.spec.IvParameterSpec)(recoveredValue314)).getIV())));
                        com.spire.presentation.packages.sprnjd recoveredValue326 = recoveredValue325;
                        com.spire.presentation.packages.sprnjd recoveredValue327 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue326));
                        ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue327;
                        recoveredValue334 = (java.lang.Object)(recoveredValue326);
                        break joinrecoveredValue320;
                     } else {
                        com.spire.presentation.packages.sprnjd recoveredValue330 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(null), (byte[])((((javax.crypto.spec.IvParameterSpec)(recoveredValue314)).getIV())));
                        com.spire.presentation.packages.sprnjd recoveredValue331 = recoveredValue330;
                        com.spire.presentation.packages.sprnjd recoveredValue332 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue331));
                        ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue332;
                        recoveredValue334 = (java.lang.Object)(recoveredValue331);
                        break joinrecoveredValue320;
                     }
                     }
                     recoveredValue440 = (java.lang.Object)(recoveredValue334);
                     break joinrecoveredValue27;
                  } else {
                     java.lang.String recoveredValue336 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2020_;
                     boolean recoveredValue337 = this.spr_u257B__u2031_((java.lang.String)(recoveredValue336));
                     if (!((recoveredValue337 ? 1 : 0) != 0)) {
                        java.security.InvalidAlgorithmParameterException recoveredValue350 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(("i/\u0000\u0014U\nTYB\u001c\u0000"))))))))).append((int)((((com.spire.presentation.packages.sprntb)(this)).spr_u2046_)))))).append((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("F:\u001f,\u0003+F4\t6\u0001v"))))))))).toString())));
                        throw recoveredValue350;
                     }
                     boolean recoveredValue351 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprpob);
                     java.lang.Object recoveredValue367;
                     joinrecoveredValue353: {
               if ((recoveredValue351 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprnjd recoveredValue358 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)((new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded()))))), (byte[])((((javax.crypto.spec.IvParameterSpec)(recoveredValue314)).getIV())));
                        com.spire.presentation.packages.sprnjd recoveredValue359 = recoveredValue358;
                        com.spire.presentation.packages.sprnjd recoveredValue360 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue359));
                        ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue360;
                        recoveredValue367 = (java.lang.Object)(recoveredValue359);
                        break joinrecoveredValue353;
                     } else {
                        com.spire.presentation.packages.sprnjd recoveredValue363 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(null), (byte[])((((javax.crypto.spec.IvParameterSpec)(recoveredValue314)).getIV())));
                        com.spire.presentation.packages.sprnjd recoveredValue364 = recoveredValue363;
                        com.spire.presentation.packages.sprnjd recoveredValue365 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue364));
                        ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue365;
                        recoveredValue367 = (java.lang.Object)(recoveredValue364);
                        break joinrecoveredValue353;
                     }
                     }
                     recoveredValue440 = (java.lang.Object)(recoveredValue367);
                     break joinrecoveredValue27;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprnld recoveredValue371 = new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded())));
            com.spire.presentation.packages.sprnld recoveredValue372 = recoveredValue371;
            recoveredValue440 = (java.lang.Object)(recoveredValue372);
            break joinrecoveredValue27;
         }
      } else {
         com.spire.presentation.packages.sprmpb recoveredValue374 = (com.spire.presentation.packages.sprmpb)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprmpb recoveredValue375 = recoveredValue374;
         com.spire.presentation.packages.sprtzd recoveredValue376 = ((com.spire.presentation.packages.sprmpb)(recoveredValue374)).spr_u203C__u201C_();
         joinrecoveredValue377: {
   if (recoveredValue376 == null) {
            java.lang.String recoveredValue378 = ((com.spire.presentation.packages.sprmpb)(recoveredValue375)).getAlgorithm();
            ((com.spire.presentation.packages.sprntb)(this)).spr_u203C_ = recoveredValue378;
            
            break joinrecoveredValue377;
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue380 = ((com.spire.presentation.packages.sprmpb)(recoveredValue375)).spr_u203C__u201C_();
            java.lang.String recoveredValue381 = ((com.spire.presentation.packages.sprtzd)(recoveredValue380)).spr_u2539__u2018_();
            ((com.spire.presentation.packages.sprntb)(this)).spr_u203C_ = recoveredValue381;
            
            break joinrecoveredValue377;
         }
         }
         com.spire.presentation.packages.sprt recoveredValue383 = ((com.spire.presentation.packages.sprmpb)(recoveredValue375)).spr_u2544__u2022_();
         if (recoveredValue383 == null) {
            boolean recoveredValue384 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.PBEParameterSpec);
            if ((recoveredValue384 ? 1 : 0) == 0) {
               java.security.InvalidAlgorithmParameterException recoveredValue388 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("6\u001a#x\u0014=\u0017-\u000f*\u0003+F\b$\u001dF(\u0007*\u00075\u0003,\u0003*\u0015x\u00127F:\u0003x\u0015=\u0012v"))))));
               throw recoveredValue388;
            } else {
               javax.crypto.spec.PBEParameterSpec recoveredValue389 = (javax.crypto.spec.PBEParameterSpec)((java.lang.Object)(arg2));
               ((com.spire.presentation.packages.sprntb)(this)).spr_u201D_ = recoveredValue389;
               com.spire.presentation.packages.sprjc recoveredValue390 = ((com.spire.presentation.packages.sprntb)(this)).spr_u201C_;
               com.spire.presentation.packages.sprff recoveredValue391 = ((com.spire.presentation.packages.sprjc)(recoveredValue390)).spr_u2339__uFEFF__u2014_();
               java.lang.String recoveredValue392 = ((com.spire.presentation.packages.sprff)(recoveredValue391)).spr_u2589_();
               com.spire.presentation.packages.sprt recoveredValue393 = com.spire.presentation.packages.sprvqb.spr_u06E9__u2022_((com.spire.presentation.packages.sprmpb)(recoveredValue375), (java.security.spec.AlgorithmParameterSpec)(arg2), (java.lang.String)(recoveredValue392));
               com.spire.presentation.packages.sprt recoveredValue394 = recoveredValue393;
               boolean recoveredValue395 = ((java.lang.Object)(recoveredValue393) instanceof com.spire.presentation.packages.sprnjd);
               joinrecoveredValue396: {
         if ((recoveredValue395 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue396;
               } else {
                  com.spire.presentation.packages.sprnjd recoveredValue398 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue394));
                  ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue398;
                  
                  break joinrecoveredValue396;
               }
               }
               recoveredValue440 = (java.lang.Object)(recoveredValue394);
               break joinrecoveredValue27;
            }
         } else {
            com.spire.presentation.packages.sprt recoveredValue401 = ((com.spire.presentation.packages.sprmpb)(recoveredValue375)).spr_u2544__u2022_();
            com.spire.presentation.packages.sprt recoveredValue402 = recoveredValue401;
            boolean recoveredValue403 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.IvParameterSpec);
            com.spire.presentation.packages.sprt recoveredValue432;
            com.spire.presentation.packages.sprt recoveredValue433;
            joinrecoveredValue404: {
      if ((recoveredValue403 ? 1 : 0) == 0) {
               boolean recoveredValue405 = ((java.lang.Object)(arg2) instanceof com.spire.presentation.packages.sprdob);
               com.spire.presentation.packages.sprt recoveredValue423;
               joinrecoveredValue406: {
         if ((recoveredValue405 ? 1 : 0) == 0) {
                  recoveredValue423 = (com.spire.presentation.packages.sprt)(recoveredValue402);
                  break joinrecoveredValue406;
               } else {
                  com.spire.presentation.packages.sprdob recoveredValue408 = (com.spire.presentation.packages.sprdob)((java.lang.Object)(arg2));
                  com.spire.presentation.packages.sprdob recoveredValue409 = recoveredValue408;
                  com.spire.presentation.packages.sprrfd recoveredValue412 = new com.spire.presentation.packages.sprrfd((com.spire.presentation.packages.sprt)(recoveredValue402), (byte[])((((com.spire.presentation.packages.sprdob)(recoveredValue409)).spr_u2528__u2030_())));
                  com.spire.presentation.packages.sprrfd recoveredValue413 = recoveredValue412;
                  byte[] recoveredValue414 = ((com.spire.presentation.packages.sprdob)(recoveredValue409)).spr_u252A_();
                  if (recoveredValue414 == null) {
                     recoveredValue423 = (com.spire.presentation.packages.sprt)(recoveredValue413);
                     break joinrecoveredValue406;
                  } else {
                     int recoveredValue416 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
                     if (recoveredValue416 == 0) {
                        recoveredValue423 = (com.spire.presentation.packages.sprt)(recoveredValue413);
                        break joinrecoveredValue406;
                     } else {
                        com.spire.presentation.packages.sprnjd recoveredValue420 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue413), (byte[])((((com.spire.presentation.packages.sprdob)(recoveredValue409)).spr_u252A_())));
                        com.spire.presentation.packages.sprnjd recoveredValue421 = recoveredValue420;
                        recoveredValue423 = (com.spire.presentation.packages.sprt)(recoveredValue421);
                        break joinrecoveredValue406;
                     }
                  }
               }
               }
               recoveredValue432 = (com.spire.presentation.packages.sprt)(recoveredValue423);
      recoveredValue433 = (com.spire.presentation.packages.sprt)(recoveredValue423);
               break joinrecoveredValue404;
            } else {
               javax.crypto.spec.IvParameterSpec recoveredValue425 = (javax.crypto.spec.IvParameterSpec)((java.lang.Object)(arg2));
               javax.crypto.spec.IvParameterSpec recoveredValue426 = recoveredValue425;
               com.spire.presentation.packages.sprnjd recoveredValue429 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue402), (byte[])((((javax.crypto.spec.IvParameterSpec)(recoveredValue426)).getIV())));
               com.spire.presentation.packages.sprnjd recoveredValue430 = recoveredValue429;
               recoveredValue432 = (com.spire.presentation.packages.sprt)(recoveredValue430);
      recoveredValue433 = (com.spire.presentation.packages.sprt)(recoveredValue429);
               break joinrecoveredValue404;
            }
            }
            boolean recoveredValue434 = ((java.lang.Object)(recoveredValue433) instanceof com.spire.presentation.packages.sprnjd);
            joinrecoveredValue435: {
      if ((recoveredValue434 ? 1 : 0) == 0) {
               
               break joinrecoveredValue435;
            } else {
               com.spire.presentation.packages.sprnjd recoveredValue437 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue432));
               ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue437;
               
               break joinrecoveredValue435;
            }
            }
            recoveredValue440 = (java.lang.Object)(recoveredValue432);
            break joinrecoveredValue27;
         }
      }
      }
      int recoveredValue441 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
      java.lang.Object recoveredValue483;
      joinrecoveredValue442: {
if (recoveredValue441 == 0) {
         recoveredValue483 = (java.lang.Object)(recoveredValue440);
         break joinrecoveredValue442;
      } else {
         boolean recoveredValue444 = ((java.lang.Object)(recoveredValue440) instanceof com.spire.presentation.packages.sprnjd);
         if ((recoveredValue444 ? 1 : 0) != 0) {
            recoveredValue483 = (java.lang.Object)(recoveredValue440);
            break joinrecoveredValue442;
         } else {
            boolean recoveredValue446 = ((java.lang.Object)(recoveredValue440) instanceof com.spire.presentation.packages.sprxfd);
            if ((recoveredValue446 ? 1 : 0) != 0) {
               recoveredValue483 = (java.lang.Object)(recoveredValue440);
               break joinrecoveredValue442;
            } else {
               java.security.SecureRandom recoveredValue448 = arg3;
               java.security.SecureRandom recoveredValue455;
               joinrecoveredValue449: {
         if (arg3 != null) {
                  recoveredValue455 = (java.security.SecureRandom)(recoveredValue448);
                  break joinrecoveredValue449;
               } else {
                  java.security.SecureRandom recoveredValue452 = new java.security.SecureRandom();
                  java.security.SecureRandom recoveredValue453 = recoveredValue452;
                  recoveredValue455 = (java.security.SecureRandom)(recoveredValue453);
                  break joinrecoveredValue449;
               }
               }
               if (arg0 == 1) {
                  int recoveredValue456 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
                  byte[] recoveredValue457 = new byte[recoveredValue456];
                  byte[] recoveredValue458 = recoveredValue457;
                  ((java.security.SecureRandom)(recoveredValue455)).nextBytes((byte[])(recoveredValue458));
                  com.spire.presentation.packages.sprnjd recoveredValue460 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue440), (byte[])(recoveredValue458));
                  com.spire.presentation.packages.sprnjd recoveredValue461 = recoveredValue460;
                  com.spire.presentation.packages.sprnjd recoveredValue462 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue460));
                  ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue462;
                  recoveredValue483 = (java.lang.Object)(recoveredValue461);
                  break joinrecoveredValue442;
               } else {
                  if (arg0 != 3) {
                     com.spire.presentation.packages.sprjc recoveredValue464 = ((com.spire.presentation.packages.sprntb)(this)).spr_u201C_;
                     com.spire.presentation.packages.sprff recoveredValue465 = ((com.spire.presentation.packages.sprjc)(recoveredValue464)).spr_u2339__uFEFF__u2014_();
                     java.lang.String recoveredValue466 = ((com.spire.presentation.packages.sprff)(recoveredValue465)).spr_u2589_();
                     java.lang.String recoveredValue467 = "6\u001f6\u001b \u001a";
                     java.lang.String recoveredValue468 = com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(recoveredValue467));
                     int recoveredValue469 = ((java.lang.String)(recoveredValue466)).indexOf((java.lang.String)(recoveredValue468));
                     if (!(recoveredValue469 >= 0)) {
                        java.security.InvalidAlgorithmParameterException recoveredValue473 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(("N\u0016\u00000vYS\u001cTYW\u0011E\u0017\u0000\u0016N\u001c\u0000\u001cX\tE\u001aT\u001cD"))))));
                        throw recoveredValue473;
                     }
                     recoveredValue483 = (java.lang.Object)(recoveredValue440);
                     break joinrecoveredValue442;
                  } else {
                     int recoveredValue475 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2046_;
                     byte[] recoveredValue476 = new byte[recoveredValue475];
                     byte[] recoveredValue477 = recoveredValue476;
                     ((java.security.SecureRandom)(recoveredValue455)).nextBytes((byte[])(recoveredValue477));
                     com.spire.presentation.packages.sprnjd recoveredValue479 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue440), (byte[])(recoveredValue477));
                     com.spire.presentation.packages.sprnjd recoveredValue480 = recoveredValue479;
                     com.spire.presentation.packages.sprnjd recoveredValue481 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue479));
                     ((com.spire.presentation.packages.sprntb)(this)).spr_uFE3B_ = recoveredValue481;
                     recoveredValue483 = (java.lang.Object)(recoveredValue480);
                     break joinrecoveredValue442;
                  }
               }
            }
         }
      }
      }
      java.lang.Object recoveredValue492;
      joinrecoveredValue484: {
if (arg3 == null) {
         recoveredValue492 = (java.lang.Object)(recoveredValue483);
         break joinrecoveredValue484;
      } else {
         boolean recoveredValue486 = ((com.spire.presentation.packages.sprntb)(this)).spr_u2018_;
         if ((recoveredValue486 ? 1 : 0) == 0) {
            recoveredValue492 = (java.lang.Object)(recoveredValue483);
            break joinrecoveredValue484;
         } else {
            com.spire.presentation.packages.spraed recoveredValue489 = new com.spire.presentation.packages.spraed((com.spire.presentation.packages.sprt)(recoveredValue483), (java.security.SecureRandom)(arg3));
            com.spire.presentation.packages.spraed recoveredValue490 = recoveredValue489;
            recoveredValue492 = (java.lang.Object)(recoveredValue490);
            break joinrecoveredValue484;
         }
      }
      }
      try {
         switch ((int)(arg0)) {
            case 1: case 3: {
            com.spire.presentation.packages.sprntb recoveredValue493 = (com.spire.presentation.packages.sprntb)(this);
            looprecoveredValue494: while (true) {
               if (!(0 != 0)) {
                  com.spire.presentation.packages.sprjc recoveredValue495 = ((com.spire.presentation.packages.sprntb)(recoveredValue493)).spr_u201C_;
                  ((com.spire.presentation.packages.sprjc)(recoveredValue495)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue492));
                  return;
               }
               com.spire.presentation.packages.sprntb recoveredValue496 = (com.spire.presentation.packages.sprntb)(recoveredValue493);
               recoveredValue493 = recoveredValue496;
               continue looprecoveredValue494;
            }
            }
            case 2: case 4: {
            com.spire.presentation.packages.sprjc recoveredValue497 = ((com.spire.presentation.packages.sprntb)(this)).spr_u201C_;
            ((com.spire.presentation.packages.sprjc)(recoveredValue497)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue492));
            return;
            }
            default: {
            java.security.InvalidParameterException recoveredValue509 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("-\b3\b7\u00116F7\u00165\t<\u0003x"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprepaa.spr_u2156__u201C_((java.lang.String)(("\u0000\tA\nS\u001cD"))))))))).toString())));
            throw recoveredValue509;
            }
         }
      } catch (java.lang.Exception recoveredValue510) {
         java.security.InvalidKeyException recoveredValue513 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue510)).getMessage())));
         throw recoveredValue513;
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      this.spr_u2020_ = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      if (this.spr_u2020_.equals(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d%\u001a"))) {
         this.spr_u2046_ = 0;
         this.spr_u201C_ = new sprdrb(this.spr_u00A7_);
      } else if (this.spr_u2020_.equals(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c;c"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = new sprdrb(new sprgnd(this.spr_u00A7_));
      } else if (this.spr_u2020_.startsWith(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017 \u001a"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         if (this.spr_u2020_.length() != 3) {
            int j = Integer.parseInt(this.spr_u2020_.substring(3));
            this.spr_u201C_ = new sprdrb(new sprwid(this.spr_u00A7_, j));
         } else {
            this.spr_u201C_ = new sprdrb(new sprwid(this.spr_u00A7_, 8 * this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */()));
         }
      } else if (this.spr_u2020_.startsWith(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c?b"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         if (this.spr_u2020_.length() != 3) {
            int i = Integer.parseInt(this.spr_u2020_.substring(3));
            this.spr_u201C_ = new sprdrb(new sprcgd(this.spr_u00A7_, i));
         } else {
            this.spr_u201C_ = new sprdrb(new sprcgd(this.spr_u00A7_, 8 * this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */()));
         }
      } else if (this.spr_u2020_.startsWith(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b!\b"))) {
         boolean flag = this.spr_u2020_.equalsIgnoreCase(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")g)c?b\u000eI\rH0v"));
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = new sprdrb(new sprikd(this.spr_u00A7_, flag));
      } else if (this.spr_u2020_.equalsIgnoreCase(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(")(\u000366\u001f6\u001b \u001a"))) {
         this.spr_u2046_ = 0;
         this.spr_u201C_ = new sprdrb(new sprodd(this.spr_u00A7_));
      } else if (this.spr_u2020_.startsWith(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s0c"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         if (this.spr_u2046_ < 16) {
            throw new IllegalArgumentException(
               sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "19\u00146\u000f6\u0001bF\u000b/\u001bK\u0015\t<\u0003x\u00059\bx\u0004=\u00057\u000b=F9F,\u00117\u00121\u000b=K(\u0007<F1\u0000x\u00120\u0003x\u00044\t;\r+\u000f\"\u0003x\t>F,\u000e=F;\u000f(\u000e=\u0014x\u000f+F,\t7F+\u000b9\n4Hx3+\u0003x\u0007x\u00051\u00160\u0003*F/\u000f,\u000ex\u0007x\u00044\t;\rx\u00151\u001c=F7\u0000x\u0007,F4\u00039\u0015,FiT`F:\u000f,\u0015xN=H?Hx'\u001d5q"
               )
            );
         }

         this.spr_u201C_ = new sprdrb(new sprxdd(new sprcmd(this.spr_u00A7_)));
      } else if (this.spr_u2020_.startsWith(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c-r"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = new sprdrb(new sprxdd(new sprcmd(this.spr_u00A7_)));
      } else if (this.spr_u2020_.startsWith(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0017 \u001a"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = new sprdrb(new sprxdd(new sprncd(this.spr_u00A7_)));
      } else if (this.spr_u2020_.startsWith(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">c?b"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = new sprdrb(new sprxdd(new sprvkd(this.spr_u00A7_)));
      } else if (this.spr_u2020_.startsWith(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b2\u000b"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = new sprdrb(new sprhkd(new sprgnd(this.spr_u00A7_)));
      } else if (this.spr_u2020_.startsWith(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c:m"))) {
         this.spr_u2046_ = 13;
         this.spr_u201C_ = new sprnob(new sprljd(this.spr_u00A7_));
      } else if (this.spr_u2020_.startsWith(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017%\u001a"))) {
         if (this.spr_u203B_ != null) {
            this.spr_u2046_ = 15;
            this.spr_u201C_ = new sprnob(new spryed(this.spr_u00A7_, this.spr_u203B_.spr_u2500_/* $VF was: spr─ */()));
         } else {
            throw new NoSuchAlgorithmException(
               new StringBuilder().insert(0, sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0018N^TYS\fP\tO\u000bTYM\u0016D\u001c\u0000")).append(s).toString()
            );
         }
      } else if (this.spr_u2020_.startsWith(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d'\u0000"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = new sprnob(new sprsld(this.spr_u00A7_));
      } else if (this.spr_u2020_.startsWith(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g:m"))) {
         this.spr_u2046_ = this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = new sprnob(new sprhld(this.spr_u00A7_));
      } else {
         throw new NoSuchAlgorithmException(
            new StringBuilder().insert(0, sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u00076A,F+\u0013(\u00167\u0014,F5\t<\u0003x")).append(s).toString()
         );
      }
   }

   

   @Override
   public AlgorithmParameters engineGetParameters() {
      if (this.spr_uFEFF__u2014_ != null) {
         return this.spr_uFEFF__u2014_;
      }

      if (this.spr_u201D_ != null) {
         try {
            this.spr_uFEFF__u2014_ = AlgorithmParameters.getInstance(this.spr_u203C_, "BC");
            this.spr_uFEFF__u2014_.init(this.spr_u201D_);
         } catch (Exception exception2) {
            return null;
         }

         return this.spr_uFEFF__u2014_;
      } else if (this.spr_uFE3B_ != null) {
         String s;
         if ((s = this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */()).indexOf(47) >= 0) {
            s = s.substring(0, s.indexOf(47));
         }

         try {
            this.spr_uFEFF__u2014_ = AlgorithmParameters.getInstance(s, "BC");
            this.spr_uFEFF__u2014_.init(this.spr_uFE3B_.spr_u252A_/* $VF was: spr┪ */());
            return this.spr_uFEFF__u2014_;
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }
      } else if (this.spr_u2031_ != null) {
         try {
            this.spr_uFEFF__u2014_ = AlgorithmParameters.getInstance(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g:m"), "BC");
            this.spr_uFEFF__u2014_.init(new spryve(this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */(), this.spr_u2031_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()).spr_u2018_/* $VF was: spr‘ */());
         } catch (Exception exception1) {
            throw new RuntimeException(exception1.toString());
         }

         return this.spr_uFEFF__u2014_;
      } else {
         return this.spr_uFEFF__u2014_;
      }
   }

   @Override
   public int engineGetKeySize(Key key) {
      return key.getEncoded().length * 8;
   }

   @Override
   public void engineUpdateAAD(byte[] abyte, int i, int j) {
      this.spr_u201C_.spr_uFE3C__uFEFF__u2014_/* $VF was: spr︼﻿— */(abyte, i, j);
   }

   @Override
   public void engineUpdateAAD(ByteBuffer bytebuffer) {
      int i = bytebuffer.arrayOffset() + bytebuffer.position();
      int j = bytebuffer.limit() - bytebuffer.position();
      this.engineUpdateAAD(bytebuffer.array(), i, j);
   }

   @Override
   public int engineGetBlockSize() {
      return this.spr_u00A7_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      try {
         return this.spr_u201C_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
      } catch (sprjkd sprjkd) {
         throw new ShortBufferException(sprjkd.getMessage());
      }
   }

   

   


   public static Class spr_u2339__u2022_/* $VF was: spr⌹• */(String value) {
      return spr_u2121__u00A9_/* $VF was: spr℡© */(value);
   }

   private static Class spr_u2121__u00A9_/* $VF was: spr℡© */(String value) {
      try {
         Class result = sprntb.class.getClassLoader().loadClass(value);
         return result;
      } catch (Exception exception) {
         return null;
      }
   }

   private boolean spr_u257B__u2031_(String arg0) {
      return sprmnja.spr_u2156__u201C_("\u001b%\u0015").equals(arg0) || sprepaa.spr_u2156__u201C_("e8x").equals(arg0) || sprmnja.spr_u2156__u201C_("\u001f%\u0015").equals(arg0) || sprepaa.spr_u2156__u201C_("o:b").equals(arg0);
   }


   public sprntb(com.spire.presentation.packages.sprac arg0) {
      super();
      java.lang.Class[] recoveredValue0 = new java.lang.Class[6];
      java.lang.Class recoveredValue1 = javax.crypto.spec.RC2ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue1;
      java.lang.Class recoveredValue2 = javax.crypto.spec.RC5ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[1] = recoveredValue2;
      java.lang.Class recoveredValue3 = javax.crypto.spec.IvParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[2] = recoveredValue3;
      java.lang.Class recoveredValue4 = javax.crypto.spec.PBEParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[3] = recoveredValue4;
      java.lang.Class recoveredValue5 = com.spire.presentation.packages.sprdob.class;
      ((java.lang.Object[])(recoveredValue0))[4] = recoveredValue5;
      java.lang.Class recoveredValue6 = com.spire.presentation.packages.sprntb.spr_u2026_;
      ((java.lang.Object[])(recoveredValue0))[5] = recoveredValue6;
      this.spr_u00AC_ = recoveredValue0;
      this.spr_u2046_ = 0;
      this.spr_u201D_ = null;
      this.spr_u203C_ = null;
      this.spr_u2020_ = null;
      com.spire.presentation.packages.sprff recoveredValue7 = ((com.spire.presentation.packages.sprac)(arg0)).spr_u2500_();
      this.spr_u00A7_ = recoveredValue7;
      this.spr_u203B_ = arg0;
      com.spire.presentation.packages.sprdrb recoveredValue10 = new com.spire.presentation.packages.sprdrb((com.spire.presentation.packages.sprff)((((com.spire.presentation.packages.sprac)(arg0)).spr_u2500_())));
      this.spr_u201C_ = recoveredValue10;
      return;
   }

   public sprntb(com.spire.presentation.packages.sprff arg0) {
      super();
      java.lang.Class[] recoveredValue0 = new java.lang.Class[6];
      java.lang.Class recoveredValue1 = javax.crypto.spec.RC2ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue1;
      java.lang.Class recoveredValue2 = javax.crypto.spec.RC5ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[1] = recoveredValue2;
      java.lang.Class recoveredValue3 = javax.crypto.spec.IvParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[2] = recoveredValue3;
      java.lang.Class recoveredValue4 = javax.crypto.spec.PBEParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[3] = recoveredValue4;
      java.lang.Class recoveredValue5 = com.spire.presentation.packages.sprdob.class;
      ((java.lang.Object[])(recoveredValue0))[4] = recoveredValue5;
      java.lang.Class recoveredValue6 = com.spire.presentation.packages.sprntb.spr_u2026_;
      ((java.lang.Object[])(recoveredValue0))[5] = recoveredValue6;
      this.spr_u00AC_ = recoveredValue0;
      this.spr_u2046_ = 0;
      this.spr_u201D_ = null;
      this.spr_u203C_ = null;
      this.spr_u2020_ = null;
      this.spr_u00A7_ = arg0;
      com.spire.presentation.packages.sprdrb recoveredValue8 = new com.spire.presentation.packages.sprdrb((com.spire.presentation.packages.sprff)(arg0));
      this.spr_u201C_ = recoveredValue8;
      return;
   }

   public sprntb(com.spire.presentation.packages.sprxdd arg0, int arg1) {
      super();
      java.lang.Class[] recoveredValue0 = new java.lang.Class[6];
      java.lang.Class recoveredValue1 = javax.crypto.spec.RC2ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue1;
      java.lang.Class recoveredValue2 = javax.crypto.spec.RC5ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[1] = recoveredValue2;
      java.lang.Class recoveredValue3 = javax.crypto.spec.IvParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[2] = recoveredValue3;
      java.lang.Class recoveredValue4 = javax.crypto.spec.PBEParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[3] = recoveredValue4;
      java.lang.Class recoveredValue5 = com.spire.presentation.packages.sprdob.class;
      ((java.lang.Object[])(recoveredValue0))[4] = recoveredValue5;
      java.lang.Class recoveredValue6 = com.spire.presentation.packages.sprntb.spr_u2026_;
      ((java.lang.Object[])(recoveredValue0))[5] = recoveredValue6;
      this.spr_u00AC_ = recoveredValue0;
      this.spr_u2046_ = 0;
      this.spr_u201D_ = null;
      this.spr_u203C_ = null;
      this.spr_u2020_ = null;
      com.spire.presentation.packages.sprff recoveredValue7 = ((com.spire.presentation.packages.sprxdd)(arg0)).spr_u2339__uFEFF__u2014_();
      this.spr_u00A7_ = recoveredValue7;
      com.spire.presentation.packages.sprdrb recoveredValue9 = new com.spire.presentation.packages.sprdrb((com.spire.presentation.packages.sprxdd)(arg0));
      this.spr_u201C_ = recoveredValue9;
      int recoveredValue10 = (arg1 / 8);
      this.spr_u2046_ = recoveredValue10;
      return;
   }

   public sprntb(com.spire.presentation.packages.sprpj arg0) {
      super();
      java.lang.Class[] recoveredValue0 = new java.lang.Class[6];
      java.lang.Class recoveredValue1 = javax.crypto.spec.RC2ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue1;
      java.lang.Class recoveredValue2 = javax.crypto.spec.RC5ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[1] = recoveredValue2;
      java.lang.Class recoveredValue3 = javax.crypto.spec.IvParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[2] = recoveredValue3;
      java.lang.Class recoveredValue4 = javax.crypto.spec.PBEParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[3] = recoveredValue4;
      java.lang.Class recoveredValue5 = com.spire.presentation.packages.sprdob.class;
      ((java.lang.Object[])(recoveredValue0))[4] = recoveredValue5;
      java.lang.Class recoveredValue6 = com.spire.presentation.packages.sprntb.spr_u2026_;
      ((java.lang.Object[])(recoveredValue0))[5] = recoveredValue6;
      this.spr_u00AC_ = recoveredValue0;
      this.spr_u2046_ = 0;
      this.spr_u201D_ = null;
      this.spr_u203C_ = null;
      this.spr_u2020_ = null;
      com.spire.presentation.packages.sprff recoveredValue7 = ((com.spire.presentation.packages.sprpj)(arg0)).spr_u2339__uFEFF__u2014_();
      this.spr_u00A7_ = recoveredValue7;
      com.spire.presentation.packages.sprff recoveredValue8 = ((com.spire.presentation.packages.sprntb)(this)).spr_u00A7_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprff)(recoveredValue8)).spr_u257C_();
      this.spr_u2046_ = recoveredValue9;
      com.spire.presentation.packages.sprnob recoveredValue11 = new com.spire.presentation.packages.sprnob((com.spire.presentation.packages.sprpj)(arg0));
      this.spr_u201C_ = recoveredValue11;
      return;
   }

   public sprntb(com.spire.presentation.packages.sprff arg0, int arg1) {
      super();
      java.lang.Class[] recoveredValue0 = new java.lang.Class[6];
      java.lang.Class recoveredValue1 = javax.crypto.spec.RC2ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue1;
      java.lang.Class recoveredValue2 = javax.crypto.spec.RC5ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[1] = recoveredValue2;
      java.lang.Class recoveredValue3 = javax.crypto.spec.IvParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[2] = recoveredValue3;
      java.lang.Class recoveredValue4 = javax.crypto.spec.PBEParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[3] = recoveredValue4;
      java.lang.Class recoveredValue5 = com.spire.presentation.packages.sprdob.class;
      ((java.lang.Object[])(recoveredValue0))[4] = recoveredValue5;
      java.lang.Class recoveredValue6 = com.spire.presentation.packages.sprntb.spr_u2026_;
      ((java.lang.Object[])(recoveredValue0))[5] = recoveredValue6;
      this.spr_u00AC_ = recoveredValue0;
      this.spr_u2046_ = 0;
      this.spr_u201D_ = null;
      this.spr_u203C_ = null;
      this.spr_u2020_ = null;
      this.spr_u00A7_ = arg0;
      com.spire.presentation.packages.sprdrb recoveredValue8 = new com.spire.presentation.packages.sprdrb((com.spire.presentation.packages.sprff)(arg0));
      this.spr_u201C_ = recoveredValue8;
      int recoveredValue9 = (arg1 / 8);
      this.spr_u2046_ = recoveredValue9;
      return;
   }
}
