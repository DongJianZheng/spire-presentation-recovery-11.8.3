package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.drawing.timeline.TimeNode;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public abstract class spragr extends TimeNode {
   public sprryq spr_u2122_;
   public String spr_u2021_;
   public static sprvqz spr_u2022_;
   public boolean spr_u2022__boolean_;
   private static sprvqz spr_u00AE_;
   public sprwvn spr_u00A9_;
   public sprmbr spr_u2019_;
   public sprvfr spr_u2019__sprvfr_;
   public sprccr spr_u00B6_;
   public String spr_u00B6__String_;
   public String spr_u201C_;
   public sprcdr spr_u201C__sprcdr_;
   private static sprvqz spr_u2018_;
   public String spr_u2020_;
   public sprcyq spr_u2026_ = new sprcyq();
   private static sprvqz spr_u203C_;
   public String spr_u201D_;
   public sprmwq spr_u2031_;

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "base";
      astring[2] = "sum";
      astring[3] = "repl";
      astring[4] = "mult";
      spr_u2022_ = new sprvqz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "none";
      astring[1] = "always";
      spr_u00AE_ = new sprvqz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "pt";
      astring[1] = "img";
      spr_u203C_ = new sprvqz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "normal";
      astring[1] = "childStyle";
      spr_u2018_ = new sprvqz(astring);
   }

   public spragr() {
      this.spr_u00A9_ = new sprwvn();
      this.spr_u2122_ = sprryq.spr_u2031_;
      this.spr_u2031_ = sprmwq.spr_u2020_;
      this.spr_u2019_ = sprmbr.spr_u2018_;
      this.spr_u00B6_ = sprccr.spr_u2018_;
   }

   public void spr_u251F__u253A_/* $VF was: spr┟┺ */(sprhfr sprhfr, String s, String s1) throws DocumentReadException, IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr sprhfrx;
      sprhfr sprhfrxx = sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1);
      this.spr_u250A__u253A_/* $VF was: spr┊┺ */(sprhfrx, "cTn", s1);
      this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("tgtEl", s1));
      sprhfr ax = sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("attrNameLst", s1);
      this.spr_u00A9_.clear();
      if (ax != null) {
         Iterator iterator = ax.iterator();

         while (iterator.hasNext()) {
            sprhfr axx;
            if ((axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null && "attrName".equals(axx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_, axx.spr_u201D__u253B_/* $VF was: spr”┻ */());
            }
         }
      }

      this.spr_u2122_ = sprryq.spr_u2502__u253A_/* $VF was: spr│┺ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2022_, "additive", "", -1));
      this.spr_u2031_ = sprmwq.spr_u2546__u2539_/* $VF was: spr╆┹ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00AE_, "accumulate", "", -1));
      this.spr_u2019_ = sprmbr.spr_u322F__u20E0__u2539_/* $VF was: spr㈯⃠┹ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "xfrmType", "", -1));
      this.spr_u201C_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("from", "", null);
      this.spr_u2021_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("to", "", null);
      this.spr_u2020_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("by", "", null);
      this.spr_u201D_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("rctx", "", null);
      this.spr_u00B6_ = sprccr.spr_u2528__u2539_/* $VF was: spr┨┹ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2018_, "override", "", -1));
   }

   @Override
   public boolean spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq spralq) {
      return this.spr_u2026_.spr_u2526__u253A_/* $VF was: spr┦┺ */(spralq) && super.spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq);
   }

   public void spr_u252E__u2539_/* $VF was: spr┮┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
      this.spr_u2514__u2539_/* $VF was: spr└┹ */(sprhfrx, "cTn", s1);
      this.spr_u2026_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "tgtEl", s1);
      if (this.spr_u00A9_.size() > 0) {
         sprhfr sprhfrx__local96_17 = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("attrNameLst", s1);
         Iterator a;
         Iterator iterator1 = a = this.spr_u00A9_.iterator();

         while (iterator1.hasNext()) {
            String ax = (String)a.next();
            iterator1 = a;
            sprhfrx__local96_17.spr_u25A1__u253B_/* $VF was: spr□┻ */("attrName", s1).spr_u2517__u253B_/* $VF was: spr┗┻ */(ax);
         }
      }

      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2022_, "additive", "", this.spr_u2122_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u00AE_, "accumulate", "", this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u203C_, "xfrmType", "", this.spr_u2019_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfrx.spr_u25D1__u253A_/* $VF was: spr◑┺ */("from", "", this.spr_u201C_, "");
      sprhfrx.spr_u25D1__u253A_/* $VF was: spr◑┺ */("to", "", this.spr_u2021_, "");
      sprhfrx.spr_u25D1__u253A_/* $VF was: spr◑┺ */("by", "", this.spr_u2020_, "");
      sprhfrx.spr_u25D1__u253A_/* $VF was: spr◑┺ */("rctx", "", this.spr_u201D_, "");
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2018_, "override", "", this.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */(), -1);
   }
}
