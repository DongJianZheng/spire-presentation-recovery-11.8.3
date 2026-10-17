package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Date;

public class sprvdba extends sprhfr {
   public static sprvqz spr_u201D_;
   public static String spr_u2031_ = "c";

   public void spr_u233C__u322B__u20E1_/* $VF was: spr⌼㈫⃡ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("s", "", s);
   }

   public void spr_u258E__u322F__u20E0_/* $VF was: spr▎㈯⃠ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("r", "", s);
   }

   public void spr_u25A2__u322C__u20DD_/* $VF was: spr▢㈬⃝ */(sprigba sprigba) {
      if (sprigba != sprigba.spr_u2019_) {
         this.spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u201D_, "t", "", sprigba.spr_u2540_/* $VF was: spr╀ */());
      }
   }

   public sprvdba(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public sprigba spr_u252B__u322C__u20DD_/* $VF was: spr┫㈬⃝ */() {
      return sprigba.spr_u2339__u322C__u20DD_/* $VF was: spr⌹㈬⃝ */(this.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "t", "", sprigba.spr_u201D_.spr_u2540_/* $VF was: spr╀ */()));
   }

   public void spr_u3020__u322C__u20DD_/* $VF was: spr〠㈬⃝ */(String s) {
      if (s != null && !"".equals(s.trim())) {
         sprhfr sprhfr = null;

         sprhfr sprhfrx;
         label22: {
            try {
               sprhfr = this.spr_u25A1__u253B_/* $VF was: spr□┻ */("f", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
            } catch (IllegalAccessException illegalaccessexception) {
               sprhfrx = sprhfr;
               illegalaccessexception.printStackTrace();
               break label22;
            } catch (InvocationTargetException invocationtargetexception) {
               sprhfrx = sprhfr;
               invocationtargetexception.printStackTrace();
               break label22;
            } catch (InstantiationException instantiationexception) {
               sprhfrx = sprhfr;
               instantiationexception.printStackTrace();
               break label22;
            }

            sprhfrx = sprhfr;
         }

         sprhfrx.spr_u2517__u253B_/* $VF was: spr┗┻ */(s);
      }
   }

   public String spr_u252B__u322F__u20E0_/* $VF was: spr┫㈯⃠ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("s", "");
   }

   public Object spr_u2500__u322F__u20E0_/* $VF was: spr─㈯⃠ */() {
      sprhfr a;
      return (a = this.spr_u2120__u253A_/* $VF was: spr℠┺ */("v", this.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null ? a.spr_u201D__u253B_/* $VF was: spr”┻ */() : null;
   }

   public void spr_u2523__u322F__u20E0_/* $VF was: spr┣㈯⃠ */(Object object) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfr = this.spr_u25A1__u253B_/* $VF was: spr□┻ */("v", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (object instanceof sprgtja) {
         sprhfr.spr_u2517__u253B_/* $VF was: spr┗┻ */(
            sprpkja.spr_u06E9__u2440__uFEFF__u2014_/* $VF was: spr۩⑀﻿— */(((sprgtja)object).spr_u25A6__u233E__uFEFF__u2014_/* $VF was: spr▦⌾﻿— */(), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
         );
      } else if (object instanceof Date) {
         long i = ((Date)object).getTime();
         long j = new sprgtja(1970, 1, 1, 0, 0, 0).spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() + i * 10000L;
         sprgtja sprgtja = new sprgtja(j).spr_u2594__u233E__uFEFF__u2014_/* $VF was: spr▔⌾﻿— */(8.0);
         sprhfr.spr_u2517__u253B_/* $VF was: spr┗┻ */(
            sprpkja.spr_u06E9__u2440__uFEFF__u2014_/* $VF was: spr۩⑀﻿— */(sprgtja.spr_u25A6__u233E__uFEFF__u2014_/* $VF was: spr▦⌾﻿— */(), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
         );
      } else {
         sprhfr.spr_u2517__u253B_/* $VF was: spr┗┻ */(sprpkja.spr_u2534__u2440__uFEFF__u2014_/* $VF was: spr┴⑀﻿— */(object, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
      }
   }

   public String spr_u2018__u322F__u20E0_/* $VF was: spr‘㈯⃠ */() {
      sprhfr a;
      return (a = this.spr_u2120__u253A_/* $VF was: spr℠┺ */("f", this.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null ? a.spr_u201D__u253B_/* $VF was: spr”┻ */() : "";
   }

   public String spr_u232D__u322C__u20DD_/* $VF was: spr⌭㈬⃝ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("r", "");
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "b";
      astring[1] = "e";
      astring[2] = "inlineStr";
      astring[3] = "n";
      astring[4] = "s";
      astring[5] = "str";
      spr_u201D_ = new sprvqz(astring);
   }
}
