package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcyg;
import com.spire.presentation.packages.sprgyg;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrtg;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprvah;
import com.spire.presentation.packages.sprvd;
import com.spire.presentation.packages.sprvl;
import com.spire.presentation.packages.sprxil;
import com.spire.presentation.packages.sprxmaa;
import com.spire.presentation.packages.spryql;
import java.security.Provider;
import java.security.SecureRandom;

public class sprlbh implements sprvd {
   private final int spr_u00B6_;
   private boolean spr_u201C_;
   private int spr_u2018_;
   private boolean spr_u2020_;
   private sprcyg spr_u2026_ = new sprcyg(new sprrul());
   private int spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprvah spr_u2031_ = new sprvah(this.spr_u2026_);

   @Override
   public int spr_u2247__u2013_/* $VF was: spr≇– */() {
      return this.spr_u203C_;
   }

   public sprlbh spr_u244A__u2013_/* $VF was: spr⑊– */() {
      this.spr_u2020_ = false;
      return this;
   }

   @Override
   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u00B6_;
   }

   @Override
   public boolean spr_u252C__u2013_/* $VF was: spr┬– */() {
      return this.spr_u2020_;
   }

   @Override
   public sprvl spr_u2542__u2013_/* $VF was: spr╂– */(byte[] abyte) throws sprtqg {
      return this.spr_u203C_ > 0 ? new sprrtg(this, abyte) : new sprgyg(this, abyte);
   }

   public sprlbh spr_u21C6__u00AC_/* $VF was: spr⇆¬ */(int i, int j) {
      if (this.spr_u00B6_ != 7 && this.spr_u00B6_ != 8 && this.spr_u00B6_ != 9) {
         throw new IllegalStateException(
            spryql.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "c5c4\u0002\u0011N\u0017M\u0002K\u0004J\u001dQPA\u0011LPM\u001eN\t\u0002\u0012GPW\u0003G\u0014\u0002\u0007K\u0004JPc5q"
            )
         );
      }

      if (j < 6) {
         throw new IllegalArgumentException(
            sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d_\u001e_\u001dC\u001d\u0016\u0013^\u0005X\u001be\u0019L\u0015\u0016\u0019EP\u0000")
         );
      }

      this.spr_u203C_ = i;
      this.spr_u2018_ = j - 6;
      return this;
   }

   @Override
   public int spr_u233E__u00AC_/* $VF was: spr⌾¬ */() {
      return this.spr_u2018_;
   }

   @Override
   public SecureRandom spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new SecureRandom();
      }

      return this.spr_u201D_;
   }

   public sprlbh spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprcyg(new sprkhi(provider));
      this.spr_u2031_ = new sprvah(this.spr_u2026_);
      return this;
   }

   public sprlbh spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprcyg(new sprxil(s));
      this.spr_u2031_ = new sprvah(this.spr_u2026_);
      return this;
   }

   public sprlbh spr_u2154__u2013_/* $VF was: spr⅔– */(boolean i) {
      this.spr_u201C_ = (boolean)i;
      return this;
   }

   public sprlbh(int i) {
      this.spr_u201C_ = true;
      this.spr_u203C_ = -1;
      this.spr_u2020_ = true;
      this.spr_u00B6_ = i;
      if (i == 0) {
         throw new IllegalArgumentException(spryql.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0005N\u001c\u0002\u0013K\u0000J\u0015PPQ\u0000G\u0013K\u0016K\u0015F"));
      }
   }

   public sprlbh spr_u2447__u00AC_/* $VF was: spr⑇¬ */() {
      this.spr_u2020_ = true;
      return this;
   }

   public sprlbh spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   public static int spr_u250E__u2326_(sprlbh arg0) {
      return arg0.spr_u00B6_;
   }

   public static int spr_u2540__u232B_(sprlbh arg0) {
      return arg0.spr_u203C_;
   }

   public static /* synthetic */ boolean spr_u2585__u2326_(sprlbh arg0) {
        return arg0.spr_u201C_;
    }

   public static int spr_u2449__u232B_(com.spire.presentation.packages.sprlbh arg0) {
      int recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprvah spr_u322F__u20E0__u2326_(com.spire.presentation.packages.sprlbh arg0) {
      com.spire.presentation.packages.sprvah recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprcyg spr_u2594__u2326_(com.spire.presentation.packages.sprlbh arg0) {
      com.spire.presentation.packages.sprcyg recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }
}
