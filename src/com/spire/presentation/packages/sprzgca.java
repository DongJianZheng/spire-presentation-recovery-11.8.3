package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.charts.LegendEntry;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprzgca {
   public sprgnba spr_u00B6_;
   public sprhfr spr_u201C_;
   public sprqeca spr_u2018_;
   public sprxbca spr_u2020_;
   public static String spr_u2026_ = "legend";
   public sprecz spr_u203C_;
   public sprwvn spr_u201D_;
   public spreaca spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      if (this.spr_u201D_ != null && this.spr_u201D_.size() > 0) {
         for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
            ((LegendEntry)a.next()).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         }
      }

      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      if (this.spr_u201C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201C_);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws DocumentEditException {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprqeca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprqeca();
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spreaca.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new spreaca();
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(LegendEntry.spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprwvn();
         Iterator iterator = sprhfr.iterator();

         while (iterator.hasNext()) {
            sprhfr sprhfrx;
            if ((sprhfrx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null
               && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), LegendEntry.spr_u2020_)
               && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprhfrx.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
               LegendEntry ax = new LegendEntry();
               ax.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, ax);
            }
         }
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprgnba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u00B6_ = new sprgnba();
         this.spr_u00B6_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u203C_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2020_ = new sprxbca(null);
         this.spr_u2020_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }
   }

   public void spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr sprhfr) {
      if ((sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())).spr_u251B__u253B_/* $VF was: spr┛┻ */("pos") != null) {
         this.spr_u2031_ = new spreaca();
         this.spr_u2031_.spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr);
      }

      if (sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */(sprgnba.spr_u201D_) != null) {
         this.spr_u00B6_ = new sprgnba();
         this.spr_u00B6_.spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr);
      }
   }

   public void spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfr);
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfr);
      }
   }
}
