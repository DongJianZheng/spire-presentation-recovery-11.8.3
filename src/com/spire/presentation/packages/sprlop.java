package com.spire.presentation.packages;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class sprlop implements sprtja {
   private boolean spr_u2018_;
   private final boolean spr_u2020_;
   private int spr_u2026_;
   private final sprhrp spr_u203C_;
   private final sprlwp spr_u201D_;
   private final sprhla spr_u2031_;

   @Override
   public synchronized void spr_u258F__u00A9_/* $VF was: spr▏© */(boolean i, boolean j, int k, int l, List<sprstp> list) throws IOException {
      if (j) {
         throw new UnsupportedOperationException();
      }

      if (this.spr_u2018_) {
         throw new IOException(sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("oOcPiG"));
      }

      this.spr_u2556__u2535_/* $VF was: spr╖┵ */((boolean)i, k, list);
   }

   @Override
   public synchronized void spr_u222D__u00AE_/* $VF was: spr∭® */() throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004K\bT\u0002C"));
      }

      this.spr_u2031_.flush();
   }

   @Override
   public synchronized void close() throws IOException {
      this.spr_u2018_ = true;
      this.spr_u2031_.close();
   }

   @Override
   public synchronized void spr_u215E__u00AE_/* $VF was: spr⅞® */(int i, long j) throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("oOcPiG"));
      }

      if (j != 0L && j <= 2147483647L) {
         byte b0 = 4;
         byte b1 = 8;
         byte b2 = 0;
         this.spr_u250C__u2534_/* $VF was: spr┌┴ */(i, b0, b1, b2);
         this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((int)j);
         this.spr_u2031_.flush();
      } else {
         String s = sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "P\u000eI\u0003H\u0010t\u000e]\u0002n\tD\u0015B\nB\tSG\u001aZ\u0007W\u0007\u001b[GP\u000eI\u0003H\u0010t\u000e]\u0002n\tD\u0015B\nB\tSG\u0019G\u0017\u001f\u0010\u0001A\u0001A\u0001A\u0001k]\u0007BT"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = j;
         throw spriup.spr_u2532__u2535_/* $VF was: spr┲┵ */(s, aobject);
      }
   }

   @Override
   public int spr_u2021__u2122_/* $VF was: spr‡™ */() {
      return this.spr_u2026_;
   }

   @Override
   public synchronized void spr_u2590__u00AE_/* $VF was: spr▐® */(sprzqp sprzqp) throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("oOcPiG"));
      }

      int i = sprzqp.spr_u2339_/* $VF was: spr⌹ */() * 6;
      byte b0 = 4;
      byte b1 = 0;
      byte b2 = 0;
      int l = 0;
      this.spr_u250C__u2534_/* $VF was: spr┌┴ */(b2, i, b0, b1);

      for (int j = 0; l < 10; l = ++j) {
         if (sprzqp.spr_u233B__u21C6_/* $VF was: spr⌻⇆ */(j)) {
            int k = j;
            sprlop sprlop;
            if (j == 4) {
               k = 3;
               sprlop = this;
            } else {
               if (k == 7) {
                  k = 4;
               }

               sprlop = this;
            }

            sprlop.spr_u2031_.spr_u2022__u00AE_/* $VF was: spr•® */(k);
            this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(sprzqp.spr_u2534_/* $VF was: spr┴ */(j));
         }
      }

      this.spr_u2031_.flush();
   }

   @Override
   public synchronized void spr_u00A7__u00AE_/* $VF was: spr§® */(boolean i, int j, List<sprstp> list) throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004K\bT\u0002C"));
      }

      this.spr_u2556__u2535_/* $VF was: spr╖┵ */((boolean)i, j, list);
   }

   @Override
   public synchronized void spr_u25D0__u00A9_/* $VF was: spr◐© */(boolean i, int j, sprhrp sprhrp, int k) throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("oOcPiG"));
      }

      byte b0 = 0;
      if (i) {
         b0 = (byte)(b0 | 1);
      }

      this.spr_u2507__u2534_/* $VF was: spr┇┴ */(j, b0, sprhrp, k);
   }

   @Override
   public synchronized void spr_u2506__u00AE_/* $VF was: spr┆® */(int i, List<sprstp> list) throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004K\bT\u0002C"));
      }

      this.spr_u2556__u2535_/* $VF was: spr╖┵ */(false, i, list);
   }

   @Override
   public synchronized void spr_u258B__u00AE_/* $VF was: spr▋® */(int i, sprmrp sprmrp, byte[] abyte) throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("oOcPiG"));
      }

      if (sprmrp.spr_u2022_ == -1) {
         String s = sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002U\u0015H\u0015d\bC\u0002\t\u000fS\u0013W$H\u0003BG\u001aZ\u0007J\u0016");
         Object[] aobject = new Object[0];
         boolean flag = true;
         throw spriup.spr_u2532__u2535_/* $VF was: spr┲┵ */(s, aobject);
      }

      int j = 8 + abyte.length;
      byte b0 = 7;
      byte b1 = 0;
      byte b2 = 0;
      this.spr_u250C__u2534_/* $VF was: spr┌┴ */(b2, j, b0, b1);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(i);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(sprmrp.spr_u2022_);
      if (abyte.length > 0) {
         this.spr_u2031_.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
      }

      this.spr_u2031_.flush();
   }

   @Override
   public synchronized void spr_u215C__u00AE_/* $VF was: spr⅜® */(sprzqp sprzqp) throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("oOcPiG"));
      }

      this.spr_u2026_ = sprzqp.spr_u322E__u20DE__u2536_/* $VF was: spr㈮⃞┶ */(this.spr_u2026_);
      byte b0 = 0;
      byte b1 = 4;
      byte b2 = 1;
      this.spr_u250C__u2534_/* $VF was: spr┌┴ */(0, b0, b1, b2);
      this.spr_u2031_.flush();
   }

   public sprlop(sprhla sprhla, boolean i) {
      this.spr_u2031_ = sprhla;
      this.spr_u2020_ = (boolean)i;
      this.spr_u203C_ = new sprhrp();
      this.spr_u201D_ = new sprlwp(this.spr_u203C_);
      this.spr_u2026_ = 16384;
   }

   public void spr_u2507__u2534_/* $VF was: spr┇┴ */(int i, byte j, sprhrp sprhrp, int k) throws IOException {
      byte b0 = 0;
      this.spr_u250C__u2534_/* $VF was: spr┌┴ */(i, k, b0, (byte)j);
      if (k > 0) {
         this.spr_u2031_.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, k);
      }
   }

   @Override
   public synchronized void spr_u2586__u00A9_/* $VF was: spr▆© */() throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004K\bT\u0002C"));
      }

      if (this.spr_u2020_) {
         if (spriup.spr_u2587__uFE3B_/* $VF was: spr▇︻ */().isLoggable(Level.FINE)) {
            Logger logger = spriup.spr_u2587__uFE3B_/* $VF was: spr▇︻ */();
            String s = sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u001d,`CmBfOwElB\u0003)P");
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = spriup.spr_u2584__u2022_/* $VF was: spr▄• */().spr_u215C__u2536_/* $VF was: spr⅜┶ */();
            logger.fine(String.format(s, aobject));
         }

         this.spr_u2031_.spr_u25A1__u00A9_/* $VF was: spr□© */(spriup.spr_u2584__u2022_/* $VF was: spr▄• */().spr_u21C7_/* $VF was: spr⇇ */());
         this.spr_u2031_.flush();
      }
   }

   @Override
   public synchronized void spr_u2581__u00A9_/* $VF was: spr▁© */(int i, sprmrp sprmrp) throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004K\bT\u0002C"));
      }

      if (sprmrp.spr_u2022_ == -1) {
         throw new IllegalArgumentException();
      }

      byte b0 = 4;
      byte b1 = 3;
      byte b2 = 0;
      this.spr_u250C__u2534_/* $VF was: spr┌┴ */(i, b0, b1, b2);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(sprmrp.spr_u2022_);
      this.spr_u2031_.flush();
   }

   public void spr_u2556__u2535_(boolean arg0, int arg1, java.util.List<com.spire.presentation.packages.sprstp> arg2) throws java.io.IOException {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2018_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.io.IOException recoveredValue4 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprhbh.spr_u2156__u201C_((java.lang.String)(("oOcPiG"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprlwp recoveredValue5 = ((com.spire.presentation.packages.sprlop)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprlwp)(recoveredValue5)).spr_u2524__u2535_((java.util.List)(arg2));
      com.spire.presentation.packages.sprhrp recoveredValue6 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
      long recoveredValue7 = ((com.spire.presentation.packages.sprhrp)(recoveredValue6)).spr_u2339_();
      long recoveredValue8 = recoveredValue7;
      int recoveredValue9 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2026_;
      long recoveredValue10 = (long)(recoveredValue9);
      long recoveredValue11 = java.lang.Math.min((long)(recoveredValue10), (long)(recoveredValue8));
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = 1;
      long recoveredValue15 = (long)(recoveredValue13);
      int recoveredValue16 = (recoveredValue8 > recoveredValue15 ? 1 : recoveredValue8 == recoveredValue15 ? 0 : -1);
      if (recoveredValue16 != 0) {
         int recoveredValue17 = 0;
         if ((arg0 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprlop)(this)).spr_u250C__u2534_((int)(arg1), (int)(recoveredValue13), (byte)((byte)(recoveredValue14)), (byte)((byte)(recoveredValue17)));
            com.spire.presentation.packages.sprhla recoveredValue18 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
            com.spire.presentation.packages.sprhrp recoveredValue19 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
            long recoveredValue20 = (long)(recoveredValue13);
            ((com.spire.presentation.packages.sprhla)(recoveredValue18)).spr_u00A7__u2122_((com.spire.presentation.packages.sprhrp)(recoveredValue19), (long)(recoveredValue20));
            long recoveredValue21 = (long)(recoveredValue13);
            int recoveredValue22 = (recoveredValue8 > recoveredValue21 ? 1 : recoveredValue8 == recoveredValue21 ? 0 : -1);
            if (recoveredValue22 <= 0) {
               return;
            } else {
               long recoveredValue23 = (long)(recoveredValue13);
               long recoveredValue24 = (recoveredValue8 - recoveredValue23);
               this.spr_u232D__u2534_((int)(arg1), (long)(recoveredValue24));
               return;
            }
         } else {
            int recoveredValue25 = (recoveredValue17 | 1);
            byte recoveredValue26 = (byte)(recoveredValue25);
            byte recoveredValue27 = recoveredValue26;
            ((com.spire.presentation.packages.sprlop)(this)).spr_u250C__u2534_((int)(arg1), (int)(recoveredValue13), (byte)((byte)(recoveredValue14)), (byte)(recoveredValue27));
            com.spire.presentation.packages.sprhla recoveredValue28 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
            com.spire.presentation.packages.sprhrp recoveredValue29 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
            long recoveredValue30 = (long)(recoveredValue13);
            ((com.spire.presentation.packages.sprhla)(recoveredValue28)).spr_u00A7__u2122_((com.spire.presentation.packages.sprhrp)(recoveredValue29), (long)(recoveredValue30));
            long recoveredValue31 = (long)(recoveredValue13);
            int recoveredValue32 = (recoveredValue8 > recoveredValue31 ? 1 : recoveredValue8 == recoveredValue31 ? 0 : -1);
            if (recoveredValue32 <= 0) {
               return;
            } else {
               long recoveredValue33 = (long)(recoveredValue13);
               long recoveredValue34 = (recoveredValue8 - recoveredValue33);
               this.spr_u232D__u2534_((int)(arg1), (long)(recoveredValue34));
               return;
            }
         }
      } else {
         int recoveredValue35 = 4;
         if ((arg0 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprlop)(this)).spr_u250C__u2534_((int)(arg1), (int)(recoveredValue13), (byte)((byte)(recoveredValue14)), (byte)((byte)(recoveredValue35)));
            com.spire.presentation.packages.sprhla recoveredValue36 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
            com.spire.presentation.packages.sprhrp recoveredValue37 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
            long recoveredValue38 = (long)(recoveredValue13);
            ((com.spire.presentation.packages.sprhla)(recoveredValue36)).spr_u00A7__u2122_((com.spire.presentation.packages.sprhrp)(recoveredValue37), (long)(recoveredValue38));
            long recoveredValue39 = (long)(recoveredValue13);
            int recoveredValue40 = (recoveredValue8 > recoveredValue39 ? 1 : recoveredValue8 == recoveredValue39 ? 0 : -1);
            if (recoveredValue40 <= 0) {
               return;
            } else {
               long recoveredValue41 = (long)(recoveredValue13);
               long recoveredValue42 = (recoveredValue8 - recoveredValue41);
               this.spr_u232D__u2534_((int)(arg1), (long)(recoveredValue42));
               return;
            }
         } else {
            int recoveredValue43 = (recoveredValue35 | 1);
            byte recoveredValue44 = (byte)(recoveredValue43);
            byte recoveredValue45 = recoveredValue44;
            ((com.spire.presentation.packages.sprlop)(this)).spr_u250C__u2534_((int)(arg1), (int)(recoveredValue13), (byte)((byte)(recoveredValue14)), (byte)(recoveredValue45));
            com.spire.presentation.packages.sprhla recoveredValue46 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
            com.spire.presentation.packages.sprhrp recoveredValue47 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
            long recoveredValue48 = (long)(recoveredValue13);
            ((com.spire.presentation.packages.sprhla)(recoveredValue46)).spr_u00A7__u2122_((com.spire.presentation.packages.sprhrp)(recoveredValue47), (long)(recoveredValue48));
            long recoveredValue49 = (long)(recoveredValue13);
            int recoveredValue50 = (recoveredValue8 > recoveredValue49 ? 1 : recoveredValue8 == recoveredValue49 ? 0 : -1);
            if (recoveredValue50 <= 0) {
               return;
            } else {
               long recoveredValue51 = (long)(recoveredValue13);
               long recoveredValue52 = (recoveredValue8 - recoveredValue51);
               this.spr_u232D__u2534_((int)(arg1), (long)(recoveredValue52));
               return;
            }
         }
      }
   }

   public void spr_u250C__u2534_/* $VF was: spr┌┴ */(int i, int j, byte k, byte l) throws IOException {
      if (spriup.spr_u2587__uFE3B_/* $VF was: spr▇︻ */().isLoggable(Level.FINE)) {
         spriup.spr_u2587__uFE3B_/* $VF was: spr▇︻ */().fine(sprmxp.spr_u222C__u2535_/* $VF was: spr∬┵ */(false, i, j, (byte)k, (byte)l));
      }

      if (j > this.spr_u2026_) {
         String s = sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!u&j\"x4n=b8b5u(uGK\u0002I\u0000S\u000f\u0007Y\u0007BC]\u0007BC");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = this.spr_u2026_;
         aobject[1] = j;
         throw spriup.spr_u2532__u2535_/* $VF was: spr┲┵ */(s, aobject);
      }

      if ((i & -2147483648) != 0) {
         String s1 = sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("~F\u007fF~UiG,AeW,PiW6\u0003)P");
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         aobject1[0] = i;
         throw spriup.spr_u2532__u2535_/* $VF was: spr┲┵ */(s1, aobject1);
      }

      spriup.spr_u2327__u2535_/* $VF was: spr⌧┵ */(this.spr_u2031_, j);
      this.spr_u2031_.spr_u2592__u00A9_/* $VF was: spr▒© */(k & 0xFF);
      this.spr_u2031_.spr_u2592__u00A9_/* $VF was: spr▒© */(l & 0xFF);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(i & 2147483647);
   }

   @Override
   public synchronized void spr_u2555__u00AE_(int arg0, int arg1, java.util.List<com.spire.presentation.packages.sprstp> arg2) throws java.io.IOException {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2018_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.io.IOException recoveredValue4 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprmwy.spr_u2156__u201C_((java.lang.String)(("\u0004K\bT\u0002C"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprlwp recoveredValue5 = ((com.spire.presentation.packages.sprlop)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprlwp)(recoveredValue5)).spr_u2524__u2535_((java.util.List)(arg2));
      com.spire.presentation.packages.sprhrp recoveredValue6 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
      long recoveredValue7 = ((com.spire.presentation.packages.sprhrp)(recoveredValue6)).spr_u2339_();
      long recoveredValue8 = recoveredValue7;
      int recoveredValue9 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2026_;
      int recoveredValue10 = (recoveredValue9 - 4);
      long recoveredValue11 = (long)(recoveredValue10);
      long recoveredValue12 = java.lang.Math.min((long)(recoveredValue11), (long)(recoveredValue8));
      int recoveredValue13 = (int)(recoveredValue12);
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = 5;
      long recoveredValue16 = (long)(recoveredValue14);
      int recoveredValue17 = (recoveredValue8 > recoveredValue16 ? 1 : recoveredValue8 == recoveredValue16 ? 0 : -1);
      if (recoveredValue17 != 0) {
         int recoveredValue18 = 0;
         int recoveredValue19 = (recoveredValue14 + 4);
         ((com.spire.presentation.packages.sprlop)(this)).spr_u250C__u2534_((int)(arg0), (int)(recoveredValue19), (byte)((byte)(recoveredValue15)), (byte)((byte)(recoveredValue18)));
         com.spire.presentation.packages.sprhla recoveredValue20 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
         int recoveredValue21 = (arg1 & 2147483647);
         com.spire.presentation.packages.sprhla recoveredValue22 = ((com.spire.presentation.packages.sprhla)(recoveredValue20)).spr_u2536__u00AE_((int)(recoveredValue21));
         com.spire.presentation.packages.sprhla recoveredValue23 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
         com.spire.presentation.packages.sprhrp recoveredValue24 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
         long recoveredValue25 = (long)(recoveredValue14);
         ((com.spire.presentation.packages.sprhla)(recoveredValue23)).spr_u00A7__u2122_((com.spire.presentation.packages.sprhrp)(recoveredValue24), (long)(recoveredValue25));
         long recoveredValue26 = (long)(recoveredValue14);
         int recoveredValue27 = (recoveredValue8 > recoveredValue26 ? 1 : recoveredValue8 == recoveredValue26 ? 0 : -1);
         if (recoveredValue27 <= 0) {
            return;
         } else {
            long recoveredValue28 = (long)(recoveredValue14);
            long recoveredValue29 = (recoveredValue8 - recoveredValue28);
            this.spr_u232D__u2534_((int)(arg0), (long)(recoveredValue29));
            return;
         }
      } else {
         int recoveredValue30 = 4;
         int recoveredValue31 = (recoveredValue14 + 4);
         ((com.spire.presentation.packages.sprlop)(this)).spr_u250C__u2534_((int)(arg0), (int)(recoveredValue31), (byte)((byte)(recoveredValue15)), (byte)((byte)(recoveredValue30)));
         com.spire.presentation.packages.sprhla recoveredValue32 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
         int recoveredValue33 = (arg1 & 2147483647);
         com.spire.presentation.packages.sprhla recoveredValue34 = ((com.spire.presentation.packages.sprhla)(recoveredValue32)).spr_u2536__u00AE_((int)(recoveredValue33));
         com.spire.presentation.packages.sprhla recoveredValue35 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
         com.spire.presentation.packages.sprhrp recoveredValue36 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
         long recoveredValue37 = (long)(recoveredValue14);
         ((com.spire.presentation.packages.sprhla)(recoveredValue35)).spr_u00A7__u2122_((com.spire.presentation.packages.sprhrp)(recoveredValue36), (long)(recoveredValue37));
         long recoveredValue38 = (long)(recoveredValue14);
         int recoveredValue39 = (recoveredValue8 > recoveredValue38 ? 1 : recoveredValue8 == recoveredValue38 ? 0 : -1);
         if (recoveredValue39 <= 0) {
            return;
         } else {
            long recoveredValue40 = (long)(recoveredValue14);
            long recoveredValue41 = (recoveredValue8 - recoveredValue40);
            this.spr_u232D__u2534_((int)(arg0), (long)(recoveredValue41));
            return;
         }
      }
   }

   @Override
   public synchronized void spr_u2020__u00AE_/* $VF was: spr†® */(boolean i, int j, int k) throws IOException {
      if (this.spr_u2018_) {
         throw new IOException(sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("oOcPiG"));
      }

      byte b0 = 8;
      byte b1 = 6;
      int l = i ? 1 : 0;
      byte b2 = 0;
      this.spr_u250C__u2534_/* $VF was: spr┌┴ */(b2, b0, b1, (byte)l);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(j);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(k);
      this.spr_u2031_.flush();
   }

   private void spr_u232D__u2534_(int arg0, long arg1) throws java.io.IOException {
      long recoveredValue0 = (long)(arg1);
      long recoveredValue1 = (long)(arg1);
      looprecoveredValue2: while (true) {
         int recoveredValue3 = (recoveredValue1 > 0L ? 1 : recoveredValue1 == 0L ? 0 : -1);
         if (recoveredValue3 <= 0) {
            return;
         } else {
            int recoveredValue4 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2026_;
            long recoveredValue5 = (long)(recoveredValue4);
            long recoveredValue6 = java.lang.Math.min((long)(recoveredValue5), (long)(recoveredValue0));
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = recoveredValue7;
            long recoveredValue9 = (long)(recoveredValue8);
            long recoveredValue10 = (recoveredValue0 - recoveredValue9);
            long recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (recoveredValue11 > 0L ? 1 : recoveredValue11 == 0L ? 0 : -1);
            if (recoveredValue12 != 0) {
               ((com.spire.presentation.packages.sprlop)(this)).spr_u250C__u2534_((int)(arg0), (int)(recoveredValue8), (byte)((byte)(9)), (byte)((byte)(0)));
               com.spire.presentation.packages.sprhla recoveredValue13 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
               com.spire.presentation.packages.sprhrp recoveredValue14 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
               long recoveredValue15 = (long)(recoveredValue8);
               ((com.spire.presentation.packages.sprhla)(recoveredValue13)).spr_u00A7__u2122_((com.spire.presentation.packages.sprhrp)(recoveredValue14), (long)(recoveredValue15));
               long recoveredValue16 = (long)(recoveredValue11);
               long recoveredValue17 = (long)(recoveredValue11);
               recoveredValue0 = recoveredValue16;
               recoveredValue1 = recoveredValue17;
               continue looprecoveredValue2;
            } else {
               ((com.spire.presentation.packages.sprlop)(this)).spr_u250C__u2534_((int)(arg0), (int)(recoveredValue8), (byte)((byte)(9)), (byte)((byte)(4)));
               com.spire.presentation.packages.sprhla recoveredValue18 = ((com.spire.presentation.packages.sprlop)(this)).spr_u2031_;
               com.spire.presentation.packages.sprhrp recoveredValue19 = ((com.spire.presentation.packages.sprlop)(this)).spr_u203C_;
               long recoveredValue20 = (long)(recoveredValue8);
               ((com.spire.presentation.packages.sprhla)(recoveredValue18)).spr_u00A7__u2122_((com.spire.presentation.packages.sprhrp)(recoveredValue19), (long)(recoveredValue20));
               long recoveredValue21 = (long)(recoveredValue11);
               long recoveredValue22 = (long)(recoveredValue11);
               recoveredValue0 = recoveredValue21;
               recoveredValue1 = recoveredValue22;
               continue looprecoveredValue2;
            }
         }
      }
   }
}
