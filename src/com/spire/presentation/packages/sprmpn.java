package com.spire.presentation.packages;


import com.spire.presentation.packages.spraep;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.spravp;
import com.spire.presentation.packages.sprbgp;
import com.spire.presentation.packages.sprcop;
import com.spire.presentation.packages.sprebp;
import com.spire.presentation.packages.sprfzo;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprgjp;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprmnn;
import com.spire.presentation.packages.spromn;
import com.spire.presentation.packages.sprpon;
import com.spire.presentation.packages.sprqjn;
import com.spire.presentation.packages.sprqt;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprrup;
import com.spire.presentation.packages.sprsto;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtqo;
import com.spire.presentation.packages.sprvqo;
import com.spire.presentation.packages.sprxcja;
import com.spire.presentation.packages.sprxsp;
import com.spire.presentation.packages.sprxun;
import java.util.Iterator;

@sprtea
public abstract class sprmpn {
   private spralq spr_u2022_;
   private int spr_u00AE_;
   private sprbgp spr_u00A9_;
   private sprmnn spr_u2019_;
   private String spr_u00B6_;
   private sprqt spr_u201C_;
   private StringBuilder spr_u2018_;
   private spralq spr_u2020_ = new spralq();
   private spralq spr_u2026_;
   private spravp spr_u203C_;
   private int spr_u201D_;
   private spralq spr_u2031_;

   @sprtea
   public void spr_u2585__u2508_/* $VF was: spr▅┈ */() {
   }

   @sprtea
   public String spr_u2243__u2508_/* $VF was: spr≃┈ */(sprfzo sprfzo) {
      return this.spr_u2103__u2507_/* $VF was: spr℃┇ */(sprfzo);
   }

   @sprtea
   public sprbgp spr_u2154__uFE3B_/* $VF was: spr⅔︻ */() {
      return this.spr_u00A9_;
   }

   public sprmpn(String s, sprqt sprqt) {
      this.spr_u2018_ = new StringBuilder();
      this.spr_u2026_ = new spralq();
      this.spr_u203C_ = new spravp();
      this.spr_u2022_ = new spralq();
      this.spr_u2031_ = new spralq();
      this.spr_u00A9_ = new sprbgp();
      if (sprqt == null) {
         throw new NullPointerException(sprxun.spr_u2156__u201C_/* $VF was: spr⅖“ */("(A-N6N8c>L3B>C4"));
      }

      this.spr_u00B6_ = s;
      this.spr_u201C_ = sprqt;
      this.spr_u2019_ = new sprmnn(100, sprqt, 5);
   }

   @sprtea
   public String spr_u252E__u2508_/* $VF was: spr┮┈ */(sprfzo sprfzo, String s) {
      sprvqo sprvqo = this.spr_u253A__u2508_/* $VF was: spr┺┈ */(sprfzo);
      StringBuilder stringbuilder = new StringBuilder();
      boolean flag = false;

      Iterator iterator;
      for (Iterator iterator1 = iterator = new sprcop(s).iterator(); iterator1.hasNext(); iterator1 = iterator) {
         int i;
         if (sprxsp.spr_u2449__u252A_/* $VF was: spr⑉┪ */(i = (Integer)iterator.next())) {
            String s1 = sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */(")x;{(117");
            Object[] aobject = new Object[1];
            boolean flag1 = true;
            aobject[0] = sprvqo.spr_u3027__u2524_/* $VF was: spr〧┤ */(i);
            sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s1, aobject);
            flag = true;
         }

         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprxun.spr_u2156__u201C_/* $VF was: spr⅖“ */("d"));
      }

      if (stringbuilder.length() > 0) {
         stringbuilder.setLength(stringbuilder.length() - 1);
      }

      return flag ? stringbuilder.toString() : "";
   }

   @sprtea
   public String spr_u201C__u2508_/* $VF was: spr“┈ */(sprfzo sprfzo, String s) {
      sprvqo sprvqo = this.spr_u253A__u2508_/* $VF was: spr┺┈ */(sprfzo);
      this.spr_u2018_.setLength(0);

      for (Object __boxedElement109 : new sprcop(s)) { int i = (Integer)__boxedElement109;
         if (sprvqo.spr_u3027__u2524_/* $VF was: spr〧┤ */(i) >= 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2018_, sprxsp.spr_u253A__u252A_/* $VF was: spr┺┪ */(i));
         }
      }

      return this.spr_u2018_.toString();
   }

   public spralq spr_u257E__u2507_/* $VF was: spr╾┇ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprmnn spr_u3028__u2507_/* $VF was: spr〨┇ */() {
      return this.spr_u2019_;
   }

   @sprtea
   public void spr_u2513__u2507_/* $VF was: spr┓┇ */(sprbgp sprbgp) {
      this.spr_u00A9_ = sprbgp;
   }

   @sprtea
   public spromn spr_u2515__u2508_/* $VF was: spr┕┈ */(byte[] abyte, sprtqo sprtqo) {
      byte[] abyte1;
      int i = sprtqo.spr_u2440__u251C_/* $VF was: spr⑀├ */(abyte1 = this.spr_u2122__u2508_/* $VF was: spr™┈ */(abyte), sprtqo);
      spromn spromn;
      if ((spromn = (spromn)this.spr_u2031_.get(i)) == null) {
         abyte = this.spr_u2019_.spr_u253D__u2507_/* $VF was: spr┽┇ */(abyte1, sprtqo);
         spromn = new spromn(this.spr_u2518__u2507_/* $VF was: spr┘┇ */(abyte), sprsto.spr_u215A__u251B_/* $VF was: spr⅚┛ */(abyte), abyte);
         this.spr_u2031_.put(i, spromn);
      }

      return spromn;
   }

   @sprtea
   public void spr_u2556__u2508_/* $VF was: spr╖┈ */(int i, String s) {
      this.spr_u201C_.spr_u251A__u2013_/* $VF was: spr┚– */(i, 5, s);
   }

   @sprtea
   public spravp spr_u2592__u2507_/* $VF was: spr▒┇ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public String spr_u257A__u2508_/* $VF was: spr╺┈ */(String s) {
      String s1;
      if ((s1 = (String)this.spr_u2020_.get(s)) != null) {
         return s1;
      }

      String s2 = sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("c%n!l+s!^117");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u201D_++;
      s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
      this.spr_u2020_.put(s, s1);
      return s1;
   }

   @sprtea
   public String spr_u252E__u2507_/* $VF was: spr┮┇ */(sprfzo sprfzo, sprpon[] asprpon, float f, boolean i) {
      sprvqo sprvqo = this.spr_u253A__u2508_/* $VF was: spr┺┈ */(sprfzo);
      StringBuilder stringbuilder = new StringBuilder();
      sprpon[] asprpon1 = asprpon;
      int j = asprpon.length;

      int k;
      for (int l1 = k = 0; l1 < j; l1 = ++k) {
         sprpon sprpon = asprpon1[k];
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spr_u25CD__u2507_/* $VF was: spr◍┇ */(sprpon));
         sprqjn[] asprqjn = sprpon.spr_u2440__u2506_/* $VF was: spr⑀┆ */();
         int l = asprqjn.length;

         int i1;
         for (int k1 = i1 = 0; k1 < l; k1 = i1) {
            sprqjn sprqjn = asprqjn[i1];
            int j1 = (Integer)sprvqo.spr_u2153__u251D_/* $VF was: spr⅓┝ */().spr_u2534_/* $VF was: spr┴ */(sprqjn.spr_u257C__u2507_/* $VF was: spr╼┇ */());
            short short1 = sprrgga.spr_u2556__u2042__uFEFF__u2014_/* $VF was: spr╖⁂﻿— */(sprqjn.spr_u2522__u2507_/* $VF was: spr┢┇ */(), (short)0);
            String s = sprxun.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0010\"\f$\u0011\"[m]d");
            Object[] aobject = new Object[3];
            boolean flag = true;
            aobject[0] = j1;
            aobject[1] = spr_u2326__u2508_/* $VF was: spr⌦┈ */(short1, sprfzo);
            String s1 = spr_u232D__u2508_/* $VF was: spr⌭┈ */(sprqjn, sprfzo, (boolean)i);
            i1++;
            aobject[2] = s1;
            sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s, aobject);
         }
      }

      if (stringbuilder.length() > 0) {
         stringbuilder.setLength(stringbuilder.length() - 1);
      }

      return stringbuilder.toString();
   }

   @sprtea
   public void spr_u2540__u2508_/* $VF was: spr╀┈ */(sprfzo sprfzo, sprpon[] asprpon) {
      sprvqo sprvqo = this.spr_u253A__u2508_/* $VF was: spr┺┈ */(sprfzo);
      sprpon[] asprpon1 = asprpon;
      int i = asprpon.length;

      int j;
      for (int k1 = j = 0; k1 < i; k1 = ++j) {
         sprpon sprpon;
         sprqjn[] asprqjn;
         int k = (asprqjn = (sprpon = asprpon1[j]).spr_u2440__u2506_/* $VF was: spr⑀┆ */()).length;

         int l;
         for (int j1 = l = 0; j1 < k; j1 = ++l) {
            sprqjn sprqjn = asprqjn[l];
            int i1 = sprvqo.spr_u2018__u2525_/* $VF was: spr‘┥ */(sprqjn.spr_u257C__u2507_/* $VF was: spr╼┇ */());
            if (sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */().length == 1 && sprpon.spr_u2440__u2506_/* $VF was: spr⑀┆ */().length == 1) {
               sprvqo.spr_u2327__u251D_/* $VF was: spr⌧┝ */(sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */()[0], i1);
            }
         }
      }
   }

   private sprvqo spr_u253A__u2508_(sprfzo arg0) {
      String var2 = this.spr_u2103__u2507_(arg0);
      sprvqo var3;
      if ((var3 = (sprvqo)this.spr_u203C_.spr_u2447__u00A9_(var2)) == null) {
         var3 = arg0.spr_u00AC__u2524_(false);
         this.spr_u203C_.spr_u257A__u00AC_(var2, var3);
      }

      return var3;
   }

   private /* synthetic */ String spr_u2103__u2507_(sprfzo arg0) {
        String string = (String)this.spr_u2026_.get((Object)arg0.spr_u2159__u251C_());
        if (string == null) {
            Object[] objectArray = new Object[2];
            objectArray[0] = arg0.spr_u2159__u251C_();
            objectArray[1] = arg0.spr_u2156__u00AE_();
            sprlzia sprlzia2 = sprgjp.spr_u2593__u2520_((Object[])objectArray);
            String string2 = sprxcja.spr_u2156__u201C_((String)"%e>u,");
            String string3 = sprlzia2.spr_u21C6__u2030_(sprxun.spr_u2156__u201C_((String)"\u001b"));
            Object[] objectArray2 = new Object[2];
            objectArray2[0] = string3;
            objectArray2[1] = string2;
            string = this.spr_u2026__u2508_(sprraia.spr_u215C__u2031__uFEFF__u2014_((String)sprxcja.spr_u2156__u201C_((String)"117/107"), (Object[])objectArray2));
            this.spr_u2026_.spr_u2545__u00AC_((Object)arg0.spr_u2159__u251C_(), (Object)string);
        }
        return string;
    }

   private String spr_u2026__u2508_(String value) { return sprrup.spr_u2526__u252A_(this.spr_u00B6_, value); }

   private static java.lang.String spr_u2326__u2508_(int arg0, com.spire.presentation.packages.sprfzo arg1) {
      float recoveredValue0 = (float)(arg0);
      float recoveredValue1 = (recoveredValue0 * 100.0F);
      int recoveredValue2 = ((com.spire.presentation.packages.sprfzo)(arg1)).spr_u224C__u2524_();
      float recoveredValue3 = (float)(recoveredValue2);
      float recoveredValue4 = (recoveredValue1 / recoveredValue3);
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue4));
      return (java.lang.String)(recoveredValue5);
   }

   private byte[] spr_u2122__u2508_(byte[] arg0) {
      int recoveredValue0 = ((java.lang.Object)(arg0)).hashCode();
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spralq recoveredValue2 = this.spr_u2022_;
      java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(recoveredValue1));
      java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.spralq)(recoveredValue2)).get((java.lang.Object)(recoveredValue3));
      byte[] recoveredValue5 = (byte[])(recoveredValue4);
      byte[] recoveredValue6 = (byte[])(recoveredValue5);
      byte[] recoveredValue7 = recoveredValue6;
      if (recoveredValue6 != null) {
         return (byte[])(recoveredValue7);
      } else {
         com.spire.presentation.packages.sprmnn recoveredValue8 = this.spr_u2019_;
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprmnn)(recoveredValue8)).spr_u2586__u2508_((byte[])(arg0));
         byte[] recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.spralq recoveredValue11 = this.spr_u2022_;
         java.lang.Integer recoveredValue12 = java.lang.Integer.valueOf((int)(recoveredValue1));
         java.lang.Object recoveredValue13 = ((com.spire.presentation.packages.spralq)(recoveredValue11)).put((java.lang.Object)(recoveredValue12), (java.lang.Object)(recoveredValue10));
         return (byte[])(recoveredValue10);
      }
   }

   private java.lang.String spr_u2518__u2507_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprsto.spr_u253A__u251B_((byte[])(arg0));
      int recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "h'`-d117/107";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.Object[] recoveredValue4 = new java.lang.Object[2];
      int recoveredValue5 = this.spr_u2526__u2507_();
      java.lang.Integer recoveredValue6 = java.lang.Integer.valueOf((int)(recoveredValue5));
      ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue6;
      java.lang.String recoveredValue7 = com.spire.presentation.packages.spraep.spr_u257A__u2521_((int)(recoveredValue1));
      ((java.lang.Object[])(recoveredValue4))[1] = recoveredValue7;
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue3), (java.lang.Object[])(recoveredValue4));
      java.lang.String recoveredValue9 = recoveredValue8;
      java.lang.String recoveredValue10 = this.spr_u2026__u2508_((java.lang.String)(recoveredValue9));
      return (java.lang.String)(recoveredValue10);
   }

   private static java.lang.String spr_u232D__u2508_(com.spire.presentation.packages.sprqjn arg0, com.spire.presentation.packages.sprfzo arg1, boolean arg2) {
      short recoveredValue0 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u250A__u2508_();
      if (recoveredValue0 != 0) {
         java.lang.String recoveredValue1 = "\f$\u0010\"\f$\u0011\"";
         java.lang.String recoveredValue2 = com.spire.presentation.packages.sprxun.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
         java.lang.Object[] recoveredValue3 = new java.lang.Object[2];
         if ((arg2 ? 1 : 0) == 0) {
            short recoveredValue4 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u250A__u2508_();
            java.lang.String recoveredValue5 = com.spire.presentation.packages.sprmpn.spr_u2326__u2508_((int)(recoveredValue4), (com.spire.presentation.packages.sprfzo)(arg1));
            ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue5;
            short recoveredValue6 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u2500__u2508_();
            java.lang.String recoveredValue7 = com.spire.presentation.packages.sprmpn.spr_u2326__u2508_((int)(recoveredValue6), (com.spire.presentation.packages.sprfzo)(arg1));
            ((java.lang.Object[])(recoveredValue3))[1] = recoveredValue7;
            java.lang.String recoveredValue8 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue2), (java.lang.Object[])(recoveredValue3));
            return (java.lang.String)(recoveredValue8);
         } else {
            short recoveredValue9 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u250A__u2508_();
            int recoveredValue10 = -(recoveredValue9);
            java.lang.String recoveredValue11 = com.spire.presentation.packages.sprmpn.spr_u2326__u2508_((int)(recoveredValue10), (com.spire.presentation.packages.sprfzo)(arg1));
            ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue11;
            short recoveredValue12 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u2500__u2508_();
            java.lang.String recoveredValue13 = com.spire.presentation.packages.sprmpn.spr_u2326__u2508_((int)(recoveredValue12), (com.spire.presentation.packages.sprfzo)(arg1));
            ((java.lang.Object[])(recoveredValue3))[1] = recoveredValue13;
            java.lang.String recoveredValue14 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue2), (java.lang.Object[])(recoveredValue3));
            return (java.lang.String)(recoveredValue14);
         }
      } else {
         short recoveredValue15 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u2500__u2508_();
         if (!(recoveredValue15 != 0)) {
            java.lang.String recoveredValue16 = "";
            return (java.lang.String)(recoveredValue16);
         }
         java.lang.String recoveredValue17 = "\f$\u0010\"\f$\u0011\"";
         java.lang.String recoveredValue18 = com.spire.presentation.packages.sprxun.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
         java.lang.Object[] recoveredValue19 = new java.lang.Object[2];
         if ((arg2 ? 1 : 0) == 0) {
            short recoveredValue20 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u250A__u2508_();
            java.lang.String recoveredValue21 = com.spire.presentation.packages.sprmpn.spr_u2326__u2508_((int)(recoveredValue20), (com.spire.presentation.packages.sprfzo)(arg1));
            ((java.lang.Object[])(recoveredValue19))[0] = recoveredValue21;
            short recoveredValue22 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u2500__u2508_();
            java.lang.String recoveredValue23 = com.spire.presentation.packages.sprmpn.spr_u2326__u2508_((int)(recoveredValue22), (com.spire.presentation.packages.sprfzo)(arg1));
            ((java.lang.Object[])(recoveredValue19))[1] = recoveredValue23;
            java.lang.String recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue18), (java.lang.Object[])(recoveredValue19));
            return (java.lang.String)(recoveredValue24);
         } else {
            short recoveredValue25 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u250A__u2508_();
            int recoveredValue26 = -(recoveredValue25);
            java.lang.String recoveredValue27 = com.spire.presentation.packages.sprmpn.spr_u2326__u2508_((int)(recoveredValue26), (com.spire.presentation.packages.sprfzo)(arg1));
            ((java.lang.Object[])(recoveredValue19))[0] = recoveredValue27;
            short recoveredValue28 = ((com.spire.presentation.packages.sprqjn)(arg0)).spr_u2500__u2508_();
            java.lang.String recoveredValue29 = com.spire.presentation.packages.sprmpn.spr_u2326__u2508_((int)(recoveredValue28), (com.spire.presentation.packages.sprfzo)(arg1));
            ((java.lang.Object[])(recoveredValue19))[1] = recoveredValue29;
            java.lang.String recoveredValue30 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue18), (java.lang.Object[])(recoveredValue19));
            return (java.lang.String)(recoveredValue30);
         }
      }
   }

   private int spr_u2526__u2507_() {
      int recoveredValue0 = this.spr_u00AE_;
      int recoveredValue1 = (recoveredValue0 + 1);
      this.spr_u00AE_ = recoveredValue1;
      return (int)(recoveredValue1);
   }

   private static java.lang.String spr_u25CD__u2507_(com.spire.presentation.packages.sprpon arg0) {
      int recoveredValue0 = 0;
      java.lang.Integer[] recoveredValue1 = ((com.spire.presentation.packages.sprpon)(arg0)).spr_u2158__u2507_();
      java.lang.Integer[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue0);
      int recoveredValue7 = (int)(recoveredValue5);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= recoveredValue4) {
            if (recoveredValue6 != 1) {
               java.lang.String recoveredValue10 = "bzz|pz{|c";
               java.lang.String recoveredValue11 = com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
               java.lang.Object[] recoveredValue12 = new java.lang.Object[2];
               java.lang.Integer recoveredValue13 = java.lang.Integer.valueOf((int)(recoveredValue6));
               ((java.lang.Object[])(recoveredValue12))[0] = recoveredValue13;
               com.spire.presentation.packages.sprqjn[] recoveredValue14 = ((com.spire.presentation.packages.sprpon)(arg0)).spr_u2440__u2506_();
               int recoveredValue15 = recoveredValue14.length;
               java.lang.Integer recoveredValue16 = java.lang.Integer.valueOf((int)(recoveredValue15));
               ((java.lang.Object[])(recoveredValue12))[1] = recoveredValue16;
               java.lang.String recoveredValue17 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue11), (java.lang.Object[])(recoveredValue12));
               return (java.lang.String)(recoveredValue17);
            } else {
               com.spire.presentation.packages.sprqjn[] recoveredValue18 = ((com.spire.presentation.packages.sprpon)(arg0)).spr_u2440__u2506_();
               int recoveredValue19 = recoveredValue18.length;
               if (!(recoveredValue19 != 1)) {
                  java.lang.String recoveredValue20 = "";
                  return (java.lang.String)(recoveredValue20);
               }
               java.lang.String recoveredValue21 = "bzz|pz{|c";
               java.lang.String recoveredValue22 = com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
               java.lang.Object[] recoveredValue23 = new java.lang.Object[2];
               java.lang.Integer recoveredValue24 = java.lang.Integer.valueOf((int)(recoveredValue6));
               ((java.lang.Object[])(recoveredValue23))[0] = recoveredValue24;
               com.spire.presentation.packages.sprqjn[] recoveredValue25 = ((com.spire.presentation.packages.sprpon)(arg0)).spr_u2440__u2506_();
               int recoveredValue26 = recoveredValue25.length;
               java.lang.Integer recoveredValue27 = java.lang.Integer.valueOf((int)(recoveredValue26));
               ((java.lang.Object[])(recoveredValue23))[1] = recoveredValue27;
               java.lang.String recoveredValue28 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue22), (java.lang.Object[])(recoveredValue23));
               return (java.lang.String)(recoveredValue28);
            }
         } else {
            int recoveredValue29 = recoveredValue6 + (1);
            java.lang.Integer recoveredValue30 = recoveredValue2[recoveredValue7];
            int recoveredValue31 = ((java.lang.Integer)(recoveredValue30)).intValue();
            int recoveredValue32 = recoveredValue31;
            boolean recoveredValue33 = com.spire.presentation.packages.sprxsp.spr_u2449__u252A_((int)(recoveredValue32));
            if ((recoveredValue33 ? 1 : 0) == 0) {
               int recoveredValue34 = recoveredValue7 + (1);
               int recoveredValue35 = (int)(recoveredValue29);
               int recoveredValue36 = (int)(recoveredValue34);
               int recoveredValue37 = (int)(recoveredValue34);
               recoveredValue6 = recoveredValue35;
               recoveredValue7 = recoveredValue36;
               recoveredValue8 = recoveredValue37;
               continue looprecoveredValue9;
            } else {
               int recoveredValue38 = recoveredValue29 + (1);
               int recoveredValue39 = recoveredValue7 + (1);
               int recoveredValue40 = (int)(recoveredValue38);
               int recoveredValue41 = (int)(recoveredValue39);
               int recoveredValue42 = (int)(recoveredValue39);
               recoveredValue6 = recoveredValue40;
               recoveredValue7 = recoveredValue41;
               recoveredValue8 = recoveredValue42;
               continue looprecoveredValue9;
            }
         }
      }
   }
}
