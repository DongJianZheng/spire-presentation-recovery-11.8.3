package com.spire.presentation.packages;

public class sprkyga extends sprxfga {
   private sprwvn spr_u2031_;

   @Override
   public String toString() {
      sprghha sprghha;
      (sprghha = new sprghha()).spr_u253F__u2523_/* $VF was: spr┿┣ */(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u000ei\u0002f\u0015/"));
      int i = 0;

      for (int j = i; j < this.spr_u2031_.size() - 1; j = i) {
         sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */();
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         aobject1[0] = this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).toString();
         sprghha.spr_u250F__u21C7__uFEFF__u2014_/* $VF was: spr┏⇇﻿— */(sprvfja, "{0}", aobject1);
         i++;
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(',');
      }

      sprvfja sprvfjax = sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */();
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2031_.size() - 1).toString();
      sprghha.spr_u250F__u21C7__uFEFF__u2014_/* $VF was: spr┏⇇﻿— */(sprvfjax, "{0}", aobject);
      sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(')');
      return sprghha.toString();
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      sprghha sprghha = new sprghha();
      int i = this.spr_u2031_.size();

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprfcga sprfcga = (sprfcga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j);
         j++;
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprfcga.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha));
      }

      return sprghha.toString();
   }

   public sprkyga(sprteha sprteha) {
      super(sprteha);
      if (sprteha != null && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null) {
         sprteha.spr_u252A__u21A1__uFEFF__u2014_/* $VF was: spr┪↡﻿— */(this.spr_u2031_ = new sprwvn());
      } else {
         throw new sprmxga(
            sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u000eU\u0002Z\u0015\u001b\u0015Z\n^\u0012\u001bS\u001b\u000eIAV\u000eI\u0004\u001b\u0000I\u0006H")
         );
      }
   }

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 1;
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = ++i) {
         if (!((sprfcga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u21A1__u2023_/* $VF was: spr↡‣ */()) {
            return false;
         }
      }

      return true;
   }
}
