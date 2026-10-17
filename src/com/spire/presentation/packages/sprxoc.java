package com.spire.presentation.packages;


import com.spire.presentation.packages.sprab;
import com.spire.presentation.packages.sprbme;
import com.spire.presentation.packages.sprdg;
import com.spire.presentation.packages.sprdh;
import com.spire.presentation.packages.spreed;
import com.spire.presentation.packages.sprel;
import com.spire.presentation.packages.sprggd;
import com.spire.presentation.packages.sprhgb;
import com.spire.presentation.packages.sprib;
import com.spire.presentation.packages.spriwa;
import com.spire.presentation.packages.sprizd;
import com.spire.presentation.packages.sprjkc;
import com.spire.presentation.packages.sprm;
import com.spire.presentation.packages.sprpzca;
import com.spire.presentation.packages.sprqb;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprrb;
import com.spire.presentation.packages.sprrmd;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprtdd;
import com.spire.presentation.packages.sprtnd;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprvb;
import com.spire.presentation.packages.sprvmz;
import com.spire.presentation.packages.sprwmd;
import com.spire.presentation.packages.sprywa;
import com.spire.presentation.packages.sprzf;
import java.security.PrivateKey;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;

public class sprxoc extends KeyAgreementSpi {
   private sprqid spr_u2019_;
   private BigInteger spr_u00B6_;
   private String spr_u201C_;
   private static final sprizd spr_u2018_ = new sprizd();
   private static final Hashtable spr_u2020_ = new Hashtable();
   private static final Hashtable spr_u2026_ = new Hashtable();
   private sprzf spr_u203C_;
   private static final Hashtable spr_u201D_ = new Hashtable();
   private sprib spr_u2031_;

   @Override
   public void engineInit(Key key, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u253C__u2031_/* $VF was: spr┼‱ */(key);
   }

   public sprxoc(String s, sprzf sprzf, sprib sprib) {
      this.spr_u201C_ = s;
      this.spr_u203C_ = sprzf;
      this.spr_u2031_ = sprib;
   }

   @Override
   public javax.crypto.SecretKey engineGenerateSecret(java.lang.String arg0) throws java.security.NoSuchAlgorithmException {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprxoc)(this)).spr_u00B6_;
      byte[] recoveredValue1 = this.spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue0));
      byte[] recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprywa.spr_u2543__u201D_((java.lang.String)(arg0));
      java.lang.String recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = arg0;
      java.util.Hashtable recoveredValue6 = com.spire.presentation.packages.sprxoc.spr_u201D_;
      boolean recoveredValue7 = ((java.util.Hashtable)(recoveredValue6)).containsKey((java.lang.Object)(recoveredValue4));
      if ((recoveredValue7 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprib recoveredValue8 = ((com.spire.presentation.packages.sprxoc)(this)).spr_u2031_;
         if (recoveredValue8 == null) {
            java.util.Hashtable recoveredValue9 = com.spire.presentation.packages.sprxoc.spr_u2020_;
            boolean recoveredValue10 = ((java.util.Hashtable)(recoveredValue9)).containsKey((java.lang.Object)(recoveredValue5));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               java.util.Hashtable recoveredValue11 = com.spire.presentation.packages.sprxoc.spr_u2026_;
               boolean recoveredValue12 = ((java.util.Hashtable)(recoveredValue11)).containsKey((java.lang.Object)(recoveredValue5));
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  javax.crypto.spec.SecretKeySpec recoveredValue14 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue2), (java.lang.String)(arg0));
                  return (javax.crypto.SecretKey)(recoveredValue14);
               } else {
                  com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue2));
                  javax.crypto.spec.SecretKeySpec recoveredValue16 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue2), (java.lang.String)(arg0));
                  return (javax.crypto.SecretKey)(recoveredValue16);
               }
            } else {
               java.util.Hashtable recoveredValue17 = com.spire.presentation.packages.sprxoc.spr_u2020_;
               java.lang.Object recoveredValue18 = ((java.util.Hashtable)(recoveredValue17)).get((java.lang.Object)(recoveredValue5));
               java.lang.Integer recoveredValue19 = (java.lang.Integer)((java.lang.Object)(recoveredValue18));
               java.lang.Integer recoveredValue20 = recoveredValue19;
               int recoveredValue21 = ((java.lang.Integer)(recoveredValue19)).intValue();
               int recoveredValue22 = (recoveredValue21 / 8);
               byte[] recoveredValue23 = new byte[recoveredValue22];
               byte[] recoveredValue24 = recoveredValue23;
               int recoveredValue25 = recoveredValue24.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(0), (java.lang.Object)(recoveredValue24), (int)(0), (int)(recoveredValue25));
               byte[] recoveredValue26 = recoveredValue24;
               java.util.Hashtable recoveredValue27 = com.spire.presentation.packages.sprxoc.spr_u2026_;
               boolean recoveredValue28 = ((java.util.Hashtable)(recoveredValue27)).containsKey((java.lang.Object)(recoveredValue5));
               if ((recoveredValue28 ? 1 : 0) == 0) {
                  javax.crypto.spec.SecretKeySpec recoveredValue30 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue26), (java.lang.String)(arg0));
                  return (javax.crypto.SecretKey)(recoveredValue30);
               } else {
                  com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue26));
                  javax.crypto.spec.SecretKeySpec recoveredValue32 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue26), (java.lang.String)(arg0));
                  return (javax.crypto.SecretKey)(recoveredValue32);
               }
            }
         } else {
            java.util.Hashtable recoveredValue33 = com.spire.presentation.packages.sprxoc.spr_u2020_;
            boolean recoveredValue34 = ((java.util.Hashtable)(recoveredValue33)).containsKey((java.lang.Object)(recoveredValue5));
            if (!((recoveredValue34 ? 1 : 0) != 0)) {
               java.security.NoSuchAlgorithmException recoveredValue43 = new java.security.NoSuchAlgorithmException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvmz.spr_u2156__u201C_((java.lang.String)(("$r:r>k?<0p6s#u%t<<4r2s$r%y#y5&q"))))))))).append((java.lang.String)(arg0))))).toString())));
               throw recoveredValue43;
            }
            java.util.Hashtable recoveredValue44 = com.spire.presentation.packages.sprxoc.spr_u2020_;
            java.lang.Object recoveredValue45 = ((java.util.Hashtable)(recoveredValue44)).get((java.lang.Object)(recoveredValue5));
            java.lang.Integer recoveredValue46 = (java.lang.Integer)((java.lang.Object)(recoveredValue45));
            int recoveredValue47 = ((java.lang.Integer)(recoveredValue46)).intValue();
            int recoveredValue48 = recoveredValue47;
            com.spire.presentation.packages.sprrmd recoveredValue52 = new com.spire.presentation.packages.sprrmd((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)(recoveredValue5)))), (int)(recoveredValue48), (byte[])(recoveredValue2));
            com.spire.presentation.packages.sprrmd recoveredValue53 = recoveredValue52;
            int recoveredValue54 = (recoveredValue48 / 8);
            byte[] recoveredValue55 = new byte[recoveredValue54];
            byte[] recoveredValue56 = recoveredValue55;
            com.spire.presentation.packages.sprib recoveredValue57 = ((com.spire.presentation.packages.sprxoc)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprib)(recoveredValue57)).spr_u222D__uFEFF__u2014_((com.spire.presentation.packages.sprel)(recoveredValue53));
            com.spire.presentation.packages.sprib recoveredValue58 = ((com.spire.presentation.packages.sprxoc)(this)).spr_u2031_;
            int recoveredValue59 = recoveredValue56.length;
            int recoveredValue60 = ((com.spire.presentation.packages.sprib)(recoveredValue58)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue56), (int)(0), (int)(recoveredValue59));
            byte[] recoveredValue61 = recoveredValue56;
            java.util.Hashtable recoveredValue62 = com.spire.presentation.packages.sprxoc.spr_u2026_;
            boolean recoveredValue63 = ((java.util.Hashtable)(recoveredValue62)).containsKey((java.lang.Object)(recoveredValue5));
            if ((recoveredValue63 ? 1 : 0) == 0) {
               javax.crypto.spec.SecretKeySpec recoveredValue65 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue61), (java.lang.String)(arg0));
               return (javax.crypto.SecretKey)(recoveredValue65);
            } else {
               com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue61));
               javax.crypto.spec.SecretKeySpec recoveredValue67 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue61), (java.lang.String)(arg0));
               return (javax.crypto.SecretKey)(recoveredValue67);
            }
         }
      } else {
         java.util.Hashtable recoveredValue68 = com.spire.presentation.packages.sprxoc.spr_u201D_;
         java.lang.Object recoveredValue69 = ((java.util.Hashtable)(recoveredValue68)).get((java.lang.Object)(recoveredValue4));
         com.spire.presentation.packages.sprtzd recoveredValue70 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue69));
         java.lang.String recoveredValue71 = ((com.spire.presentation.packages.sprtzd)(recoveredValue70)).spr_u2539__u2018_();
         java.lang.String recoveredValue72 = recoveredValue71;
         com.spire.presentation.packages.sprib recoveredValue73 = ((com.spire.presentation.packages.sprxoc)(this)).spr_u2031_;
         if (recoveredValue73 == null) {
            java.util.Hashtable recoveredValue74 = com.spire.presentation.packages.sprxoc.spr_u2020_;
            boolean recoveredValue75 = ((java.util.Hashtable)(recoveredValue74)).containsKey((java.lang.Object)(recoveredValue72));
            if ((recoveredValue75 ? 1 : 0) == 0) {
               java.util.Hashtable recoveredValue76 = com.spire.presentation.packages.sprxoc.spr_u2026_;
               boolean recoveredValue77 = ((java.util.Hashtable)(recoveredValue76)).containsKey((java.lang.Object)(recoveredValue72));
               if ((recoveredValue77 ? 1 : 0) == 0) {
                  javax.crypto.spec.SecretKeySpec recoveredValue79 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue2), (java.lang.String)(arg0));
                  return (javax.crypto.SecretKey)(recoveredValue79);
               } else {
                  com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue2));
                  javax.crypto.spec.SecretKeySpec recoveredValue81 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue2), (java.lang.String)(arg0));
                  return (javax.crypto.SecretKey)(recoveredValue81);
               }
            } else {
               java.util.Hashtable recoveredValue82 = com.spire.presentation.packages.sprxoc.spr_u2020_;
               java.lang.Object recoveredValue83 = ((java.util.Hashtable)(recoveredValue82)).get((java.lang.Object)(recoveredValue72));
               java.lang.Integer recoveredValue84 = (java.lang.Integer)((java.lang.Object)(recoveredValue83));
               java.lang.Integer recoveredValue85 = recoveredValue84;
               int recoveredValue86 = ((java.lang.Integer)(recoveredValue84)).intValue();
               int recoveredValue87 = (recoveredValue86 / 8);
               byte[] recoveredValue88 = new byte[recoveredValue87];
               byte[] recoveredValue89 = recoveredValue88;
               int recoveredValue90 = recoveredValue89.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(0), (java.lang.Object)(recoveredValue89), (int)(0), (int)(recoveredValue90));
               byte[] recoveredValue91 = recoveredValue89;
               java.util.Hashtable recoveredValue92 = com.spire.presentation.packages.sprxoc.spr_u2026_;
               boolean recoveredValue93 = ((java.util.Hashtable)(recoveredValue92)).containsKey((java.lang.Object)(recoveredValue72));
               if ((recoveredValue93 ? 1 : 0) == 0) {
                  javax.crypto.spec.SecretKeySpec recoveredValue95 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue91), (java.lang.String)(arg0));
                  return (javax.crypto.SecretKey)(recoveredValue95);
               } else {
                  com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue91));
                  javax.crypto.spec.SecretKeySpec recoveredValue97 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue91), (java.lang.String)(arg0));
                  return (javax.crypto.SecretKey)(recoveredValue97);
               }
            }
         } else {
            java.util.Hashtable recoveredValue98 = com.spire.presentation.packages.sprxoc.spr_u2020_;
            boolean recoveredValue99 = ((java.util.Hashtable)(recoveredValue98)).containsKey((java.lang.Object)(recoveredValue72));
            if (!((recoveredValue99 ? 1 : 0) != 0)) {
               java.security.NoSuchAlgorithmException recoveredValue108 = new java.security.NoSuchAlgorithmException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvmz.spr_u2156__u201C_((java.lang.String)(("$r:r>k?<0p6s#u%t<<4r2s$r%y#y5&q"))))))))).append((java.lang.String)(arg0))))).toString())));
               throw recoveredValue108;
            }
            java.util.Hashtable recoveredValue109 = com.spire.presentation.packages.sprxoc.spr_u2020_;
            java.lang.Object recoveredValue110 = ((java.util.Hashtable)(recoveredValue109)).get((java.lang.Object)(recoveredValue72));
            java.lang.Integer recoveredValue111 = (java.lang.Integer)((java.lang.Object)(recoveredValue110));
            int recoveredValue112 = ((java.lang.Integer)(recoveredValue111)).intValue();
            int recoveredValue113 = recoveredValue112;
            com.spire.presentation.packages.sprrmd recoveredValue117 = new com.spire.presentation.packages.sprrmd((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)(recoveredValue72)))), (int)(recoveredValue113), (byte[])(recoveredValue2));
            com.spire.presentation.packages.sprrmd recoveredValue118 = recoveredValue117;
            int recoveredValue119 = (recoveredValue113 / 8);
            byte[] recoveredValue120 = new byte[recoveredValue119];
            byte[] recoveredValue121 = recoveredValue120;
            com.spire.presentation.packages.sprib recoveredValue122 = ((com.spire.presentation.packages.sprxoc)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprib)(recoveredValue122)).spr_u222D__uFEFF__u2014_((com.spire.presentation.packages.sprel)(recoveredValue118));
            com.spire.presentation.packages.sprib recoveredValue123 = ((com.spire.presentation.packages.sprxoc)(this)).spr_u2031_;
            int recoveredValue124 = recoveredValue121.length;
            int recoveredValue125 = ((com.spire.presentation.packages.sprib)(recoveredValue123)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue121), (int)(0), (int)(recoveredValue124));
            byte[] recoveredValue126 = recoveredValue121;
            java.util.Hashtable recoveredValue127 = com.spire.presentation.packages.sprxoc.spr_u2026_;
            boolean recoveredValue128 = ((java.util.Hashtable)(recoveredValue127)).containsKey((java.lang.Object)(recoveredValue72));
            if ((recoveredValue128 ? 1 : 0) == 0) {
               javax.crypto.spec.SecretKeySpec recoveredValue130 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue126), (java.lang.String)(arg0));
               return (javax.crypto.SecretKey)(recoveredValue130);
            } else {
               com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue126));
               javax.crypto.spec.SecretKeySpec recoveredValue132 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue126), (java.lang.String)(arg0));
               return (javax.crypto.SecretKey)(recoveredValue132);
            }
         }
      }
   }

   static {
      Integer integer = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64);
      Integer integer1 = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128);
      Integer integer2 = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192);
      Integer integer3 = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256);
      spr_u2020_.put(sprdg.spr_u224C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2020_.put(sprdg.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2020_.put(sprdg.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2020_.put(sprdg.spr_u224B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2020_.put(sprdg.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2020_.put(sprdg.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2020_.put(sprm.spr_u2444_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2020_.put(sprm.spr_u246B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2020_.put(sprdh.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer);
      spr_u201D_.put(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u000f<\u000f+\u000f"), sprm.spr_u246B_);
      spr_u201D_.put(sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010Y\u0002"), sprdg.spr_u2022_);
      spr_u201D_.put("DES", sprdh.spr_u2022_);
      spr_u2026_.put("DES", "DES");
      spr_u2026_.put(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u000f<\u000f+\u000f"), "DES");
      spr_u2026_.put(sprdh.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
      spr_u2026_.put(sprm.spr_u246B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
      spr_u2026_.put(sprm.spr_u2444_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
   }

   @Override
   public byte[] engineGenerateSecret() throws IllegalStateException {
      if (this.spr_u2031_ != null) {
         throw new UnsupportedOperationException(sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0015Zq\u007f0rqs?p(<3yqi\"y5<&t4rq}={>n8h9qqu\"<:r>k?"));
      } else {
         return this.spr_u25CD__u2031_/* $VF was: spr◍‱ */(this.spr_u00B6_);
      }
   }

   @Override
   public Key engineDoPhase(Key key, boolean i) throws InvalidKeyException, IllegalStateException {
      if (this.spr_u2019_ == null) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u201C_)
               .append(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0001%\u001bj\u0006$\u0006>\u0006+\u0003#\u001c/\u000bd"))
               .toString()
         );
      }

      if (!i) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u201C_).append(sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u007f0rqs?p(<3yq~4h&y4rqh&sql0n%u4o\u007f")).toString()
         );
      }

      sprt sprt;
      sprxoc sprxoc;
      if (this.spr_u203C_ instanceof sprpzca) {
         if (!(key instanceof sprrb)) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, this.spr_u201C_)
                  .append(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("O!\n3O+\b8\n/\u0002/\u0001>O8\n;\u001a#\u001d/\u001cj"))
                  .append(spr_u2046__u2022_/* $VF was: spr⁆• */(sprrb.class))
                  .append(sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<7s#<5s\u0001t0o4"))
                  .toString()
            );
         }

         sprrb sprrb;
         sprwmd sprwmdx = (sprwmd)sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((sprrb = (sprrb)key).spr_u254B_/* $VF was: spr╋ */());
         sprwmd sprwmdx__local144_17 = (sprwmd)sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprrb.spr_u2247__uFEFF__u2014_/* $VF was: spr≇﻿— */());
         sprt = new sprggd(sprwmdx__local144_17, sprwmdx__local144_17);
         sprxoc = this;
      } else {
         if (!(key instanceof PublicKey)) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, this.spr_u201C_)
                  .append(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("O!\n3O+\b8\n/\u0002/\u0001>O8\n;\u001a#\u001d/\u001cj"))
                  .append(spr_u2046__u2022_/* $VF was: spr⁆• */(sprvb.class))
                  .append(sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<7s#<5s\u0001t0o4"))
                  .toString()
            );
         }

         sprt = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprxoc = this;
      }

      sprxoc.spr_u00B6_ = this.spr_u203C_.spr_u253C__uFEFF__u2014_/* $VF was: spr┼﻿— */(sprt);
      return null;
   }

   @Override
   public int engineGenerateSecret(byte[] abyte, int i) throws IllegalStateException, ShortBufferException {
      byte[] abyte1 = this.engineGenerateSecret();
      if (abyte.length - i < abyte1.length) {
         throw new ShortBufferException(
            new StringBuilder()
               .insert(0, this.spr_u201C_)
               .append(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0004/\u0016j\u000e-\u001d/\n'\n$\u001bpO$\n/\u000bj"))
               .append(abyte1.length)
               .append(sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<3e%y\""))
               .toString()
         );
      }

      System.arraycopy(abyte1, 0, abyte, i, abyte1.length);
      return abyte1.length;
   }

   @Override
   public void engineInit(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (algorithmparameterspec != null) {
         throw new InvalidAlgorithmParameterException(
            sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0000j\u000e&\b%\u001d#\u001b\"\u0002j\u001f+\u001d+\u0002/\u001b/\u001d9O9\u001a:\u001f%\u001d>\n.")
         );
      }

      this.spr_u253C__u2031_/* $VF was: spr┼‱ */(key);
   }

   private static String spr_u2046__u2022_(Class arg0) {
      String var10000 = arg0.getName();
      return var10000.substring(var10000.lastIndexOf(46) + 1);
   }

   private /* synthetic */ void spr_u253C__u2031_(Key arg0) throws InvalidKeyException {
        if (this.spr_u203C_ instanceof sprpzca) {
            if (!(arg0 instanceof sprqb)) {
                throw new InvalidKeyException(new StringBuilder().insert(0, this.spr_u201C_).append(sprvmz.spr_u2156__u201C_((String)"<:y(<0{#y4q4r%<#y i8n4oq")).append(sprxoc.spr_u2046__u2022_(sprqb.class)).append(sprbme.spr_u2156__u201C_((String)"j\t%\u001dj\u0006$\u0006>\u0006+\u0003#\u001c+\u001b#\u0000$")).toString());
            }
            sprqb sprqb2 = (sprqb)arg0;
            spreed spreed2 = (spreed)sprjkc.spr_u222B__u2046_((PrivateKey)sprqb2.spr_u21A0__uFEFF__u2014_());
            spreed spreed3 = (spreed)sprjkc.spr_u222B__u2046_((PrivateKey)sprqb2.spr_u251D__uFEFF__u2014_());
            sprwmd sprwmd2 = null;
            if (sprqb2.spr_u2541__uFEFF__u2014_() != null) {
                sprwmd2 = (sprwmd)sprjkc.spr_u215A__u2046_((PublicKey)sprqb2.spr_u2541__uFEFF__u2014_());
            }
            sprtnd sprtnd2 = new sprtnd(spreed2, spreed3, sprwmd2);
            this.spr_u2019_ = spreed2.spr_u25D1_();
            this.spr_u203C_.spr_u25A2__uFEFF__u2014_((sprt)sprtnd2);
            return;
        }
        if (!(arg0 instanceof PrivateKey)) {
            throw new InvalidKeyException(new StringBuilder().insert(0, this.spr_u201C_).append(sprvmz.spr_u2156__u201C_((String)"<:y(<0{#y4q4r%<#y i8n4oq")).append(sprxoc.spr_u2046__u2022_(sprab.class)).append(sprbme.spr_u2156__u201C_((String)"j\t%\u001dj\u0006$\u0006>\u0006+\u0003#\u001c+\u001b#\u0000$")).toString());
        }
        spreed spreed4 = (spreed)sprjkc.spr_u222B__u2046_((PrivateKey)((PrivateKey)arg0));
        this.spr_u2019_ = spreed4.spr_u25D1_();
        this.spr_u203C_.spr_u25A2__uFEFF__u2014_((sprt)spreed4);
    }

   private /* synthetic */ byte[] spr_u25CD__u2031_(BigInteger arg0) {
        return spr_u2018_.spr_u250D__u21AE_(arg0, spr_u2018_.spr_u2243__u21C7_(this.spr_u2019_.spr_u00AC__u203C_()));
    }
}
