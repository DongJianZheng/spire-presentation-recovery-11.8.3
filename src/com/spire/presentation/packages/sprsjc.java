package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.util.Hashtable;

public class sprsjc extends sprufc {
   public SecureRandom spr_u00A9_;
   public int spr_u2019_;
   public sprdld spr_u00B6_;
   public int spr_u201C_;
   private static Hashtable spr_u2018_ = new Hashtable();
   public sprwc spr_u2020_;
   public sprmdd spr_u2026_ = new sprmdd();
   public boolean spr_u203C_;
   public String spr_u201D_;
   public Object spr_u2031_ = null;

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      sprsjc sprsjc;
      if (algorithmparameterspec == null) {
         sprlpb sprlpb;
         if ((sprlpb = this.spr_u2020_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */()) == null) {
            throw new InvalidAlgorithmParameterException(
               sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("UPWI\u001bUZWZH^Q^W\u001bUZVH@_\u0005YPO\u0005UJ\u001bLVUWLXLOfz\u0005H@O")
            );
         }

         sprsjc = this;
         this.spr_u2031_ = null;
         this.spr_u00B6_ = this.spr_u2538__u2031_/* $VF was: spr┸‱ */(sprlpb, securerandom);
      } else if (algorithmparameterspec instanceof sprlpb) {
         this.spr_u2031_ = algorithmparameterspec;
         this.spr_u00B6_ = this.spr_u2538__u2031_/* $VF was: spr┸‱ */((sprlpb)algorithmparameterspec, securerandom);
         sprsjc = this;
      } else if (algorithmparameterspec instanceof ECParameterSpec) {
         this.spr_u2031_ = algorithmparameterspec;
         this.spr_u00B6_ = this.spr_u252F__u2022_/* $VF was: spr┯• */((ECParameterSpec)algorithmparameterspec, securerandom);
         sprsjc = this;
      } else if (algorithmparameterspec instanceof ECGenParameterSpec) {
         this.spr_u2579__u2022_/* $VF was: spr╹• */(((ECGenParameterSpec)algorithmparameterspec).getName(), securerandom);
         sprsjc = this;
      } else {
         if (!(algorithmparameterspec instanceof sprejb)) {
            throw new InvalidAlgorithmParameterException(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("2h0h/l6l0)-k(l!}bg-}bhbL\u0001Y#{#d'}'{\u0011y'j"));
         }

         this.spr_u2579__u2022_/* $VF was: spr╹• */(((sprejb)algorithmparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), securerandom);
         sprsjc = this;
      }

      sprsjc.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(this.spr_u00B6_);
      this.spr_u203C_ = true;
   }

   public void spr_u2579__u2022_/* $VF was: spr╹• */(String s, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      sprmjb sprmjb;
      this.spr_u2031_ = sprmjb = this.spr_u2109__u2031_/* $VF was: spr℉‱ */(s);
      this.spr_u00B6_ = this.spr_u252F__u2022_/* $VF was: spr┯• */(sprmjb, securerandom);
   }

   static {
      spr_u2018_.put(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192), new ECGenParameterSpec(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("UILV@\n\u001c\tS\n")));
      spr_u2018_.put(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(239), new ECGenParameterSpec(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("2{+d';q048")));
      spr_u2018_.put(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256), new ECGenParameterSpec(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("UILV@\t\u0010\rS\n")));
      spr_u2018_.put(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(224), new ECGenParameterSpec(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yo;p=")));
      spr_u2018_.put(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(384), new ECGenParameterSpec(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\b\b\u001d\u000f")));
      spr_u2018_.put(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(521), new ECGenParameterSpec(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yo<p8")));
   }

   public sprmjb spr_u2109__u2031_/* $VF was: spr℉‱ */(String s) throws InvalidAlgorithmParameterException {
      sprfpd sprfpd;
      if ((sprfpd = sprahe.spr_u2507__u06E9_/* $VF was: spr┇۩ */(s)) == null) {
         try {
            if ((sprfpd = sprahe.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(new sprtzd(s))) == null) {
               throw new InvalidAlgorithmParameterException(
                  new StringBuilder().insert(0, sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("NKPKTRU\u0005XPIS^\u0005tl\u007f\u001f\u001b")).append(s).toString()
               );
            }
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("7g)g-~,)!|0\u007f'),h/lx)")).append(s).toString()
            );
         }
      }

      Object object = null;
      return new sprmjb(
         s,
         sprfpd.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
         sprfpd.spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprfpd.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
         sprfpd.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
         (byte[])object
      );
   }

   public sprdld spr_u2538__u2031_/* $VF was: spr┸‱ */(sprlpb sprlpb, SecureRandom securerandom) {
      return new sprdld(new sprqid(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */(), sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()), securerandom);
   }

   public sprsjc(String s, sprwc sprwc) {
      super(s);
      this.spr_u2019_ = 239;
      this.spr_u201C_ = 50;
      this.spr_u00A9_ = new SecureRandom();
      this.spr_u203C_ = false;
      this.spr_u201D_ = s;
      this.spr_u2020_ = sprwc;
   }

   public sprdld spr_u252F__u2022_/* $VF was: spr┯• */(ECParameterSpec ecparameterspec, SecureRandom securerandom) {
      sprpib sprpib;
      sprrlb sprrlb = sprijc.spr_u2520__u2022_/* $VF was: spr┠• */(
         sprpib = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec.getCurve()), ecparameterspec.getGenerator(), false
      );
      BigInteger biginteger = ecparameterspec.getOrder();
      BigInteger biginteger1 = BigInteger.valueOf(ecparameterspec.getCofactor());
      sprqid sprqid = new sprqid(sprpib, sprrlb, biginteger, biginteger1);
      return new sprdld(sprqid, securerandom);
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2019_ = i;
      this.spr_u00A9_ = securerandom;
      ECGenParameterSpec ecgenparameterspec;
      if ((ecgenparameterspec = (ECGenParameterSpec)spr_u2018_.get(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(i))) == null) {
         throw new InvalidParameterException(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("NKPKTRU\u0005P@B\u0005HLA@\u0015"));
      }

      try {
         this.initialize(ecgenparameterspec, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */(")l;)1`8lbg-}bj-g$`%|0h e''"));
      }
   }

   public sprsjc() {
      super("EC");
      this.spr_u2019_ = 239;
      this.spr_u201C_ = 50;
      this.spr_u00A9_ = new SecureRandom();
      this.spr_u203C_ = false;
      this.spr_u201D_ = "EC";
      this.spr_u2020_ = sprbrb.spr_u00A9_;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u203C_) {
         this.initialize(this.spr_u2019_, new SecureRandom());
      }

      sprwnd sprwnd;
      sprwmd sprwmd = (sprwmd)(sprwnd = this.spr_u2026_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      spreed spreed = (spreed)sprwnd.spr_u252B_/* $VF was: spr┫ */();
      if (this.spr_u2031_ instanceof sprlpb) {
         sprlpb sprlpb = (sprlpb)this.spr_u2031_;
         sprohc sprohc = new sprohc(this.spr_u201D_, sprwmd, sprlpb, this.spr_u2020_);
         return new KeyPair(sprohc, new sprllc(this.spr_u201D_, spreed, sprohc, sprlpb, this.spr_u2020_));
      }

      if (this.spr_u2031_ == null) {
         return new KeyPair(new sprohc(this.spr_u201D_, sprwmd, this.spr_u2020_), new sprllc(this.spr_u201D_, spreed, this.spr_u2020_));
      }

      ECParameterSpec ecparameterspec = (ECParameterSpec)this.spr_u2031_;
      sprohc sprohcx = new sprohc(this.spr_u201D_, sprwmd, ecparameterspec, this.spr_u2020_);
      return new KeyPair(sprohcx, new sprllc(this.spr_u201D_, spreed, sprohcx, ecparameterspec, this.spr_u2020_));
   }
}
