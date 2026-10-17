package com.spire.presentation.packages;

public class sprhsga extends sprzsga {
   private sprghha spr_u203C_;
   private sprxija spr_u201D_ = new sprxija();
   private int spr_u2031_;

   public sprhsga(String s, int i, char j, int k) {
      super(s);
      this.spr_u201D_.spr_u252C__u232C__uFEFF__u2014_/* $VF was: spr┬⌬﻿— */(0);
      int[] aint1 = new int[1];
      boolean flag1 = true;
      aint1[0] = 0;
      this.spr_u201D_.spr_u25A4__u232B__uFEFF__u2014_/* $VF was: spr▤⌫﻿— */(aint1);
      if (j != 0 && k > 0) {
         this.spr_u201D_.spr_u3004__u232B__uFEFF__u2014_/* $VF was: spr〄⌫﻿— */(Character.toString((char)j));
         int[] aint = new int[1];
         boolean flag = true;
         aint[0] = k;
         this.spr_u201D_.spr_u25A4__u232B__uFEFF__u2014_/* $VF was: spr▤⌫﻿— */(aint);
      }

      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u253A__u203B__uFEFF__u2014_/* $VF was: spr┺※﻿— */(sprghha sprghha, double d0) {
      String s = sprssja.spr_u2506__u233E__uFEFF__u2014_/* $VF was: spr┆⌾﻿— */(d0, spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("d"), this.spr_u201D_);
      int i = this.spr_u2031_;
      if (this.spr_u2031_ > 1) {
         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = new sprghha();
         }

         int j;
         for (int k = j = i; k > s.length(); k = j) {
            j--;
            this.spr_u203C_.spr_u257D__u2523_/* $VF was: spr╽┣ */('0');
         }

         this.spr_u203C_.spr_u253F__u2523_/* $VF was: spr┿┣ */(s.length() <= i ? s : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, s.length() - i, i));
         s = this.spr_u203C_.toString();
         this.spr_u203C_.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
      }

      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
   }
}
