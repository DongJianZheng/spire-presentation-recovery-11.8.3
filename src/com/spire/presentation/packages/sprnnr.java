package com.spire.presentation.packages;

import com.spire.presentation.Presentation;
import java.util.Iterator;

public class sprnnr extends sprbgr {
   private String spr_u2020_;
   private static final String spr_u2026_ = "minVer";
   private String spr_u203C_;
   private static final String spr_u2031_ = "relId";

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) {
      if (this.spr_u203C_ != null) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("minVer", this.spr_u203C_);
      }

      if (this.spr_u2020_ != null) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("relId", this.spr_u2020_);
      }
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      if (sprhfr.spr_u3027__u2122_/* $VF was: spr〧™ */("minVer")) {
         this.spr_u203C_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("minVer");
      }

      if (sprhfr.spr_u3027__u2122_/* $VF was: spr〧™ */("relId")) {
         this.spr_u2020_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("relId");
      }

      super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

   public sprnnr() {
      this.spr_u201D_ = "dataModelExt";
   }

   public String spr_u2122__u2540_/* $VF was: spr™╀ */() {
      return this.spr_u2020_;
   }

   public sprsyy spr_u2527__u253F_/* $VF was: spr┧┿ */(Presentation presentation, sprpcz sprpcz) {
      Iterator iterator = sprpcz.iterator();

      while (iterator.hasNext()) {
         spredz a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (spredz)((sprnyja)iterator.next()).getValue()).spr_u2539__u2018_/* $VF was: spr┹‘ */(), this.spr_u2020_)) {
            spryfz ax;
            if (presentation.spr_u2547__u2154_/* $VF was: spr╇⅔ */() != null
               && (ax = presentation.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(a.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null
               && ax.spr_u00B6_ instanceof sprwvq) {
               return (sprsyy)((sprwvq)ax.spr_u00B6_).spr_u2532__u253B_/* $VF was: spr┲┻ */("spTree", "http://schemas.microsoft.com/office/drawing/2008/diagram");
            }
            break;
         }
      }

      return null;
   }
}
