package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;

public class sprcwga extends sprzvga {
   private sprfcga spr_u2031_;

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      return this.spr_u2031_ == null
         ? sprpyga.spr_u250E__u3020_/* $VF was: spr┎〠 */(sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u2540_/* $VF was: spr╀ */())
         : this.spr_u2031_.spr_u250E__u203C__uFEFF__u2014_/* $VF was: spr┎‼﻿— */(sprnaha);
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() : true;
   }

   @Override
   public String toString() {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u001d\u001e\u001e\u0014\u0013\u001fZ");
      astring[1] = this.spr_u2031_.toString();
      astring[2] = ")";
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public sprcwga(sprteha sprteha) {
      super(sprteha);
      if (sprteha != null) {
         this.spr_u2031_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         if (sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null) {
            throw new sprmxga(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZDWG]JV\u000bLJSNK\u000b\t\u000bWY\u0018Q]YW\u000bYY_X"));
         }
      }
   }
}
