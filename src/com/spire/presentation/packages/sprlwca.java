package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public abstract class sprlwca implements sprbea {
   public List<Byte> spr_u203C_ = new ArrayList<>();
   public sprukha spr_u201D_;
   public sprgoha spr_u2031_;

   @Override
   public int spr_u2538__u2019_/* $VF was: spr┸’ */(byte[] abyte, int i, int j, boolean k) {
      char[] achar1 = new char[this.spr_u2503__u2018_/* $VF was: spr┃‘ */(j)];
      boolean flag = true;
      char[] achar = achar1;
      return this.spr_u224C__u2019_/* $VF was: spr≌’ */(abyte, i, j, achar, 0, (boolean)k);
   }

   public void spr_u2517__u215C_/* $VF was: spr┗⅜ */(sprycda sprycda, byte[] abyte, int i) {
      if (this.spr_u2031_.spr_u2243__u21C7__uFEFF__u2014_/* $VF was: spr≃⇇﻿— */(abyte, 0)) {
         sprlwca sprlwca = this;

         while (sprlwca.spr_u2031_.spr_u257A__u21C6_/* $VF was: spr╺⇆ */() > 0) {
            sprlwca = this;
            this.spr_u2584__u215B_/* $VF was: spr▄⅛ */(sprycda, this.spr_u2031_.spr_u00B6__u2516_/* $VF was: spr¶┖ */());
         }

         this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      }
   }

   public sprlwca(sprukha sprukha) {
      this.spr_u201D_ = sprukha;
      this.spr_u2031_ = sprukha.spr_u2018__u2519_/* $VF was: spr‘┙ */();
   }

   @Override
   public int spr_u224C__u2019_/* $VF was: spr≌’ */(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      this.spr_u222F__u215C_/* $VF was: spr∯⅜ */(abyte, i, j, achar, k);
      if (j == 0) {
         return 0;
      }

      sprycda sprycdax;
      sprycda sprycdax__local45_15 = sprycdax = this.spr_u258C__u215B_/* $VF was: spr▌⅛ */(abyte, i, j, achar, k, (boolean)l);

      while (sprycdax__local45_15.spr_u2018_ < sprycdax__local45_15.spr_u203C_) {
         sprycdax__local45_15 = sprycdax__local45_15;
         this.spr_u25CF__u215B_/* $VF was: spr●⅛ */(sprycdax__local45_15);
      }

      return sprycdax__local45_15.spr_u2020_ - k;
   }

   public void spr_u2584__u215B_/* $VF was: spr▄⅛ */(sprycda sprycda, char i) {
      sprycda.spr_u2031_[sprycda.spr_u2020_++] = (char)i;
   }

   public static char spr_u2522__u215C_/* $VF was: spr┢⅜ */(int i) {
      return (char)((i & 1023) + 56320);
   }

   public void spr_u2541__u215C_/* $VF was: spr╁⅜ */(sprycda sprycda, int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(sprycda.spr_u2026_, sprycda.spr_u2018_ - i, abyte, 0, i);
      this.spr_u2517__u215C_/* $VF was: spr┗⅜ */(sprycda, abyte, sprycda.spr_u2018_ - i);
   }

   public void spr_u244A__u215B_/* $VF was: spr⑊⅛ */(sprycda sprycda) {
      int i = sprycda.spr_u2018_;
      byte[] abyte = this.spr_u2542__u215C_/* $VF was: spr╂⅜ */(sprycda);
      sprycda sprycdax;
      if (sprycda.spr_u201D_) {
         sprycdax = sprycda;
         this.spr_u2517__u215C_/* $VF was: spr┗⅜ */(sprycda, abyte, i);
      } else {
         byte[] abyte1 = abyte;
         int j = abyte.length;

         int k;
         for (int l = k = 0; l < j; l = k) {
            byte b0 = abyte1[k];
            k++;
            this.spr_u203C_.add(b0);
         }

         sprycdax = sprycda;
      }

      sprycdax.spr_u2018_ = sprycda.spr_u203C_;
   }

   public final byte[] spr_u2542__u215C_/* $VF was: spr╂⅜ */(sprycda sprycda) {
      int i;
      byte[] abyte1 = new byte[i = sprycda.spr_u203C_ - sprycda.spr_u2018_];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(sprycda.spr_u2026_, sprycda.spr_u2018_, abyte, 0, i);
      sprycda.spr_u2018_ += i;
      return abyte;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.clear();
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      return this.spr_u2538__u2019_/* $VF was: spr┸’ */(abyte, i, j, true);
   }

   public static char spr_u2551__u215C_/* $VF was: spr║⅜ */(int i) {
      return (char)((i >>> 10) + 55232);
   }

   public sprycda spr_u258C__u215B_/* $VF was: spr▌⅛ */(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      if (this.spr_u203C_.isEmpty()) {
         return new sprycda(abyte, i, j, achar, k, (boolean)l);
      }

      byte[] abyte1 = this.spr_u2529__u215C_/* $VF was: spr┩⅜ */(abyte, i, j);
      this.spr_u2504_/* $VF was: spr┄ */();
      return new sprycda(abyte1, 0, abyte1.length, achar, k, (boolean)l);
   }

   public abstract void spr_u25CF__u215B_/* $VF was: spr●⅛ */(sprycda sprycda);

   public static boolean spr_u232D__u215C_/* $VF was: spr⌭⅜ */(int i) {
      return i >>> 16 == 0;
   }

   @Override
   public int spr_u2476__u2018_/* $VF was: spr⑶‘ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u224C__u2019_/* $VF was: spr≌’ */(abyte, i, j, achar, k, true);
   }

   public boolean spr_u2109__u252A_/* $VF was: spr℉┪ */(char i) {
      return sprmbka.spr_u2109__u252A_/* $VF was: spr℉┪ */((char)i);
   }

   private byte[] spr_u2529__u215C_(byte[] arg0, int arg1, int arg2) {
      java.util.List recoveredValue0 = this.spr_u203C_;
      int recoveredValue1 = ((java.util.List)(recoveredValue0)).size();
      int recoveredValue2 = (recoveredValue1 + arg2);
      byte[] recoveredValue3 = new byte[recoveredValue2];
      byte[] recoveredValue4 = recoveredValue3;
      java.util.List recoveredValue5 = this.spr_u203C_;
      byte[] recoveredValue6 = this.spr_u2591__u215B_((java.util.List)(recoveredValue5));
      java.util.List recoveredValue7 = this.spr_u203C_;
      int recoveredValue8 = ((java.util.List)(recoveredValue7)).size();
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(0), (java.lang.Object)(recoveredValue4), (int)(0), (int)(recoveredValue8));
      java.util.List recoveredValue9 = this.spr_u203C_;
      int recoveredValue10 = ((java.util.List)(recoveredValue9)).size();
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue4), (int)(recoveredValue10), (int)(arg2));
      return (byte[])(recoveredValue4);
   }

   private void spr_u222F__u215C_(byte[] arg0, int arg1, int arg2, char[] arg3, int arg4) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprmoo.spr_u2156__u201C_((java.lang.String)(("A\fW\u0010P"))))));
         throw recoveredValue3;
      }
      if (!(arg3 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue7 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprutr.spr_u2156__u201C_((java.lang.String)(("\u001ex\u001cb\u000e"))))));
         throw recoveredValue7;
      }
      if (arg1 < 0) {
         com.spire.presentation.packages.sprawja recoveredValue13 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprmoo.spr_u2156__u201C_((java.lang.String)(("A\fW\u0010j\u001bG\u0010["))))), (java.lang.String)((com.spire.presentation.packages.sprutr.spr_u2156__u201C_((java.lang.String)(("Q\u000fw/q\u0013w\u0018O<b\u000fq\u0004"))))));
         throw recoveredValue13;
      } else {
         int recoveredValue14 = arg0.length;
         if (!(arg1 <= recoveredValue14)) {
            com.spire.presentation.packages.sprawja recoveredValue20 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprmoo.spr_u2156__u201C_((java.lang.String)(("A\fW\u0010j\u001bG\u0010["))))), (java.lang.String)((com.spire.presentation.packages.sprutr.spr_u2156__u201C_((java.lang.String)(("Q\u000fw/q\u0013w\u0018O<b\u000fq\u0004"))))));
            throw recoveredValue20;
         }
         if (arg2 < 0) {
            com.spire.presentation.packages.sprawja recoveredValue26 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprmoo.spr_u2156__u201C_((java.lang.String)(("A\fW\u0010`\u001aV\u001bW"))))), (java.lang.String)((com.spire.presentation.packages.sprutr.spr_u2156__u201C_((java.lang.String)(("Q\u000fw/q\u0013w\u0018O<b\u000fq\u0004"))))));
            throw recoveredValue26;
         } else {
            int recoveredValue27 = arg0.length;
            int recoveredValue28 = (recoveredValue27 - arg1);
            if (!(arg2 <= recoveredValue28)) {
               com.spire.presentation.packages.sprawja recoveredValue34 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprmoo.spr_u2156__u201C_((java.lang.String)(("A\fW\u0010`\u001aV\u001bW"))))), (java.lang.String)((com.spire.presentation.packages.sprutr.spr_u2156__u201C_((java.lang.String)(("Q\u000fw/q\u0013w\u0018O<b\u000fq\u0004"))))));
               throw recoveredValue34;
            }
            if (arg4 < 0) {
               com.spire.presentation.packages.sprawja recoveredValue40 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprmoo.spr_u2156__u201C_((java.lang.String)(("@\u001dB\u0007j\u001bG\u0010["))))), (java.lang.String)((com.spire.presentation.packages.sprutr.spr_u2156__u201C_((java.lang.String)(("Q\u000fw/q\u0013w\u0018O<b\u000fq\u0004"))))));
               throw recoveredValue40;
            } else {
               int recoveredValue41 = arg3.length;
               if (!(arg4 <= recoveredValue41)) {
                  com.spire.presentation.packages.sprawja recoveredValue47 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprmoo.spr_u2156__u201C_((java.lang.String)(("@\u001dB\u0007j\u001bG\u0010["))))), (java.lang.String)((com.spire.presentation.packages.sprutr.spr_u2156__u201C_((java.lang.String)(("Q\u000fw/q\u0013w\u0018O<b\u000fq\u0004"))))));
                  throw recoveredValue47;
               }
               return;
            }
         }
      }
   }

   private byte[] spr_u2591__u215B_(java.util.List<java.lang.Byte> arg0) {
      int recoveredValue0 = ((java.util.List)(arg0)).size();
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      java.util.Iterator recoveredValue4 = ((java.util.List)(arg0)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (int)(recoveredValue3);
      java.util.Iterator recoveredValue7 = (java.util.Iterator)(recoveredValue4);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return (byte[])(recoveredValue2);
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue5)).next();
            java.lang.Byte recoveredValue11 = (java.lang.Byte)(recoveredValue10);
            java.lang.Byte recoveredValue12 = recoveredValue11;
            byte recoveredValue13 = ((java.lang.Byte)(recoveredValue12)).byteValue();
            int recoveredValue14 = recoveredValue6 + (1);
            recoveredValue2[recoveredValue6] = recoveredValue13;
            int recoveredValue15 = (int)(recoveredValue14);
            java.util.Iterator recoveredValue16 = (java.util.Iterator)(recoveredValue5);
            recoveredValue6 = recoveredValue15;
            recoveredValue7 = recoveredValue16;
            continue looprecoveredValue8;
         }
      }
   }
}
