package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprnrl extends sprvye {
   private boolean spr_u2018_ = true;
   public sprbyl spr_u2020_;
   private sprddm spr_u2026_;
   public sprqqm spr_u203C_ = new sprqqm((sprqp)super.spr_u2031_.spr_u2591__u222B_/* $VF was: spr░∫ */(16));
   private sprjpm spr_u201D_;
   private sprnpl spr_u2031_;

   public sprddm spr_u252A__u21A1_/* $VF was: spr┪↡ */() {
      return this.spr_u2026_;
   }

   public sprnrl(InputStream inputstream) throws sprlyl, IOException {
      super(inputstream);
      sprpnm sprpnm;
      if ((sprpnm = this.spr_u203C_.spr_u2595__u21A0_/* $VF was: spr▕↠ */()) != null) {
         this.spr_u2031_ = new sprnpl(sprpnm);
      }

      spridn spridn = com.spire.presentation.packages.spridn.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u203C_.spr_u06E9__u21A0_/* $VF was: spr۩↠ */().spr_u201C_/* $VF was: spr“ */());
      sprepm sprepm;
      this.spr_u2026_ = (sprepm = this.spr_u203C_.spr_u233E__u222B_/* $VF was: spr⌾∫ */()).spr_u252A__u21A1_/* $VF was: spr┪↡ */();
      sprytl sprytl = new sprytl(((sprme)sprepm.spr_u258C__u222B_/* $VF was: spr▌∫ */(4)).spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */());
      sprhvl sprhvl = new sprhvl(this.spr_u2026_, sprepm.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprytl);
      this.spr_u2020_ = sprvwl.spr_u257B__u244A_/* $VF was: spr╻⑊ */(spridn, this.spr_u2026_, sprhvl);
   }

   public sprnrl(byte[] abyte) throws sprlyl, IOException {
      this(new ByteArrayInputStream(abyte));
   }

   public byte[] spr_u2122__u21A1_/* $VF was: spr™↡ */() {
      try {
         return this.spr_u2592__u246B_/* $VF was: spr▒⑫ */(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */());
      } catch (Exception exception) {
         throw new RuntimeException(
            new StringBuilder()
               .insert(0, sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_hB{SbHe\u0007lB\u007fSbIl\u0007nIhUrW\u007fNdI+WjUjJnSnUx\u0007"))
               .append(exception)
               .toString()
         );
      }
   }

   public sprnpl spr_u2595__u21A0_/* $VF was: spr▕↠ */() {
      return this.spr_u2031_;
   }

   public sprjpm spr_u254B__u21A1_/* $VF was: spr╋↡ */() throws IOException {
      if (this.spr_u201D_ == null && this.spr_u2018_) {
         sprzy sprzyx = this.spr_u203C_.spr_u25A5__u222B_/* $VF was: spr▥∫ */();
         this.spr_u2018_ = false;
         if (sprzyx != null) {
            sprrvm sprrvm = new sprrvm();
            sprzy sprzyx__local61_19 = sprzyx;

            sprco sprco;
            while ((sprco = sprzyx__local61_19.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
               sprqp sprqp = (sprqp)sprco;
               sprzyx__local61_19 = sprzyx__local61_19;
               sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprqp.spr_u201C_/* $VF was: spr“ */());
            }

            this.spr_u201D_ = new sprjpm(new sprocn(sprrvm));
         }
      }

      return this.spr_u201D_;
   }

   public String spr_u2583__u21A1_/* $VF was: spr▃↡ */() {
      return this.spr_u2026_.spr_u250F_/* $VF was: spr┏ */().toString();
   }

   public sprbyl spr_u06E9__u21A0_/* $VF was: spr۩↠ */() {
      return this.spr_u2020_;
   }

   private byte[] spr_u2592__u246B_(com.spire.presentation.packages.sprco arg0) throws java.io.IOException {
      if (arg0 == null) {
         return (byte[])(null);
      } else {
         com.spire.presentation.packages.sprxgf recoveredValue0 = ((com.spire.presentation.packages.sprco)(arg0)).spr_u201C_();
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprxgf)(recoveredValue0)).spr_u2018_();
         return (byte[])(recoveredValue1);
      }
   }
}
