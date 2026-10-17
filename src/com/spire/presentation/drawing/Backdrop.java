package com.spire.presentation.drawing;

import com.spire.presentation.PptObject;
import com.spire.presentation.packages.sprdzaa;
import com.spire.presentation.packages.sprhfr;
import java.lang.reflect.InvocationTargetException;

public class Backdrop extends PptObject {
   public sprdzaa spr_u203C_;
   public sprdzaa spr_u201D_ = new sprdzaa(0.0F, 0.0F, 0.0F);
   public sprdzaa spr_u2031_;

   public Backdrop() {
      this.spr_u203C_ = new sprdzaa(0.0F, 0.0F, 0.0F);
      this.spr_u2031_ = new sprdzaa(0.0F, 0.0F, 0.0F);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2158__u2539_/* $VF was: spr⅘┹ */() && sprhfr != null) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("backdrop", "http://schemas.openxmlformats.org/drawingml/2006/main");
         sprhfr sprhfrxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("anchor", "http://schemas.openxmlformats.org/drawingml/2006/main");
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("x", "", this.spr_u203C_.spr_u201D_);
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("y", "", this.spr_u203C_.spr_u203C_);
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("z", "", this.spr_u203C_.spr_u2031_);
         sprhfrxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("norm", "http://schemas.openxmlformats.org/drawingml/2006/main");
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("dx", "", this.spr_u201D_.spr_u201D_);
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("dy", "", this.spr_u201D_.spr_u203C_);
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("dz", "", this.spr_u201D_.spr_u2031_);
         sprhfrxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("up", "http://schemas.openxmlformats.org/drawingml/2006/main");
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("dx", "", this.spr_u2031_.spr_u201D_);
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("dy", "", this.spr_u2031_.spr_u203C_);
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("dz", "", this.spr_u2031_.spr_u2031_);
      }
   }

   public float[] getUpVector() {
      float[] afloat = new float[3];
      boolean flag = true;
      afloat[0] = this.spr_u2031_.spr_u201D_;
      afloat[1] = this.spr_u2031_.spr_u203C_;
      afloat[2] = this.spr_u2031_.spr_u2031_;
      return afloat;
   }

   public void setAnchorPoint(float[] afloat) {
      this.spr_u203C_ = new sprdzaa(afloat[0], afloat[1], afloat[2]);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      if (sprhfr != null) {
         sprhfr sprhfrx;
         if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("backdrop", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            sprhfr ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("anchor", "http://schemas.openxmlformats.org/drawingml/2006/main");
            this.spr_u203C_.spr_u201D_ = (float)ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("x", "", 0.0);
            this.spr_u203C_.spr_u203C_ = (float)ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("y", "", 0.0);
            this.spr_u203C_.spr_u2031_ = (float)ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("z", "", 0.0);
            ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("norm", "http://schemas.openxmlformats.org/drawingml/2006/main");
            this.spr_u201D_.spr_u201D_ = (float)ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("dx", "", 0.0);
            this.spr_u201D_.spr_u203C_ = (float)ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("dy", "", 0.0);
            this.spr_u201D_.spr_u2031_ = (float)ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("dz", "", 0.0);
            ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("up", "http://schemas.openxmlformats.org/drawingml/2006/main");
            this.spr_u2031_.spr_u201D_ = (float)ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("dx", "", 0.0);
            this.spr_u2031_.spr_u203C_ = (float)ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("dy", "", 0.0);
            this.spr_u2031_.spr_u2031_ = (float)ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("dz", "", 0.0);
         }
      }
   }

   public void setNormalVector(float[] afloat) {
      this.spr_u201D_ = new sprdzaa(afloat[0], afloat[1], afloat[2]);
      this.spr_u201D_.spr_u253D__u203C_/* $VF was: spr┽‼ */();
   }

   public void setUpVector(float[] afloat) {
      this.spr_u2031_ = new sprdzaa(afloat[0], afloat[1], afloat[2]);
      this.spr_u2031_.spr_u253D__u203C_/* $VF was: spr┽‼ */();
   }

   public float[] getAnchorPoint() {
      float[] afloat = new float[3];
      boolean flag = true;
      afloat[0] = this.spr_u203C_.spr_u201D_;
      afloat[1] = this.spr_u203C_.spr_u203C_;
      afloat[2] = this.spr_u203C_.spr_u2031_;
      return afloat;
   }

   public float[] getNormalVector() {
      float[] afloat = new float[3];
      boolean flag = true;
      afloat[0] = this.spr_u201D_.spr_u201D_;
      afloat[1] = this.spr_u201D_.spr_u203C_;
      afloat[2] = this.spr_u201D_.spr_u2031_;
      return afloat;
   }

   private boolean spr_u2158__u2539_() {
      com.spire.presentation.packages.sprdzaa recoveredValue0 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u201D_;
      float recoveredValue1 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue0)).spr_u201D_;
      int recoveredValue2 = (recoveredValue1 > 0.0F ? 1 : recoveredValue1 == 0.0F ? 0 : -1);
      if (recoveredValue2 != 0) {
         com.spire.presentation.packages.sprdzaa recoveredValue3 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u2031_;
         float recoveredValue4 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue3)).spr_u201D_;
         int recoveredValue5 = (recoveredValue4 > 0.0F ? 1 : recoveredValue4 == 0.0F ? 0 : -1);
         if (recoveredValue5 != 0) {
            return ((1 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprdzaa recoveredValue6 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u2031_;
            float recoveredValue7 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue6)).spr_u203C_;
            int recoveredValue8 = (recoveredValue7 > 0.0F ? 1 : recoveredValue7 == 0.0F ? 0 : -1);
            if (recoveredValue8 != 0) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprdzaa recoveredValue9 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u2031_;
               float recoveredValue10 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue9)).spr_u2031_;
               int recoveredValue11 = (recoveredValue10 > 0.0F ? 1 : recoveredValue10 == 0.0F ? 0 : -1);
               if (recoveredValue11 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprdzaa recoveredValue12 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u201D_;
         float recoveredValue13 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue12)).spr_u203C_;
         int recoveredValue14 = (recoveredValue13 > 0.0F ? 1 : recoveredValue13 == 0.0F ? 0 : -1);
         if (recoveredValue14 != 0) {
            com.spire.presentation.packages.sprdzaa recoveredValue15 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u2031_;
            float recoveredValue16 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue15)).spr_u201D_;
            int recoveredValue17 = (recoveredValue16 > 0.0F ? 1 : recoveredValue16 == 0.0F ? 0 : -1);
            if (recoveredValue17 != 0) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprdzaa recoveredValue18 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u2031_;
               float recoveredValue19 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue18)).spr_u203C_;
               int recoveredValue20 = (recoveredValue19 > 0.0F ? 1 : recoveredValue19 == 0.0F ? 0 : -1);
               if (recoveredValue20 != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprdzaa recoveredValue21 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u2031_;
                  float recoveredValue22 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue21)).spr_u2031_;
                  int recoveredValue23 = (recoveredValue22 > 0.0F ? 1 : recoveredValue22 == 0.0F ? 0 : -1);
                  if (recoveredValue23 == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprdzaa recoveredValue24 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u201D_;
            float recoveredValue25 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue24)).spr_u2031_;
            int recoveredValue26 = (recoveredValue25 > 0.0F ? 1 : recoveredValue25 == 0.0F ? 0 : -1);
            if (recoveredValue26 == 0) {
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprdzaa recoveredValue27 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u2031_;
               float recoveredValue28 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue27)).spr_u201D_;
               int recoveredValue29 = (recoveredValue28 > 0.0F ? 1 : recoveredValue28 == 0.0F ? 0 : -1);
               if (recoveredValue29 != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprdzaa recoveredValue30 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u2031_;
                  float recoveredValue31 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue30)).spr_u203C_;
                  int recoveredValue32 = (recoveredValue31 > 0.0F ? 1 : recoveredValue31 == 0.0F ? 0 : -1);
                  if (recoveredValue32 != 0) {
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprdzaa recoveredValue33 = ((com.spire.presentation.drawing.Backdrop)(this)).spr_u2031_;
                     float recoveredValue34 = ((com.spire.presentation.packages.sprdzaa)(recoveredValue33)).spr_u2031_;
                     int recoveredValue35 = (recoveredValue34 > 0.0F ? 1 : recoveredValue34 == 0.0F ? 0 : -1);
                     if (recoveredValue35 == 0) {
                        return ((0 & 1) != 0);
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               }
            }
         }
      }
   }
}
