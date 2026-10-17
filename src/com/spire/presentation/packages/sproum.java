package com.spire.presentation.packages;

import java.util.Arrays;

public class sproum extends sprqqe {
   private boolean spr_u2026_;
   private sprdcm[] spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_ = false;

   public static sproum spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx = new sprrvm(4);
      sprrvm sprrvmx__local18_14 = new sprrvm(this.spr_u203C_.length);

      int i;
      for (int j = i = 0; j != this.spr_u203C_.length; j = i) {
         sprrvmx__local18_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_[i++]);
      }

      sprrvmx__local18_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvmx__local18_14));
      if (this.spr_u2031_) {
         sprrvmx__local18_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprbxm.spr_u25A0__u21C6_/* $VF was: spr■⇆ */(this.spr_u2031_));
      }

      if (this.spr_u2026_) {
         sprrvmx__local18_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, sprbxm.spr_u25A0__u21C6_/* $VF was: spr■⇆ */(this.spr_u2026_)));
      }

      if (this.spr_u201D_) {
         sprrvmx__local18_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, sprbxm.spr_u25A0__u21C6_/* $VF was: spr■⇆ */(this.spr_u201D_)));
      }

      return new sprcen(sprrvmx__local18_14);
   }

   public sproum(sprdcm[] asprdcm) {
      this.spr_u2026_ = false;
      this.spr_u201D_ = false;
      this.spr_u203C_ = this.spr_u2592__u2500_/* $VF was: spr▒─ */(asprdcm);
   }

   public boolean spr_u2042__u21C6_/* $VF was: spr⁂⇆ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2444__u21C7_/* $VF was: spr⑄⇇ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2586__u21C7_/* $VF was: spr▆⇇ */() {
      return this.spr_u2026_;
   }

   public static sproum spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sproum) {
         return (sproum)object;
      }

      if (object == null) {
         return null;
      }

      sprszm sprszmx;
      sprszm sprszmx__local69_14 = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */((sprszmx = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)).spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      sproum sproum = new sproum(spr_u00B6__u2501_/* $VF was: spr¶━ */(sprszmx__local69_14));

      int i;
      for (int j = i = 1; j < sprszmx__local69_14.spr_u2339_/* $VF was: spr⌹ */(); j = ++i) {
         sprco sprco;
         if ((sprco = sprszmx__local69_14.spr_u2026__u222B_/* $VF was: spr…∫ */(i)) instanceof sprbxm) {
            sprbxm sprbxmxx = sprbxm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco);
            sproum.spr_u2514__u21C6_/* $VF was: spr└⇆ */(sprbxmxx.spr_u2527__u222B_/* $VF was: spr┧∫ */());
         } else if (sprco instanceof sprnvm) {
            sprnvm sprnvm;
            switch ((sprnvm = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco)).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
               case 0: {

                  sprbxm sprbxm = com.spire.presentation.packages.sprbxm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
                  sproum.spr_u258B__u21C7_/* $VF was: spr▋⇇ */(sprbxm.spr_u2527__u222B_/* $VF was: spr┧∫ */());
                  break;
               }
               case 1: {
                  sprbxm sprbxmx = sprbxm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
                  sproum.spr_u00A9__u21C6_/* $VF was: spr©⇆ */(sprbxmx.spr_u2527__u222B_/* $VF was: spr┧∫ */());
                  break;
               }
               default:
                  throw new IllegalArgumentException(
                     new StringBuilder()
                        .insert(0, sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$(\u001a(\u001e1\u001ff\u0005'\u0016f\u0014(\u0012)\u0004(\u0005#\u0003#\u0015|Q"))
                        .append(sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */())
                        .toString()
                  );
            }
         }
      }

      return sproum;
   }

   public sprdcm[] spr_u2449__u21C7_/* $VF was: spr⑉⇇ */() {
      return this.spr_u2592__u2500_/* $VF was: spr▒─ */(this.spr_u203C_);
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(
            0,
            sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0004\u0015 \u001c\u0004\u0006;\u0017\u001d\u001a$\u0001 Nt\u000f^\u00157\u00171\u0004 \u00156\u00181$;\u0018=\u0017-'1\u0000nT"
            )
         )
         .append(Arrays.asList(this.spr_u203C_))
         .append("\n")
         .append(sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u001f.\u0018$\u00182!)\u001d/\u0012?<'\u00016\u0018(\u0016|Q"))
         .append(this.spr_u2031_)
         .append("\n")
         .append(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\f$\u0018=\u0017=\u0000\u0004\u001b8\u001d7\r\u0006\u0011%\u0010nT"))
         .append(this.spr_u2026_)
         .append("\n")
         .append(sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u001f.\u0018$\u001820(\b\u0016\u001e*\u0018%\b|Q"))
         .append(this.spr_u201D_)
         .append("\n")
         .append(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(")~"))
         .toString();
   }

   public sproum(sprdcm[] asprdcm, boolean i, boolean j, boolean k) {
      this.spr_u2026_ = false;
      this.spr_u201D_ = false;
      this.spr_u203C_ = this.spr_u2592__u2500_/* $VF was: spr▒─ */(asprdcm);
      this.spr_u2031_ = (boolean)i;
      this.spr_u2026_ = (boolean)j;
      this.spr_u201D_ = (boolean)k;
   }

   private sprdcm[] spr_u2592__u2500_(sprdcm[] arg0) {
      sprdcm[] var10000 = new sprdcm[arg0.length];
      boolean var10002 = true;
      sprdcm[] var2 = var10000;
      System.arraycopy(arg0, 0, var2, 0, var2.length);
      return var2;
   }
   private void spr_u2514__u21C6_(boolean value) {
      this.spr_u2031_ = value;
   }

   private void spr_u258B__u21C7_(boolean value) {
      this.spr_u2026_ = value;
   }

   private void spr_u00A9__u21C6_(boolean value) {
      this.spr_u201D_ = value;
   }


   private static com.spire.presentation.packages.sprdcm[] spr_u00B6__u2501_(com.spire.presentation.packages.sprszm arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprdcm[] recoveredValue1 = new com.spire.presentation.packages.sprdcm[recoveredValue0];
      com.spire.presentation.packages.sprdcm[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 == recoveredValue7) {
            return (com.spire.presentation.packages.sprdcm[])(recoveredValue2);
         } else {
            com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue4));
            com.spire.presentation.packages.sprdcm recoveredValue9 = com.spire.presentation.packages.sprdcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }
}
