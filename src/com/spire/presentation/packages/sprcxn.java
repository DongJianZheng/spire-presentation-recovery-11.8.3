package com.spire.presentation.packages;

@sprtea
public class sprcxn extends sprtsn {
   private int spr_u2031_ = 0;

   @sprtea
   public sprcxn(String s, sprtsn sprtsn) {
      super(s, sprtsn);
      this.spr_u21A0__u250E_/* $VF was: spr↠┎ */();
   }

   @sprtea
   public sprgxn spr_u25A1__u232C_/* $VF was: spr□⌬ */() throws Exception {
      sprnco sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("Signatures.xml");
      return new sprgxn(sprnco);
   }

   @sprtea
   public sprzao spr_u3181__u250E_/* $VF was: sprㆁ┎ */(String s) throws Exception {
      sprzao sprzao = new sprzao(s, this);
      return (sprzao)this.spr_u2536__u250E_/* $VF was: spr┶┎ */(s, sprzao);
   }

   @sprtea
   public sprzao spr_u258B__u250E_/* $VF was: spr▋┎ */() throws Exception {
      String s = new StringBuilder().insert(0, "Sign_").append(this.spr_u2031_).toString();
      this.spr_u2031_++;
      sprzao sprzao = new sprzao(s, this);
      return (sprzao)this.spr_u257D__u250E_/* $VF was: spr╽┎ */(s, sprzao);
   }

   @sprtea
   public sprzao spr_u00B6__u250E_/* $VF was: spr¶┎ */(Integer integer) throws Exception {
      if (integer != null && integer > 0) {
         String s = new StringBuilder().insert(0, "Sign_").append(integer).toString();
         sprzao sprzao = new sprzao(s, this);
         return (sprzao)this.spr_u2536__u250E_/* $VF was: spr┶┎ */(s, sprzao);
      } else {
         throw new NumberFormatException(sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */("笉呿寎嘚\u001e\u001c\u0013\u0017\u000f德頌奕仹B"));
      }
   }

   @sprtea
   public sprcxn spr_u253A__u250E_/* $VF was: spr┺┎ */(sprgxn sprgxn) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("Signatures.xml", sprgxn);
      return this;
   }

   private void spr_u21A0__u250E_() {
      com.spire.presentation.packages.sprmco recoveredValue0 = ((com.spire.presentation.packages.sprtsn)(this)).spr_u201C_;
      com.spire.presentation.packages.sprvrx recoveredValue1 = ((com.spire.presentation.packages.sprmco)(recoveredValue0)).spr_u2510__u250E_();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return;
      } else {
         java.util.Iterator recoveredValue3 = ((java.lang.Iterable)(recoveredValue2)).iterator();
         java.util.Iterator recoveredValue4 = recoveredValue3;
         looprecoveredValue5: while (true) {
            boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
            if ((recoveredValue6 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue4)).next();
               com.spire.presentation.packages.sprfdo recoveredValue8 = (com.spire.presentation.packages.sprfdo)((java.lang.Object)(recoveredValue7));
               java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprfdo)(recoveredValue8)).spr_u232D__uFEFF__u2014_();
               java.lang.String recoveredValue10 = recoveredValue9;
               java.lang.String recoveredValue11 = "Sign_";
               boolean recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u2476__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue9), (java.lang.String)(recoveredValue11), (short)((short)(4)));
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  continue looprecoveredValue5;
               } else {
                  java.lang.String recoveredValue13 = "Sign_";
                  java.lang.String recoveredValue14 = "";
                  java.lang.String recoveredValue15 = ((java.lang.String)(recoveredValue10)).replace((java.lang.CharSequence)(recoveredValue13), (java.lang.CharSequence)(recoveredValue14));
                  int recoveredValue16 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue15));
                  int recoveredValue17 = recoveredValue16;
                  int recoveredValue18 = ((com.spire.presentation.packages.sprcxn)(this)).spr_u2031_;
                  if (recoveredValue18 > recoveredValue17) {
                     continue looprecoveredValue5;
                  } else {
                     int recoveredValue19 = (recoveredValue17 + 1);
                     ((com.spire.presentation.packages.sprcxn)(this)).spr_u2031_ = recoveredValue19;
                     continue looprecoveredValue5;
                  }
               }
            }
         }
      }
   }
}
