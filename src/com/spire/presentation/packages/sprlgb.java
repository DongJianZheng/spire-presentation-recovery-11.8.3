package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;

public class sprlgb extends Provider implements sprr {
   private static final Map spr_u00A9_ = new HashMap();
   private static final String[] spr_u2019_;
   private static String spr_u00B6_ = "BouncyCastle Post-Quantum Security Provider v1.50";
   public static String spr_u201C_ = "BCPQC";
   public static final sprwc spr_u2018_ = null;
   private static final String spr_u2020_ = "org.bouncycastle.pqc.jcajce.provider.";

   public static PrivateKey spr_u2018__u2046_/* $VF was: spr‘⁆ */(sprmke sprmke) throws IOException {
      sprj sprj;
      return (sprj = (sprj)spr_u00A9_.get(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())) == null ? null : sprj.spr_u2328_/* $VF was: spr⌨ */(sprmke);
   }

   @Override
   public boolean spr_u233E_/* $VF was: spr⌾ */(String s, String s1) {
      return this.containsKey(s + "." + s1)
         || this.containsKey(new StringBuilder().insert(0, sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */("H!ncH!`,zc")).append(s).append(".").append(s1).toString());
   }

   public static PublicKey spr_u322E__u20DE__u2046_/* $VF was: spr㈮⃞⁆ */(sprdce sprdce) throws IOException {
      sprj sprj;
      return (sprj = (sprj)spr_u00A9_.get(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())) == null ? null : sprj.spr_u233B_/* $VF was: spr⌻ */(sprdce);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0018\u007f\u0017t\u0016a");
      astring[1] = sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */("D.L!`(j(");
      spr_u2019_ = astring;
   }

   @Override
   public void spr_u232E_/* $VF was: spr⌮ */(String s, String s1) {
      if (this.containsKey(s)) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dc\tz\u0010u\u0018b\u001c6\td\u0016`\u0010r\u001cdY}\u001coY>"))
               .append(s)
               .append(sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */("d)+f8g)"))
               .toString()
         );
      }

      this.put(s, s1);
   }

   @Override
   public void spr_u2501_/* $VF was: spr━ */(sprtzd sprtzd, sprj sprj) {
      spr_u00A9_.put(sprtzd, sprj);
   }

   @Override
   public void spr_u246B_/* $VF was: spr⑫ */(String s, Object object) {
      synchronized (spr_u2018_) {
         ;
      }
   }

   public sprlgb() {
      super(spr_u201C_, 1.5, spr_u00B6_);
      AccessController.doPrivileged(new sprcgb(this));
   }

   public static void spr_u233C__u2046_(com.spire.presentation.packages.sprlgb arg0) {
      arg0.spr_u2527__u2046_();
      return;
   }

   private void spr_u2527__u2046_() {
      java.lang.String recoveredValue0 = "org.bouncycastle.pqc.jcajce.provider.";
      java.lang.String[] recoveredValue1 = com.spire.presentation.packages.sprlgb.spr_u2019_;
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
            java.lang.Object recoveredValue5 = null;
            java.lang.Class recoveredValue6 = (java.lang.Class)((java.lang.Class)(recoveredValue5));
            java.lang.Class recoveredValue39;
            java.lang.ClassLoader recoveredValue40;
            java.lang.Class recoveredValue41;
            java.lang.Object recoveredValue42;
            tryExitrecoveredValue7: {
      tryExitrecoveredValue8: {
      try {
               java.lang.Class recoveredValue9 = ((java.lang.Object)(this)).getClass();
               java.lang.ClassLoader recoveredValue10 = ((java.lang.Class)(recoveredValue9)).getClassLoader();
               java.lang.ClassLoader recoveredValue11 = recoveredValue10;
               if (recoveredValue10 == null) {
                  java.lang.StringBuilder recoveredValue13 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue13)).insert((int)(0), (java.lang.String)(arg0));
                  java.lang.String recoveredValue15 = arg1[recoveredValue1];
                  java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue14)).append((java.lang.String)(recoveredValue15));
                  java.lang.String recoveredValue17 = "iD,y=`#n>";
                  java.lang.String recoveredValue18 = com.spire.presentation.packages.sprose.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
                  java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue16)).append((java.lang.String)(recoveredValue18));
                  java.lang.String recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue19)).toString();
                  java.lang.Class recoveredValue21 = java.lang.Class.forName((java.lang.String)(recoveredValue20));
                  java.lang.Class recoveredValue22 = recoveredValue21;
                  recoveredValue6 = (java.lang.Class)(recoveredValue22);
                  recoveredValue39 = (java.lang.Class)(recoveredValue22);
      recoveredValue40 = (java.lang.ClassLoader)(recoveredValue11);
                  break tryExitrecoveredValue7;
               } else {
                  java.lang.StringBuilder recoveredValue25 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue25)).append((java.lang.String)(arg0));
                  java.lang.String recoveredValue27 = arg1[recoveredValue1];
                  java.lang.StringBuilder recoveredValue28 = ((java.lang.StringBuilder)(recoveredValue26)).append((java.lang.String)(recoveredValue27));
                  java.lang.String recoveredValue29 = "24w\tf\u0010x\u001ee";
                  java.lang.String recoveredValue30 = com.spire.presentation.packages.sprykaa.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
                  java.lang.StringBuilder recoveredValue31 = ((java.lang.StringBuilder)(recoveredValue28)).append((java.lang.String)(recoveredValue30));
                  java.lang.String recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue31)).toString();
                  java.lang.Class recoveredValue33 = ((java.lang.ClassLoader)(recoveredValue11)).loadClass((java.lang.String)(recoveredValue32));
                  java.lang.Class recoveredValue34 = recoveredValue33;
                  recoveredValue6 = (java.lang.Class)(recoveredValue34);
                  recoveredValue41 = (java.lang.Class)(recoveredValue34);
      recoveredValue42 = (java.lang.Object)(recoveredValue11);
                  break tryExitrecoveredValue8;
               }
            } catch (java.lang.ClassNotFoundException recoveredValue36) {
               java.lang.Class recoveredValue37 = recoveredValue6;
               recoveredValue41 = (java.lang.Class)(recoveredValue37);
      recoveredValue42 = (java.lang.Object)(recoveredValue36);
               break tryExitrecoveredValue8;
            }
            }
            joinrecoveredValue43: {
      if (recoveredValue41 == null) {
               
               break joinrecoveredValue43;
            } else {
               tryExitrecoveredValue45: {
         try {
                  java.lang.Object recoveredValue46 = ((java.lang.Class)(recoveredValue41)).newInstance();
                  com.spire.presentation.packages.sprydb recoveredValue47 = (com.spire.presentation.packages.sprydb)((java.lang.Object)(recoveredValue46));
                  ((com.spire.presentation.packages.sprydb)(recoveredValue47)).spr_u2157__u2020_((com.spire.presentation.packages.sprr)(this));
                  
                  break tryExitrecoveredValue45;
               } catch (java.lang.Exception recoveredValue49) {
                  java.lang.InternalError recoveredValue64 = new java.lang.InternalError((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprykaa.spr_u2156__u201C_((java.lang.String)(("\u001aw\u0017x\u0016bYu\u000bs\u0018b\u001c6\u0010x\nb\u0018x\u001asYy\u001f6"))))))))).append((java.lang.String)(arg0))))).append((java.lang.String)((arg1[recoveredValue1])))))).append((java.lang.String)((com.spire.presentation.packages.sprose.spr_u2156__u201C_((java.lang.String)(("-\u0000h=y$g*zm3m"))))))))).append((java.lang.Object)(recoveredValue49))))).toString())));
                  throw recoveredValue64;
               }
               }
               
               break joinrecoveredValue43;
            }
            }
            int recoveredValue66 = recoveredValue1 + (1);
            int recoveredValue67 = (int)(recoveredValue66);
            int recoveredValue68 = (int)(recoveredValue66);
            recoveredValue1 = recoveredValue67;
            recoveredValue2 = recoveredValue68;
            continue looprecoveredValue3;
      
            }
            joinrecoveredValue69: {
      if (recoveredValue39 == null) {
               
               break joinrecoveredValue69;
            } else {
               tryExitrecoveredValue71: {
         try {
                  java.lang.Object recoveredValue72 = ((java.lang.Class)(recoveredValue39)).newInstance();
                  com.spire.presentation.packages.sprydb recoveredValue73 = (com.spire.presentation.packages.sprydb)((java.lang.Object)(recoveredValue72));
                  ((com.spire.presentation.packages.sprydb)(recoveredValue73)).spr_u2157__u2020_((com.spire.presentation.packages.sprr)(this));
                  
                  break tryExitrecoveredValue71;
               } catch (java.lang.Exception recoveredValue75) {
                  java.lang.InternalError recoveredValue90 = new java.lang.InternalError((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprykaa.spr_u2156__u201C_((java.lang.String)(("\u001aw\u0017x\u0016bYu\u000bs\u0018b\u001c6\u0010x\nb\u0018x\u001asYy\u001f6"))))))))).append((java.lang.String)(arg0))))).append((java.lang.String)((arg1[recoveredValue1])))))).append((java.lang.String)((com.spire.presentation.packages.sprose.spr_u2156__u201C_((java.lang.String)(("-\u0000h=y$g*zm3m"))))))))).append((java.lang.Object)(recoveredValue75))))).toString())));
                  throw recoveredValue90;
               }
               }
               
               break joinrecoveredValue69;
            }
            }
            int recoveredValue92 = recoveredValue1 + (1);
            int recoveredValue93 = (int)(recoveredValue92);
            int recoveredValue94 = (int)(recoveredValue92);
            recoveredValue1 = recoveredValue93;
            recoveredValue2 = recoveredValue94;
            continue looprecoveredValue3;
         }
      }
   }
}
