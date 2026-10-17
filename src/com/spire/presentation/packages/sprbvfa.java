package com.spire.presentation.packages;

import java.awt.color.ColorSpace;

public class sprbvfa extends ColorSpace {
   private sprjsea spr_u201D_;
   private sprjsea spr_u2031_;

   @Override
   public float[] fromCIEXYZ(float[] afloat) {
      return ColorSpace.getInstance(1000).fromCIEXYZ(afloat);
   }

   @Override
   public float[] fromRGB(float[] afloat) {
      float[] afloat2 = new float[4];
      boolean flag = true;
      float[] afloat1 = afloat2;
      this.spr_u201D_.spr_u203C__u2122__uFEFF__u2014_/* $VF was: spr‼™﻿— */(afloat, afloat1);
      return afloat1;
   }

   @Override
   public synchronized float[] toRGB(float[] afloat) {
      float[] afloat2 = new float[3];
      boolean flag = true;
      float[] afloat1 = afloat2;
      this.spr_u2031_.spr_u203C__u2122__uFEFF__u2014_/* $VF was: spr‼™﻿— */(afloat, afloat1);
      return afloat1;
   }

   @Override
   public float[] toCIEXYZ(float[] afloat) {
      return ColorSpace.getInstance(1000).toCIEXYZ(this.toRGB(afloat));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
      public sprbvfa(com.spire.presentation.packages.sprbfea arg0, com.spire.presentation.packages.sprbfea arg1) {
      super((int)(9), (int)(4));
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprbfea)(arg0)).spr_u25D1__u250D_();
      com.spire.presentation.packages.spreen recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spreen recoveredValue2 = ((com.spire.presentation.packages.sprbfea)(arg1)).spr_u25D1__u250D_();
      com.spire.presentation.packages.spreen recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpxea recoveredValue5 = new com.spire.presentation.packages.sprpxea();
      this.spr_u2031_ = recoveredValue5;
      tryExitrecoveredValue6: {
try {
         com.spire.presentation.packages.sprjsea recoveredValue7 = ((com.spire.presentation.packages.sprbvfa)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprjsea)(recoveredValue7)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue1));
         
         break tryExitrecoveredValue6;
      } catch (com.spire.presentation.packages.sprjwea recoveredValue9) {
         com.spire.presentation.packages.sprjsea recoveredValue10 = ((com.spire.presentation.packages.sprbvfa)(this)).spr_u2031_;
         com.spire.presentation.packages.sprbfea recoveredValue11 = com.spire.presentation.packages.sprpmfa.spr_u2522__u201C__uFEFF__u2014_();
         com.spire.presentation.packages.spreen recoveredValue12 = ((com.spire.presentation.packages.sprbfea)(recoveredValue11)).spr_u25D1__u250D_();
         ((com.spire.presentation.packages.sprjsea)(recoveredValue10)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue12));
         
         break tryExitrecoveredValue6;
      }
      }
      tryExitrecoveredValue14: {
try {
         com.spire.presentation.packages.sprjsea recoveredValue15 = ((com.spire.presentation.packages.sprbvfa)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprjsea)(recoveredValue15)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue3));
         
         break tryExitrecoveredValue14;
      } catch (com.spire.presentation.packages.sprjwea recoveredValue17) {
         com.spire.presentation.packages.sprjsea recoveredValue18 = ((com.spire.presentation.packages.sprbvfa)(this)).spr_u2031_;
         com.spire.presentation.packages.sprbfea recoveredValue19 = com.spire.presentation.packages.sprpmfa.spr_u2013__u201C__uFEFF__u2014_();
         com.spire.presentation.packages.spreen recoveredValue20 = ((com.spire.presentation.packages.sprbfea)(recoveredValue19)).spr_u25D1__u250D_();
         ((com.spire.presentation.packages.sprjsea)(recoveredValue18)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue20));
         
         break tryExitrecoveredValue14;
      }
      }
      com.spire.presentation.packages.sprpxea recoveredValue23 = new com.spire.presentation.packages.sprpxea();
      this.spr_u201D_ = recoveredValue23;
      tryExitrecoveredValue24: {
try {
         com.spire.presentation.packages.sprjsea recoveredValue25 = ((com.spire.presentation.packages.sprbvfa)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprjsea)(recoveredValue25)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue3));
         
         break tryExitrecoveredValue24;
      } catch (com.spire.presentation.packages.sprjwea recoveredValue27) {
         com.spire.presentation.packages.sprjsea recoveredValue28 = ((com.spire.presentation.packages.sprbvfa)(this)).spr_u201D_;
         com.spire.presentation.packages.sprbfea recoveredValue29 = com.spire.presentation.packages.sprpmfa.spr_u2013__u201C__uFEFF__u2014_();
         com.spire.presentation.packages.spreen recoveredValue30 = ((com.spire.presentation.packages.sprbfea)(recoveredValue29)).spr_u25D1__u250D_();
         ((com.spire.presentation.packages.sprjsea)(recoveredValue28)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue30));
         
         break tryExitrecoveredValue24;
      }
      }
      try {
         com.spire.presentation.packages.sprjsea recoveredValue32 = ((com.spire.presentation.packages.sprbvfa)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprjsea)(recoveredValue32)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue1));
         return;
      } catch (com.spire.presentation.packages.sprjwea recoveredValue33) {
         com.spire.presentation.packages.sprjsea recoveredValue34 = ((com.spire.presentation.packages.sprbvfa)(this)).spr_u201D_;
         com.spire.presentation.packages.sprbfea recoveredValue35 = com.spire.presentation.packages.sprpmfa.spr_u2522__u201C__uFEFF__u2014_();
         com.spire.presentation.packages.spreen recoveredValue36 = ((com.spire.presentation.packages.sprbfea)(recoveredValue35)).spr_u25D1__u250D_();
         ((com.spire.presentation.packages.sprjsea)(recoveredValue34)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue36));
         return;
      }
   }

}
