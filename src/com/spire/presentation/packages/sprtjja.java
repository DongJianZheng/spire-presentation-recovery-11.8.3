package com.spire.presentation.packages;

import java.awt.Font;
import java.util.Set;
import java.util.TreeMap;

public abstract class sprtjja implements sprxt {
   public TreeMap<String, Font> spr_u2031_;

   public void spr_u215A__u232D__uFEFF__u2014_/* $VF was: spr⅚⌭﻿— */(Font font) {
      this.spr_u2031_.put(font.getFamily(), font);
   }

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      return this.spr_u2031_.containsKey(s);
   }

   public Font spr_u250B__u232D__uFEFF__u2014_/* $VF was: spr┋⌭﻿— */(String s) {
      return this.spr_u2031_.get(s);
   }

   public sprtjja(TreeMap<String, Font> treemap) {
      this.spr_u2031_ = treemap;
   }

   public sprlsja[] spr_u2587__u232D__uFEFF__u2014_/* $VF was: spr▇⌭﻿— */() {
      if (this.spr_u2031_ == null) {
         throw new sprquha(sprkro.spr_u2156__u201C_/* $VF was: spr⅖“ */("pBRBMFTFR\u0003IP\u0000MOW\u0000UAOIG"));
      }

      sprlsja[] asprlsja1 = new sprlsja[this.spr_u2031_.keySet().size()];
      boolean flag = true;
      sprlsja[] asprlsja = asprlsja1;
      Set set = this.spr_u2031_.keySet();
      String[] astring1 = new String[this.spr_u2031_.size()];
      boolean flag1 = true;
      String[] astring = (java.lang.String[]) set.toArray(astring1);

      int i;
      for (int j = i = 0; j < astring.length; j = ++i) {
         try {
            asprlsja[i] = new sprlsja(astring[i], this);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return asprlsja;
   }

   public sprtjja() {
      this.spr_u2031_ = new TreeMap<>(sprocia.spr_u2109__u2242__uFEFF__u2014_/* $VF was: spr℉≂﻿— */());
   }

   @Override
   public void dispose() {
   }
}
