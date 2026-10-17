package com.spire.presentation.packages;

public class sprunf {
   private int spr_u2019_ = 0;
   private int spr_u00B6_ = -1;
   private byte[] spr_u201C_;
   private final sprlpf spr_u2018_;
   private byte[] spr_u2020_;
   private sprqsf spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_ = null;

   public sprunf spr_u2021__u2242_/* $VF was: spr‡≂ */(byte[] abyte) {
      this.spr_u2031_ = sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(abyte);
      return this;
   }

   public sprunf spr_u2539__u222F_/* $VF was: spr┹∯ */(byte[] abyte) {
      this.spr_u2020_ = sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(abyte);
      return this;
   }

   public sprunf spr_u25A9__u222F_/* $VF was: spr▩∯ */(byte[] abyte) {
      this.spr_u201C_ = sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(abyte);
      return this;
   }

   public sprunf spr_u25D0__u222F_/* $VF was: spr◐∯ */(int i) {
      this.spr_u00B6_ = i;
      return this;
   }

   public sprunf spr_u2021__u222F_/* $VF was: spr‡∯ */(int i) {
      this.spr_u2019_ = i;
      return this;
   }

   public sprunf(sprlpf sprlpf) {
      this.spr_u203C_ = null;
      this.spr_u201D_ = null;
      this.spr_u2020_ = null;
      this.spr_u2026_ = null;
      this.spr_u201C_ = null;
      this.spr_u2018_ = sprlpf;
   }

   public sprunf spr_u00AE__u222F_/* $VF was: spr®∯ */(sprqsf sprqsf) {
      this.spr_u2026_ = sprqsf;
      return this;
   }

   public spremf spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new spremf(this, null);
   }

   public sprunf spr_u21C6__u2242_/* $VF was: spr⇆≂ */(byte[] abyte) {
      this.spr_u203C_ = sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(abyte);
      return this;
   }

   public sprunf spr_u2247__u2242_/* $VF was: spr≇≂ */(byte[] abyte) {
      this.spr_u201D_ = sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(abyte);
      return this;
   }

   public static sprqsf spr_u2511__u222F_(sprunf source) { return source.spr_u2026_; }
   public static byte[] spr_u2531__u222F_(sprunf source) { return source.spr_u2020_; }
   public static int spr_u252E__u222F_(sprunf source) { return source.spr_u00B6_; }
   public static byte[] spr_u2327__u2242_(sprunf source) { return source.spr_u201C_; }
   public static byte[] spr_u2046__u222F_(sprunf source) { return source.spr_u2031_; }
   public static sprlpf spr_u00AE__u2242_(sprunf source) { return source.spr_u2018_; }
   public static byte[] spr_u21C6__u222F_(sprunf source) { return source.spr_u201D_; }
   public static int spr_u25A6__u222E_(sprunf source) { return source.spr_u2019_; }
   public static byte[] spr_uFE34__u2242_(sprunf source) { return source.spr_u203C_; }

}
