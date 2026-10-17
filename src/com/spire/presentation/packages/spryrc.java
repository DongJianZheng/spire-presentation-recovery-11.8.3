package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcvc;
import com.spire.presentation.packages.spresc;
import com.spire.presentation.packages.sprgg;
import com.spire.presentation.packages.sprkvc;
import com.spire.presentation.packages.sprnyc;
import com.spire.presentation.packages.sprqwc;
import com.spire.presentation.packages.sprsc;
import com.spire.presentation.packages.spryad;
import com.spire.presentation.packages.sprytc;
import com.spire.presentation.packages.sprzsc;
import java.io.OutputStream;
import java.util.Enumeration;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

public class spryrc {
   private Hashtable spr_u2019_ = new Hashtable();
   private final spresc spr_u00B6_;
   private boolean spr_u201C_;
   private int spr_u2018_;
   private Hashtable spr_u2020_ = null;
   private int spr_u2026_;
   private sprgg spr_u203C_;
   private static final int spr_u201D_ = 10;
   private Vector spr_u2031_ = new Vector();

   public spryrc(sprsc sprsc, spresc spresc) {
      this.spr_u201C_ = true;
      this.spr_u2026_ = 0;
      this.spr_u2018_ = 0;
      this.spr_u00B6_ = spresc;
      this.spr_u203C_ = new sprkvc();
      this.spr_u203C_.spr_u252F_/* $VF was: spr┯ */(sprsc);
   }

   public byte[] spr_u2578__uFE34_/* $VF was: spr╸︴ */(short i) throws IOException {
      sprcvc sprcvc;
      if ((sprcvc = this.spr_u3020__uFE34_/* $VF was: spr〠︴ */()).spr_u2583_/* $VF was: spr▃ */() != i) {
         throw new spryad((short)10);
      } else {
         return sprcvc.spr_u224B__uFE3B_/* $VF was: spr≋︻ */();
      }
   }

   public sprgg spr_u2542__uFE34_/* $VF was: spr╂︴ */() {
      sprgg sprgg = this.spr_u203C_;
      this.spr_u203C_ = this.spr_u203C_.spr_u201C__uFEFF__u2014_/* $VF was: spr“﻿— */();
      return sprgg;
   }

   public void spr_u2525__uFE34_/* $VF was: spr┥︴ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u2547__uFE34_/* $VF was: spr╇︴ */() {
      sprnyc sprnyc = null;
      spryrc spryrc;
      if (!this.spr_u201C_) {
         spryrc = this;
         this.spr_u25A4__uFE34_/* $VF was: spr▤︴ */();
      } else {
         if (this.spr_u2019_ != null) {
            sprnyc = new sprnyc(this);
         }

         spryrc = this;
      }

      spryrc.spr_u00B6_.spr_u233C__uFE34_/* $VF was: spr⌼︴ */(sprnyc);
   }

   public sprcvc spr_u3020__uFE34_/* $VF was: spr〠︴ */() throws IOException {
      if (this.spr_u201C_) {
         this.spr_u201C_ = false;
         this.spr_u2582__uFE34_/* $VF was: spr▂︴ */();
      }

      sprqwc sprqwcxx;
      byte[] abyte;
      if ((sprqwcxx = (sprqwc)this.spr_u2019_.get(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(this.spr_u2018_))) != null && (abyte = sprqwcxx.spr_u2507__uFE3B_/* $VF was: spr┇︻ */()) != null) {
         this.spr_u2020_ = null;
         return this.spr_u252C__uFE3B_/* $VF was: spr┬︻ */(new sprcvc(this.spr_u2018_++, sprqwcxx.spr_u2583_/* $VF was: spr▃ */(), abyte, null));
      }

      byte[] abyte2 = null;
      int k1 = 1000;
      spryrc spryrc = this;

      while (true) {
         int i = spryrc.spr_u00B6_.spr_u224B__uFEFF__u2014_/* $VF was: spr≋﻿— */();
         if (abyte2 == null || abyte2.length < i) {
            byte[] abyte3 = new byte[i];
            boolean flag = true;
            abyte2 = abyte3;
         }

         try {
            label72:
            while (true) {
               spryrc = this;

               while (true) {
                  int j;
                  if ((j = spryrc.spr_u00B6_.spr_u253F_/* $VF was: spr┿ */(abyte2, 0, i, k1)) < 0) {
                     break label72;
                  }

                  if (j < 12) {
                     spryrc = this;
                  } else {
                     int k = sprzsc.spr_u232C__u2023_/* $VF was: spr⌬‣ */(abyte2, 9);
                     if (j != k + 12) {
                        spryrc = this;
                     } else {
                        int l;
                        if ((l = sprzsc.spr_u2154__u2022_/* $VF was: spr⅔• */(abyte2, 4)) > this.spr_u2018_ + 10) {
                           spryrc = this;
                        } else {
                           short short1 = sprzsc.spr_u224C__u2023_/* $VF was: spr≌‣ */(abyte2, 0);
                           int i1 = sprzsc.spr_u232C__u2023_/* $VF was: spr⌬‣ */(abyte2, 1);
                           int j1;
                           if ((j1 = sprzsc.spr_u232C__u2023_/* $VF was: spr⌬‣ */(abyte2, 6)) + k <= i1) {
                              if (l < this.spr_u2018_) {
                                 sprqwc sprqwcx;
                                 if (this.spr_u2020_ != null && (sprqwcx = (sprqwc)this.spr_u2020_.get(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(l))) != null) {
                                    sprqwcx.spr_u2153__uFE34_/* $VF was: spr⅓︴ */(short1, i1, abyte2, 12, j1, k);
                                    if (spr_u2449__uFE3B_/* $VF was: spr⑉︻ */(this.spr_u2020_)) {
                                       this.spr_u2556__uFE3B_/* $VF was: spr╖︻ */();
                                       k1 = Math.min(k1 * 2, 60000);
                                       spr_u2541__uFE34_/* $VF was: spr╁︴ */(this.spr_u2020_);
                                    }
                                 }
                              } else {
                                 sprqwc sprqwcx;
                                 if ((sprqwcx = (sprqwc)this.spr_u2019_.get(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(l))) == null) {
                                    sprqwcx = new sprqwc(short1, i1);
                                    this.spr_u2019_.put(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(l), sprqwcx);
                                 }

                                 sprqwcx.spr_u2153__uFE34_/* $VF was: spr⅓︴ */(short1, i1, abyte2, 12, j1, k);
                                 byte[] abyte1;
                                 if (l == this.spr_u2018_ && (abyte1 = sprqwcx.spr_u2507__uFE3B_/* $VF was: spr┇︻ */()) != null) {
                                    this.spr_u2020_ = null;
                                    return this.spr_u252C__uFE3B_/* $VF was: spr┬︻ */(new sprcvc(this.spr_u2018_++, sprqwcx.spr_u2583_/* $VF was: spr▃ */(), abyte1, null));
                                 }
                              }
                              break;
                           }

                           spryrc = this;
                        }
                     }
                  }
               }
            }
         } catch (IOException ioexception) {
         }

         spryrc = this;
         this.spr_u2556__uFE3B_/* $VF was: spr╖︻ */();
         k1 = Math.min(k1 * 2, 60000);
      }
   }

   public void spr_u2013__uFE3B_/* $VF was: spr–︻ */(short i, byte[] abyte) throws IOException {
      sprzsc.spr_u222B__u2023_/* $VF was: spr∫‣ */(abyte.length);
      if (!this.spr_u201C_) {
         this.spr_u25A4__uFE34_/* $VF was: spr▤︴ */();
         this.spr_u201C_ = true;
         this.spr_u2031_.removeAllElements();
      }

      sprcvc sprcvcx;
      sprcvc sprcvcx__local165_14 = sprcvcx = new sprcvc(this.spr_u2026_++, (short)i, abyte, null);
      this.spr_u2031_.addElement(sprcvcx__local165_14);
      this.spr_u2022__uFE3B_/* $VF was: spr•︻ */(sprcvcx__local165_14);
      this.spr_u252C__uFE3B_/* $VF was: spr┬︻ */(sprcvcx__local165_14);
   }

   public sprgg spr_u252F__uFE3B_/* $VF was: spr┯︻ */() {
      return this.spr_u203C_;
   }

   public void spr_u25A0__uFE34_/* $VF was: spr■︴ */() {
      this.spr_u203C_ = this.spr_u203C_.spr_u2535_/* $VF was: spr┵ */();
   }

   public static Hashtable spr_uFE3C__uFE3B_(spryrc arg0) {
      return arg0.spr_u2019_;
   }

   private /* synthetic */ void spr_u25A4__uFE34_() {
        Enumeration enumeration = this.spr_u2019_.keys();
        while (enumeration.hasMoreElements()) {
            if ((Integer)enumeration.nextElement() < this.spr_u2018_) continue;
        }
    }

   private /* synthetic */ void spr_u2556__uFE3B_() throws IOException {
        int n;
        this.spr_u00B6_.spr_u258F__uFE34_();
        int n2 = n = 0;
        while (n2 < this.spr_u2031_.size()) {
            spryrc spryrc2 = this;
            spryrc2.spr_u2022__uFE3B_((sprcvc)spryrc2.spr_u2031_.elementAt(n++));
            n2 = n;
        }
    }

   public static int spr_u2527__uFE3B_(com.spire.presentation.packages.spryrc arg0) {
      int recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }

   public static void spr_u2590__uFE34_(java.util.Hashtable arg0) {
      com.spire.presentation.packages.spryrc.spr_u2541__uFE34_((java.util.Hashtable)(arg0));
      return;
   }

   public static void spr_u2529__uFE3B_(com.spire.presentation.packages.spryrc arg0) throws java.io.IOException {
      arg0.spr_u2556__uFE3B_();
      return;
   }

   public static boolean spr_u06E9__uFE3B_(java.util.Hashtable arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.spryrc.spr_u2449__uFE3B_((java.util.Hashtable)(arg0));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprcvc spr_u252C__uFE3B_(com.spire.presentation.packages.sprcvc arg0) throws java.io.IOException {
      short recoveredValue0 = ((com.spire.presentation.packages.sprcvc)(arg0)).spr_u2583_();
      if (recoveredValue0 == 0) {
         return (com.spire.presentation.packages.sprcvc)(arg0);
      } else {
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprcvc)(arg0)).spr_u224B__uFE3B_();
         byte[] recoveredValue2 = recoveredValue1;
         byte[] recoveredValue3 = new byte[12];
         byte[] recoveredValue4 = recoveredValue3;
         short recoveredValue5 = ((com.spire.presentation.packages.sprcvc)(arg0)).spr_u2583_();
         com.spire.presentation.packages.sprzsc.spr_u2102__u2023_((short)(recoveredValue5), (byte[])(recoveredValue4), (int)(0));
         int recoveredValue6 = recoveredValue2.length;
         com.spire.presentation.packages.sprzsc.spr_u258B__u2023_((int)(recoveredValue6), (byte[])(recoveredValue4), (int)(1));
         int recoveredValue7 = ((com.spire.presentation.packages.sprcvc)(arg0)).spr_u252E__uFE3B_();
         com.spire.presentation.packages.sprzsc.spr_u2545__u2023_((int)(recoveredValue7), (byte[])(recoveredValue4), (int)(4));
         com.spire.presentation.packages.sprzsc.spr_u258B__u2023_((int)(0), (byte[])(recoveredValue4), (int)(6));
         int recoveredValue8 = recoveredValue2.length;
         com.spire.presentation.packages.sprzsc.spr_u258B__u2023_((int)(recoveredValue8), (byte[])(recoveredValue4), (int)(9));
         com.spire.presentation.packages.sprgg recoveredValue9 = this.spr_u203C_;
         int recoveredValue10 = recoveredValue4.length;
         ((com.spire.presentation.packages.sprgg)(recoveredValue9)).spr_u2449_((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue10));
         com.spire.presentation.packages.sprgg recoveredValue11 = this.spr_u203C_;
         int recoveredValue12 = recoveredValue2.length;
         ((com.spire.presentation.packages.sprgg)(recoveredValue11)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue12));
         return (com.spire.presentation.packages.sprcvc)(arg0);
      }
   }

   private void spr_u2582__uFE34_() {
      java.util.Hashtable recoveredValue0 = this.spr_u2019_;
      com.spire.presentation.packages.spryrc.spr_u2541__uFE34_((java.util.Hashtable)(recoveredValue0));
      java.util.Hashtable recoveredValue1 = this.spr_u2019_;
      this.spr_u2020_ = recoveredValue1;
      java.util.Hashtable recoveredValue3 = new java.util.Hashtable();
      this.spr_u2019_ = recoveredValue3;
      return;
   }

   private static boolean spr_u2449__uFE3B_(java.util.Hashtable arg0) {
      java.util.Enumeration recoveredValue0 = ((java.util.Hashtable)(arg0)).elements();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return ((1 & 1) != 0);
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprqwc recoveredValue5 = (com.spire.presentation.packages.sprqwc)(recoveredValue4);
            byte[] recoveredValue6 = ((com.spire.presentation.packages.sprqwc)(recoveredValue5)).spr_u2507__uFE3B_();
            if (recoveredValue6 != null) {
               continue looprecoveredValue2;
            } else {
               return ((0 & 1) != 0);
            }
         }
      }
   }

   private static void spr_u2541__uFE34_(java.util.Hashtable arg0) {
      java.util.Enumeration recoveredValue0 = ((java.util.Hashtable)(arg0)).elements();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.util.Enumeration recoveredValue2 = (java.util.Enumeration)(recoveredValue0);
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Enumeration)(recoveredValue2)).hasMoreElements();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprqwc recoveredValue6 = (com.spire.presentation.packages.sprqwc)(recoveredValue5);
            ((com.spire.presentation.packages.sprqwc)(recoveredValue6)).spr_u2504_();
            java.util.Enumeration recoveredValue7 = (java.util.Enumeration)(recoveredValue1);
            recoveredValue2 = recoveredValue7;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2022__uFE3B_(com.spire.presentation.packages.sprcvc arg0) throws java.io.IOException {
      com.spire.presentation.packages.spresc recoveredValue0 = ((com.spire.presentation.packages.spryrc)(this)).spr_u00B6_;
      int recoveredValue1 = ((com.spire.presentation.packages.spresc)(recoveredValue0)).spr_u2533_();
      int recoveredValue2 = (recoveredValue1 - 12);
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 >= 1) {
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprcvc)(arg0)).spr_u224B__uFE3B_();
         int recoveredValue5 = recoveredValue4.length;
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         looprecoveredValue9: while (true) {
            int recoveredValue10 = (recoveredValue6 - recoveredValue8);
            int recoveredValue11 = java.lang.Math.min((int)(recoveredValue10), (int)(recoveredValue3));
            int recoveredValue12 = recoveredValue11;
            this.spr_u2534__uFE3B_((com.spire.presentation.packages.sprcvc)(arg0), (int)(recoveredValue8), (int)(recoveredValue12));
            int recoveredValue13 = (recoveredValue8 + recoveredValue12);
            int recoveredValue14 = recoveredValue13;
            if (recoveredValue13 < recoveredValue6) {
               int recoveredValue15 = (int)(recoveredValue14);
               recoveredValue8 = recoveredValue15;
               continue looprecoveredValue9;
            } else {
               return;
            }
         }
      } else {
         com.spire.presentation.packages.spryad recoveredValue17 = new com.spire.presentation.packages.spryad((short)((short)(80)));
         throw recoveredValue17;
      }
   }

   private void spr_u2534__uFE3B_(com.spire.presentation.packages.sprcvc arg0, int arg1, int arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprytc recoveredValue2 = new com.spire.presentation.packages.sprytc((int)(((12 + arg2))));
      com.spire.presentation.packages.sprytc recoveredValue3 = recoveredValue2;
      short recoveredValue4 = ((com.spire.presentation.packages.sprcvc)(arg0)).spr_u2583_();
      com.spire.presentation.packages.sprzsc.spr_u2159__u2023_((short)(recoveredValue4), (java.io.OutputStream)(recoveredValue3));
      byte[] recoveredValue5 = ((com.spire.presentation.packages.sprcvc)(arg0)).spr_u224B__uFE3B_();
      int recoveredValue6 = recoveredValue5.length;
      com.spire.presentation.packages.sprzsc.spr_u322E__u20DE__u2023_((int)(recoveredValue6), (java.io.OutputStream)(recoveredValue3));
      int recoveredValue7 = ((com.spire.presentation.packages.sprcvc)(arg0)).spr_u252E__uFE3B_();
      com.spire.presentation.packages.sprzsc.spr_u232E__u2023_((int)(recoveredValue7), (java.io.OutputStream)(recoveredValue3));
      com.spire.presentation.packages.sprzsc.spr_u322E__u20DE__u2023_((int)(arg1), (java.io.OutputStream)(recoveredValue3));
      com.spire.presentation.packages.sprzsc.spr_u322E__u20DE__u2023_((int)(arg2), (java.io.OutputStream)(recoveredValue3));
      byte[] recoveredValue8 = ((com.spire.presentation.packages.sprcvc)(arg0)).spr_u224B__uFE3B_();
      ((com.spire.presentation.packages.sprytc)(recoveredValue3)).write((byte[])(recoveredValue8), (int)(arg1), (int)(arg2));
      com.spire.presentation.packages.spresc recoveredValue9 = ((com.spire.presentation.packages.spryrc)(this)).spr_u00B6_;
      ((com.spire.presentation.packages.sprytc)(recoveredValue3)).spr_u2447__uFE3B_((com.spire.presentation.packages.spresc)(recoveredValue9));
      return;
   }
}
