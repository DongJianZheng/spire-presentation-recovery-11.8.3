package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprgpd extends spruua {
   private sprzsd spr_u2018_;
   private sprvte spr_u2020_;
   public spryxd spr_u2026_;
   private boolean spr_u203C_ = true;
   public sprvse spr_u201D_ = new sprvse((sprao)super.spr_u2031_.spr_u2591__u222B_/* $VF was: spr░∫ */(16));
   private sprije spr_u2031_;

   public sprzsd spr_u2595__u21A0_/* $VF was: spr▕↠ */() {
      return this.spr_u2018_;
   }

   public sprgpd(byte[] abyte) throws sprlqd, IOException {
      this(new ByteArrayInputStream(abyte));
   }

   public String spr_u2583__u21A1_/* $VF was: spr▃↡ */() {
      return this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */().toString();
   }

   public spryxd spr_u06E9__u21A0_/* $VF was: spr۩↠ */() {
      return this.spr_u2026_;
   }

   public sprgpd(InputStream inputstream) throws sprlqd, IOException {
      super(inputstream);
      sprrve sprrve;
      if ((sprrve = this.spr_u201D_.spr_u2595__u21A0_/* $VF was: spr▕↠ */()) != null) {
         this.spr_u2018_ = new sprzsd(sprrve);
      }

      sprere sprere = com.spire.presentation.packages.sprere.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u06E9__u21A0_/* $VF was: spr۩↠ */().spr_u201C_/* $VF was: spr“ */());
      sprdse sprdse;
      this.spr_u2031_ = (sprdse = this.spr_u201D_.spr_u233E__u222B_/* $VF was: spr⌾∫ */()).spr_u252A__u21A1_/* $VF was: spr┪↡ */();
      spropd spropd = new spropd(((sprwf)sprdse.spr_u258C__u222B_/* $VF was: spr▌∫ */(4)).spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */());
      sprxqd sprxqd = new sprxqd(this.spr_u2031_, spropd);
      this.spr_u2026_ = sprhqd.spr_u2514__u21A0_/* $VF was: spr└↠ */(sprere, this.spr_u2031_, sprxqd);
   }

   public byte[] spr_u2122__u21A1_/* $VF was: spr™↡ */() {
      try {
         return this.spr_u2545__u21A0_/* $VF was: spr╅↠ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */());
      } catch (Exception exception) {
         throw new RuntimeException(
            new StringBuilder().insert(0, sprazaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6*07#&:==r47'&:<4r6<0 *\"';<<s\"2 2?6&6  r")).append(exception).toString()
         );
      }
   }

   public sprije spr_u252A__u21A1_/* $VF was: spr┪↡ */() {
      return this.spr_u2031_;
   }

   public sprvte spr_u254B__u21A1_/* $VF was: spr╋↡ */() throws IOException {
      if (this.spr_u2020_ == null && this.spr_u203C_) {
         sprbl sprblx = this.spr_u201D_.spr_u25A5__u222B_/* $VF was: spr▥∫ */();
         this.spr_u203C_ = false;
         if (sprblx != null) {
            sprlre sprlre = new sprlre();
            sprbl sprblx__local66_19 = sprblx;

            spra spra;
            while ((spra = sprblx__local66_19.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
               sprao sprao = (sprao)spra;
               sprblx__local66_19 = sprblx__local66_19;
               sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprao.spr_u201C_/* $VF was: spr“ */());
            }

            this.spr_u2020_ = new sprvte(new sprcwe(sprlre));
         }
      }

      return this.spr_u2020_;
   }

   private byte[] spr_u2545__u21A0_(com.spire.presentation.packages.spra arg0) throws java.io.IOException {
      if (arg0 == null) {
         return (byte[])(null);
      } else {
         com.spire.presentation.packages.sprvva recoveredValue0 = ((com.spire.presentation.packages.spra)(arg0)).spr_u201C_();
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprvva)(recoveredValue0)).spr_u2018_();
         return (byte[])(recoveredValue1);
      }
   }
}
