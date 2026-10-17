package com.spire.presentation.packages;

import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public abstract class sprqbl implements sproy {
   private PrivateKey spr_u2018_;
   public boolean spr_u2020_;
   public sprdul spr_u2026_ = new sprdul(new sprjrl());
   public sprdul spr_u203C_ = this.spr_u2026_;
   public Map spr_u201D_ = new HashMap();
   public boolean spr_u2031_;

   public sprqbl spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlem sprlem, String s) {
      this.spr_u201D_.put(sprlem, s);
      return this;
   }

   public sprqbl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprdul(new sprdhl(provider));
      this.spr_u203C_ = this.spr_u2026_;
      return this;
   }

   public sprqbl(PrivateKey privatekey) {
      this.spr_u2020_ = false;
      this.spr_u2018_ = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
   }

      public java.security.Key spr_u2519__u246B_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2) throws com.spire.presentation.packages.sprlyl {
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
      com.spire.presentation.packages.sprytm recoveredValue1 = com.spire.presentation.packages.sprytm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprytm recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprdul recoveredValue3 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u2026_;
      java.security.PrivateKey recoveredValue4 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u2018_;
      com.spire.presentation.packages.sprnng recoveredValue5 = ((com.spire.presentation.packages.sprdul)(recoveredValue3)).spr_u322B__u20E1__u2013_((com.spire.presentation.packages.sprddm)(arg0), (java.security.PrivateKey)(recoveredValue4));
      com.spire.presentation.packages.sprujl recoveredValue6 = (com.spire.presentation.packages.sprujl)((java.lang.Object)(recoveredValue5));
      com.spire.presentation.packages.sprujl recoveredValue7 = recoveredValue6;
      java.util.Map recoveredValue8 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u201D_;
      boolean recoveredValue9 = ((java.util.Map)(recoveredValue8)).isEmpty();
      if ((recoveredValue9 ? 1 : 0) != 0) {
         try {
            com.spire.presentation.packages.sprdul recoveredValue10 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u2026_;
            com.spire.presentation.packages.sprlem recoveredValue11 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
            com.spire.presentation.packages.sprnfg recoveredValue12 = ((com.spire.presentation.packages.sprujl)(recoveredValue7)).spr_u2326__u2013_((com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2));
            java.security.Key recoveredValue13 = ((com.spire.presentation.packages.sprdul)(recoveredValue10)).spr_u2583__u244A_((com.spire.presentation.packages.sprlem)(recoveredValue11), (com.spire.presentation.packages.sprnfg)(recoveredValue12));
            java.security.Key recoveredValue14 = recoveredValue13;
            boolean recoveredValue15 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u2020_;
            joinrecoveredValue16: {
      if ((recoveredValue15 ? 1 : 0) == 0) {
               
               break joinrecoveredValue16;
            } else {
               com.spire.presentation.packages.sprdul recoveredValue18 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u2026_;
               ((com.spire.presentation.packages.sprdul)(recoveredValue18)).spr_u00A9__u246B_((com.spire.presentation.packages.sprddm)(arg1), (java.security.Key)(recoveredValue14));
               
               break joinrecoveredValue16;
            }
            }
            return (java.security.Key)(recoveredValue14);
         } catch (com.spire.presentation.packages.spryhg recoveredValue20) {
            com.spire.presentation.packages.sprlyl recoveredValue30 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprknp.spr_u2156__u201C_((java.lang.String)(("AlGqT`M{J4QzSfEdT}Js\u0004\u007fAm\u001e4"))))))))).append((java.lang.String)((((com.spire.presentation.packages.spryhg)(recoveredValue20)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue20));
            throw recoveredValue30;
         }
      } else {
         java.util.Map recoveredValue31 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u201D_;
         java.util.Set recoveredValue32 = ((java.util.Map)(recoveredValue31)).keySet();
         java.util.Iterator recoveredValue33 = ((java.util.Set)(recoveredValue32)).iterator();
         java.util.Iterator recoveredValue34 = recoveredValue33;
         java.util.Iterator recoveredValue35 = (java.util.Iterator)(recoveredValue33);
         looprecoveredValue36: while (true) {
            boolean recoveredValue37 = ((java.util.Iterator)(recoveredValue35)).hasNext();
            if ((recoveredValue37 ? 1 : 0) == 0) {
               try {
                  com.spire.presentation.packages.sprdul recoveredValue38 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u2026_;
                  com.spire.presentation.packages.sprlem recoveredValue39 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
                  com.spire.presentation.packages.sprnfg recoveredValue40 = ((com.spire.presentation.packages.sprujl)(recoveredValue7)).spr_u2326__u2013_((com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2));
                  java.security.Key recoveredValue41 = ((com.spire.presentation.packages.sprdul)(recoveredValue38)).spr_u2583__u244A_((com.spire.presentation.packages.sprlem)(recoveredValue39), (com.spire.presentation.packages.sprnfg)(recoveredValue40));
                  java.security.Key recoveredValue42 = recoveredValue41;
                  boolean recoveredValue43 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u2020_;
                  joinrecoveredValue44: {
            if ((recoveredValue43 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue44;
                  } else {
                     com.spire.presentation.packages.sprdul recoveredValue46 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u2026_;
                     ((com.spire.presentation.packages.sprdul)(recoveredValue46)).spr_u00A9__u246B_((com.spire.presentation.packages.sprddm)(arg1), (java.security.Key)(recoveredValue42));
                     
                     break joinrecoveredValue44;
                  }
                  }
                  return (java.security.Key)(recoveredValue42);
               } catch (com.spire.presentation.packages.spryhg recoveredValue48) {
                  com.spire.presentation.packages.sprlyl recoveredValue58 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprknp.spr_u2156__u201C_((java.lang.String)(("AlGqT`M{J4QzSfEdT}Js\u0004\u007fAm\u001e4"))))))))).append((java.lang.String)((((com.spire.presentation.packages.spryhg)(recoveredValue48)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue48));
                  throw recoveredValue58;
               }
            } else {
               java.lang.Object recoveredValue59 = ((java.util.Iterator)(recoveredValue34)).next();
               com.spire.presentation.packages.sprlem recoveredValue60 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue59));
               com.spire.presentation.packages.sprlem recoveredValue61 = recoveredValue60;
               java.util.Map recoveredValue62 = ((com.spire.presentation.packages.sprqbl)(this)).spr_u201D_;
               java.lang.Object recoveredValue63 = ((java.util.Map)(recoveredValue62)).get((java.lang.Object)(recoveredValue61));
               java.lang.String recoveredValue64 = (java.lang.String)((java.lang.Object)(recoveredValue63));
               com.spire.presentation.packages.sprujl recoveredValue65 = ((com.spire.presentation.packages.sprujl)(recoveredValue7)).spr_u06E9__u2326_((com.spire.presentation.packages.sprlem)(recoveredValue61), (java.lang.String)(recoveredValue64));
               java.util.Iterator recoveredValue66 = (java.util.Iterator)(recoveredValue34);
               recoveredValue35 = recoveredValue66;
               continue looprecoveredValue36;
            }
         }
      }
   }


   public sprqbl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprdul(new sprpfl(s));
      this.spr_u203C_ = this.spr_u2026_;
      return this;
   }

   public sprqbl spr_u253E__u21A1_/* $VF was: spr┾↡ */(String s) {
      this.spr_u203C_ = sproul.spr_u215C__u21A1_/* $VF was: spr⅜↡ */(s);
      return this;
   }

   public sprqbl spr_u252A__u21A0_/* $VF was: spr┪↠ */(Provider provider) {
      this.spr_u203C_ = sproul.spr_u2326__u21A0_/* $VF was: spr⌦↠ */(provider);
      return this;
   }

   public sprqbl spr_u253A__u21A0_/* $VF was: spr┺↠ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
      return this;
   }

   public sprqbl spr_u25D1__u2327_/* $VF was: spr◑⌧ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
      return this;
   }
}
