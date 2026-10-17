package com.spire.presentation.drawing.timeline;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.Shape;
import com.spire.presentation.TriState;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprcdr;
import com.spire.presentation.packages.sprfdr;
import com.spire.presentation.packages.sprgwq;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprifr;
import com.spire.presentation.packages.sprler;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sproxq;
import com.spire.presentation.packages.sprpaia;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprskea;
import com.spire.presentation.packages.sprtfr;
import com.spire.presentation.packages.spruwga;
import com.spire.presentation.packages.sprvcr;
import com.spire.presentation.packages.sprvfr;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

public abstract class TimeNode {
   public sprifr spr_u233A_;
   public float spr_u222C_;
   public int spr_u2326_;
   public TriState spr_u2243_;
   public sproxq spr_u2327_;
   public long spr_u232B_;
   private static sprvqz spr_u2339_;
   private static sprvqz spr_u21A0_;
   public float spr_u233B_;
   private static sprvqz spr_u224C_;
   public sprvfr spr_u232D_;
   public float spr_u222E_;
   public sprler spr_u232C_;
   private static sprvqz spr_u224B_;
   public long spr_uFE34_;
   public float spr_u2042_;
   public sprgwq spr_u2030_;
   public TimeNodes spr_uFE3C_;
   private static sprvqz spr_u2023_;
   public float spr_u2013_;
   public boolean spr_uFEFF__u2014_;
   public float spr_u00AC_;
   public sprtfr spr_uFE3B_;
   public TimeNodes spr_u203B_;
   public long spr_u00A7_;
   public float spr_u2046_;
   public sprfdr spr_u2122_;
   public sprvcr spr_u2021_;
   public boolean spr_u2022_;
   private static sprvqz spr_u00AE_;
   private static String[] spr_u00A9_;
   public sprvfr spr_u2019_ = new sprvfr();
   public String spr_u00B6_;
   public sprcdr spr_u201C_;
   public String spr_u2018_;
   private static sprvqz spr_u2020_;
   public long spr_u2026_;
   public TriState spr_u203C_;
   public TimeNodes spr_u201D_;
   public TriState spr_u2031_;

   public void spr_u250A__u253A_/* $VF was: spr┊┺ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, DocumentReadException, InstantiationException, InvocationTargetException {
      String s2 = "http://schemas.openxmlformats.org/presentationml/2006/main";
      sprhfr sprhfrx;
      sprhfr sprhfrxx = sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1);
      this.spr_u2019_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfrx, "stCondLst", s2);
      this.spr_u232D_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfrx, "endCondLst", s2);
      this.spr_u2122_ = sprfdr.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfrx, "endSync", s2);
      this.spr_u2019__u253A_/* $VF was: spr’┺ */(sprhfrx);
      this.spr_u203B_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfrx, "childTnLst", s2);
      this.spr_u201D_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfrx, "subTnLst", s2);
      this.spr_u232B_ = sprhfrx.spr_u252D__u253B_/* $VF was: spr┭┻ */("id", "", -1L);
      this.spr_u2026_ = sprhfrx.spr_u252D__u253B_/* $VF was: spr┭┻ */("presetID", "", -2147483649L) - -2147483648L;
      this.spr_u2327_ = sproxq.spr_u257A__u2539_/* $VF was: spr╺┹ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2023_, "presetClass", "", -1));
      this.spr_u00A7_ = sprhfrx.spr_u252D__u253B_/* $VF was: spr┭┻ */("presetSubtype", "", -2147483649L) - -2147483648L;
      this.spr_u222C_ = spr_u2446__u2539_/* $VF was: spr⑆┹ */(sprhfrx, "dur", "", Float.NaN);
      this.spr_u2046_ = spr_u2446__u2539_/* $VF was: spr⑆┹ */(sprhfrx, "repeatCount", "", 1.0F);
      this.spr_u233B_ = spr_u2446__u2539_/* $VF was: spr⑆┹ */(sprhfrx, "repeatDur", "", Float.NaN);
      this.spr_u222E_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("spd", "", 100.0F) / 100.0F;
      this.spr_u2013_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("accel", "", 0.0F) / 100.0F;
      this.spr_u2042_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("decel", "", 0.0F) / 100.0F;
      this.spr_uFEFF__u2014_ = sprhfrx.spr_u00AE__u253C_/* $VF was: spr®┼ */("autoRev", "", false);
      this.spr_u2030_ = sprgwq.spr_u252F__u253A_/* $VF was: spr┯┺ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u224C_, "restart", "", -1));
      this.spr_u232C_ = sprler.spr_u251D__u2539_/* $VF was: spr┝┹ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2339_, "fill", "", -1));
      this.spr_u2021_ = sprvcr.spr_u2504__u2539_/* $VF was: spr┄┹ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00AE_, "syncBehavior", "", -1));
      this.spr_u00B6_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("tmFilter", "", null);
      this.spr_u2018_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("evtFilter", "", null);
      this.spr_u203C_ = sprhfrx.spr_u251D__u253B_/* $VF was: spr┝┻ */("display", "");
      this.spr_u233A_ = sprifr.spr_u25CD__u2539_/* $VF was: spr◍┹ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u21A0_, "masterRel", "", -1));
      this.spr_u2326_ = sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("bldLvl", "", -1);
      this.spr_uFE34_ = sprhfrx.spr_u252D__u253B_/* $VF was: spr┭┻ */("grpId", "", -1L);
      this.spr_u2243_ = sprhfrx.spr_u251D__u253B_/* $VF was: spr┝┻ */("afterEffect", "");
      this.spr_uFE3B_ = sprtfr.spr_u2534__u253A_/* $VF was: spr┴┺ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u224B_, "nodeType", "", -1));
      this.spr_u2031_ = sprhfrxx.spr_u251D__u253B_/* $VF was: spr┝┻ */("nodePh", "");
   }

   public abstract void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException;

   public static float spr_u2446__u2539_/* $VF was: spr⑆┹ */(sprhfr sprhfr, String s, String s1, float f) {
      if (!sprhfr.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         return f;
      } else {
         String a;
         if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(a = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1))) {
            return f;
         } else {
            return "indefinite".equals(a) ? Float.POSITIVE_INFINITY : (float)spruwga.spr_u25A9__u06E9__uFEFF__u2014_/* $VF was: spr▩۩﻿— */(a) / 1000.0F;
         }
      }
   }

   static {
      String[] astring7 = new String[2];
      boolean flag = true;
      astring7[0] = "tmAbs";
      astring7[1] = "tmPct";
      spr_u00A9_ = astring7;
      String[] astring = new String[3];
      boolean flag1 = true;
      astring[0] = "el";
      astring[1] = "wd";
      astring[2] = "lt";
      spr_u2020_ = new sprvqz(astring);
      String[] astring1 = new String[6];
      flag1 = true;
      astring1[0] = "entr";
      astring1[1] = "exit";
      astring1[2] = "emph";
      astring1[3] = "path";
      astring1[4] = "verb";
      astring1[5] = "mediacall";
      spr_u2023_ = new sprvqz(astring1);
      String[] astring2 = new String[3];
      flag1 = true;
      astring2[0] = "always";
      astring2[1] = "whenNotActive";
      astring2[2] = "never";
      spr_u224C_ = new sprvqz(astring2);
      String[] astring3 = new String[4];
      flag1 = true;
      astring3[0] = "remove";
      astring3[1] = "freeze";
      astring3[2] = "hold";
      astring3[3] = "transition";
      spr_u2339_ = new sprvqz(astring3);
      String[] astring4 = new String[2];
      flag1 = true;
      astring4[0] = "canSlip";
      astring4[1] = "locked";
      spr_u00AE_ = new sprvqz(astring4);
      String[] astring5 = new String[3];
      flag1 = true;
      astring5[0] = "sameClick";
      astring5[1] = "lastClick";
      astring5[2] = "nextClick";
      spr_u21A0_ = new sprvqz(astring5);
      String[] astring6 = new String[9];
      flag1 = true;
      astring6[0] = "clickEffect";
      astring6[1] = "withEffect";
      astring6[2] = "afterEffect";
      astring6[3] = "mainSeq";
      astring6[4] = "interactiveSeq";
      astring6[5] = "clickPar";
      astring6[6] = "withGroup";
      astring6[7] = "afterGroup";
      astring6[8] = "tmRoot";
      spr_u224B_ = new sprvqz(astring6);
   }

   public TimeNodes getChildNodes() {
      return this.spr_u203B_;
   }

   public void spr_u2019__u253A_/* $VF was: spr’┺ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("iterate", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) == null) {
         this.spr_u00AC_ = Float.NaN;
         this.spr_u201C_ = sprcdr.spr_u2031_;
         this.spr_u2022_ = false;
      } else {
         sprhfr sprhfrxx = sprhfrx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u00A9_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         TimeNode timenode1;
         if ("tmAbs".equals(sprhfrxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            timenode1 = this;
            this.spr_u00AC_ = spr_u2446__u2539_/* $VF was: spr⑆┹ */(sprhfrxx, "val", "", Float.NaN);
         } else {
            timenode1 = this;
            this.spr_u00AC_ = -sprhfrxx.spr_u2511__u253B_/* $VF was: spr┑┻ */("val", "", Float.NaN);
         }

         timenode1.spr_u201C_ = sprcdr.spr_u2594__u2539_/* $VF was: spr▔┹ */(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2020_, "type", "", sprcdr.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()));
         this.spr_u2022_ = sprhfrx.spr_u00AE__u253C_/* $VF was: spr®┼ */("backwards", "", false);
      }
   }

   public TimeNode() {
      this.spr_u232D_ = new sprvfr();
      this.spr_u2122_ = null;
      this.spr_u201C_ = sprcdr.spr_u2031_;
      this.spr_u2022_ = false;
      this.spr_u232B_ = -1L;
      this.spr_u2026_ = -1L;
      this.spr_u2327_ = sproxq.spr_u2020_;
      this.spr_u00A7_ = -1L;
      this.spr_u222C_ = Float.NaN;
      this.spr_u2046_ = 1.0F;
      this.spr_u233B_ = Float.NaN;
      this.spr_u222E_ = Float.NaN;
      this.spr_u2013_ = Float.NaN;
      this.spr_u2042_ = Float.NaN;
      this.spr_uFEFF__u2014_ = false;
      this.spr_u2030_ = sprgwq.spr_u2020_;
      this.spr_u232C_ = sprler.spr_u201D_;
      this.spr_u2021_ = sprvcr.spr_u201D_;
      this.spr_u00B6_ = null;
      this.spr_u2018_ = null;
      this.spr_u203C_ = TriState.NULL;
      this.spr_u233A_ = sprifr.spr_u2026_;
      this.spr_u2326_ = -1;
      this.spr_uFE34_ = -1L;
      this.spr_u2243_ = TriState.NULL;
      this.spr_uFE3B_ = sprtfr.spr_u2018_;
      this.spr_u2031_ = TriState.NULL;
      this.spr_uFE3C_ = null;
      this.spr_u203B_ = new TimeNodes(this);
      this.spr_u201D_ = new TimeNodes(this);
   }

   public void spr_u2514__u2539_/* $VF was: spr└┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s2 = "http://schemas.openxmlformats.org/presentationml/2006/main";
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
      this.spr_u2019_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "stCondLst", s2);
      this.spr_u232D_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "endCondLst", s2);
      if (this.spr_u2122_ != null) {
         this.spr_u2122_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "endSync", s2);
      }

      this.spr_u251B__u253A_/* $VF was: spr┛┺ */(sprhfrx);
      this.spr_u203B_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "childTnLst", s2);
      this.spr_u201D_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "subTnLst", s2);
      sprhfrx.spr_u2512__u253B_/* $VF was: spr┒┻ */("id", "", this.spr_u232B_, -1L);
      sprhfrx.spr_u2512__u253B_/* $VF was: spr┒┻ */("presetID", "", this.spr_u2026_ + -2147483648L, -2147483649L);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2023_, "presetClass", "", this.spr_u2327_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfrx.spr_u2512__u253B_/* $VF was: spr┒┻ */("presetSubtype", "", this.spr_u00A7_ + -2147483648L, -2147483649L);
      if (!sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u001ekEi").equals(sprhfr.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         spr_u250B__u2539_/* $VF was: spr┋┹ */(sprhfrx, "dur", "", this.spr_u222C_, Float.NaN);
      }

      spr_u250B__u2539_/* $VF was: spr┋┹ */(sprhfrx, "repeatCount", "", this.spr_u2046_, 1.0F);
      spr_u250B__u2539_/* $VF was: spr┋┹ */(sprhfrx, "repeatDur", "", this.spr_u233B_, Float.NaN);
      sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("spd", "", this.spr_u222E_ * 100.0F, 100.0F);
      sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("accel", "", this.spr_u2013_ * 100.0F, 0.0F);
      sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("decel", "", this.spr_u2042_ * 100.0F, 0.0F);
      sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("autoRev", "", this.spr_uFEFF__u2014_, false);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u224C_, "restart", "", this.spr_u2030_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2339_, "fill", "", this.spr_u232C_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u00AE_, "syncBehavior", "", this.spr_u2021_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfrx.spr_u25D1__u253A_/* $VF was: spr◑┺ */("tmFilter", "", this.spr_u00B6_, "");
      sprhfrx.spr_u25D1__u253A_/* $VF was: spr◑┺ */("evtFilter", "", this.spr_u2018_, "");
      sprhfrx.spr_u3004__u253B_/* $VF was: spr〄┻ */("display", "", this.spr_u203C_);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u21A0_, "masterRel", "", this.spr_u233A_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfrx.spr_u2593__u253A_/* $VF was: spr▓┺ */("bldLvl", "", this.spr_u2326_, -1);
      sprhfrx.spr_u2512__u253B_/* $VF was: spr┒┻ */("grpId", "", this.spr_uFE34_, -1L);
      sprhfrx.spr_u3004__u253B_/* $VF was: spr〄┻ */("afterEffect", "", this.spr_u2243_);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u224B_, "nodeType", "", this.spr_uFE3B_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfrx.spr_u3004__u253B_/* $VF was: spr〄┻ */("nodePh", "", this.spr_u2031_);
   }

   public static TimeNode[] spr_u2153__u2539_/* $VF was: spr⅓┹ */(TimeNodes timenodes, Shape shape) {
      ArrayList a = new ArrayList();
      spr_u2501__u253A_/* $VF was: spr━┺ */(a, timenodes, Long.toString(shape.spr_u2120__u253E_/* $VF was: spr℠┾ */()));
      return (TimeNode[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(a, TimeNode.class);
   }

   public abstract void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException;

   public void spr_u2042__u253A_/* $VF was: spr⁂┺ */(spralq spralq) {
      this.spr_u203B_.spr_u2042__u253A_/* $VF was: spr⁂┺ */(spralq);
      this.spr_u201D_.spr_u2042__u253A_/* $VF was: spr⁂┺ */(spralq);
   }

   public boolean spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq spralq) {
      return this.spr_u2019_.spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq)
         && this.spr_u232D_.spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq)
         && (this.spr_u2122_ == null || this.spr_u2122_.spr_u201D_.spr_u2526__u253A_/* $VF was: spr┦┺ */(spralq));
   }

   public static void spr_u250B__u2539_/* $VF was: spr┋┹ */(sprhfr sprhfr, String s, String s1, float f, float f1) {
      if (spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(f, f1)) {
         sprhfr.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else if (sprpaia.spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f)) {
         sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, "indefinite");
      } else {
         sprhfr.spr_u257C__u253A_/* $VF was: spr╼┺ */(s, s1, (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 1000.0F));
      }
   }

   public TimeNodes getSubNodes() {
      return this.spr_u201D_;
   }

   public void spr_u251B__u253A_/* $VF was: spr┛┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (!Float.isNaN(this.spr_u00AC_) || this.spr_u201C_ != sprcdr.spr_u2031_ || this.spr_u2022_) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("iterate", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         sprhfr sprhfrx__local314_17 = sprhfrx;
         if (this.spr_u00AC_ <= 0.0F) {
            sprhfrx__local314_17.spr_u25A1__u253B_/* $VF was: spr□┻ */("tmPct", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u258D__u253A_/* $VF was: spr▍┺ */("val", "", -this.spr_u00AC_);
         } else {
            spr_u250B__u2539_/* $VF was: spr┋┹ */(sprhfrx__local314_17.spr_u25A1__u253B_/* $VF was: spr□┻ */("tmAbs", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()), "val", "", this.spr_u00AC_, Float.NaN);
         }

         sprhfrx__local314_17.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2020_, "type", "", this.spr_u201C_.spr_u2540_/* $VF was: spr╀ */(), sprcdr.spr_u2031_.spr_u2540_/* $VF was: spr╀ */());
         sprhfrx__local314_17.spr_u258B__u253A_/* $VF was: spr▋┺ */("backwards", "", this.spr_u2022_, false);
      }
   }

   private static void spr_u2501__u253A_(java.util.ArrayList arg0, com.spire.presentation.drawing.timeline.TimeNodes arg1, java.lang.String arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).getCount();
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            com.spire.presentation.drawing.timeline.TimeNode recoveredValue5 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
            boolean recoveredValue6 = (recoveredValue5 instanceof com.spire.presentation.packages.spragr);
            if ((recoveredValue6 ? 1 : 0) == 0) {
               com.spire.presentation.drawing.timeline.TimeNode recoveredValue7 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
               boolean recoveredValue8 = (recoveredValue7 instanceof com.spire.presentation.drawing.timeline.TimeNodeMedia);
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  com.spire.presentation.drawing.timeline.TimeNode recoveredValue9 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                  com.spire.presentation.drawing.timeline.TimeNodes recoveredValue10 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue9)).getChildNodes();
                  com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue10), (java.lang.String)(arg2));
                  com.spire.presentation.drawing.timeline.TimeNode recoveredValue11 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                  int recoveredValue12 = recoveredValue1 + (1);
                  com.spire.presentation.drawing.timeline.TimeNodes recoveredValue13 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).getSubNodes();
                  com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue13), (java.lang.String)(arg2));
                  int recoveredValue14 = (int)(recoveredValue12);
                  int recoveredValue15 = (int)(recoveredValue12);
                  recoveredValue1 = recoveredValue14;
                  recoveredValue2 = recoveredValue15;
                  continue looprecoveredValue3;
               } else {
                  com.spire.presentation.drawing.timeline.TimeNode recoveredValue16 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                  com.spire.presentation.drawing.timeline.TimeNodeMedia recoveredValue17 = (com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue16);
                  com.spire.presentation.drawing.timeline.TimeNodeMedia recoveredValue18 = recoveredValue17;
                  com.spire.presentation.packages.sprcyq recoveredValue19 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue17)).spr_u2020_;
                  if (recoveredValue19 == null) {
                     com.spire.presentation.drawing.timeline.TimeNode recoveredValue20 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                     com.spire.presentation.drawing.timeline.TimeNodes recoveredValue21 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue20)).getChildNodes();
                     com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue21), (java.lang.String)(arg2));
                     com.spire.presentation.drawing.timeline.TimeNode recoveredValue22 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                     int recoveredValue23 = recoveredValue1 + (1);
                     com.spire.presentation.drawing.timeline.TimeNodes recoveredValue24 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue22)).getSubNodes();
                     com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue24), (java.lang.String)(arg2));
                     int recoveredValue25 = (int)(recoveredValue23);
                     int recoveredValue26 = (int)(recoveredValue23);
                     recoveredValue1 = recoveredValue25;
                     recoveredValue2 = recoveredValue26;
                     continue looprecoveredValue3;
                  } else {
                     com.spire.presentation.packages.sprcyq recoveredValue27 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue18)).spr_u2020_;
                     com.spire.presentation.packages.sprbfr recoveredValue28 = ((com.spire.presentation.packages.sprcyq)(recoveredValue27)).spr_u2019_;
                     com.spire.presentation.packages.sprbfr recoveredValue29 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
                     if (((java.lang.Object)(recoveredValue28)) != ((java.lang.Object)(recoveredValue29))) {
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue30 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue31 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue30)).getChildNodes();
                        com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue31), (java.lang.String)(arg2));
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue32 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                        int recoveredValue33 = recoveredValue1 + (1);
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue34 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue32)).getSubNodes();
                        com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue34), (java.lang.String)(arg2));
                        int recoveredValue35 = (int)(recoveredValue33);
                        int recoveredValue36 = (int)(recoveredValue33);
                        recoveredValue1 = recoveredValue35;
                        recoveredValue2 = recoveredValue36;
                        continue looprecoveredValue3;
                     } else {
                        com.spire.presentation.packages.sprcyq recoveredValue37 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue18)).spr_u2020_;
                        java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprcyq)(recoveredValue37)).spr_u2013_;
                        boolean recoveredValue39 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue38), (java.lang.String)(arg2));
                        if ((recoveredValue39 ? 1 : 0) == 0) {
                           com.spire.presentation.drawing.timeline.TimeNode recoveredValue40 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                           com.spire.presentation.drawing.timeline.TimeNodes recoveredValue41 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue40)).getChildNodes();
                           com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue41), (java.lang.String)(arg2));
                           com.spire.presentation.drawing.timeline.TimeNode recoveredValue42 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                           int recoveredValue43 = recoveredValue1 + (1);
                           com.spire.presentation.drawing.timeline.TimeNodes recoveredValue44 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue42)).getSubNodes();
                           com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue44), (java.lang.String)(arg2));
                           int recoveredValue45 = (int)(recoveredValue43);
                           int recoveredValue46 = (int)(recoveredValue43);
                           recoveredValue1 = recoveredValue45;
                           recoveredValue2 = recoveredValue46;
                           continue looprecoveredValue3;
                        } else {
                           com.spire.presentation.drawing.timeline.TimeNode recoveredValue47 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                           int recoveredValue48 = com.spire.presentation.packages.sprovja.spr_u25D0__u2444__uFEFF__u2014_((java.util.ArrayList)(arg0), (java.lang.Object)(recoveredValue47));
                           com.spire.presentation.drawing.timeline.TimeNode recoveredValue49 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                           com.spire.presentation.drawing.timeline.TimeNodes recoveredValue50 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue49)).getChildNodes();
                           com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue50), (java.lang.String)(arg2));
                           com.spire.presentation.drawing.timeline.TimeNode recoveredValue51 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                           int recoveredValue52 = recoveredValue1 + (1);
                           com.spire.presentation.drawing.timeline.TimeNodes recoveredValue53 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue51)).getSubNodes();
                           com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue53), (java.lang.String)(arg2));
                           int recoveredValue54 = (int)(recoveredValue52);
                           int recoveredValue55 = (int)(recoveredValue52);
                           recoveredValue1 = recoveredValue54;
                           recoveredValue2 = recoveredValue55;
                           continue looprecoveredValue3;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.drawing.timeline.TimeNode recoveredValue56 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
               com.spire.presentation.packages.spragr recoveredValue57 = (com.spire.presentation.packages.spragr)(recoveredValue56);
               com.spire.presentation.packages.spragr recoveredValue58 = recoveredValue57;
               com.spire.presentation.packages.sprcyq recoveredValue59 = ((com.spire.presentation.packages.spragr)(recoveredValue57)).spr_u2026_;
               if (recoveredValue59 == null) {
                  com.spire.presentation.drawing.timeline.TimeNode recoveredValue60 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                  com.spire.presentation.drawing.timeline.TimeNodes recoveredValue61 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue60)).getChildNodes();
                  com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue61), (java.lang.String)(arg2));
                  com.spire.presentation.drawing.timeline.TimeNode recoveredValue62 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                  int recoveredValue63 = recoveredValue1 + (1);
                  com.spire.presentation.drawing.timeline.TimeNodes recoveredValue64 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue62)).getSubNodes();
                  com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue64), (java.lang.String)(arg2));
                  int recoveredValue65 = (int)(recoveredValue63);
                  int recoveredValue66 = (int)(recoveredValue63);
                  recoveredValue1 = recoveredValue65;
                  recoveredValue2 = recoveredValue66;
                  continue looprecoveredValue3;
               } else {
                  com.spire.presentation.packages.sprcyq recoveredValue67 = ((com.spire.presentation.packages.spragr)(recoveredValue58)).spr_u2026_;
                  com.spire.presentation.packages.sprbfr recoveredValue68 = ((com.spire.presentation.packages.sprcyq)(recoveredValue67)).spr_u2019_;
                  com.spire.presentation.packages.sprbfr recoveredValue69 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
                  if (((java.lang.Object)(recoveredValue68)) != ((java.lang.Object)(recoveredValue69))) {
                     com.spire.presentation.drawing.timeline.TimeNode recoveredValue70 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                     com.spire.presentation.drawing.timeline.TimeNodes recoveredValue71 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue70)).getChildNodes();
                     com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue71), (java.lang.String)(arg2));
                     com.spire.presentation.drawing.timeline.TimeNode recoveredValue72 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                     int recoveredValue73 = recoveredValue1 + (1);
                     com.spire.presentation.drawing.timeline.TimeNodes recoveredValue74 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue72)).getSubNodes();
                     com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue74), (java.lang.String)(arg2));
                     int recoveredValue75 = (int)(recoveredValue73);
                     int recoveredValue76 = (int)(recoveredValue73);
                     recoveredValue1 = recoveredValue75;
                     recoveredValue2 = recoveredValue76;
                     continue looprecoveredValue3;
                  } else {
                     com.spire.presentation.packages.sprcyq recoveredValue77 = ((com.spire.presentation.packages.spragr)(recoveredValue58)).spr_u2026_;
                     java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprcyq)(recoveredValue77)).spr_u2013_;
                     boolean recoveredValue79 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue78), (java.lang.String)(arg2));
                     if ((recoveredValue79 ? 1 : 0) == 0) {
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue80 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue81 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue80)).getChildNodes();
                        com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue81), (java.lang.String)(arg2));
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue82 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                        int recoveredValue83 = recoveredValue1 + (1);
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue84 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue82)).getSubNodes();
                        com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue84), (java.lang.String)(arg2));
                        int recoveredValue85 = (int)(recoveredValue83);
                        int recoveredValue86 = (int)(recoveredValue83);
                        recoveredValue1 = recoveredValue85;
                        recoveredValue2 = recoveredValue86;
                        continue looprecoveredValue3;
                     } else {
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue87 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                        int recoveredValue88 = com.spire.presentation.packages.sprovja.spr_u25D0__u2444__uFEFF__u2014_((java.util.ArrayList)(arg0), (java.lang.Object)(recoveredValue87));
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue89 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue90 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue89)).getChildNodes();
                        com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue90), (java.lang.String)(arg2));
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue91 = ((com.spire.presentation.drawing.timeline.TimeNodes)(arg1)).get((int)(recoveredValue1));
                        int recoveredValue92 = recoveredValue1 + (1);
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue93 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue91)).getSubNodes();
                        com.spire.presentation.drawing.timeline.TimeNode.spr_u2501__u253A_((java.util.ArrayList)(arg0), (com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue93), (java.lang.String)(arg2));
                        int recoveredValue94 = (int)(recoveredValue92);
                        int recoveredValue95 = (int)(recoveredValue92);
                        recoveredValue1 = recoveredValue94;
                        recoveredValue2 = recoveredValue95;
                        continue looprecoveredValue3;
                     }
                  }
               }
            }
         }
      }
   }
}
