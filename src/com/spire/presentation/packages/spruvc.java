package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class spruvc extends sprnsc {
   private List spr_u2031_ = new ArrayList();

   public void spr_u254B__u2022_/* $VF was: spr╋• */(sprtie sprtie) {
      this.spr_u2031_.add(new sprmpe(new sprnme(sprtie)));
   }

   public spruvc() {
      super(new sprvve(sprite.spr_u2031_));
   }

   public com.spire.presentation.packages.sprnzc spr_u2535__u2013_() throws com.spire.presentation.packages.spruxc {
      com.spire.presentation.packages.spreue recoveredValue8 = new com.spire.presentation.packages.spreue((com.spire.presentation.packages.sprmpe[])(((com.spire.presentation.packages.sprmpe[])(((com.spire.presentation.packages.sprmpe[])((((java.util.List)((this.spr_u2031_))).toArray((java.lang.Object[])((new com.spire.presentation.packages.sprmpe[(((java.util.List)((this.spr_u2031_))).size())]))))))))));
      com.spire.presentation.packages.spreue recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprnzc recoveredValue10 = ((com.spire.presentation.packages.spruvc)(this)).spr_u258A__u2022_((com.spire.presentation.packages.spreue)(recoveredValue9));
      return (com.spire.presentation.packages.sprnzc)(recoveredValue10);
   }

   public void spr_u2578__u2022_/* $VF was: spr╸• */(sprrxc sprrxc) {
      this.spr_u2031_.add(sprrxc.spr_u2509__u201D_/* $VF was: spr┉” */());
   }

   public void spr_u251D__u2022_/* $VF was: spr┝• */(sprcyd sprcyd) {
      this.spr_u2031_.add(new sprmpe(new sprnme(0, sprcyd.spr_u2509__u201D_/* $VF was: spr┉” */())));
   }

   public void spr_u2539__u2022_(java.util.Date arg0) {
      com.spire.presentation.packages.sprvve recoveredValue0 = ((com.spire.presentation.packages.sprnsc)(this)).spr_u2031_;
      com.spire.presentation.packages.sprxse recoveredValue2 = new com.spire.presentation.packages.sprxse((java.util.Date)(arg0));
      ((com.spire.presentation.packages.sprvve)(recoveredValue0)).spr_u232E__u21C6_((com.spire.presentation.packages.sprxse)(recoveredValue2));
      return;
   }
}
