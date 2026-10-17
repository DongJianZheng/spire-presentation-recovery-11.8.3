package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprdtz;
import com.spire.presentation.packages.sprfqja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprfvja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprica;
import com.spire.presentation.packages.sprmgba;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprybba;
import java.lang.reflect.InvocationTargetException;

public class GlowEffect implements sprica {
   public ColorFormat spr_u203C_ = new ColorFormat(null, SchemeColor.ACCENT_1);
   public ActiveSlide spr_u201D_;
   public double spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("rad", "", 0.0);
      this.spr_u203C_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr, true);
   }

   public void spr_u2018__u253A_(com.spire.presentation.packages.sprdtz arg0, com.spire.presentation.packages.sprdrja arg1, com.spire.presentation.packages.sprybba arg2, com.spire.presentation.packages.sprmgba arg3, com.spire.presentation.packages.sprgeja arg4) throws java.lang.Exception {
      if (arg3 == null) {
         return;
      } else {
         int recoveredValue0 = 0;
         com.spire.presentation.packages.sprvkja recoveredValue20 = new com.spire.presentation.packages.sprvkja((int)(((int)(((((double)((((((com.spire.presentation.packages.sprgeja)(arg4)).spr_u222B__u00AC_()) + ((float)(((2 * recoveredValue0)))))))) + ((4.0D * (((com.spire.presentation.drawing.GlowEffect)(this)).getRadius())))))))), (int)(((int)(((((double)((((((com.spire.presentation.packages.sprgeja)(arg4)).spr_u2525__uFEFF__u2014_()) + ((float)(((2 * recoveredValue0)))))))) + ((4.0D * (((com.spire.presentation.drawing.GlowEffect)(this)).getRadius())))))))));
         com.spire.presentation.packages.sprvkja recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprfrja recoveredValue22 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue20));
         com.spire.presentation.packages.sprfrja recoveredValue23 = recoveredValue22;
         com.spire.presentation.packages.sprfqja recoveredValue25 = new com.spire.presentation.packages.sprfqja();
         com.spire.presentation.packages.sprfqja recoveredValue26 = recoveredValue25;
         float recoveredValue27 = ((com.spire.presentation.packages.sprgeja)(arg4)).spr_u2546__uFEFF__u2014_();
         float recoveredValue28 = (float)(recoveredValue0);
         float recoveredValue29 = (recoveredValue27 - recoveredValue28);
         double recoveredValue30 = (double)(recoveredValue29);
         double recoveredValue31 = ((com.spire.presentation.drawing.GlowEffect)(this)).getRadius();
         double recoveredValue32 = (2.0D * recoveredValue31);
         double recoveredValue33 = (recoveredValue30 - recoveredValue32);
         double recoveredValue34 = -(recoveredValue33);
         float recoveredValue35 = (float)(recoveredValue34);
         float recoveredValue36 = ((com.spire.presentation.packages.sprgeja)(arg4)).spr_u3181_();
         float recoveredValue37 = (float)(recoveredValue0);
         float recoveredValue38 = (recoveredValue36 - recoveredValue37);
         double recoveredValue39 = (double)(recoveredValue38);
         double recoveredValue40 = ((com.spire.presentation.drawing.GlowEffect)(this)).getRadius();
         double recoveredValue41 = (2.0D * recoveredValue40);
         double recoveredValue42 = (recoveredValue39 - recoveredValue41);
         double recoveredValue43 = -(recoveredValue42);
         float recoveredValue44 = (float)(recoveredValue43);
         ((com.spire.presentation.packages.sprfqja)(recoveredValue26)).spr_u252F__u00A9_((float)(recoveredValue35), (float)(recoveredValue44));
         ((com.spire.presentation.packages.sprdrja)(arg1)).spr_u00AE__u2154_((com.spire.presentation.packages.sprfqja)(recoveredValue26));
         com.spire.presentation.packages.sprfvja recoveredValue45 = ((com.spire.presentation.packages.sprmgba)(arg3)).spr_u2528__u322D__u20DF_();
         com.spire.presentation.packages.sprfvja recoveredValue46 = recoveredValue45;
         com.spire.presentation.drawing.ColorFormat recoveredValue47 = ((com.spire.presentation.drawing.GlowEffect)(this)).spr_u203C_;
         com.spire.presentation.packages.sprmqja recoveredValue48 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue47)).spr_u2121__u2539_();
         ((com.spire.presentation.packages.sprfvja)(recoveredValue46)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue48));
         float recoveredValue49 = ((com.spire.presentation.packages.sprfvja)(recoveredValue46)).spr_u222B__u00AC_();
         float recoveredValue50 = recoveredValue49;
         double recoveredValue51 = ((com.spire.presentation.drawing.GlowEffect)(this)).spr_u2031_;
         float recoveredValue52 = (float)(recoveredValue51);
         ((com.spire.presentation.packages.sprfvja)(recoveredValue46)).spr_u2339__u00AC_((float)(recoveredValue52));
         float recoveredValue53 = ((com.spire.presentation.packages.sprfvja)(recoveredValue46)).spr_u222B__u00AC_();
         float recoveredValue54 = (recoveredValue50 / recoveredValue53);
         float recoveredValue55 = recoveredValue54;
         float[] recoveredValue56 = ((com.spire.presentation.packages.sprfvja)(recoveredValue46)).spr_u2500__u250F_();
         float[] recoveredValue57 = recoveredValue56;
         int recoveredValue58 = recoveredValue56.length;
         if (recoveredValue58 <= 0) {
            ((com.spire.presentation.packages.sprfrja)(recoveredValue23)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue46), (com.spire.presentation.packages.sprdrja)(arg1));
            float[] recoveredValue59 = this.spr_u2122__u2539_();
            com.spire.presentation.packages.sprvkja recoveredValue60 = this.spr_u322E__u20DE__u2539_((float[])(recoveredValue59), (com.spire.presentation.packages.sprvkja)(recoveredValue21));
            com.spire.presentation.packages.sprvkja recoveredValue61 = recoveredValue60;
            float recoveredValue62 = ((com.spire.presentation.packages.sprgeja)(arg4)).spr_u2546__uFEFF__u2014_();
            float recoveredValue63 = (float)(recoveredValue0);
            float recoveredValue64 = (recoveredValue62 - recoveredValue63);
            double recoveredValue65 = (double)(recoveredValue64);
            double recoveredValue66 = ((com.spire.presentation.drawing.GlowEffect)(this)).getRadius();
            double recoveredValue67 = (2.0D * recoveredValue66);
            double recoveredValue68 = (recoveredValue65 - recoveredValue67);
            int recoveredValue69 = (int)(recoveredValue68);
            float recoveredValue70 = ((com.spire.presentation.packages.sprgeja)(arg4)).spr_u3181_();
            float recoveredValue71 = (float)(recoveredValue0);
            float recoveredValue72 = (recoveredValue70 - recoveredValue71);
            double recoveredValue73 = (double)(recoveredValue72);
            double recoveredValue74 = ((com.spire.presentation.drawing.GlowEffect)(this)).getRadius();
            double recoveredValue75 = (2.0D * recoveredValue74);
            double recoveredValue76 = (recoveredValue73 - recoveredValue75);
            int recoveredValue77 = (int)(recoveredValue76);
            ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue61), (int)(recoveredValue69), (int)(recoveredValue77));
            return;
         } else {
            int recoveredValue78 = 0;
            int recoveredValue79 = (int)(recoveredValue78);
            int recoveredValue80 = (int)(0);
            looprecoveredValue81: while (true) {
               int recoveredValue82 = recoveredValue57.length;
               if (recoveredValue80 >= recoveredValue82) {
                  float recoveredValue83 = ((com.spire.presentation.packages.sprfvja)(recoveredValue46)).spr_u2328__u250F_();
                  float recoveredValue84 = (recoveredValue83 * recoveredValue55);
                  ((com.spire.presentation.packages.sprfvja)(recoveredValue46)).spr_u252D__u2527_((float)(recoveredValue84));
                  ((com.spire.presentation.packages.sprfvja)(recoveredValue46)).spr_u232D__u2520_((float[])(recoveredValue57));
                  ((com.spire.presentation.packages.sprfrja)(recoveredValue23)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue46), (com.spire.presentation.packages.sprdrja)(arg1));
                  float[] recoveredValue85 = this.spr_u2122__u2539_();
                  com.spire.presentation.packages.sprvkja recoveredValue86 = this.spr_u322E__u20DE__u2539_((float[])(recoveredValue85), (com.spire.presentation.packages.sprvkja)(recoveredValue21));
                  com.spire.presentation.packages.sprvkja recoveredValue87 = recoveredValue86;
                  float recoveredValue88 = ((com.spire.presentation.packages.sprgeja)(arg4)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue89 = (float)(recoveredValue0);
                  float recoveredValue90 = (recoveredValue88 - recoveredValue89);
                  double recoveredValue91 = (double)(recoveredValue90);
                  double recoveredValue92 = ((com.spire.presentation.drawing.GlowEffect)(this)).getRadius();
                  double recoveredValue93 = (2.0D * recoveredValue92);
                  double recoveredValue94 = (recoveredValue91 - recoveredValue93);
                  int recoveredValue95 = (int)(recoveredValue94);
                  float recoveredValue96 = ((com.spire.presentation.packages.sprgeja)(arg4)).spr_u3181_();
                  float recoveredValue97 = (float)(recoveredValue0);
                  float recoveredValue98 = (recoveredValue96 - recoveredValue97);
                  double recoveredValue99 = (double)(recoveredValue98);
                  double recoveredValue100 = ((com.spire.presentation.drawing.GlowEffect)(this)).getRadius();
                  double recoveredValue101 = (2.0D * recoveredValue100);
                  double recoveredValue102 = (recoveredValue99 - recoveredValue101);
                  int recoveredValue103 = (int)(recoveredValue102);
                  ((com.spire.presentation.packages.sprdtz)(arg0)).spr_u2541__u25A0_((com.spire.presentation.packages.sprvkja)(recoveredValue87), (int)(recoveredValue95), (int)(recoveredValue103));
                  return;
               } else {
                  float recoveredValue104 = recoveredValue57[recoveredValue79];
                  float recoveredValue105 = (recoveredValue104 + 0.5F);
                  float recoveredValue106 = (recoveredValue105 * recoveredValue55);
                  int recoveredValue107 = recoveredValue79 + (1);
                  recoveredValue57[recoveredValue79] = recoveredValue106;
                  int recoveredValue108 = (int)(recoveredValue107);
                  int recoveredValue109 = (int)(recoveredValue107);
                  recoveredValue79 = recoveredValue108;
                  recoveredValue80 = recoveredValue109;
                  continue looprecoveredValue81;
               }
            }
         }
      }
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new GlowNode(this.spr_u2031_, this.spr_u203C_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr));
   }

   public void setRadius(double d0) {
      this.spr_u2031_ = d0;
   }

   public void spr_u250F__u253A_/* $VF was: spr┏┺ */(ActiveSlide activeslide) {
      this.spr_u201D_ = activeslide;
   }

   public GlowEffect(sprhfr sprhfr) throws Exception {
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public ColorFormat getColorFormat() {
      return this.spr_u203C_;
   }

   public ActiveSlide spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u201D_;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("rad", "", this.spr_u2031_, 0.0);
      this.spr_u203C_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr, null, false);
   }

   public double getRadius() {
      return this.spr_u2031_;
   }

   public GlowEffect() throws Exception {
   }

   private float[] spr_u2122__u2539_() {
      double recoveredValue0 = ((com.spire.presentation.drawing.GlowEffect)(this)).spr_u2031_;
      double recoveredValue1 = (6.283185307179586D * recoveredValue0);
      double recoveredValue2 = java.lang.Math.sqrt((double)(recoveredValue1));
      double recoveredValue3 = (1.0D / recoveredValue2);
      float recoveredValue4 = (float)(recoveredValue3);
      float recoveredValue5 = recoveredValue4;
      double recoveredValue6 = ((com.spire.presentation.drawing.GlowEffect)(this)).spr_u2031_;
      double recoveredValue7 = (2.0D * recoveredValue6);
      double recoveredValue8 = (recoveredValue7 + 1.0D);
      int recoveredValue9 = (int)(recoveredValue8);
      float[] recoveredValue10 = new float[recoveredValue9];
      float[] recoveredValue11 = recoveredValue10;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue12);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         double recoveredValue16 = (double)(recoveredValue14);
         double recoveredValue17 = ((com.spire.presentation.drawing.GlowEffect)(this)).spr_u2031_;
         double recoveredValue18 = (2.0D * recoveredValue17);
         double recoveredValue19 = (recoveredValue18 + 1.0D);
         int recoveredValue20 = (recoveredValue16 < recoveredValue19 ? -1 : recoveredValue16 == recoveredValue19 ? 0 : 1);
         if (recoveredValue20 >= 0) {
            return (float[])(recoveredValue11);
         } else {
            double recoveredValue21 = (double)(recoveredValue13);
            double recoveredValue22 = ((com.spire.presentation.drawing.GlowEffect)(this)).spr_u2031_;
            double recoveredValue23 = (recoveredValue21 - recoveredValue22);
            float recoveredValue24 = (float)(recoveredValue23);
            float recoveredValue25 = this.spr_u2517__u253A_((float)(recoveredValue5), (float)(recoveredValue24));
            int recoveredValue26 = recoveredValue13 + (1);
            recoveredValue11[recoveredValue13] = recoveredValue25;
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = (int)(recoveredValue26);
            recoveredValue13 = recoveredValue27;
            recoveredValue14 = recoveredValue28;
            continue looprecoveredValue15;
         }
      }
   }

   private float spr_u2517__u253A_(float arg0, float arg1) {
      double recoveredValue0 = (double)(arg0);
      float recoveredValue1 = -(arg1);
      float recoveredValue2 = (recoveredValue1 * arg1);
      double recoveredValue3 = (double)(recoveredValue2);
      double recoveredValue4 = ((com.spire.presentation.drawing.GlowEffect)(this)).spr_u2031_;
      double recoveredValue5 = (2.0D * recoveredValue4);
      double recoveredValue6 = (recoveredValue3 / recoveredValue5);
      double recoveredValue7 = java.lang.Math.exp((double)(recoveredValue6));
      double recoveredValue8 = (recoveredValue0 * recoveredValue7);
      float recoveredValue9 = (float)(recoveredValue8);
      return (float)(recoveredValue9);
   }

   private com.spire.presentation.packages.sprvkja spr_u322E__u20DE__u2539_(float[] arg0, com.spire.presentation.packages.sprvkja arg1) {
      com.spire.presentation.packages.sprpeja recoveredValue3 = new com.spire.presentation.packages.sprpeja((int)(0), (int)(0), (int)((((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2525__uFEFF__u2014_())));
      int recoveredValue4 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2582__u2517_();
      com.spire.presentation.packages.sprbnja recoveredValue5 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2515__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprpeja)(recoveredValue3), (int)(3), (int)(recoveredValue4));
      com.spire.presentation.packages.sprbnja recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprrgja recoveredValue7 = ((com.spire.presentation.packages.sprbnja)(recoveredValue5)).spr_u233A__u251C_();
      com.spire.presentation.packages.sprrgja recoveredValue8 = recoveredValue7;
      int recoveredValue9 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
      int recoveredValue10 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2525__uFEFF__u2014_();
      int recoveredValue11 = (recoveredValue9 * recoveredValue10);
      int recoveredValue12 = (recoveredValue11 * 4);
      int recoveredValue13 = recoveredValue12;
      byte[] recoveredValue14 = new byte[recoveredValue12];
      byte[] recoveredValue15 = recoveredValue14;
      byte[] recoveredValue16 = new byte[recoveredValue13];
      byte[] recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprtlia.spr_u2506__u222F__uFEFF__u2014_((com.spire.presentation.packages.sprrgja)(recoveredValue8), (byte[])(recoveredValue15), (int)(0), (int)(recoveredValue13));
      int recoveredValue18 = 0;
      int recoveredValue19 = (int)(recoveredValue18);
      int recoveredValue20 = (int)(0);
      looprecoveredValue21: while (true) {
         int recoveredValue22 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2525__uFEFF__u2014_();
         if (recoveredValue20 >= recoveredValue22) {
            byte[] recoveredValue23 = recoveredValue17;
            byte[] recoveredValue24 = new byte[recoveredValue13];
            byte[] recoveredValue25 = recoveredValue24;
            int recoveredValue26 = 0;
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = (int)(0);
            looprecoveredValue29: while (true) {
               int recoveredValue30 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2525__uFEFF__u2014_();
               if (recoveredValue28 >= recoveredValue30) {
                  com.spire.presentation.packages.sprtlia.spr_u2508__u222F__uFEFF__u2014_((byte[])(recoveredValue25), (int)(0), (com.spire.presentation.packages.sprrgja)(recoveredValue8), (int)(recoveredValue13));
                  ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2326__u2120_((com.spire.presentation.packages.sprbnja)(recoveredValue6));
                  return (com.spire.presentation.packages.sprvkja)(arg1);
               } else {
                  int recoveredValue31 = 0;
                  int recoveredValue32 = (int)(recoveredValue31);
                  int recoveredValue33 = (int)(0);
                  looprecoveredValue34: while (true) {
                     int recoveredValue35 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                     if (recoveredValue33 >= recoveredValue35) {
                        int recoveredValue36 = recoveredValue27 + (1);
                        int recoveredValue37 = (int)(recoveredValue36);
                        int recoveredValue38 = (int)(recoveredValue36);
                        recoveredValue27 = recoveredValue37;
                        recoveredValue28 = recoveredValue38;
                        continue looprecoveredValue29;
                     } else {
                        int recoveredValue39 = (recoveredValue32 * 4);
                        int recoveredValue40 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue41 = (recoveredValue27 * recoveredValue40);
                        int recoveredValue42 = (recoveredValue41 * 4);
                        int recoveredValue43 = (recoveredValue39 + recoveredValue42);
                        int recoveredValue44 = (recoveredValue32 * 4);
                        int recoveredValue45 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue46 = (recoveredValue27 * recoveredValue45);
                        int recoveredValue47 = (recoveredValue46 * 4);
                        int recoveredValue48 = (recoveredValue44 + recoveredValue47);
                        int recoveredValue49 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue50 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue51 = (recoveredValue50 * 4);
                        byte recoveredValue52 = this.spr_u251A__u253A_((float[])(arg0), (byte[])(recoveredValue23), (int)(recoveredValue48), (int)(recoveredValue49), (int)(recoveredValue51));
                        recoveredValue25[recoveredValue43] = recoveredValue52;
                        int recoveredValue53 = (recoveredValue32 * 4);
                        int recoveredValue54 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue55 = (recoveredValue27 * recoveredValue54);
                        int recoveredValue56 = (recoveredValue55 * 4);
                        int recoveredValue57 = (recoveredValue53 + recoveredValue56);
                        int recoveredValue58 = (recoveredValue57 + 1);
                        int recoveredValue59 = (recoveredValue32 * 4);
                        int recoveredValue60 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue61 = (recoveredValue27 * recoveredValue60);
                        int recoveredValue62 = (recoveredValue61 * 4);
                        int recoveredValue63 = (recoveredValue59 + recoveredValue62);
                        int recoveredValue64 = (recoveredValue63 + 1);
                        int recoveredValue65 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue66 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue67 = (recoveredValue66 * 4);
                        byte recoveredValue68 = this.spr_u251A__u253A_((float[])(arg0), (byte[])(recoveredValue23), (int)(recoveredValue64), (int)(recoveredValue65), (int)(recoveredValue67));
                        recoveredValue25[recoveredValue58] = recoveredValue68;
                        int recoveredValue69 = (recoveredValue32 * 4);
                        int recoveredValue70 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue71 = (recoveredValue27 * recoveredValue70);
                        int recoveredValue72 = (recoveredValue71 * 4);
                        int recoveredValue73 = (recoveredValue69 + recoveredValue72);
                        int recoveredValue74 = (recoveredValue73 + 2);
                        int recoveredValue75 = (recoveredValue32 * 4);
                        int recoveredValue76 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue77 = (recoveredValue27 * recoveredValue76);
                        int recoveredValue78 = (recoveredValue77 * 4);
                        int recoveredValue79 = (recoveredValue75 + recoveredValue78);
                        int recoveredValue80 = (recoveredValue79 + 2);
                        int recoveredValue81 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue82 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue83 = (recoveredValue82 * 4);
                        byte recoveredValue84 = this.spr_u251A__u253A_((float[])(arg0), (byte[])(recoveredValue23), (int)(recoveredValue80), (int)(recoveredValue81), (int)(recoveredValue83));
                        recoveredValue25[recoveredValue74] = recoveredValue84;
                        int recoveredValue85 = (recoveredValue32 * 4);
                        int recoveredValue86 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue87 = (recoveredValue27 * recoveredValue86);
                        int recoveredValue88 = (recoveredValue87 * 4);
                        int recoveredValue89 = (recoveredValue85 + recoveredValue88);
                        int recoveredValue90 = (recoveredValue89 + 3);
                        int recoveredValue91 = (recoveredValue32 * 4);
                        int recoveredValue92 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue93 = (recoveredValue27 * recoveredValue92);
                        int recoveredValue94 = (recoveredValue93 * 4);
                        int recoveredValue95 = (recoveredValue91 + recoveredValue94);
                        int recoveredValue96 = (recoveredValue95 + 3);
                        int recoveredValue97 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue98 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                        int recoveredValue99 = (recoveredValue98 * 4);
                        byte recoveredValue100 = this.spr_u251A__u253A_((float[])(arg0), (byte[])(recoveredValue23), (int)(recoveredValue96), (int)(recoveredValue97), (int)(recoveredValue99));
                        int recoveredValue101 = recoveredValue32 + (1);
                        recoveredValue25[recoveredValue90] = recoveredValue100;
                        int recoveredValue102 = (int)(recoveredValue101);
                        int recoveredValue103 = (int)(recoveredValue101);
                        recoveredValue32 = recoveredValue102;
                        recoveredValue33 = recoveredValue103;
                        continue looprecoveredValue34;
                     }
                  }
               }
            }
         } else {
            int recoveredValue104 = 0;
            int recoveredValue105 = (int)(recoveredValue104);
            int recoveredValue106 = (int)(0);
            looprecoveredValue107: while (true) {
               int recoveredValue108 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
               if (recoveredValue106 >= recoveredValue108) {
                  int recoveredValue109 = recoveredValue19 + (1);
                  int recoveredValue110 = (int)(recoveredValue109);
                  int recoveredValue111 = (int)(recoveredValue109);
                  recoveredValue19 = recoveredValue110;
                  recoveredValue20 = recoveredValue111;
                  continue looprecoveredValue21;
               } else {
                  int recoveredValue112 = (recoveredValue105 * 4);
                  int recoveredValue113 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue114 = (recoveredValue19 * recoveredValue113);
                  int recoveredValue115 = (recoveredValue114 * 4);
                  int recoveredValue116 = (recoveredValue112 + recoveredValue115);
                  int recoveredValue117 = (recoveredValue105 * 4);
                  int recoveredValue118 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue119 = (recoveredValue19 * recoveredValue118);
                  int recoveredValue120 = (recoveredValue119 * 4);
                  int recoveredValue121 = (recoveredValue117 + recoveredValue120);
                  int recoveredValue122 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue123 = (recoveredValue122 * 4);
                  byte recoveredValue124 = this.spr_u3020__u2539_((float[])(arg0), (byte[])(recoveredValue15), (int)(recoveredValue121), (int)(recoveredValue123));
                  recoveredValue17[recoveredValue116] = recoveredValue124;
                  int recoveredValue125 = (recoveredValue105 * 4);
                  int recoveredValue126 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue127 = (recoveredValue19 * recoveredValue126);
                  int recoveredValue128 = (recoveredValue127 * 4);
                  int recoveredValue129 = (recoveredValue125 + recoveredValue128);
                  int recoveredValue130 = (recoveredValue129 + 1);
                  int recoveredValue131 = (recoveredValue105 * 4);
                  int recoveredValue132 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue133 = (recoveredValue19 * recoveredValue132);
                  int recoveredValue134 = (recoveredValue133 * 4);
                  int recoveredValue135 = (recoveredValue131 + recoveredValue134);
                  int recoveredValue136 = (recoveredValue135 + 1);
                  int recoveredValue137 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue138 = (recoveredValue137 * 4);
                  byte recoveredValue139 = this.spr_u3020__u2539_((float[])(arg0), (byte[])(recoveredValue15), (int)(recoveredValue136), (int)(recoveredValue138));
                  recoveredValue17[recoveredValue130] = recoveredValue139;
                  int recoveredValue140 = (recoveredValue105 * 4);
                  int recoveredValue141 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue142 = (recoveredValue19 * recoveredValue141);
                  int recoveredValue143 = (recoveredValue142 * 4);
                  int recoveredValue144 = (recoveredValue140 + recoveredValue143);
                  int recoveredValue145 = (recoveredValue144 + 2);
                  int recoveredValue146 = (recoveredValue105 * 4);
                  int recoveredValue147 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue148 = (recoveredValue19 * recoveredValue147);
                  int recoveredValue149 = (recoveredValue148 * 4);
                  int recoveredValue150 = (recoveredValue146 + recoveredValue149);
                  int recoveredValue151 = (recoveredValue150 + 2);
                  int recoveredValue152 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue153 = (recoveredValue152 * 4);
                  byte recoveredValue154 = this.spr_u3020__u2539_((float[])(arg0), (byte[])(recoveredValue15), (int)(recoveredValue151), (int)(recoveredValue153));
                  recoveredValue17[recoveredValue145] = recoveredValue154;
                  int recoveredValue155 = (recoveredValue105 * 4);
                  int recoveredValue156 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue157 = (recoveredValue19 * recoveredValue156);
                  int recoveredValue158 = (recoveredValue157 * 4);
                  int recoveredValue159 = (recoveredValue155 + recoveredValue158);
                  int recoveredValue160 = (recoveredValue159 + 3);
                  int recoveredValue161 = (recoveredValue105 * 4);
                  int recoveredValue162 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue163 = (recoveredValue19 * recoveredValue162);
                  int recoveredValue164 = (recoveredValue163 * 4);
                  int recoveredValue165 = (recoveredValue161 + recoveredValue164);
                  int recoveredValue166 = (recoveredValue165 + 3);
                  int recoveredValue167 = ((com.spire.presentation.packages.sprvkja)(arg1)).spr_u222B__u00AC_();
                  int recoveredValue168 = (recoveredValue167 * 4);
                  byte recoveredValue169 = this.spr_u3020__u2539_((float[])(arg0), (byte[])(recoveredValue15), (int)(recoveredValue166), (int)(recoveredValue168));
                  int recoveredValue170 = recoveredValue105 + (1);
                  recoveredValue17[recoveredValue160] = recoveredValue169;
                  int recoveredValue171 = (int)(recoveredValue170);
                  int recoveredValue172 = (int)(recoveredValue170);
                  recoveredValue105 = recoveredValue171;
                  recoveredValue106 = recoveredValue172;
                  continue looprecoveredValue107;
               }
            }
         }
      }
   }

   private byte spr_u3020__u2539_(float[] arg0, byte[] arg1, int arg2, int arg3) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 / 2);
      int recoveredValue2 = recoveredValue1;
      float recoveredValue3 = 0.0F;
      int recoveredValue4 = 0;
      float recoveredValue5 = (float)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = arg0.length;
         if (recoveredValue7 >= recoveredValue9) {
            int recoveredValue10 = (int)(recoveredValue5);
            byte recoveredValue11 = (byte)(recoveredValue10);
            return (byte)(recoveredValue11);
         } else {
            int recoveredValue12 = (recoveredValue6 - recoveredValue2);
            int recoveredValue13 = (recoveredValue12 * 4);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (arg2 + recoveredValue14);
            int recoveredValue16 = recoveredValue15;
            int recoveredValue17 = (recoveredValue15 % arg3);
            int recoveredValue18 = recoveredValue17;
            float recoveredValue19 = arg0[recoveredValue6];
            int recoveredValue20 = java.lang.Math.abs((int)(recoveredValue14));
            int recoveredValue21 = (arg3 - recoveredValue18);
            if (recoveredValue20 > recoveredValue21) {
               float recoveredValue22 = (recoveredValue19 * 0.0F);
               int recoveredValue23 = recoveredValue6 + (1);
               float recoveredValue24 = (recoveredValue5 + recoveredValue22);
               float recoveredValue25 = recoveredValue24;
               float recoveredValue26 = (float)(recoveredValue25);
               int recoveredValue27 = (int)(recoveredValue23);
               int recoveredValue28 = (int)(recoveredValue23);
               recoveredValue5 = recoveredValue26;
               recoveredValue6 = recoveredValue27;
               recoveredValue7 = recoveredValue28;
               continue looprecoveredValue8;
            } else {
               int recoveredValue29 = java.lang.Math.abs((int)(recoveredValue14));
               if (recoveredValue29 <= recoveredValue18) {
                  byte recoveredValue30 = arg1[recoveredValue16];
                  int recoveredValue31 = (recoveredValue30 & 255);
                  float recoveredValue32 = (float)(recoveredValue31);
                  float recoveredValue33 = (recoveredValue19 * recoveredValue32);
                  int recoveredValue34 = recoveredValue6 + (1);
                  float recoveredValue35 = (recoveredValue5 + recoveredValue33);
                  float recoveredValue36 = recoveredValue35;
                  float recoveredValue37 = (float)(recoveredValue36);
                  int recoveredValue38 = (int)(recoveredValue34);
                  int recoveredValue39 = (int)(recoveredValue34);
                  recoveredValue5 = recoveredValue37;
                  recoveredValue6 = recoveredValue38;
                  recoveredValue7 = recoveredValue39;
                  continue looprecoveredValue8;
               } else {
                  float recoveredValue40 = (recoveredValue19 * 0.0F);
                  int recoveredValue41 = recoveredValue6 + (1);
                  float recoveredValue42 = (recoveredValue5 + recoveredValue40);
                  float recoveredValue43 = recoveredValue42;
                  float recoveredValue44 = (float)(recoveredValue43);
                  int recoveredValue45 = (int)(recoveredValue41);
                  int recoveredValue46 = (int)(recoveredValue41);
                  recoveredValue5 = recoveredValue44;
                  recoveredValue6 = recoveredValue45;
                  recoveredValue7 = recoveredValue46;
                  continue looprecoveredValue8;
               }
            }
         }
      }
   }

   private byte spr_u251A__u253A_(float[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 / 2);
      int recoveredValue2 = recoveredValue1;
      float recoveredValue3 = 0.0F;
      int recoveredValue4 = 0;
      float recoveredValue5 = (float)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = arg0.length;
         if (recoveredValue7 >= recoveredValue9) {
            int recoveredValue10 = (recoveredValue5 > 255.0F ? 1 : recoveredValue5 == 255.0F ? 0 : -1);
            if (recoveredValue10 <= 0) {
               int recoveredValue11 = (int)(recoveredValue5);
               byte recoveredValue12 = (byte)(recoveredValue11);
               return (byte)(recoveredValue12);
            } else {
               float recoveredValue13 = 255.0F;
               int recoveredValue14 = (int)(recoveredValue13);
               byte recoveredValue15 = (byte)(recoveredValue14);
               return (byte)(recoveredValue15);
            }
         } else {
            int recoveredValue16 = (recoveredValue6 - recoveredValue2);
            int recoveredValue17 = (recoveredValue16 * arg4);
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (arg2 + recoveredValue18);
            int recoveredValue20 = recoveredValue19;
            float recoveredValue21 = arg0[recoveredValue6];
            if (recoveredValue20 < 0) {
               float recoveredValue22 = (recoveredValue21 * 0.0F);
               int recoveredValue23 = recoveredValue6 + (1);
               float recoveredValue24 = (recoveredValue5 + recoveredValue22);
               float recoveredValue25 = recoveredValue24;
               float recoveredValue26 = (float)(recoveredValue25);
               int recoveredValue27 = (int)(recoveredValue23);
               int recoveredValue28 = (int)(recoveredValue23);
               recoveredValue5 = recoveredValue26;
               recoveredValue6 = recoveredValue27;
               recoveredValue7 = recoveredValue28;
               continue looprecoveredValue8;
            } else {
               int recoveredValue29 = arg1.length;
               int recoveredValue30 = (recoveredValue29 - 1);
               if (recoveredValue20 <= recoveredValue30) {
                  byte recoveredValue31 = arg1[recoveredValue20];
                  int recoveredValue32 = (recoveredValue31 & 255);
                  float recoveredValue33 = (float)(recoveredValue32);
                  float recoveredValue34 = (recoveredValue21 * recoveredValue33);
                  int recoveredValue35 = recoveredValue6 + (1);
                  float recoveredValue36 = (recoveredValue5 + recoveredValue34);
                  float recoveredValue37 = recoveredValue36;
                  float recoveredValue38 = (float)(recoveredValue37);
                  int recoveredValue39 = (int)(recoveredValue35);
                  int recoveredValue40 = (int)(recoveredValue35);
                  recoveredValue5 = recoveredValue38;
                  recoveredValue6 = recoveredValue39;
                  recoveredValue7 = recoveredValue40;
                  continue looprecoveredValue8;
               } else {
                  float recoveredValue41 = (recoveredValue21 * 0.0F);
                  int recoveredValue42 = recoveredValue6 + (1);
                  float recoveredValue43 = (recoveredValue5 + recoveredValue41);
                  float recoveredValue44 = recoveredValue43;
                  float recoveredValue45 = (float)(recoveredValue44);
                  int recoveredValue46 = (int)(recoveredValue42);
                  int recoveredValue47 = (int)(recoveredValue42);
                  recoveredValue5 = recoveredValue45;
                  recoveredValue6 = recoveredValue46;
                  recoveredValue7 = recoveredValue47;
                  continue looprecoveredValue8;
               }
            }
         }
      }
   }
}
