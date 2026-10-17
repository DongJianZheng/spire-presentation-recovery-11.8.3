package com.spire.presentation.packages;

import java.util.Stack;

public class sprhida extends sprcmda implements sprwba {
   private Stack spr_u203C_ = new Stack();
   private sprlqha spr_u201D_;
   private sprlqha spr_u2031_;

   @Override
   public void spr_u253C__u2019_/* $VF was: spr┼’ */(sprcmda sprcmda) {
   }

   @Override
   public void spr_u2019__u2019_/* $VF was: spr’’ */(String s) {
      this.spr_u201D_.spr_u2511__u00A7_/* $VF was: spr┑§ */(sprlqha.spr_u2534__u21C6__uFEFF__u2014_/* $VF was: spr┴⇆﻿— */(s));
   }

   @Override
   public void spr_u2582__u2018_/* $VF was: spr▂‘ */(String s, sprzka sprzka) {
      sprlqha sprlqhax = new sprlqha(s);
      sprhida sprhida;
      if (this.spr_u2031_ == null) {
         sprhida = this;
         this.spr_u2031_ = sprlqhax;
         this.spr_u201D_ = sprlqhax;
      } else {
         sprlqha sprlqhax__local28_18 = (sprlqha)this.spr_u203C_.peek();
         sprhida = this;
         sprlqhax__local28_18.spr_u21C7__u222B__uFEFF__u2014_/* $VF was: spr⇇∫﻿— */(sprlqhax__local28_18);
      }

      sprhida.spr_u203C_.push(sprlqhax);
      this.spr_u201D_ = sprlqhax;
      int j = sprzka.spr_u2031__u2013_/* $VF was: spr‱– */();
      int i = 0;

      for (int k = i; k < j; k = i) {
         this.spr_u201D_.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprzka.spr_u253E__u2019_/* $VF was: spr┾’ */(i), sprlqha.spr_u2534__u21C6__uFEFF__u2014_/* $VF was: spr┴⇆﻿— */(sprzka.spr_u2557__u2018_/* $VF was: spr╗‘ */(i++)));
      }
   }

   @Override
   public void spr_u2449__u2019_/* $VF was: spr⑉’ */(sprcmda sprcmda) {
   }

   @Override
   public void spr_u2155__u2018_/* $VF was: spr⅕‘ */(String s, String s1) {
   }

   @Override
   public void spr_u2538__u2018_/* $VF was: spr┸‘ */(String s) {
   }

   public sprlqha spr_u3181__u2018_/* $VF was: sprㆁ‘ */() {
      return this.spr_u2031_;
   }

   public void spr_u224B__u253B_/* $VF was: spr≋┻ */(String s) {
      this.spr_u2031_ = null;
      this.spr_u203C_.clear();
      this.spr_u252D__u215D_/* $VF was: spr┭⅝ */(new sprihja(s), this);
   }

   @Override
   public void spr_u2031__u2019_/* $VF was: spr‱’ */(String s) {
      this.spr_u201D_ = (sprlqha)this.spr_u203C_.pop();
   }
}
