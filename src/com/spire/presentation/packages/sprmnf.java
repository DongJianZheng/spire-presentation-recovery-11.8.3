package com.spire.presentation.packages;


import com.spire.presentation.packages.spravy;
import com.spire.presentation.packages.sprcn;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprllf;
import com.spire.presentation.packages.sprmi;
import com.spire.presentation.packages.sprplf;
import com.spire.presentation.packages.sprqmn;
import com.spire.presentation.packages.sprqw;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprwif;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class sprmnf extends Provider implements sprmi {
   public static final sprqw spr_u2022_ = null;
   private static String spr_u00AE_ = "BouncyCastle Post-Quantum Security Provider v1.75";
   private static final Map spr_u00A9_ = new HashMap();
   private static final String spr_u2019_ = "com.spire.psmodel.security.pqc.jcajce.provider.";
   private static final String[] spr_u00B6_;
   public static String spr_u201C_ = "BCPQC";

   @Override
   public void spr_u232C__u00AC_/* $VF was: spr⌬¬ */(String s, String s1, Map<String, String> map) {
      this.spr_u232E_/* $VF was: spr⌮ */(s, s1);
      this.spr_u2503__u2013_/* $VF was: spr┃– */(s, map);
   }

   @Override
   public sprcn spr_u00A9__u00AC_/* $VF was: spr©¬ */(sprlem sprlem) {
      return (sprcn)spr_u00A9_.get(sprlem);
   }

   @Override
   public void spr_u2103__uFEFF__u2014_/* $VF was: spr℃﻿— */(String s, sprlem sprlem, String s1, Map<String, String> map) {
      this.spr_u25A1__u2013_/* $VF was: spr□– */(s, sprlem, s1);
      this.spr_u2503__u2013_/* $VF was: spr┃– */(s + "." + sprlem, map);
      this.spr_u2503__u2013_/* $VF was: spr┃– */(
         new StringBuilder().insert(0, s).append(sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0016\r\u001dj")).append(sprlem).toString(), map
      );
   }

   @Override
   public boolean spr_u233E_/* $VF was: spr⌾ */(String s, String s1) {
      return this.containsKey(s + "." + s1)
         || this.containsKey(
            new StringBuilder().insert(0, spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */(")V\u000f\u0014)V\u0001[\u001b\u0014")).append(s).append(".").append(s1).toString()
         );
   }

   public sprmnf() {
      super(spr_u201C_, 1.75, spr_u00AE_);
      AccessController.doPrivileged(new sprwif(this));
   }

   public static PublicKey spr_u2440__u222F_/* $VF was: spr⑀∯ */(sprvhm sprvhm) throws IOException {
      sprcn sprcn;
      return (sprcn = spr_u2159__u222F_/* $VF was: spr⅙∯ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())) == null
         ? null
         : sprcn.spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm);
   }

   static {
      String[] astring = new String[17];
      boolean flag = true;
      astring[0] = sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\t\f\u0010\n\u001a\u0017");
      astring[1] = spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v%i");
      astring[2] = sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\f");
      astring[3] = spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0w;i");
      astring[4] = sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\t\f\u0010\n\u001a\u0017\t(,7");
      astring[5] = spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("+w+\u007f");
      astring[6] = sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002++=+");
      astring[7] = spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("i)x-h");
      astring[8] = sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t-:*0'");
      astring[9] = spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&n:o");
      astring[10] = sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f%5'6*");
      astring[11] = spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0011X\rH");
      astring[12] = sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00000(001-,)");
      astring[13] = spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("t<h=j\u001aS\u0005_");
      astring[14] = sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\r\u0012\u0001");
      astring[15] = spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("r9y");
      astring[16] = sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00168-7&63");
      spr_u00B6_ = astring;
   }

   public static java.lang.Class spr_u2023__u222F_(java.lang.Class arg0, java.lang.String arg1) {
      try {
         java.lang.ClassLoader recoveredValue0 = ((java.lang.Class)(arg0)).getClassLoader();
         java.lang.ClassLoader recoveredValue1 = recoveredValue0;
         if (!(recoveredValue0 == null)) {
            java.lang.Class recoveredValue2 = ((java.lang.ClassLoader)(recoveredValue1)).loadClass((java.lang.String)(arg1));
            return (java.lang.Class)(recoveredValue2);
         }
         com.spire.presentation.packages.sprllf recoveredValue4 = new com.spire.presentation.packages.sprllf((java.lang.String)(arg1));
         java.lang.Object recoveredValue5 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue4));
         java.lang.Class recoveredValue6 = (java.lang.Class)((java.lang.Object)(recoveredValue5));
         return (java.lang.Class)(recoveredValue6);
      } catch (java.lang.ClassNotFoundException recoveredValue7) {
         return (java.lang.Class)(null);
      }
   }

   @Override
   public void spr_u246B_/* $VF was: spr⑫ */(String s, Object object) {
      synchronized (spr_u2022_) {
         ;
      }
   }

   @Override
   public void spr_u232E_/* $VF was: spr⌮ */(String s, String s1) {
      if (this.containsKey(s)) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fO\u0018V\u0001Y\tN\r\u001a\u0018H\u0007L\u0001^\rHHQ\rCH\u0012"))
               .append(s)
               .append(sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("my\"617 "))
               .toString()
         );
      }

      this.put(s, s1);
   }

   @Override
   public void spr_u2503__u2013_/* $VF was: spr┃– */(String s, Map<String, String> map) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = map.keySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         String s1 = (String)iterator.next();
         String s2 = new StringBuilder().insert(0, s).append(" ").append(s1).toString();
         if (this.containsKey(s2)) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("=1)(0'80<d)6620 <6y%-0+-;1-!y/<=yl"))
                  .append(s2)
                  .append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013H\\\u0007O\u0006^"))
                  .toString()
            );
         }

         this.put(s2, map.get(s1));
      }
   }

   @Override
   public void spr_u25A1__u2013_/* $VF was: spr□– */(String s, sprlem sprlem, String s1) {
      if (!this.containsKey(s + "." + s1)) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("4+-4%+=y/<=yl"))
               .append(s)
               .append(".")
               .append(s1)
               .append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013HT\u0007NH\\\u0007O\u0006^"))
               .toString()
         );
      }

      this.spr_u232E_/* $VF was: spr⌮ */(new StringBuilder().insert(0, s).append(".").append(sprlem).toString(), s1);
      this.spr_u232E_/* $VF was: spr⌮ */(new StringBuilder().insert(0, s).append(sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0016\r\u001dj")).append(sprlem).toString(), s1);
   }

   public static PrivateKey spr_u2590__u222F_/* $VF was: spr▐∯ */(sprcom sprcom) throws IOException {
      sprcn sprcn;
      return (sprcn = spr_u2159__u222F_/* $VF was: spr⅙∯ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())) == null
         ? null
         : sprcn.spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom);
   }

   @Override
   public void spr_u222E__u00AC_/* $VF was: spr∮¬ */(sprlem sprlem, sprcn sprcn) {
      synchronized (spr_u00A9_) {
         spr_u00A9_.put(sprlem, sprcn);
      }
   }

   private static /* synthetic */ sprcn spr_u2159__u222F_(sprlem arg0) {
        Map map = spr_u00A9_;
        // MONITORENTER : map
        // MONITOREXIT : map
        return (sprcn)spr_u00A9_.get(arg0);
    }

   public static void spr_u2517__u222F_(com.spire.presentation.packages.sprmnf arg0) {
      arg0.spr_u2527__u2046_();
      return;
   }

   private void spr_u2527__u2046_() {
      java.lang.String recoveredValue0 = "com.spire.psmodel.security.pqc.jcajce.provider.";
      java.lang.String[] recoveredValue1 = com.spire.presentation.packages.sprmnf.spr_u00B6_;
      this.spr_u3020__u2046_((java.lang.String)(recoveredValue0), (java.lang.String[])(recoveredValue1));
      return;
   }

   private void spr_u3020__u2046_(java.lang.String arg0, java.lang.String[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg1.length;
         if (recoveredValue2 == recoveredValue4) {
            return;
         } else {
            java.lang.Class recoveredValue5 = com.spire.presentation.packages.sprmnf.class;
            java.lang.StringBuilder recoveredValue7 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue8 = ((java.lang.StringBuilder)(recoveredValue7)).insert((int)(0), (java.lang.String)(arg0));
            java.lang.String recoveredValue9 = arg1[recoveredValue1];
            java.lang.StringBuilder recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue8)).append((java.lang.String)(recoveredValue9));
            java.lang.String recoveredValue11 = "\u001e%[\u0018J\u0001T\u000fI";
            java.lang.String recoveredValue12 = com.spire.presentation.packages.spravy.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
            java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue10)).append((java.lang.String)(recoveredValue12));
            java.lang.String recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue13)).toString();
            java.lang.Class recoveredValue15 = com.spire.presentation.packages.sprmnf.spr_u2023__u222F_((java.lang.Class)(recoveredValue5), (java.lang.String)(recoveredValue14));
            java.lang.Class recoveredValue16 = recoveredValue15;
            if (recoveredValue15 == null) {
               int recoveredValue17 = recoveredValue1 + (1);
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(recoveredValue17);
               recoveredValue1 = recoveredValue18;
               recoveredValue2 = recoveredValue19;
               continue looprecoveredValue3;
            } else {
               tryExitrecoveredValue20: {
         try {
                  java.lang.Object recoveredValue21 = ((java.lang.Class)(recoveredValue16)).newInstance();
                  com.spire.presentation.packages.sprplf recoveredValue22 = (com.spire.presentation.packages.sprplf)((java.lang.Object)(recoveredValue21));
                  ((com.spire.presentation.packages.sprplf)(recoveredValue22)).spr_u2533__u222F_((com.spire.presentation.packages.sprmi)(this));
                  
                  break tryExitrecoveredValue20;
               } catch (java.lang.Exception recoveredValue24) {
                  java.lang.InternalError recoveredValue39 = new java.lang.InternalError((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqmn.spr_u2156__u201C_((java.lang.String)((":%7*60y'+!80<d0**08*:!y+?d"))))))))).append((java.lang.String)(arg0))))).append((java.lang.String)((arg1[recoveredValue1])))))).append((java.lang.String)((com.spire.presentation.packages.spravy.spr_u2156__u201C_((java.lang.String)(("Lw\tJ\u0018S\u0006]\u001b\u001aR\u001a"))))))))).append((java.lang.Object)(recoveredValue24))))).toString())));
                  throw recoveredValue39;
               }
               }
               int recoveredValue40 = recoveredValue1 + (1);
               int recoveredValue41 = (int)(recoveredValue40);
               int recoveredValue42 = (int)(recoveredValue40);
               recoveredValue1 = recoveredValue41;
               recoveredValue2 = recoveredValue42;
               continue looprecoveredValue3;
            }
         }
      }
   }
}
