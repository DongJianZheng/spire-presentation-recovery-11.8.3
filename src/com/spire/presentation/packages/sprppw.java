package com.spire.presentation.packages;

import com.spire.presentation.PresetCameraType;

public class sprppw extends sprvzs {
   public static final float spr_u2019_ = 45.0F;
   private sprifw spr_u00B6_;
   private sprtdw spr_u201C_;
   private float spr_u2018_;
   private sprsnv spr_u2020_;
   private float spr_u2026_;
   private static final sprusca spr_u203C_;
   public static final float spr_u201D_ = 100.0F;
   private PresetCameraType spr_u2031_;

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = PresetCameraType.NONE;
      this.spr_u2018_ = 45.0F;
      this.spr_u2026_ = 100.0F;
   }

   public sprsnv spr_u2022__u2578_/* $VF was: spr•╸ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("prst", sprcus.spr_u222D__u2554_/* $VF was: spr∭╔ */(PresetCameraType.getBarCodeTypeFromValue(this.spr_u2031_.getValue())));
      if (this.spr_u2018_ != 45.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "fov", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2018_ * 60000.0F), 14))
         );
      }

      if (this.spr_u2026_ != 100.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "zoom", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2026_ * 1000.0F), 14))
         );
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "rot");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprtdw spr_u215F__u257E_/* $VF was: spr⅟╾ */() {
      return this.spr_u201C_;
   }

   public float spr_u2532__u2580_/* $VF was: spr┲▀ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u00B6_ = new sprgxw(this);
      this.spr_u201C_ = new sprdtw(this);
   }

   public sprppw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprifw spr_u2515__u257F_/* $VF was: spr┕╿ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2327__u2581_/* $VF was: spr⌧▁ */(float f) {
      this.spr_u2018_ = f;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "rot";
      astring[1] = "prst";
      astring[2] = "fov";
      astring[3] = "zoom";
      spr_u203C_ = new sprusca(astring);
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

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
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

   public PresetCameraType spr_u06E9__u2578_/* $VF was: spr۩╸ */() {
      return this.spr_u2031_;
   }

   public void spr_u252F__u2580_/* $VF was: spr┯▀ */(PresetCameraType presetcameratype) {
      this.spr_u2031_ = presetcameratype;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public float spr_u2591__u250F_/* $VF was: spr░┏ */() {
      return this.spr_u2026_;
   }

   public void spr_uFE34__u2580_/* $VF was: spr︴▀ */(float f) {
      this.spr_u2026_ = f;
   }

   public sprppw() {
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block6: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u203C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2031_ = PresetCameraType.getBarCodeTypeFromValue((long)spruwga.spr_u257D__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()));
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 2: {
                           this.spr_u2018_ = (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 60000.0f;
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 3: {
                           this.spr_u2026_ = reader.spr_u2540_().charAt(reader.spr_u2540_().length() - 1) == '%' ? spresca.spr_u25A9__u2157_((Object)spruwga.spr_u2120__u2530_((String)sprraia.spr_u2247__u222B__uFEFF__u2014_((String)reader.spr_u2540_(), (int)0, (int)(reader.spr_u2540_().length() - 1))), (int)14) : (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 1000.0f;
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u258D__u2580_(com.spire.presentation.packages.sprppw arg0, com.spire.presentation.packages.sprsnv arg1) {
      arg0.spr_u258D__u257E_((com.spire.presentation.packages.sprsnv)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprsnv spr_u2589__u2580_(com.spire.presentation.packages.sprppw arg0) {
      com.spire.presentation.packages.sprsnv recoveredValue0 = arg0.spr_u253A__u257F_();
      return recoveredValue0;
   }

   private void spr_u258D__u257E_(com.spire.presentation.packages.sprsnv arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   private com.spire.presentation.packages.sprsnv spr_u253A__u257F_() {
      com.spire.presentation.packages.sprsnv recoveredValue0 = ((com.spire.presentation.packages.sprppw)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprgraa.spr_u2156__u201C_((java.lang.String)(("NZmM![oQ!\bs[u\n!QmQlQo@!W`Z!Vd\u0014`PeQe\u001a"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprsnv recoveredValue6 = new com.spire.presentation.packages.sprsnv();
      ((com.spire.presentation.packages.sprppw)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprsnv recoveredValue7 = ((com.spire.presentation.packages.sprppw)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprsnv)(recoveredValue7);
   }
}
