package com.spire.presentation.packages;

import com.spire.presentation.TriState;

public class sprzby extends sprrgy implements sprkq, Cloneable {
   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public int spr_u258D__u2586_/* $VF was: spr▍▆ */() {
      if (this.spr_u2159__u2585_/* $VF was: spr⅙▅ */(64)) {
         return this.spr_u201D_ ? TriState.TRUE.getValue() : TriState.FALSE.getValue();
      } else {
         return TriState.NULL.getValue();
      }
   }

   public int spr_u322C__u20DD__u2585_/* $VF was: spr㈬⃝▅ */() {
      if (this.spr_u2159__u2585_/* $VF was: spr⅙▅ */(32)) {
         return this.spr_u00B6_ ? TriState.TRUE.getValue() : TriState.FALSE.getValue();
      } else {
         return TriState.NULL.getValue();
      }
   }

   public void spr_u00A7__u2586_/* $VF was: spr§▆ */(int i) {
      if (i != TriState.NULL.getValue()) {
         this.spr_u201D_ = i == TriState.TRUE.getValue();
      }

      this.spr_u2520__u2586_/* $VF was: spr┠▆ */(64, this.spr_u201D_);
   }

   public void spr_u25A9__u2586_/* $VF was: spr▩▆ */(sprjay sprjay) {
      this.spr_u2031_ = sprjay;
      this.spr_u2520__u2586_/* $VF was: spr┠▆ */(1, sprjay != null);
   }

   public Byte spr_u25A8__u2585_/* $VF was: spr▨▅ */() {
      return this.spr_u2159__u2585_/* $VF was: spr⅙▅ */(32) ? this.spr_u201C_ : null;
   }

   public void spr_u21C7__u2586_/* $VF was: spr⇇▆ */(long[] along) {
      this.spr_u203C_ = along;
      this.spr_u2520__u2586_/* $VF was: spr┠▆ */(512, along != null);
   }

   public void spr_u2533__u2586_/* $VF was: spr┳▆ */(int i) {
      if (i != TriState.NULL.getValue()) {
         this.spr_u00B6_ = i == TriState.TRUE.getValue();
      }

      this.spr_u2520__u2586_/* $VF was: spr┠▆ */(32, i != TriState.NULL.getValue());
   }

   public void spr_u257A__u2586_/* $VF was: spr╺▆ */(Byte obyte) {
      if (obyte != null) {
         this.spr_u201C_ = obyte;
      }

      this.spr_u2520__u2586_/* $VF was: spr┠▆ */(32, obyte != null);
   }

   public long[] spr_u2158__u2583_/* $VF was: spr⅘▃ */() {
      return this.spr_u2159__u2585_/* $VF was: spr⅙▅ */(512) ? this.spr_u203C_ : null;
   }

   public void spr_u3180__u2586_/* $VF was: sprㆀ▆ */(Integer integer) {
      if (integer != null) {
         this.spr_u2020_ = integer;
      }

      this.spr_u2520__u2586_/* $VF was: spr┠▆ */(2, integer != null);
   }

   public Integer spr_u2581__u2585_/* $VF was: spr▁▅ */() {
      return this.spr_u2159__u2585_/* $VF was: spr⅙▅ */(4) ? this.spr_u2018_ : null;
   }

   public Integer spr_u232D__u2586_/* $VF was: spr⌭▆ */() {
      return this.spr_u2159__u2585_/* $VF was: spr⅙▅ */(2) ? this.spr_u2020_ : null;
   }

   public void spr_u2158__u2586_/* $VF was: spr⅘▆ */(Integer integer) {
      if (integer != null) {
         this.spr_u2018_ = integer;
      }

      this.spr_u2520__u2586_/* $VF was: spr┠▆ */(4, integer != null);
   }

   @Override
   public String toString() {
      StringBuilder a;
      sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a = new StringBuilder(), sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0019I\bb5t\u0004R\u0019A\bX\u0013_"));
      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(a, super.toString());
      return a.toString();
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public sprjay spr_u2580__u2586_/* $VF was: spr▀▆ */() {
      return this.spr_u2159__u2585_/* $VF was: spr⅙▅ */(1) ? this.spr_u2031_ : null;
   }
}
