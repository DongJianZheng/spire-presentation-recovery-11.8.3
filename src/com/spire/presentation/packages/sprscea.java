package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.event.ActionEvent;
import javax.swing.JColorChooser;

public class sprscea extends sprpcea {
   @Override
   public void actionPerformed(ActionEvent actionevent) {
      Color color;
      if ((color = JColorChooser.showDialog(this.spr_u201D_, sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("H6d1x;+<j=`9y1~0o"), (Color)this.spr_u2031_)) != null) {
         this.spr_u2031_ = color;
         super.actionPerformed(actionevent);
      }
   }

   

   public final com.spire.presentation.packages.sprglea spr_u201D_;

   public sprscea(com.spire.presentation.packages.sprglea arg0, java.lang.String arg1, java.awt.Color arg2) {
      java.lang.String recoveredValue0 = "hSZRWwXQU";
      this.spr_u201D_ = arg0;
      super((com.spire.presentation.packages.sprglea)(arg0), (java.lang.String)(arg1), (java.awt.Paint)(arg2));
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprlkaa.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.spraiea recoveredValue3 = new com.spire.presentation.packages.spraiea((com.spire.presentation.packages.sprscea)(this), (com.spire.presentation.packages.sprglea)(arg0));
      ((com.spire.presentation.packages.sprscea)(this)).putValue((java.lang.String)(recoveredValue1), (java.lang.Object)(recoveredValue3));
      return;
   }
}
