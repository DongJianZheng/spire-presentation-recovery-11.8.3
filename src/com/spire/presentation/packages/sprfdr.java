package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.drawing.timeline.TimeNode;
import java.lang.reflect.InvocationTargetException;

public class sprfdr {
   public static String[] spr_u2018_;
   public float spr_u2020_;
   public sproer spr_u2026_ = sproer.spr_u00A9_;
   public sprhfr spr_u203C_;
   public sprcyq spr_u201D_;
   public static sprvqz spr_u2031_;

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
      if (this.spr_u203C_ != null) {
         sprhfrx.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }

      this.spr_u201D_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "tgtEl", s1);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2031_, "evt", "", this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */(), -1);
      TimeNode.spr_u250B__u2539_/* $VF was: spr┋┹ */(sprhfrx, "delay", "", this.spr_u2020_, Float.NaN);
   }

   static {
      String[] astring1 = new String[2];
      boolean flag = true;
      astring1[0] = "tn";
      astring1[1] = "rtn";
      spr_u2018_ = astring1;
      String[] astring = new String[11];
      boolean flag1 = true;
      astring[0] = "onBegin";
      astring[1] = "onEnd";
      astring[2] = "begin";
      astring[3] = "end";
      astring[4] = "onClick";
      astring[5] = "onDblClick";
      astring[6] = "onMouseOver";
      astring[7] = "onMouseOut";
      astring[8] = "onNext";
      astring[9] = "onPrev";
      astring[10] = "onStopAudio";
      spr_u2031_ = new sprvqz(astring);
   }

   public static sprfdr spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) throws DocumentReadException {
      sprhfr sprhfrx;
      return (sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) != null ? new sprfdr(sprhfrx) : null;
   }

   public sprfdr(sprhfr sprhfr) throws DocumentReadException {
      this.spr_u2020_ = 0.0F;
      this.spr_u201D_ = new sprcyq();
      this.spr_u203C_ = null;
      this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("tgtEl", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()));
      this.spr_u203C_ = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2018_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2026_ = sproer.spr_u2551__u2538_/* $VF was: spr║┸ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "evt", "", -1));
      this.spr_u2020_ = TimeNode.spr_u2446__u2539_/* $VF was: spr⑆┹ */(sprhfr, "delay", "", Float.NaN);
   }

   public sprfdr() {
      this.spr_u2020_ = 0.0F;
      this.spr_u201D_ = new sprcyq();
      this.spr_u203C_ = null;
   }
}
