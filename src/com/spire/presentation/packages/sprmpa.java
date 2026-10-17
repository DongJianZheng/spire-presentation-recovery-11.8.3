package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprmpa {
   private int spr_u201D_;
   private int spr_u2031_ = 0;

   public int spr_u2528_/* $VF was: spr┨ */() {
      return this.spr_u2031_;
   }

   public sprmpa(int i) {
      if (i >= 32) {
         throw new IllegalArgumentException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("h|:K'Kr\u0019<Q-\u0019,\\/K-\\hV.\u0019.P-U,\u0019!JhM'VhU)K/\\h"));
      }

      if (i < 1) {
         throw new IllegalArgumentException(
            sprytf.spr_u2156__u201C_/* $VF was: spr⅖“ */("*#x\u0014e\u00140F~\u000eoFn\u0003m\u0014o\u0003*\tlFl\u000fo\nnFc\u0015*\be\b'\u0016e\u0015c\u0012c\u0010oF")
         );
      }

      this.spr_u201D_ = sprhna.spr_u2026__u2020_/* $VF was: spr…† */(this.spr_u2031_ = i);
   }

   public sprmpa(sprmpa sprmpa) {
      this.spr_u2031_ = sprmpa.spr_u2031_;
      this.spr_u201D_ = sprmpa.spr_u201D_;
   }

   public int spr_u215C__u2046_/* $VF was: spr⅜⁆ */() {
      return this.spr_u201D_;
   }

   public int spr_u232C__u2042_/* $VF was: spr⌬⁂ */(int i) {
      int j = (1 << this.spr_u2031_) - 2;
      return this.spr_u222B__u2042_/* $VF was: spr∫⁂ */(i, j);
   }

   public int spr_u257D__u2020_/* $VF was: spr╽† */(int i, int j) {
      return i ^ j;
   }

   public int spr_u215E__u2046_/* $VF was: spr⅞⁆ */() {
      return this.spr_u232E__u2042_/* $VF was: spr⌮⁂ */(new SecureRandom());
   }

   public sprmpa(int i, int j) {
      if (i != sprhna.spr_u252F__u2021_/* $VF was: spr┯‡ */(j)) {
         throw new IllegalArgumentException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("h|:K'Kr\u0019<Q-\u0019,\\/K-\\hP;\u0019&V<\u0019+V:K-Z<"));
      }

      if (!sprhna.spr_u203B__u2020_/* $VF was: spr※† */(j)) {
         throw new IllegalArgumentException(
            sprytf.spr_u2156__u201C_/* $VF was: spr⅖“ */("FO\u0014x\tx\\*\u0001c\u0010o\b*\u0016e\ns\be\u000bc\u0007fFc\u0015*\u0014o\u0002\u007f\u0005c\u0004f\u0003")
         );
      }

      this.spr_u2031_ = i;
      this.spr_u201D_ = j;
   }

   public int spr_u232E__u2042_/* $VF was: spr⌮⁂ */(SecureRandom securerandom) {
      int i = 1048576;
      int j = 0;

      int k;
      for (int l = k = sprqna.spr_u258D__u2020_/* $VF was: spr▍† */(securerandom, 1 << this.spr_u2031_); l == 0 && j < i; l = k) {
         j++;
         k = sprqna.spr_u258D__u2020_/* $VF was: spr▍† */(securerandom, 1 << this.spr_u2031_);
      }

      if (j == i) {
         k = 1;
      }

      return k;
   }

   public int spr_u253E__u2046_/* $VF was: spr┾⁆ */(int i, int j) {
      return sprhna.spr_u253F__u2021_/* $VF was: spr┿‡ */(i, j, this.spr_u201D_);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sprpoa.spr_u2541__u2021_/* $VF was: spr╁‡ */(this.spr_u201D_);
   }

   public String spr_u215B__u2020_/* $VF was: spr⅛† */(int i) {
      String s = "";

      int j;
      for (int k = j = 0; k < this.spr_u2031_; k = j) {
         if (((byte)i & 1) == 0) {
            s = new StringBuilder().insert(0, "0").append(s).toString();
            k = i;
         } else {
            s = new StringBuilder().insert(0, "1").append(s).toString();
            k = i;
         }

         j++;
         i = k >>> 1;
      }

      return s;
   }

   public int spr_u222B__u2042_/* $VF was: spr∫⁂ */(int i, int j) {
      if (i == 0) {
         return 0;
      }

      if (i == 1) {
         return 1;
      }

      int k = 1;
      if (j < 0) {
         i = this.spr_u232C__u2042_/* $VF was: spr⌬⁂ */(i);
         j = -j;
      }

      for (int l = j; l != 0; l = j >>>= 1) {
         if ((j & 1) == 1) {
            k = this.spr_u253E__u2046_/* $VF was: spr┾⁆ */(k, i);
         }

         i = this.spr_u253E__u2046_/* $VF was: spr┾⁆ */(i, i);
      }

      return k;
   }

   public sprmpa(byte[] abyte) {
      if (abyte.length != 4) {
         throw new IllegalArgumentException(
            sprytf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0004s\u0012oFk\u0014x\u0007sFc\u0015*\be\u0012*\u0007dFo\bi\tn\u0003nFl\u000fd\u000f~\u0003*\u0000c\u0003f\u0002"
            )
         );
      }

      this.spr_u201D_ = sprpoa.spr_u222D__u2020_/* $VF was: spr∭† */(abyte);
      if (!sprhna.spr_u203B__u2020_/* $VF was: spr※† */(this.spr_u201D_)) {
         throw new IllegalArgumentException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("*@<\\hX:K)@hP;\u0019&V<\u0019)Wh\\&Z']-]h_!W!M-\u0019.P-U,"));
      }

      this.spr_u2031_ = sprhna.spr_u252F__u2021_/* $VF was: spr┯‡ */(this.spr_u201D_);
   }

   @Override
   public java.lang.String toString() {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "L\u000fd\u000f~\u0003* c\u0003f\u0002*!LN88";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprytf.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue1)).insert((int)(0), (java.lang.String)(recoveredValue3));
      int recoveredValue5 = ((com.spire.presentation.packages.sprmpa)(this)).spr_u2031_;
      java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue4)).append((int)(recoveredValue5));
      java.lang.String recoveredValue7 = "\u0010h\u0004h";
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
      java.lang.StringBuilder recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue8));
      java.lang.String recoveredValue10 = "M \"T#=R;%Z";
      java.lang.String recoveredValue11 = com.spire.presentation.packages.sprytf.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
      java.lang.StringBuilder recoveredValue12 = ((java.lang.StringBuilder)(recoveredValue9)).append((java.lang.String)(recoveredValue11));
      int recoveredValue13 = ((com.spire.presentation.packages.sprmpa)(this)).spr_u201D_;
      java.lang.String recoveredValue14 = com.spire.presentation.packages.sprmpa.spr_u2447__u2046_((int)(recoveredValue13));
      java.lang.StringBuilder recoveredValue15 = ((java.lang.StringBuilder)(recoveredValue12)).append((java.lang.String)(recoveredValue14));
      java.lang.String recoveredValue16 = "\u0007h";
      java.lang.String recoveredValue17 = com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(recoveredValue16));
      java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue15)).append((java.lang.String)(recoveredValue17));
      java.lang.String recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue18)).toString();
      return (java.lang.String)(recoveredValue19);
   }

   public int spr_u21A0__u2046_/* $VF was: spr↠⁆ */(int i) {
      int j;
      for (int k = j = 1; k < this.spr_u2031_; k = j) {
         j++;
         i = this.spr_u253E__u2046_/* $VF was: spr┾⁆ */(i, i);
      }

      return i;
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_;
   }

   public int spr_u258B__u2046_/* $VF was: spr▋⁆ */(SecureRandom securerandom) {
      return sprqna.spr_u258D__u2020_/* $VF was: spr▍† */(securerandom, 1 << this.spr_u2031_);
   }

   public boolean spr_u250B__u2046_/* $VF was: spr┋⁆ */(int i) {
      return this.spr_u2031_ == 31 ? i >= 0 : i >= 0 && i < 1 << this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprmpa) {
         sprmpa sprmpa = (sprmpa)object;
         return this.spr_u2031_ == sprmpa.spr_u2031_ && this.spr_u201D_ == sprmpa.spr_u201D_;
      } else {
         return false;
      }
   }

   private static java.lang.String spr_u2447__u2046_(int arg0) {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = recoveredValue0;
      if (!(arg0 != 0)) {
         java.lang.String recoveredValue2 = "0";
         java.lang.String recoveredValue3 = recoveredValue2;
         return (java.lang.String)(recoveredValue2);
      }
      int recoveredValue4 = (arg0 & 1);
      byte recoveredValue5 = (byte)(recoveredValue4);
      byte recoveredValue6 = recoveredValue5;
      if (recoveredValue5 != 1) {
         int recoveredValue7 = (arg0 >>> 1);
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = 1;
         int recoveredValue10 = (int)(recoveredValue8);
         java.lang.String recoveredValue11 = (java.lang.String)(recoveredValue1);
         int recoveredValue12 = (int)(recoveredValue6);
         int recoveredValue13 = (int)(recoveredValue9);
         int recoveredValue14 = (int)(recoveredValue8);
         looprecoveredValue15: while (true) {
            if (recoveredValue14 == 0) {
               return (java.lang.String)(recoveredValue11);
            } else {
               int recoveredValue16 = (recoveredValue10 & 1);
               byte recoveredValue17 = (byte)(recoveredValue16);
               byte recoveredValue18 = recoveredValue17;
               if (recoveredValue17 != 1) {
                  int recoveredValue19 = recoveredValue13 + (1);
                  int recoveredValue20 = (recoveredValue10 >>> 1);
                  int recoveredValue21 = recoveredValue20;
                  int recoveredValue22 = (int)(recoveredValue21);
                  java.lang.String recoveredValue23 = (java.lang.String)(recoveredValue11);
                  int recoveredValue24 = (int)(recoveredValue18);
                  int recoveredValue25 = (int)(recoveredValue19);
                  int recoveredValue26 = (int)(recoveredValue21);
                  recoveredValue10 = recoveredValue22;
                  recoveredValue11 = recoveredValue23;
                  recoveredValue12 = recoveredValue24;
                  recoveredValue13 = recoveredValue25;
                  recoveredValue14 = recoveredValue26;
                  continue looprecoveredValue15;
               } else {
                  java.lang.StringBuilder recoveredValue28 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue29 = ((java.lang.StringBuilder)(recoveredValue28)).insert((int)(0), (java.lang.String)(recoveredValue11));
                  java.lang.String recoveredValue30 = "cA\u0016";
                  java.lang.String recoveredValue31 = com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(recoveredValue30));
                  java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue29)).append((java.lang.String)(recoveredValue31));
                  java.lang.StringBuilder recoveredValue33 = ((java.lang.StringBuilder)(recoveredValue32)).append((int)(recoveredValue13));
                  java.lang.String recoveredValue34 = ((java.lang.StringBuilder)(recoveredValue33)).toString();
                  java.lang.String recoveredValue35 = recoveredValue34;
                  int recoveredValue36 = recoveredValue13 + (1);
                  int recoveredValue37 = (recoveredValue10 >>> 1);
                  int recoveredValue38 = recoveredValue37;
                  int recoveredValue39 = (int)(recoveredValue38);
                  java.lang.String recoveredValue40 = (java.lang.String)(recoveredValue35);
                  int recoveredValue41 = (int)(recoveredValue18);
                  int recoveredValue42 = (int)(recoveredValue36);
                  int recoveredValue43 = (int)(recoveredValue38);
                  recoveredValue10 = recoveredValue39;
                  recoveredValue11 = recoveredValue40;
                  recoveredValue12 = recoveredValue41;
                  recoveredValue13 = recoveredValue42;
                  recoveredValue14 = recoveredValue43;
                  continue looprecoveredValue15;
               }
            }
         }
      } else {
         java.lang.String recoveredValue44 = "1";
         java.lang.String recoveredValue45 = recoveredValue44;
         int recoveredValue46 = (arg0 >>> 1);
         int recoveredValue47 = recoveredValue46;
         int recoveredValue48 = 1;
         int recoveredValue49 = (int)(recoveredValue47);
         java.lang.String recoveredValue50 = (java.lang.String)(recoveredValue45);
         int recoveredValue51 = (int)(recoveredValue6);
         int recoveredValue52 = (int)(recoveredValue48);
         int recoveredValue53 = (int)(recoveredValue47);
         looprecoveredValue54: while (true) {
            if (recoveredValue53 == 0) {
               return (java.lang.String)(recoveredValue50);
            } else {
               int recoveredValue55 = (recoveredValue49 & 1);
               byte recoveredValue56 = (byte)(recoveredValue55);
               byte recoveredValue57 = recoveredValue56;
               if (recoveredValue56 != 1) {
                  int recoveredValue58 = recoveredValue52 + (1);
                  int recoveredValue59 = (recoveredValue49 >>> 1);
                  int recoveredValue60 = recoveredValue59;
                  int recoveredValue61 = (int)(recoveredValue60);
                  java.lang.String recoveredValue62 = (java.lang.String)(recoveredValue50);
                  int recoveredValue63 = (int)(recoveredValue57);
                  int recoveredValue64 = (int)(recoveredValue58);
                  int recoveredValue65 = (int)(recoveredValue60);
                  recoveredValue49 = recoveredValue61;
                  recoveredValue50 = recoveredValue62;
                  recoveredValue51 = recoveredValue63;
                  recoveredValue52 = recoveredValue64;
                  recoveredValue53 = recoveredValue65;
                  continue looprecoveredValue54;
               } else {
                  java.lang.StringBuilder recoveredValue67 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue68 = ((java.lang.StringBuilder)(recoveredValue67)).insert((int)(0), (java.lang.String)(recoveredValue50));
                  java.lang.String recoveredValue69 = "cA\u0016";
                  java.lang.String recoveredValue70 = com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(recoveredValue69));
                  java.lang.StringBuilder recoveredValue71 = ((java.lang.StringBuilder)(recoveredValue68)).append((java.lang.String)(recoveredValue70));
                  java.lang.StringBuilder recoveredValue72 = ((java.lang.StringBuilder)(recoveredValue71)).append((int)(recoveredValue52));
                  java.lang.String recoveredValue73 = ((java.lang.StringBuilder)(recoveredValue72)).toString();
                  java.lang.String recoveredValue74 = recoveredValue73;
                  int recoveredValue75 = recoveredValue52 + (1);
                  int recoveredValue76 = (recoveredValue49 >>> 1);
                  int recoveredValue77 = recoveredValue76;
                  int recoveredValue78 = (int)(recoveredValue77);
                  java.lang.String recoveredValue79 = (java.lang.String)(recoveredValue74);
                  int recoveredValue80 = (int)(recoveredValue57);
                  int recoveredValue81 = (int)(recoveredValue75);
                  int recoveredValue82 = (int)(recoveredValue77);
                  recoveredValue49 = recoveredValue78;
                  recoveredValue50 = recoveredValue79;
                  recoveredValue51 = recoveredValue80;
                  recoveredValue52 = recoveredValue81;
                  recoveredValue53 = recoveredValue82;
                  continue looprecoveredValue54;
               }
            }
         }
      }
   }
}
