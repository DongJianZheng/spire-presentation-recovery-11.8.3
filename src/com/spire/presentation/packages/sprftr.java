package com.spire.presentation.packages;

public final class sprftr implements sprkq {
   private String spr_u2026_;
   private byte[] spr_u203C_;
   private spreas spr_u201D_ ;
   private sprptr spr_u2031_ ;

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public byte[] spr_u252C__u2524_/* $VF was: spr┬┤ */() {
      return this.spr_u203C_;
   }

   public void spr_uFE3B__u2544_/* $VF was: spr︻╄ */(spreas spreas) {
      this.spr_u201D_ = spreas;
   }

   public sprptr spr_u2515__u2543_/* $VF was: spr┕╃ */() {
      return this.spr_u2031_;
   }

   

   public com.spire.presentation.packages.sprftr spr_u233E__u2544_() {
      com.spire.presentation.packages.sprftr recoveredValue1 = new com.spire.presentation.packages.sprftr((com.spire.presentation.packages.sprftr)(this));
      return (com.spire.presentation.packages.sprftr)(recoveredValue1);
   }

   public String spr_uFEFF__u2014__u2544_/* $VF was: spr﻿—╄ */() {
      return this.spr_u2026_;
   }

   public void spr_u322B__u20E1__u2543_/* $VF was: spr㈫⃡╃ */(String s) {
      this.spr_u2026_ = s;
   }

   public spreas spr_u2517__u250E_/* $VF was: spr┗┎ */() {
      return this.spr_u201D_;
   }

   public void spr_u251C__u2524_/* $VF was: spr├┤ */(byte[] abyte) {
      if (abyte != this.spr_u203C_) {
         if (null == abyte) {
            byte[] abyte1 = new byte[0];
            boolean flag = true;
            this.spr_u203C_ = abyte1;
         } else {
            byte[] abyte2 = new byte[abyte.length];
            boolean flag1 = true;
            this.spr_u203C_ = abyte2;

            int a;
            for (int k = a = 0; k < abyte.length; k = a) {
               int j = a;
               byte b0 = abyte[a];
               a++;
               this.spr_u203C_[j] = b0;
            }
         }
      }
   }

   public void spr_u2019__u2543_/* $VF was: spr’╃ */(sprptr sprptr) {
      this.spr_u2031_ = sprptr;
   }


   private sprftr(com.spire.presentation.packages.sprftr arg0) {
      super();
      com.spire.presentation.packages.spreas recoveredValue0 = com.spire.presentation.packages.spreas.spr_u2031_;
      this.spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.sprptr recoveredValue1 = com.spire.presentation.packages.sprptr.spr_u2019_;
      this.spr_u2031_ = recoveredValue1;
      byte[] recoveredValue2 = new byte[0];
      this.spr_u203C_ = recoveredValue2;
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprftr)(arg0)).spr_uFEFF__u2014__u2544_();
      ((com.spire.presentation.packages.sprftr)(this)).spr_u322B__u20E1__u2543_((java.lang.String)(recoveredValue3));
      com.spire.presentation.packages.spreas recoveredValue4 = ((com.spire.presentation.packages.sprftr)(arg0)).spr_u2517__u250E_();
      ((com.spire.presentation.packages.sprftr)(this)).spr_uFE3B__u2544_((com.spire.presentation.packages.spreas)(recoveredValue4));
      com.spire.presentation.packages.sprptr recoveredValue5 = ((com.spire.presentation.packages.sprftr)(arg0)).spr_u2515__u2543_();
      ((com.spire.presentation.packages.sprftr)(this)).spr_u2019__u2543_((com.spire.presentation.packages.sprptr)(recoveredValue5));
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprftr)(arg0)).spr_u252C__u2524_();
      ((com.spire.presentation.packages.sprftr)(this)).spr_u251C__u2524_((byte[])(recoveredValue6));
      return;
   }

   public sprftr(java.lang.String arg0) {
      super();
      com.spire.presentation.packages.spreas recoveredValue0 = com.spire.presentation.packages.spreas.spr_u2031_;
      this.spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.sprptr recoveredValue1 = com.spire.presentation.packages.sprptr.spr_u2019_;
      this.spr_u2031_ = recoveredValue1;
      byte[] recoveredValue2 = new byte[0];
      this.spr_u203C_ = recoveredValue2;
      ((com.spire.presentation.packages.sprftr)(this)).spr_u322B__u20E1__u2543_((java.lang.String)(arg0));
      return;
   }
}
