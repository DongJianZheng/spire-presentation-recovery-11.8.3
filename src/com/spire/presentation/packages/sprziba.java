package com.spire.presentation.packages;

public final class sprziba {
   private long spr_u2020_;
   private sprrraa spr_u2026_;
   private String spr_u203C_;
   private long spr_u201D_;
   private Object spr_u2031_ = new Object();

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      if (s == null) {
         throw new NullPointerException("value");
      }

      if (s.length() > 50) {
         throw new IllegalArgumentException(
            sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("TRNFG\u0013OFQG\u0002QG\u0013NVQ@\u0002GJRL\u0013MA\u0002VSFC_\u0002GM\u0013\u0017\u0003\f")
         );
      }

      this.spr_u203C_ = s;
   }

   public void spr_u201C__u2590_/* $VF was: spr“▐ */(long i) {
      this.spr_u201D_ = i;
   }

   public long spr_u250F__u322C__u20DD_/* $VF was: spr┏㈬⃝ */() {
      synchronized (this.spr_u2031_) {
         return ++this.spr_u2020_;
      }
   }

   public void spr_u253A__u322C__u20DD_/* $VF was: spr┺㈬⃝ */(long i) {
      this.spr_u2020_ = i;
   }

   public sprrraa spr_u2157__u2539_/* $VF was: spr⅗┹ */() {
      return this.spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public long spr_u2525__u322C__u20DD_/* $VF was: spr┥㈬⃝ */() {
      return this.spr_u2020_;
   }

   public sprziba(sprrraa sprrraa, String s) {
      this(sprrraa, s, 0L, 0L);
      if (sprrraa == null) {
         throw new NullPointerException("parent");
      }

      if (s == null) {
         throw new NullPointerException("name");
      }

      if (s.length() > 50) {
         throw new IllegalArgumentException(sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("(62\";w3\"-#~5;w22-$~#660w1%~2/\"?;~#1wkgp"));
      }
   }

   public long spr_u2527__u2588_/* $VF was: spr┧█ */() {
      return this.spr_u201D_;
   }

   public sprziba(sprrraa sprrraa, String s, long i, long j) {
      this.spr_u2026_ = sprrraa;
      this.spr_u203C_ = s;
      this.spr_u201D_ = i;
      this.spr_u2020_ = j;
   }
}
