package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;

public class sprhfca {
   public static String spr_u2019_ = "<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"yes\"?> <cx:chartSpace xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" xmlns:cx=\"http://schemas.microsoft.com/office/drawing/2014/chartex\"></cx:chartSpace>";
   public sprxyba spr_u00B6_;
   public sprgxba spr_u201C_;
   public sprkhca spr_u2018_;
   public sprhfr spr_u2020_ = null;
   public boolean spr_u2026_ = true;
   public sprecz spr_u203C_;
   public static String spr_u201D_ = "chartSpace";
   public sprxbca spr_u2031_;

   public void spr_u2505__u253B_/* $VF was: spr┅┻ */(sprkyq sprkyq) throws IllegalAccessException, InvocationTargetException, InstantiationException, AppException {
      sprihja a = new sprihja(spr_u2019_);
      sprkyq.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(a));
      sprhfr sprhfr;
      sprhfca sprhfca;
      if (sprkyq.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(1) instanceof sprhfr) {
         sprhfr = (sprhfr)sprkyq.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(1);
         sprhfca = this;
      } else {
         sprhfr = (sprhfr)sprkyq.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(2);
         sprhfca = this;
      }

      if (sprhfca.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      if (this.spr_u2020_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2020_);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws InvocationTargetException, InstantiationException, IllegalAccessException, DocumentEditException {
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprxyba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u00B6_ = new sprxyba();
         this.spr_u00B6_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprgxba.spr_u2022_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201C_ = new sprgxba();
         this.spr_u201C_.spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprkhca.spr_u2122_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprkhca();
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u203C_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new sprxbca(null);
         this.spr_u2031_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }
   }
}
