package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprcvj extends sprjmf {
   private Object spr_u2018_;
   private sprgei spr_u2020_;
   private byte[] spr_u2026_;
   private String spr_u00B6_;
   private spreai spr_u203C_;
   private sprqxk spr_u201D_;
   private static final sprqjm spr_static_spr_u2031_ = new sprqjm();

   public byte[] spr_u25CD__u2031_/* $VF was: spr◍‱ */(BigInteger biginteger) {
      return spr_static_spr_u2031_.spr_u250D__u21AE_/* $VF was: spr┍↮ */(biginteger, spr_static_spr_u2031_.spr_u254B__u2500_/* $VF was: spr╋─ */(this.spr_u201D_.spr_u00AC__u203C_/* $VF was: spr¬‼ */()));
   }

   @Override
   public void spr_u2326__u222F_/* $VF was: spr⌦∯ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (algorithmparameterspec != null
         && !(algorithmparameterspec instanceof sprgei)
         && !(algorithmparameterspec instanceof sprobi)
         && !(algorithmparameterspec instanceof spreai)) {
         throw new InvalidAlgorithmParameterException(
            sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */(":*T$\u0018\"\u001b7\u001d1\u001c(T5\u00157\u0015(\u00111\u00117\u0007e\u00070\u00045\u001b7\u0000 \u0010")
         );
      }

      if (this.spr_u2018_ instanceof spreel) {
         this.spr_u2020_ = null;
         if (!(key instanceof sprso) && !(algorithmparameterspec instanceof sprgei)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, this.spr_u00B6_)
                  .append(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gv\u0002dG|\u0000o\u0002x\nx\tiGo\u0002l\u0012t\u0015x\u0014="))
                  .append(spr_u2046__u2022_/* $VF was: spr⁆• */(sprgei.class))
                  .append(sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("T#\u001b7T,\u001a,\u0000,\u0015)\u001d6\u00151\u001d*\u001a"))
                  .toString()
            );
         }

         sprzuk sprzukx;
         sprzuk sprzukx__local50_17;
         sprnzk sprnzk;
         if (key instanceof sprso) {
            sprso sprso;
            sprzukx__local50_17 = (sprzuk)sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */((sprso = (sprso)key).spr_u21A0__uFEFF__u2014_/* $VF was: spr↠﻿— */());
            sprzukx__local50_17 = (sprzuk)sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprso.spr_u251D__uFEFF__u2014_/* $VF was: spr┝﻿— */());
            sprnzk = null;
            if (sprso.spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */() != null) {
               sprnzk = (sprnzk)sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprso.spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */());
            }
         } else {
            sprgei sprgei = (sprgei)algorithmparameterspec;
            sprzukx__local50_17 = (sprzuk)sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
            sprzukx__local50_17 = (sprzuk)sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprgei.spr_u251D__uFEFF__u2014_/* $VF was: spr┝﻿— */());
            sprnzk = null;
            if (sprgei.spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */() != null) {
               sprnzk = (sprnzk)sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprgei.spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */());
            }

            this.spr_u2031_ = (this.spr_u2020_ = sprgei).spr_u2578__u222B_/* $VF was: spr╸∫ */();
         }

         sprwnk sprwnk = new sprwnk(sprzukx__local50_17, sprzukx__local50_17, sprnzk);
         this.spr_u201D_ = sprzukx__local50_17.spr_u25D1_/* $VF was: spr◑ */();
         ((spreel)this.spr_u2018_).spr_u2547__u2013_/* $VF was: spr╇– */(sprwnk);
      } else if (algorithmparameterspec instanceof spreai) {
         if (!(this.spr_u2018_ instanceof sprxjl)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, this.spr_u00B6_)
                  .append(
                     sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\fx\u001e=\u0006z\u0015x\u0002p\u0002s\u0013=\u0004|\ts\biG\u007f\u0002=\u0012n\u0002yGj\u000ei\u000f=")
                  )
                  .append(spr_u2046__u2022_/* $VF was: spr⁆• */(spreai.class))
                  .toString()
            );
         }

         spreai spreai = (spreai)algorithmparameterspec;
         sprzuk sprzukxxx = (sprzuk)sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         sprzuk sprzukx = (sprzuk)sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */(spreai.spr_u251D__uFEFF__u2014_/* $VF was: spr┝﻿— */());
         sprnzk sprnzkx = null;
         if (spreai.spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */() != null) {
            sprnzkx = (sprnzk)sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(spreai.spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */());
         }

         this.spr_u203C_ = spreai;
         this.spr_u2031_ = spreai.spr_u2578__u222B_/* $VF was: spr╸∫ */();
         sprevk sprevk = new sprevk(sprzukxxx, sprzukx, sprnzkx);
         this.spr_u201D_ = sprzukxxx.spr_u25D1_/* $VF was: spr◑ */();
         ((sprxjl)this.spr_u2018_).spr_u2547__u2013_/* $VF was: spr╇– */(sprevk);
      } else {
         if (!(key instanceof PrivateKey)) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, this.spr_u00B6_)
                  .append(sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001f \re\u0015\"\u0006 \u0011(\u0011+\u0000e\u0006 \u00050\u001d7\u00116T"))
                  .append(spr_u2046__u2022_/* $VF was: spr⁆• */(sprxo.class))
                  .append(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0001r\u0015=\u000es\u000ei\u000e|\u000bt\u0014|\u0013t\bs"))
                  .toString()
            );
         }

         if (this.spr_u2018_ == null && algorithmparameterspec instanceof sprobi) {
            throw new InvalidAlgorithmParameterException(
               sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u001a*T\u000e0\u0003T6\u0004 \u0017,\u0012,\u0011!T#\u001b7T\u0010\u0007 \u0006\u000e\u0011<\u001d+\u0013\b\u00151\u00117\u001d$\u0018\u0016\u0004 \u0017"
               )
            );
         }

         sprzuk sprzukxxxx = (sprzuk)sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         this.spr_u201D_ = sprzukxxxx.spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u2031_ = algorithmparameterspec instanceof sprobi ? ((sprobi)algorithmparameterspec).spr_u2578__u222B_/* $VF was: spr╸∫ */() : null;
         ((spruy)this.spr_u2018_).spr_u2547__u2013_/* $VF was: spr╇– */(sprzukxxxx);
      }
   }

   public sprcvj(String s, sprxjl sprxjl, sprjs sprjs) {
      super(s, sprjs);
      this.spr_u00B6_ = s;
      this.spr_u2018_ = sprxjl;
   }

   @Override
   public byte[] spr_u257D__u222F_/* $VF was: spr╽∯ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   public sprcvj(String s, spruy spruy, sprjs sprjs) {
      super(s, sprjs);
      this.spr_u00B6_ = s;
      this.spr_u2018_ = spruy;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public Key engineDoPhase(Key key, boolean i) throws InvalidKeyException, IllegalStateException {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u00B6_)
               .append(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\tr\u0013=\u000es\u000ei\u000e|\u000bt\u0014x\u00033"))
               .toString()
         );
      }

      if (!i) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u00B6_)
               .append(sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("T&\u0015+T*\u001a)\re\u0016 T'\u00111\u0003 \u0011+T1\u0003*T5\u00157\u0000,\u00116Z"))
               .toString()
         );
      }

      sprbj sprbj;
      sprcvj sprcvj;
      if (this.spr_u2018_ instanceof spreel) {
         if (!(key instanceof sprsw)) {
            sprnzk sprnzkxxxxx = (sprnzk)sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
            sprnzk sprnzkx = (sprnzk)sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(this.spr_u2020_.spr_u2109__u233C_/* $VF was: spr℉⌼ */());
            sprbj = new sprmok(sprnzkxxxxx, sprnzkx);
            sprcvj = this;
         } else {
            sprsw sprsw;
            sprnzk sprnzkx = (sprnzk)sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((sprsw = (sprsw)key).spr_u254B_/* $VF was: spr╋ */());
            sprnzk sprnzkx__local178_20 = (sprnzk)sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprsw.spr_u2247__uFEFF__u2014_/* $VF was: spr≇﻿— */());
            sprbj = new sprmok(sprnzkx__local178_20, sprnzkx__local178_20);
            sprcvj = this;
         }
      } else if (this.spr_u2018_ instanceof sprxjl) {
         sprnzk sprnzkxx = (sprnzk)sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprnzk sprnzkx = (sprnzk)sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(this.spr_u203C_.spr_u2109__u233C_/* $VF was: spr℉⌼ */());
         sprbj = new sprlal(sprnzkxx, sprnzkx);
         sprcvj = this;
      } else {
         if (!(key instanceof PublicKey)) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, this.spr_u00B6_)
                  .append(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gv\u0002dG|\u0000o\u0002x\nx\tiGo\u0002l\u0012t\u0015x\u0014="))
                  .append(spr_u2046__u2022_/* $VF was: spr⁆• */(sprxz.class))
                  .append(sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0012*\u0006e\u0010*$-\u00156\u0011"))
                  .toString()
            );
         }

         sprbj = sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);

         try {
            sprcvj = this;
         } catch (Exception exception1) {
            throw new sprawj(
               this, sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004|\u000b~\u0012q\u0006i\u000er\t=\u0001|\u000eq\u0002y]=") + exception1.getMessage(), exception1
            );
         }
      }

      try {
         if (sprcvj.spr_u2018_ instanceof spruy) {
            this.spr_u2026_ = this.spr_u25CD__u2031_/* $VF was: spr◍‱ */(((spruy)this.spr_u2018_).spr_u2531__u2013_/* $VF was: spr┱– */(sprbj));
         } else {
            this.spr_u2026_ = ((sprxjl)this.spr_u2018_).spr_u2531__u2013_/* $VF was: spr┱– */(sprbj);
         }

         return null;
      } catch (Exception exception) {
         throw new sprawj(
            this, sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004|\u000b~\u0012q\u0006i\u000er\t=\u0001|\u000eq\u0002y]=") + exception.getMessage(), exception
         );
      }
   }

   private static String spr_u2046__u2022_(Class arg0) {
      String var10000 = arg0.getName();
      return var10000.substring(var10000.lastIndexOf(46) + 1);
   }
}
