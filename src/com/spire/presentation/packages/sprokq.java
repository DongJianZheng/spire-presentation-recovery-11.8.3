package com.spire.presentation.packages;

public class sprokq {
   private sprrbr spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private long spr_u2031_;

   public sprokq(String s, sprrbr sprrbr, long i) {
      this(null, s, sprrbr, i);
   }

   public sprokq(String s, String s1, sprrbr sprrbr, long i) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = s != null ? s.toLowerCase() : s;
      this.spr_u203C_ = s1 != null ? s1.toLowerCase() : null;
      this.spr_u2026_ = sprrbr;
   }

   public sprokq(String s, sprrbr sprrbr) {
      this(null, s, sprrbr, 0L);
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u201D_;
   }

   public sprrbr spr_u2514__u252D_/* $VF was: spr└┭ */() {
      return this.spr_u2026_;
   }

   public String spr_u25CD__u2515_/* $VF was: spr◍┕ */() {
      return this.spr_u203C_;
   }

   public sprokq(sprrbr sprrbr) {
      this(null, null, sprrbr, 0L);
   }

   public long spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u2031_;
   }

   public sprokq(sprzdja sprzdja) throws Exception {
      this(sprzdja.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprraia.spr_u257F__u21C6__uFEFF__u2014_/* $VF was: spr╿⇆ */(sprzdja.spr_u222D__u222B_/* $VF was: spr∭∫ */(), new char[]{'.'}), new spraxq(sprzdja.spr_u2551__u250C_/* $VF was: spr║┌ */()), 0L);
   }

   public sprokq(String s, String s1, sprrbr sprrbr) {
      this(s, s1, sprrbr, 0L);
   }
}
