package com.spire.presentation.packages;

@sprtea
public class sprjao extends sprtsn {
   private int spr_u2031_ = 0;

   public spribo spr_u322C__u20DD__u250E_/* $VF was: spr㈬⃝┎ */(String s) throws Exception {
      spribo spribo = new spribo(s, this);
      return (spribo)this.spr_u2536__u250E_/* $VF was: spr┶┎ */(s, spribo);
   }

   public sprjao(String s, sprtsn sprtsn) {
      super(s, sprtsn);
      this.spr_u21A0__u250E_/* $VF was: spr↠┎ */();
   }

   public spribo spr_u253C__u250D_/* $VF was: spr┼┍ */(int i) throws Exception {
      String s = new StringBuilder().insert(0, "Page_").append(i).toString();
      spribo spribo = new spribo(s, this);
      return (spribo)this.spr_u2536__u250E_/* $VF was: spr┶┎ */(s, spribo);
   }

   public spribo spr_u00AC__u2512_/* $VF was: spr¬┒ */() throws Exception {
      String s = new StringBuilder().insert(0, "Page_").append(this.spr_u2031_).toString();
      this.spr_u2031_++;
      spribo spribo = new spribo(s, this);
      return (spribo)this.spr_u257D__u250E_/* $VF was: spr╽┎ */(s, spribo);
   }

   private void spr_u21A0__u250E_() {
      com.spire.presentation.packages.sprmco recoveredValue0 = ((com.spire.presentation.packages.sprtsn)(this)).spr_u201C_;
      com.spire.presentation.packages.sprvrx recoveredValue1 = ((com.spire.presentation.packages.sprmco)(recoveredValue0)).spr_u2510__u250E_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1)).size();
      if (recoveredValue2 <= 0) {
         return;
      } else {
         com.spire.presentation.packages.sprmco recoveredValue3 = ((com.spire.presentation.packages.sprtsn)(this)).spr_u201C_;
         com.spire.presentation.packages.sprvrx recoveredValue4 = ((com.spire.presentation.packages.sprmco)(recoveredValue3)).spr_u2510__u250E_();
         java.util.Iterator recoveredValue5 = ((java.lang.Iterable)(recoveredValue4)).iterator();
         java.util.Iterator recoveredValue6 = recoveredValue5;
         looprecoveredValue7: while (true) {
            boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
            if ((recoveredValue8 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue6)).next();
               com.spire.presentation.packages.sprfdo recoveredValue10 = (com.spire.presentation.packages.sprfdo)((java.lang.Object)(recoveredValue9));
               com.spire.presentation.packages.sprfdo recoveredValue11 = recoveredValue10;
               java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprfdo)(recoveredValue10)).spr_u232D__uFEFF__u2014_();
               java.lang.String recoveredValue13 = "Page_";
               boolean recoveredValue14 = ((java.lang.String)(recoveredValue12)).startsWith((java.lang.String)(recoveredValue13));
               if ((recoveredValue14 ? 1 : 0) == 0) {
                  continue looprecoveredValue7;
               } else {
                  java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprfdo)(recoveredValue11)).spr_u232D__uFEFF__u2014_();
                  java.lang.String recoveredValue16 = "Page_";
                  java.lang.String recoveredValue17 = "";
                  java.lang.String recoveredValue18 = ((java.lang.String)(recoveredValue15)).replace((java.lang.CharSequence)(recoveredValue16), (java.lang.CharSequence)(recoveredValue17));
                  int recoveredValue19 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue18));
                  int recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = ((com.spire.presentation.packages.sprjao)(this)).spr_u2031_;
                  if (recoveredValue21 > recoveredValue20) {
                     continue looprecoveredValue7;
                  } else {
                     int recoveredValue22 = (recoveredValue20 + 1);
                     ((com.spire.presentation.packages.sprjao)(this)).spr_u2031_ = recoveredValue22;
                     continue looprecoveredValue7;
                  }
               }
            }
         }
      }
   }
}
