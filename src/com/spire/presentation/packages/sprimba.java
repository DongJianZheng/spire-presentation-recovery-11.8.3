package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.IActivePresentation;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.Presentation;
import com.spire.presentation.drawing.ColorFormat;
import java.lang.reflect.InvocationTargetException;

public class sprimba implements ISlideComponent {
   private String spr_u203C_;
   private IActivePresentation spr_u201D_;
   private ColorFormat spr_u2031_;

   public void spr_u25A6__u2539_(com.spire.presentation.packages.sprhfr arg0, java.lang.String arg1, java.lang.String arg2) {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprhfr recoveredValue22;
      tryExitrecoveredValue2: {
try {
         com.spire.presentation.drawing.ColorFormat recoveredValue3 = ((com.spire.presentation.packages.sprimba)(this)).spr_u2031_;
         com.spire.presentation.packages.sprhfr recoveredValue4 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue3)).spr_u201D__u2557_((com.spire.presentation.packages.sprhfr)(arg0), (java.lang.String)(arg1), (java.lang.String)(arg2));
         com.spire.presentation.packages.sprhfr recoveredValue5 = recoveredValue4;
         recoveredValue1 = (java.lang.Object)(recoveredValue5);
         recoveredValue22 = (com.spire.presentation.packages.sprhfr)(recoveredValue5);
         break tryExitrecoveredValue2;
      } catch (java.lang.IllegalAccessException recoveredValue7) {
         java.lang.Object recoveredValue8 = recoveredValue1;
         ((java.lang.IllegalAccessException)(recoveredValue7)).printStackTrace();
         java.lang.String recoveredValue9 = "name";
         java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprimba)(this)).spr_u203C_;
         java.lang.String recoveredValue11 = "";
         ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25D1__u253A_((java.lang.String)(recoveredValue9), (java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue11));
         return;
      } catch (java.lang.reflect.InvocationTargetException recoveredValue12) {
         java.lang.Object recoveredValue13 = recoveredValue1;
         ((java.lang.reflect.InvocationTargetException)(recoveredValue12)).printStackTrace();
         java.lang.String recoveredValue14 = "name";
         java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprimba)(this)).spr_u203C_;
         java.lang.String recoveredValue16 = "";
         ((com.spire.presentation.packages.sprhfr)(recoveredValue13)).spr_u25D1__u253A_((java.lang.String)(recoveredValue14), (java.lang.String)(recoveredValue16), (java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue16));
         return;
      } catch (java.lang.InstantiationException recoveredValue17) {
         java.lang.Object recoveredValue18 = recoveredValue1;
         ((java.lang.InstantiationException)(recoveredValue17)).printStackTrace();
         java.lang.String recoveredValue19 = "name";
         java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprimba)(this)).spr_u203C_;
         java.lang.String recoveredValue21 = "";
         ((com.spire.presentation.packages.sprhfr)(recoveredValue18)).spr_u25D1__u253A_((java.lang.String)(recoveredValue19), (java.lang.String)(recoveredValue21), (java.lang.String)(recoveredValue20), (java.lang.String)(recoveredValue21));
         return;
      }
      }
      java.lang.String recoveredValue23 = "name";
      java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprimba)(this)).spr_u203C_;
      java.lang.String recoveredValue25 = "";
      ((com.spire.presentation.packages.sprhfr)(recoveredValue22)).spr_u25D1__u253A_((java.lang.String)(recoveredValue23), (java.lang.String)(recoveredValue25), (java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue25));
      return;
   }

   @Override
   public Presentation getPresentation() {
      return null;
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1);
      this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrx);
   }

   public void spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr sprhfr) {
      this.spr_u2031_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr, false);
      this.spr_u203C_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", "", "");
   }

   public sprimba(IActivePresentation iactivepresentation) {
      this.spr_u201D_ = iactivepresentation;

      try {
         this.spr_u2031_ = new ColorFormat(this);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public ActiveSlide getSlide() {
      return null;
   }
}
