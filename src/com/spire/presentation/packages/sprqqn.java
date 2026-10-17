package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprqqn extends sprbln {
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2578__u250B_/* $VF was: spr╸┋ */(spryjn spryjn) {
      if (this.spr_u2031_.size() != 0) {
         spryjn.spr_u251D__u250B_/* $VF was: spr┝┋ */(sprrxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("tv{f"));
         Iterator iterator;
         Iterator iterator1 = iterator = this.spr_u2031_.iterator();

         while (iterator1.hasNext()) {
            ((sprwon)iterator.next()).spr_u2588__u250B_/* $VF was: spr█┋ */(spryjn);
            iterator1 = iterator;
            spryjn.spr_u2581__u250A_/* $VF was: spr▁┊ */();
         }

         spryjn.spr_u251D__u250B_/* $VF was: spr┝┋ */("]");
      }
   }

   @Override
   public void spr_u2026__u250C_/* $VF was: spr…┌ */(sprfy sprfy) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((sprwon)iterator.next()).spr_u2530__u250C_/* $VF was: spr┰┌ */(sprfy);
      }
   }

   public sprqqn(sprgdo sprgdo) {
      super(sprgdo);
   }

   public void spr_u2247__u250C_/* $VF was: spr≇┌ */(sprfkn sprfkn) {
      sprfkn.spr_u2524__u250C_/* $VF was: spr┤┌ */(this);
      sprykn sprykn;
      (sprykn = new sprykn(sprfkn)).spr_u252C__u250C_/* $VF was: spr┬┌ */(this);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprykn);
   }

   public sprwvn spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2120__u250B_/* $VF was: spr℠┋ */(sprbln sprbln, String s) {
      sprtpn sprtpn;
      (sprtpn = new sprtpn(sprbln, s)).spr_u252C__u250C_/* $VF was: spr┬┌ */(this);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprtpn);
   }

   public void spr_u257D__u250B_/* $VF was: spr╽┋ */(int i, String s) {
      sprlpn sprlpn;
      (sprlpn = new sprlpn(i, s)).spr_u252C__u250C_/* $VF was: spr┬┌ */(this);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprlpn);
   }
}
