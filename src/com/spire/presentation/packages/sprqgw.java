package com.spire.presentation.packages;

import com.spire.presentation.LightingDirectionType;
import com.spire.presentation.PresetLightRigType;

public class sprqgw extends sprvzs {
   private sprifw spr_u2018_;
   private sprsnv spr_u2020_;
   private sprtdw spr_u2026_;
   private PresetLightRigType spr_u203C_;
   private LightingDirectionType spr_u201D_;
   private static final sprusca spr_u2031_;

   public sprtdw spr_u215F__u257E_/* $VF was: spr⅟╾ */() {
      return this.spr_u2026_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "rot";
      astring[1] = "rig";
      astring[2] = "dir";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprhdw(this);
      this.spr_u2026_ = new sprbgw(this);
   }

   public sprqgw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label57:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label57;
               }

               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        while (true) {
                           if (true) {
                              this.spr_u2020_ = new sprsnv(sprlnga);
                              break;
                           }
                        }
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = PresetLightRigType.NONE;
      this.spr_u201D_ = LightingDirectionType.NONE;
   }

   public sprsnv spr_u2022__u2578_/* $VF was: spr•╸ */() {
      return this.spr_u2020_;
   }

   public sprqgw() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("rig", sprlts.spr_u25A9__u2555_/* $VF was: spr▩╕ */(this.spr_u203C_));
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("dir", sprxps.spr_u2102__u2555_/* $VF was: sprℂ╕ */(this.spr_u201D_));
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "rot");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u25D1__u257E_/* $VF was: spr◑╾ */(LightingDirectionType lightingdirectiontype) {
      this.spr_u201D_ = lightingdirectiontype;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public void spr_u25A1__u257E_/* $VF was: spr□╾ */(PresetLightRigType presetlightrigtype) {
      this.spr_u203C_ = presetlightrigtype;
   }

   public PresetLightRigType spr_u2588__u257F_/* $VF was: spr█╿ */() {
      return this.spr_u203C_;
   }

   public LightingDirectionType spr_u2449__u2553_/* $VF was: spr⑉╓ */() {
      return this.spr_u201D_;
   }

   public sprifw spr_u2515__u257F_/* $VF was: spr┕╿ */() {
      return this.spr_u2018_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block5: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u203C_ = PresetLightRigType.getPresetLightRigTypeFromValue((int)sprlts.spr_u251E__u2512_((String)reader.spr_u2540_()));
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 2: {
                           this.spr_u201D_ = LightingDirectionType.getLightingDirectionTypeFromValue((long)sprxps.spr_u251E__u2512_((String)reader.spr_u2540_()).getValue());
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u2158__u257E_(com.spire.presentation.packages.sprqgw arg0, com.spire.presentation.packages.sprsnv arg1) {
      arg0.spr_u258D__u257E_((com.spire.presentation.packages.sprsnv)(arg1));
      return;
   }

   private void spr_u258D__u257E_(com.spire.presentation.packages.sprsnv arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprsnv spr_u2030__u257F_(com.spire.presentation.packages.sprqgw arg0) {
      com.spire.presentation.packages.sprsnv recoveredValue0 = arg0.spr_u253A__u257F_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprsnv spr_u253A__u257F_() {
      com.spire.presentation.packages.sprsnv recoveredValue0 = ((com.spire.presentation.packages.sprqgw)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sproqda.spr_u2156__u201C_((java.lang.String)(("Umvz:ltf:?hln=:fvfwftw:`{m:a\u007f#{g~f~-"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprsnv recoveredValue6 = new com.spire.presentation.packages.sprsnv();
      ((com.spire.presentation.packages.sprqgw)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprsnv recoveredValue7 = ((com.spire.presentation.packages.sprqgw)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprsnv)(recoveredValue7);
   }
}
