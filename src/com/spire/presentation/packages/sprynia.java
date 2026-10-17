package com.spire.presentation.packages;

public abstract class sprynia implements sprxt {
   private int spr_u2026_;
   private spreen spr_u203C_;
   private String spr_u201D_;
   private sprvwia spr_u2031_ = new sprvwia();

   public void spr_u25A1__u2247__uFEFF__u2014_/* $VF was: spr□≇﻿— */(int i) {
      this.spr_u2026_ = i;
   }

   public spreen spr_u232D__u21A0_/* $VF was: spr⌭↠ */() {
      return this.spr_u203C_;
   }

   public sprynia(spreen spreen) {
      this.spr_u2026_ = 1;
      if (spreen == null) {
         throw new sprkyja();
      }

      this.spr_u203C_ = spreen;
      this.spr_u2031_.spr_u25CD__u2247__uFEFF__u2014_/* $VF was: spr◍≇﻿— */(sprjqia.spr_u2026_);
      this.spr_u2031_.spr_u2505__u2328__uFEFF__u2014_/* $VF was: spr┅⌨﻿— */(null);
   }

   public int spr_u2536__u2328__uFEFF__u2014_/* $VF was: spr┶⌨﻿— */() {
      return this.spr_u2026_;
   }

   public sprynia(String s, String s1) {
      this.spr_u2026_ = 1;
      if (s == null) {
         throw new sprkyja();
      }

      this.spr_u203C_ = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s);
      this.spr_u2031_.spr_u25CD__u2247__uFEFF__u2014_/* $VF was: spr◍≇﻿— */(s1);
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public sprynia(String s) {
      this.spr_u2026_ = 1;
      if (s == null) {
         throw new sprkyja();
      }

      this.spr_u203C_ = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s);
      this.spr_u2031_ = new sprvwia(sprupia.spr_u233E__u2247__uFEFF__u2014_/* $VF was: spr⌾≇﻿— */(s));
   }

   public void spr_u251F__u2328__uFEFF__u2014_/* $VF was: spr┟⌨﻿— */(String s) {
      if (s == null) {
         throw new sprkyja();
      }

      this.spr_u201D_ = s;
   }

   public String spr_uFE34__u2328__uFEFF__u2014_/* $VF was: spr︴⌨﻿— */() {
      return this.spr_u201D_;
   }

   public sprynia(String s, sprvwia sprvwia) {
      this.spr_u2026_ = 1;
      if (s == null) {
         throw new sprkyja();
      }

      this.spr_u203C_ = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s);
      this.spr_u2031_ = sprvwia;
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (i) {
         this.spr_u203C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public sprynia(spreen spreen, sprvwia sprvwia) {
      this.spr_u2026_ = 1;
      if (spreen != null && sprvwia != null) {
         this.spr_u203C_ = spreen;
         this.spr_u2031_ = sprvwia;
      } else {
         throw new sprkyja();
      }
   }

   public sprynia(spreen spreen, String s) {
      this.spr_u2026_ = 1;
      if (spreen == null) {
         throw new sprkyja();
      }

      this.spr_u203C_ = spreen;
      this.spr_u2031_.spr_u25CD__u2247__uFEFF__u2014_/* $VF was: spr◍≇﻿— */(s);
   }

   public void spr_u2551__u2247__uFEFF__u2014_/* $VF was: spr║≇﻿— */(sprvwia sprvwia) {
      this.spr_u2031_ = sprvwia;
   }

   public sprvwia spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_;
   }
}
