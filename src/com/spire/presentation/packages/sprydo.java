package com.spire.presentation.packages;

@sprtea
public class sprydo {
   @sprtea
   public static final String spr_u201D_ = "\\";
   private sprzdja spr_u2031_;

   @sprtea
   public sprydo(String s, String s1) {
      if (s1 == null) {
         s1 = "";
      }

      sprzdja sprzdja = new sprzdja(s);
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s1)) {
         String s2 = sprzdja.spr_u2551__u250C_/* $VF was: spr║┌ */();
         sprzdja = new sprzdja(new StringBuilder().insert(0, s2).append("\\").append(s1).toString());
      }

      this.spr_u2031_ = sprzdja;
      this.spr_u258A__u250E_/* $VF was: spr▊┎ */();
   }

   @sprtea
   public boolean spr_u00B6__u2512_/* $VF was: spr¶┒ */() {
      return sprbhja.spr_u2547__u2516_/* $VF was: spr╇┖ */(this.spr_u2031_.spr_u2551__u250C_/* $VF was: spr║┌ */())
         || sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(this.spr_u2031_.spr_u2551__u250C_/* $VF was: spr║┌ */());
   }

   @sprtea
   public boolean spr_u25CD__u2505_/* $VF was: spr◍┅ */() {
      return "".equals(this.spr_u2031_.spr_u222D__u222B_/* $VF was: spr∭∫ */())
         && new StringBuilder().insert(0, this.spr_u2031_.spr_u244A__u2326__uFEFF__u2014_/* $VF was: spr⑊⌦﻿— */()).append("\\").toString().equals(this.spr_u2031_.spr_u2551__u250C_/* $VF was: spr║┌ */());
   }

   @sprtea
   public sprydo spr_u2528__u250E_/* $VF was: spr┨┎ */(String s) {
      String s1 = new StringBuilder().insert(0, this.spr_u2031_.spr_u244A__u2326__uFEFF__u2014_/* $VF was: spr⑊⌦﻿— */()).append("\\").append(s).toString();
      return new sprydo(s1);
   }

   @sprtea
   public sprydo(String s) {
      this.spr_u2031_ = new sprzdja(s);
      this.spr_u258A__u250E_/* $VF was: spr▊┎ */();
   }

   @sprtea
   public sprydo(sprzdja sprzdja) {
      this.spr_u2031_ = sprzdja;
      this.spr_u258A__u250E_/* $VF was: spr▊┎ */();
   }

   @sprtea
   public void spr_u252D__u250E_/* $VF was: spr┭┎ */() {
      this.spr_u2031_.spr_u252D__u250E_/* $VF was: spr┭┎ */();
   }

   @sprtea
   public String spr_u203B__u2512_/* $VF was: spr※┒ */() {
      return this.spr_u2031_.spr_u2551__u250C_/* $VF was: spr║┌ */();
   }

   private void spr_u258A__u250E_() {
      if (this.spr_u25CD__u2505_() && sprsyia.spr_u2547__u2516_(this.spr_u2031_.spr_u2551__u250C_())) {
         sprsyia.spr_u3181__u2326__uFEFF__u2014_(this.spr_u2031_.spr_u2551__u250C_());
      } else {
         if (!sprsyia.spr_u2547__u2516_(this.spr_u2031_.spr_u244A__u2326__uFEFF__u2014_())) {
            sprsyia.spr_u3181__u2326__uFEFF__u2014_(this.spr_u2031_.spr_u244A__u2326__uFEFF__u2014_());
         }

      }
   }
}
