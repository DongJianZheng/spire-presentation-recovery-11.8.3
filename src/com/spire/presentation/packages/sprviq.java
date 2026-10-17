package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

public final class sprviq extends sprhfq {
   private static final String spr_u2018_ = "year";
   private static final String spr_u2020_ = "second";
   private static final String spr_u2026_ = "month";
   private static final String spr_u203C_ = "hourOfDay";
   private static final String spr_u201D_ = "dayOfMonth";
   private static final String spr_u2031_ = "minute";

   public void spr_u250F__u2532_/* $VF was: spr┏┲ */(sprwzp sprwzp, Calendar calendar) throws IOException {
      if (calendar == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         sprwzp.spr_u252D__u2532_/* $VF was: spr┭┲ */();
         sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */("year");
         sprwzp.spr_u2521__u2532_/* $VF was: spr┡┲ */(calendar.get(1));
         sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */("month");
         sprwzp.spr_u2521__u2532_/* $VF was: spr┡┲ */(calendar.get(2));
         sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */("dayOfMonth");
         sprwzp.spr_u2521__u2532_/* $VF was: spr┡┲ */(calendar.get(5));
         sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */("hourOfDay");
         sprwzp.spr_u2521__u2532_/* $VF was: spr┡┲ */(calendar.get(11));
         sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */("minute");
         sprwzp.spr_u2521__u2532_/* $VF was: spr┡┲ */(calendar.get(12));
         sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */("second");
         sprwzp.spr_u2521__u2532_/* $VF was: spr┡┲ */(calendar.get(13));
         sprwzp.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
      }
   }

   public Calendar spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      sprndq.spr_u252D__u2532_/* $VF was: spr┭┲ */();
      int i = 0;
      int j = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;
      int j1 = 0;

      while (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() != sprijq.spr_u2019_) {
         String s = sprndq.spr_u322F__u20E0__u2533_/* $VF was: spr㈯⃠┳ */();
         int k1 = sprndq.spr_uFE3B__u2532_/* $VF was: spr︻┲ */();
         if ("year".equals(s)) {
            i = k1;
         } else if ("month".equals(s)) {
            j = k1;
         } else if ("dayOfMonth".equals(s)) {
            k = k1;
         } else if ("hourOfDay".equals(s)) {
            l = k1;
         } else if ("minute".equals(s)) {
            i1 = k1;
         } else if ("second".equals(s)) {
            j1 = k1;
         }
      }

      sprndq.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
      return new GregorianCalendar(i, j, k, l, i1, j1);
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.util.Calendar recoveredValue0 = (java.util.Calendar)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprviq)(this)).spr_u250F__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.util.Calendar)(recoveredValue0));
      return;
   }

}
