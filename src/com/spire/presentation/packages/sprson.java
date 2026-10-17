package com.spire.presentation.packages;

@sprtea
public class sprson extends sprvjn implements Cloneable {
   private sprehn spr_u201C_;
   private sprphja spr_u2018_;
   private sprww spr_u2020_;
   private sprsuja spr_u2026_ = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
   private byte[] spr_u203C_;
   private sprtqo spr_u201D_;
   private sprwgp spr_u2031_;

   @sprtea
   public sprmrn spr_u258F__u2509_/* $VF was: spr▏┉ */() {
      sprdfo sprdfo = new sprdfo(this.spr_u2013__u2508_/* $VF was: spr–┈ */());
      sprlmo sprlmo = new sprlmo(sprdno.spr_u3020__u2515_/* $VF was: spr〠┕ */());
      sprmrn sprmrn = null;
      if ((
            !sprdfo.spr_u2501__u2519_/* $VF was: spr━┙ */() && !sprdfo.spr_u25A4__u2515_/* $VF was: spr▤┕ */()
               ? (
                  sprdfo.spr_u2585__u2519_/* $VF was: spr▅┙ */() == 3
                     ? (sprmrn = new sprxho(sprdfo, sprlmo).spr_u2589__u2514_/* $VF was: spr▉└ */(false))
                     : (
                        sprdfo.spr_u2585__u2519_/* $VF was: spr▅┙ */() == 4
                           ? (sprmrn = new sprvmo(sprdfo, sprlmo).spr_u2589__u2514_/* $VF was: spr▉└ */(false))
                           : (sprmrn = new sprago(sprdfo, sprlmo).spr_u2589__u2514_/* $VF was: spr▉└ */(false))
                     )
               )
               : (sprmrn = new sprflo(sprdfo, sprlmo).spr_u2589__u2514_/* $VF was: spr▉└ */(false))
         )
         != null) {
         sprmrn.spr_u2521__u250A_/* $VF was: spr┡┊ */(this.spr_u00AE__u250A_/* $VF was: spr®┊ */());
      }

      return sprmrn;
   }

   public void spr_u2030__u2509_/* $VF was: spr‰┉ */(sprehn sprehn) {
      this.spr_u201C_ = sprehn;
   }

   @Override
   public void spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn sprsmn) {
      sprsmn.spr_u2512__u2507_/* $VF was: spr┒┇ */(this);
   }

   public sprson(sprsuja sprsuja, sprphja sprphja, byte[] abyte) {
      this(sprsuja, sprphja, abyte, null);
   }

   public sprtqo spr_u222C__u2509_/* $VF was: spr∬┉ */() {
      return this.spr_u201D_;
   }

   public sprson(sprsuja sprsuja, sprphja sprphja, byte[] abyte, sprtqo sprtqo) {
      this.spr_u2018_ = sprphja.spr_u2031_;
      this.spr_u2026_ = sprsuja;
      this.spr_u2018_ = sprphja;
      this.spr_u201D_ = sprtqo;
      this.spr_u203C_ = sprvyo.spr_u2022__u251C_/* $VF was: spr•├ */(abyte);
   }

   public sprww spr_u2550__u2509_/* $VF was: spr═┉ */() {
      return this.spr_u2020_;
   }

   public void spr_u232B__u2509_/* $VF was: spr⌫┉ */(sprphja sprphja) {
      this.spr_u2018_ = sprphja;
   }

   public sprgeja spr_u2122__u2013_/* $VF was: spr™– */() {
      return new sprgeja(this.spr_u2026_, this.spr_u2018_);
   }

   @sprtea
   public sprson spr_u2557__u2509_/* $VF was: spr╗┉ */(sprsmn sprsmn, sprkkn sprkkn) {
      switch (this.spr_u2328__u2509_/* $VF was: spr⌨┉ */()) {
         case 0:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:

            return this;
         case 1:
         case 4:
         default:
            return spr_u251D__u2509_/* $VF was: spr┝┉ */(this);
         case 2:
         case 3:
            this.spr_u258F__u2508_/* $VF was: spr▏┈ */(sprkkn, sprsmn);
            return null;
      }
   }

   public sprphja spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2018_;
   }

   public void spr_uFE3B__u2509_/* $VF was: spr︻┉ */(byte[] abyte) {
      this.spr_u203C_ = abyte;
   }

   public void spr_u25A6__u2508_/* $VF was: spr▦┈ */(sprwgp sprwgp) {
      this.spr_u2031_ = sprwgp;
   }

   public byte[] spr_u2013__u2508_/* $VF was: spr–┈ */() {
      return this.spr_u203C_;
   }

   public void spr_u2155__u2509_/* $VF was: spr⅕┉ */(sprww sprww) {
      this.spr_u2020_ = sprww;
   }

   public sprsuja spr_u2505__u2509_/* $VF was: spr┅┉ */() {
      return this.spr_u2026_;
   }

   public int spr_u2328__u2509_/* $VF was: spr⌨┉ */() {
      return sprsto.spr_u253A__u251B_/* $VF was: spr┺┛ */(this.spr_u203C_);
   }

   public void spr_u257D__u2509_/* $VF was: spr╽┉ */(sprsuja sprsuja) {
      this.spr_u2026_ = sprsuja;
   }

   @Override
   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public static sprson spr_u251D__u2509_/* $VF was: spr┝┉ */(sprson sprson) {
      sprson sprsonx = sprson.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      sprsonx.spr_uFE3B__u2509_/* $VF was: spr︻┉ */(sprsto.spr_u2509__u251B_/* $VF was: spr┉┛ */());
      sprsonx.spr_u203C__u250A_/* $VF was: spr‼┊ */(null);
      return sprsonx;
   }

   @sprtea
   public sprczo spr_u2579__u2509_/* $VF was: spr╹┉ */() {
      return sprsto.spr_u215A__u251B_/* $VF was: spr⅚┛ */(this.spr_u203C_);
   }

   public void spr_u203C__u250A_/* $VF was: spr‼┊ */(sprtqo sprtqo) {
      this.spr_u201D_ = sprtqo;
   }

   public sprwgp spr_u253A__u2509_/* $VF was: spr┺┉ */() {
      return this.spr_u2031_;
   }

   public sprehn spr_u00AE__u250A_/* $VF was: spr®┊ */() {
      return this.spr_u201C_;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprson spr_u25A8__u2508_/* $VF was: spr▨┈ */(sprsuja sprsuja, sprphja sprphja, String s) throws Exception {
      sprgfja sprgfja = new sprgfja(s, 3, 1);

      sprson sprson;
      try {
         byte[] abyte = sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(sprgfja);
         sprson = new sprson(sprsuja, sprphja, abyte);
      } catch (Throwable throwable) {
         sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         throw throwable;
      }

      sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return sprson;
   }

   private com.spire.presentation.packages.sprson spr_u322E__u20DE__u2013_() {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprson)(this)).spr_u201C__u2503_();
      com.spire.presentation.packages.sprson recoveredValue1 = (com.spire.presentation.packages.sprson)(recoveredValue0);
      return (com.spire.presentation.packages.sprson)(recoveredValue1);
   }

   private void spr_u258F__u2508_(com.spire.presentation.packages.sprkkn arg0, com.spire.presentation.packages.sprsmn arg1) {
      com.spire.presentation.packages.sprlmo recoveredValue5 = new com.spire.presentation.packages.sprlmo((com.spire.presentation.packages.spriy)((((com.spire.presentation.packages.sprkkn)(arg0)).spr_u244A__u00A9_())), (com.spire.presentation.packages.sprwp)(((com.spire.presentation.packages.sprwp)((java.lang.Object)((com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(arg1), (java.lang.Class)((com.spire.presentation.packages.sprwp.class)))))))));
      com.spire.presentation.packages.sprlmo recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprmrn recoveredValue7 = ((com.spire.presentation.packages.sprkkn)(arg0)).spr_u232E__u250A_((com.spire.presentation.packages.sprson)(this), (com.spire.presentation.packages.sprlmo)(recoveredValue6));
      com.spire.presentation.packages.sprmrn recoveredValue8 = recoveredValue7;
      if (!(recoveredValue7 != null)) {
         return;
      }
      com.spire.presentation.packages.sprww recoveredValue9 = ((com.spire.presentation.packages.sprson)(this)).spr_u2020_;
      com.spire.presentation.packages.sprtjn.spr_u224B__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue8), (com.spire.presentation.packages.sprww)(recoveredValue9));
      ((com.spire.presentation.packages.sprmrn)(recoveredValue8)).spr_u2591__u2509_((com.spire.presentation.packages.sprsmn)(arg1));
      return;
   }
}
