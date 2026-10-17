package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;

public class sprcak extends sprsuj {
   private final sprgmh spr_u2031_;

   public spryhk spr_u21AE__u2444_/* $VF was: spr↮⑄ */(sprwgh sprwgh, BigInteger biginteger, BigInteger biginteger1) {
      return this.spr_u233A__u2444_/* $VF was: spr⌺⑄ */(sprwgh, biginteger, biginteger1, null);
   }

   public sprcak(spryhk spryhk, sprlj sprlj, sprnjh sprnjh) {
      super(spryhk, sprnjh);
      sprddm sprddm;
      sprlem sprlem = (sprddm = new sprddm(sprwr.spr_u233B_)).spr_u250F_/* $VF was: spr┏ */();

      sprjj sprjjx;
      try {
         sprjjx = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm);
      } catch (sprhjg sprhjg) {
         throw new IllegalStateException(sprhjg.getMessage(), sprhjg);
      }

      sprjj sprjjx__local26_13 = sprjjx;

      try {
         OutputStream outputstream = sprjjx__local26_13.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(spryhk.spr_u2018_/* $VF was: spr‘ */());
         outputstream.close();
      } catch (IOException ioexception) {
         throw new IllegalStateException(ioexception.getMessage(), ioexception);
      }

      byte[] abyte = sprjjx__local26_13.spr_u2525_/* $VF was: spr┥ */();
      sprjfh sprjfh = new sprjfh(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, abyte.length - 8, abyte.length));
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u233B_)) {
         this.spr_u2031_ = sprgmh.spr_u21C6__u232D_/* $VF was: spr⇆⌭ */(sprjfh);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u00B6_)) {
         this.spr_u2031_ = sprgmh.spr_u2513__u232D_/* $VF was: spr┓⌭ */(sprjfh);
      } else {
         throw new IllegalStateException(sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aL\u0004L\u0000U\u0001\u0002\u000bK\bG\u001cV"));
      }
   }

   public com.spire.presentation.packages.spryhk spr_u233A__u2444_(com.spire.presentation.packages.sprwgh arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, com.spire.presentation.packages.sprywg arg3) {
      com.spire.presentation.packages.sprgfh recoveredValue0 = com.spire.presentation.packages.sprgfh.spr_uFE3B__u232E_((java.math.BigInteger)(arg1), (java.math.BigInteger)(arg2));
      com.spire.presentation.packages.sprgfh recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprnjh recoveredValue4 = new com.spire.presentation.packages.sprnjh((com.spire.presentation.packages.sprnjh)((((com.spire.presentation.packages.sprsuj)(this)).spr_u203C_)));
      com.spire.presentation.packages.sprnjh recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprnjh recoveredValue6 = ((com.spire.presentation.packages.sprnjh)(recoveredValue5)).spr_u2022__u232E_((com.spire.presentation.packages.sprwgh)(arg0));
      if (arg3 == null) {
         com.spire.presentation.packages.sprzeh recoveredValue7 = com.spire.presentation.packages.sprzeh.spr_u2589__u232D_((com.spire.presentation.packages.sprgfh)(recoveredValue1));
         com.spire.presentation.packages.sprnjh recoveredValue8 = ((com.spire.presentation.packages.sprnjh)(recoveredValue5)).spr_u2591__u232D_((com.spire.presentation.packages.sprzeh)(recoveredValue7));
         com.spire.presentation.packages.sprumh recoveredValue10 = new com.spire.presentation.packages.sprumh();
         com.spire.presentation.packages.sprumh recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprbvg recoveredValue12 = ((com.spire.presentation.packages.sprsuj)(this)).spr_u2031_;
         com.spire.presentation.packages.sprumh recoveredValue13 = ((com.spire.presentation.packages.sprumh)(recoveredValue10)).spr_u2327__u232C_((com.spire.presentation.packages.sprbvg)(recoveredValue12));
         com.spire.presentation.packages.sprlgh recoveredValue14 = com.spire.presentation.packages.sprlgh.spr_u2031_;
         com.spire.presentation.packages.sprumh recoveredValue15 = ((com.spire.presentation.packages.sprumh)(recoveredValue11)).spr_u251F__u232C_((com.spire.presentation.packages.sprlgh)(recoveredValue14));
         com.spire.presentation.packages.sprgmh recoveredValue16 = ((com.spire.presentation.packages.sprcak)(this)).spr_u2031_;
         com.spire.presentation.packages.sprumh recoveredValue17 = ((com.spire.presentation.packages.sprumh)(recoveredValue11)).spr_u25A2__u232E_((com.spire.presentation.packages.sprgmh)(recoveredValue16));
         com.spire.presentation.packages.sprdfh recoveredValue18 = ((com.spire.presentation.packages.sprnjh)(recoveredValue5)).spr_u250C__u232E_();
         com.spire.presentation.packages.sprumh recoveredValue19 = ((com.spire.presentation.packages.sprumh)(recoveredValue11)).spr_u251C__u2339_((com.spire.presentation.packages.sprdfh)(recoveredValue18));
         com.spire.presentation.packages.spryhk recoveredValue22 = new com.spire.presentation.packages.spryhk((com.spire.presentation.packages.sprhjh)((((com.spire.presentation.packages.sprumh)(recoveredValue11)).spr_u2531__u232E_())));
         return (com.spire.presentation.packages.spryhk)(recoveredValue22);
      } else {
         com.spire.presentation.packages.sprnjh recoveredValue23 = ((com.spire.presentation.packages.sprnjh)(recoveredValue5)).spr_u322F__u20E0__u232C_((com.spire.presentation.packages.sprywg)(arg3));
         com.spire.presentation.packages.sprzeh recoveredValue24 = com.spire.presentation.packages.sprzeh.spr_u2589__u232D_((com.spire.presentation.packages.sprgfh)(recoveredValue1));
         com.spire.presentation.packages.sprnjh recoveredValue25 = ((com.spire.presentation.packages.sprnjh)(recoveredValue5)).spr_u2591__u232D_((com.spire.presentation.packages.sprzeh)(recoveredValue24));
         com.spire.presentation.packages.sprumh recoveredValue27 = new com.spire.presentation.packages.sprumh();
         com.spire.presentation.packages.sprumh recoveredValue28 = recoveredValue27;
         com.spire.presentation.packages.sprbvg recoveredValue29 = ((com.spire.presentation.packages.sprsuj)(this)).spr_u2031_;
         com.spire.presentation.packages.sprumh recoveredValue30 = ((com.spire.presentation.packages.sprumh)(recoveredValue27)).spr_u2327__u232C_((com.spire.presentation.packages.sprbvg)(recoveredValue29));
         com.spire.presentation.packages.sprlgh recoveredValue31 = com.spire.presentation.packages.sprlgh.spr_u2031_;
         com.spire.presentation.packages.sprumh recoveredValue32 = ((com.spire.presentation.packages.sprumh)(recoveredValue28)).spr_u251F__u232C_((com.spire.presentation.packages.sprlgh)(recoveredValue31));
         com.spire.presentation.packages.sprgmh recoveredValue33 = ((com.spire.presentation.packages.sprcak)(this)).spr_u2031_;
         com.spire.presentation.packages.sprumh recoveredValue34 = ((com.spire.presentation.packages.sprumh)(recoveredValue28)).spr_u25A2__u232E_((com.spire.presentation.packages.sprgmh)(recoveredValue33));
         com.spire.presentation.packages.sprdfh recoveredValue35 = ((com.spire.presentation.packages.sprnjh)(recoveredValue5)).spr_u250C__u232E_();
         com.spire.presentation.packages.sprumh recoveredValue36 = ((com.spire.presentation.packages.sprumh)(recoveredValue28)).spr_u251C__u2339_((com.spire.presentation.packages.sprdfh)(recoveredValue35));
         com.spire.presentation.packages.spryhk recoveredValue39 = new com.spire.presentation.packages.spryhk((com.spire.presentation.packages.sprhjh)((((com.spire.presentation.packages.sprumh)(recoveredValue28)).spr_u2531__u232E_())));
         return (com.spire.presentation.packages.spryhk)(recoveredValue39);
      }
   }
}
