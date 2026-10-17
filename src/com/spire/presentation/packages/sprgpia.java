package com.spire.presentation.packages;

public class sprgpia extends sprnxia {
   public void spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      String[] astring;
      int i = (astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, ',')).length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         String s1 = astring[j];
         j++;
         this.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprroia(s1));
      }
   }

   @Override
   public String toString() {
      sprghha sprghha = new sprghha();

      int i;
      for (int j = i = 0; j < this.size(); j = i) {
         if (i > 0) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("~w"));
         }

         Object object = this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         i++;
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(((sprroia)object).toString());
      }

      return sprghha.toString();
   }

   public void spr_u322E__u20DE__u2247__uFEFF__u2014_/* $VF was: spr㈮⃞≇﻿— */(int i, sprroia sprroia) {
      if (sprroia == null) {
         throw new sprkyja();
      }

      super.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprroia);
   }

   public void spr_u2522__u2247__uFEFF__u2014_/* $VF was: spr┢≇﻿— */(int i, sprroia sprroia) {
      if (sprroia == null) {
         throw new sprkyja();
      }

      super.spr_u2530__u25A5_/* $VF was: spr┰▥ */(i, sprroia);
   }

   public void spr_u2530__u25A5_(int arg0, java.lang.Object arg1) {
      com.spire.presentation.packages.sprroia recoveredValue0 = (com.spire.presentation.packages.sprroia)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprgpia)(this)).spr_u2522__u2247__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprroia)(recoveredValue0));
      return;
   }

   public void spr_u2328__u00A9_(int arg0, java.lang.Object arg1) {
      com.spire.presentation.packages.sprroia recoveredValue0 = (com.spire.presentation.packages.sprroia)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprgpia)(this)).spr_u322E__u20DE__u2247__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprroia)(recoveredValue0));
      return;
   }

}
