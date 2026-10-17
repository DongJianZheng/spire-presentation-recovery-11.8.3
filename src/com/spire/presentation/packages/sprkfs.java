package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprkfs implements sprkq {
   private sprfcs spr_u00B6_;
   private double spr_u201C_;
   private boolean spr_u2018_;
   private sprpis spr_u2020_;
   private boolean spr_u2026_;
   private double spr_u203C_;
   private sprwvn spr_u201D_;
   private boolean spr_u2031_;

   public sprfcs spr_u2525__u2547_/* $VF was: spr┥╇ */() {
      return this.spr_u00B6_;
   }

   public boolean spr_u250E__u250F_/* $VF was: spr┎┏ */() {
      return this.spr_u2031_;
   }

   public double spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u2018_ = true;
   }

   public boolean spr_u21C6__u2509_/* $VF was: spr⇆┉ */() {
      return this.spr_u2018_;
   }

   public double spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u203C_;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public sprkfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprkfs a;
      (a = this.spr_u2328__u2557_/* $VF was: spr⌨╗ */()).spr_u2018_ = this.spr_u2018_;
      Iterator ax;
      Iterator iterator1 = ax = this.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprvhs axx = (sprvhs)ax.next();
         iterator1 = ax;
         a.spr_u201D_.add(axx.spr_u233E__u2544_/* $VF was: spr⌾╄ */());
      }

      return a;
   }

   public sprkfs spr_u2328__u2557_/* $VF was: spr⌨╗ */() {
      sprkfs sprkfs = new sprkfs(this.spr_u203C_, this.spr_u201C_, this.spr_u2020_, this.spr_u2026_, this.spr_u2031_);
      sprkfs.spr_u00B6_ = this.spr_u00B6_;
      return sprkfs;
   }

   public sprgos spr_u2532__u2557_/* $VF was: spr┲╗ */() {
      sprgos sprgos = new sprgos(0);
      sprfcs a = this.spr_u00B6_;

      Iterator ax;
      for (Iterator iterator1 = ax = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = ax) {
         a = ((sprvhs)ax.next()).spr_u252B__u2557_/* $VF was: spr┫╗ */(sprgos, a);
      }

      return sprgos;
   }

   public void spr_u2523__u2547_/* $VF was: spr┣╇ */(double d0, double d1, double d2, double d3) {
      this.spr_u2326__u2557_/* $VF was: spr⌦╗ */(new sprrds(d1, d0, d2, d3));
   }

   public boolean spr_u2546__u2557_/* $VF was: spr╆╗ */() {
      return this.spr_u2026_;
   }

   public void spr_u2509__u250F_/* $VF was: spr┉┏ */(double d0, double d1) {
      this.spr_u2326__u2557_/* $VF was: spr⌦╗ */(new sprvis(d0, d1));
   }

   public sprkfs(double d0, double d1, sprpis sprpis, boolean i, boolean j) {
      this.spr_u203C_ = d0;
      this.spr_u201C_ = d1;
      this.spr_u2020_ = sprpis;
      this.spr_u2026_ = (boolean)i;
      this.spr_u2031_ = (boolean)j;
      this.spr_u201D_ = new sprwvn();
      this.spr_u00B6_ = new sprfcs();
   }

   public void spr_u2242__u2512_/* $VF was: spr≂┒ */(double d0, double d1) {
      this.spr_u2541__u2557_/* $VF was: spr╁╗ */(new sprfcs(d0, d1));
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return 0 == this.spr_u201D_.size();
   }

   public sprpis spr_u21C7__u00AC_/* $VF was: spr⇇¬ */() {
      return this.spr_u2020_;
   }

      public void spr_u2534__u2557_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      com.spire.presentation.packages.spriis recoveredValue1 = new com.spire.presentation.packages.spriis((com.spire.presentation.packages.sprfcs)(arg0), (com.spire.presentation.packages.sprfcs)(arg1));
      this.spr_u2326__u2557_((com.spire.presentation.packages.sprvhs)(recoveredValue1));
      return;
   }


   public void spr_u2541__u2557_/* $VF was: spr╁╗ */(sprfcs sprfcs) {
      this.spr_u00B6_ = sprfcs;
   }

      public void spr_u250E__u2557_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1, com.spire.presentation.packages.sprfcs arg2) {
      com.spire.presentation.packages.sprkms recoveredValue1 = new com.spire.presentation.packages.sprkms((com.spire.presentation.packages.sprfcs)(arg0), (com.spire.presentation.packages.sprfcs)(arg1), (com.spire.presentation.packages.sprfcs)(arg2));
      this.spr_u2326__u2557_((com.spire.presentation.packages.sprvhs)(recoveredValue1));
      return;
   }


   private void spr_u2326__u2557_(sprvhs element) {
      this.spr_u201D_.add(element);
   }
}
