package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprdaca extends sprjtba {
   public sprvoba spr_u2018_;
   public sprsdca spr_u2020_;
   public sprwvn spr_u2026_ = new sprwvn();
   public sprflba spr_u203C_;
   public sprwvn spr_u201D_ = new sprwvn();
   public static String spr_u2031_ = "ser";

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2018_ != null) {
         super.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u00A9_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u00A9_);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      Iterator iterator1 = a = super.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         sprwfca ax = (sprwfca)a.next();
         iterator1 = a;
         ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      iterator1 = a = this.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprenba sprenba = (sprenba)a.next();
         iterator1 = a;
         sprenba.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2026_.size() > 2) {
         throw new sprftaa(sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u000bC&T;T\u0016G&Uze;S:Rt\u0018t\u0014"));
      }

      iterator1 = a = this.spr_u2026_.iterator();

      while (iterator1.hasNext()) {
         spregca spregca = (spregca)a.next();
         iterator1 = a;
         spregca.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u251C__u3020_/* $VF was: spr├〠 */(sprhfr, sprvoba.spr_u00A9_);
      }

      if (this.spr_u201D_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(super.spr_u00A9_);
      }
   }

   @Override
   public void spr_u2554__u3020_/* $VF was: spr╔〠 */(sprsdca sprsdca) {
      this.spr_u2020_ = sprsdca;
   }

   @Override
   public sprsdca spr_u2556__u3020_/* $VF was: spr╖〠 */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u251C__u3027_/* $VF was: spr├〧 */(sprvoba sprvoba) {
      this.spr_u2018_ = sprvoba;
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         sprhfr = sprhfrx;
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprsdca.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2020_ = new sprsdca();
         this.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      sprdaca sprdaca;
      label79: {
         label78:
         if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprbgca.spr_u00AE_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
            this.spr_u2022_ = new sprbgca();

            try {
               this.spr_u2022_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
            } catch (IllegalAccessException illegalaccessexception) {
               sprdaca = this;
               illegalaccessexception.printStackTrace();
               break label79;
            } catch (InstantiationException instantiationexception) {
               sprdaca = this;
               instantiationexception.printStackTrace();
               break label79;
            } catch (InvocationTargetException invocationtargetexception) {
               sprdaca = this;
               invocationtargetexception.printStackTrace();
               break label79;
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
               break label78;
            }

            sprdaca = this;
            break label79;
         }

         sprdaca = this;
      }

      super.spr_u2031_.clear();
      sprhfr[] asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprwfca.spr_u00B6_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      int i = asprhfr.length;

      int j;
      for (int i1 = j = 0; i1 < i; i1 = j) {
         sprhfr sprhfrxx = asprhfr[j];
         sprwfca ax = new sprwfca();
         ax.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
         j++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((sprjtba)this).spr_u2031_, ax);
      }

      this.spr_u2026_.clear();
      sprhfr[] asprhfr1 = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(spregca.spr_u2022_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      j = asprhfr1.length;

      int k;
      for (int j1 = k = 0; j1 < j; j1 = k) {
         sprhfr sprhfrxx = asprhfr1[k];
         spregca ax = new spregca();
         ax.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
         k++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, ax);
      }

      super.spr_u201D_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprdfca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         super.spr_u2018_ = new sprdfca();
         super.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprcqba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         super.spr_u2020_ = new sprcqba();
         super.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprflba.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprflba();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u00A9_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_.clear();
      sprhfr[] asprhfr2 = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprenba.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      k = asprhfr2.length;

      int l;
      for (int k1 = l = 0; k1 < k; k1 = l) {
         sprhfr sprhfrxx = asprhfr2[l];
         sprenba ax = new sprenba();
         ax.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
         l++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, ax);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprhtba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201C_ = new sprhtba();
         this.spr_u201C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprvoba.spr_u00A9_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprvoba();
         this.spr_u2018_.spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr, sprvoba.spr_u00A9_);
      }
   }

   @Override
   public sprvoba spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprwvn spr_u2524__u3027_/* $VF was: spr┤〧 */() {
      return this.spr_u201D_;
   }
}
