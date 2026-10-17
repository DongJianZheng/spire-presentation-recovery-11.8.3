package com.spire.presentation.packages;

public class sprriha {
   private spralq spr_u203C_;
   private spralq spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      this.spr_u201D_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
   }

   public boolean spr_u250A__u21AE__uFEFF__u2014_/* $VF was: spr┊↮﻿— */() {
      return this.spr_u2031_;
   }

   public String spr_u2590__u21AE__uFEFF__u2014_/* $VF was: spr▐↮﻿— */(String s) {
      return this.spr_u250A__u21AE__uFEFF__u2014_/* $VF was: spr┊↮﻿— */() ? sprelha.spr_u250C__u21AE__uFEFF__u2014_/* $VF was: spr┌↮﻿— */(s) : sprelha.spr_u25A0__u21AE__uFEFF__u2014_/* $VF was: spr■↮﻿— */(s);
   }

   public String spr_u3027__u21A0__uFEFF__u2014_/* $VF was: spr〧↠﻿— */(String s, Object object) {
      String s1;
      this.spr_u258F__u2521_/* $VF was: spr▏┡ */(s1 = this.spr_u25A8__u21A0__uFEFF__u2014_/* $VF was: spr▨↠﻿— */(s), object);
      return s1;
   }

   public void spr_u2581__u21A0__uFEFF__u2014_/* $VF was: spr▁↠﻿— */(String s) {
      this.spr_u203C_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
   }

   public Object spr_u2527__u2510_/* $VF was: spr┧┐ */(sprvfia sprvfia) {
      sprvvja sprvvja = com.spire.presentation.packages.sprvvja.spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(sprvfia, this.spr_u201D_.size());
      this.spr_u201D_.copyTo(sprvvja, 0);
      return sprvvja;
   }

   public String spr_u25A8__u21A0__uFEFF__u2014_/* $VF was: spr▨↠﻿— */(String s) {
      String s1 = s;
      int i = 1;

      for (sprriha sprriha = this; sprriha.spr_u2154__u21AE__uFEFF__u2014_/* $VF was: spr⅔↮﻿— */(s1); sprriha = this) {
         sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */();
         String s2 = sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("gSa\u0018-\u001e");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = s;
         Integer integer = i;
         i++;
         aobject[1] = integer;
         s1 = sprraia.spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */(sprvfja, s2, aobject);
      }

      return s1;
   }

   public void spr_u2046__u21AE__uFEFF__u2014_/* $VF was: spr⁆↮﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u258F__u2521_/* $VF was: spr▏┡ */(String s, Object object) {
      this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, object);
   }

   public void spr_u2556__u21A0__uFEFF__u2014_/* $VF was: spr╖↠﻿— */(String s) {
      this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, s);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
   }

   public boolean spr_u2154__u21AE__uFEFF__u2014_/* $VF was: spr⅔↮﻿— */(String s) {
      return this.spr_u201D_.containsKey(s) || this.spr_u203C_.containsKey(s);
   }

   

   


   public sprriha(boolean arg0) {
      super();
      if ((arg0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprocia recoveredValue0 = com.spire.presentation.packages.sprocia.spr_u25A4__u2242__uFEFF__u2014_();
         com.spire.presentation.packages.sprocia recoveredValue1 = recoveredValue0;
         com.spire.presentation.packages.spralq recoveredValue3 = new com.spire.presentation.packages.spralq((com.spire.presentation.packages.sprhwa)(recoveredValue1));
         this.spr_u201D_ = recoveredValue3;
         com.spire.presentation.packages.spralq recoveredValue5 = new com.spire.presentation.packages.spralq((com.spire.presentation.packages.sprhwa)(recoveredValue1));
         this.spr_u203C_ = recoveredValue5;
         return;
      } else {
         com.spire.presentation.packages.sprocia recoveredValue6 = com.spire.presentation.packages.sprocia.spr_u215F__u2242__uFEFF__u2014_();
         com.spire.presentation.packages.sprocia recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.spralq recoveredValue9 = new com.spire.presentation.packages.spralq((com.spire.presentation.packages.sprhwa)(recoveredValue7));
         this.spr_u201D_ = recoveredValue9;
         com.spire.presentation.packages.spralq recoveredValue11 = new com.spire.presentation.packages.spralq((com.spire.presentation.packages.sprhwa)(recoveredValue7));
         this.spr_u203C_ = recoveredValue11;
         return;
      }
   }

   public sprriha() {
      this((boolean)(((1 & 1) != 0)));
      return;
   }
}
