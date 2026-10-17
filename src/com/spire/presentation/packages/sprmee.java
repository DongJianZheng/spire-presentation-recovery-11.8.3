package com.spire.presentation.packages;

import java.io.IOException;

public class sprmee extends sprkra implements sprkj {
   public static final int spr_u00AE_ = 5;
   public static final int spr_u00A9_ = 8;
   public static final int spr_u2019_ = 0;
   public static final int spr_u00B6_ = 1;
   private int spr_u201C_;
   private spra spr_u2018_;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 6;
   public static final int spr_u2031_ = 7;

   public sprmee(int i, spra spra) {
      this.spr_u2018_ = spra;
      this.spr_u201C_ = i;
   }

   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201C_ == 4 ? new sprhse(true, this.spr_u201C_, this.spr_u2018_) : new sprhse(false, this.spr_u201C_, this.spr_u2018_);
   }

   public sprmee(spruhe spruhe) {
      this.spr_u2018_ = spruhe;
      this.spr_u201C_ = 4;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(this.spr_u201C_);
      stringbuffer.append(": ");
      StringBuffer stringbuffer1;
      switch (this.spr_u201C_) {
         case 1:
         case 2:
         case 6:
            stringbuffer1 = stringbuffer;


            stringbuffer.append(sprcae.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2018_).spr_u2327_/* $VF was: spr⌧ */());
            break;
         case 3:
         case 5:
         default:
            stringbuffer1 = stringbuffer;
            stringbuffer.append(this.spr_u2018_.toString());
            break;
         case 4:
            stringbuffer1 = stringbuffer;
            stringbuffer.append(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2018_).toString());
      }

      return stringbuffer1.toString();
   }

   public spra spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   /** @deprecated */
   public sprmee(spruib spruib) {
      this.spr_u2018_ = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(spruib);
      this.spr_u201C_ = 4;
   }

   public sprmee(int i, String s) {
      this.spr_u201C_ = i;
      if (i == 1 || i == 2 || i == 6) {
         this.spr_u2018_ = new sprcae(s);
      } else if (i == 8) {
         this.spr_u2018_ = new sprtzd(s);
      } else if (i == 4) {
         this.spr_u2018_ = new spruhe(s);
      } else if (i == 7) {
         byte[] abyte;
         if ((abyte = this.spr_u2582__u21AE_/* $VF was: spr▂↮ */(s)) != null) {
            this.spr_u2018_ = new sprlqe(abyte);
         } else {
            throw new IllegalArgumentException(spreip.spr_u2156__u201C_/* $VF was: spr⅖“ */("hD\u0001UEpSqRg\u0001}R4HzWuM}E"));
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%\"c8d<6#')7?d\u001f0>-\"#l\"#6l0-#vd")).append(i).toString()
         );
      }
   }

   public static sprmee spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, true));
   }

   public static sprmee spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprmee) {
         return (sprmee)object;
      }

      if (object instanceof spryte) {
         spryte spryte;
         int i;
         switch (i = (spryte = (spryte)object).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
            case 0:
               return new sprmee(i, sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false));
            case 1:
               return new sprmee(i, sprcae.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false));
            case 2:
               return new sprmee(i, sprcae.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false));
            case 3:
               throw new IllegalArgumentException(new StringBuilder().insert(0, spreip.spr_u2156__u201C_/* $VF was: spr⅖“ */("TzJzNcO4UuF.\u0001")).append(i).toString());
            case 4:
               return new sprmee(i, spruhe.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, true));
            case 5:
               return new sprmee(i, sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false));
            case 6:
               return new sprmee(i, sprcae.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false));
            case 7:
               return new sprmee(i, sprxue.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false));
            case 8:
               return new sprmee(i, sprtzd.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false));
         }
      }

      if (object instanceof byte[]) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("9*-& !l0#d<%>7)d)*/+(!(d+!\"!>% d\"%!!"));
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spreip.spr_u2156__u201C_/* $VF was: spr⅖“ */("TzJzNcO4NvKqB`\u0001}O4FqU]OgUuOwD.\u0001"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   private byte[] spr_u2582__u21AE_(java.lang.String arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprqta.spr_u233C__u201D_((java.lang.String)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         int recoveredValue1 = ((java.lang.String)(arg0)).indexOf((int)(47));
         int recoveredValue2 = recoveredValue1;
         if (recoveredValue1 >= 0) {
            byte[] recoveredValue3 = new byte[32];
            byte[] recoveredValue4 = recoveredValue3;
            java.lang.String recoveredValue5 = ((java.lang.String)(arg0)).substring((int)(0), (int)(recoveredValue2));
            int[] recoveredValue6 = this.spr_u2156__u21AE_((java.lang.String)(recoveredValue5));
            int[] recoveredValue7 = recoveredValue6;
            this.spr_u250C__u21AE_((int[])(recoveredValue6), (byte[])(recoveredValue4), (int)(0));
            int recoveredValue8 = (recoveredValue2 + 1);
            java.lang.String recoveredValue9 = ((java.lang.String)(arg0)).substring((int)(recoveredValue8));
            java.lang.String recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((java.lang.String)(recoveredValue9)).indexOf((int)(58));
            if (recoveredValue11 <= 0) {
               int[] recoveredValue12 = this.spr_u322F__u20E0__u21A0_((java.lang.String)(recoveredValue10));
               int[] recoveredValue13 = recoveredValue12;
               this.spr_u250C__u21AE_((int[])(recoveredValue13), (byte[])(recoveredValue4), (int)(16));
               return (byte[])(recoveredValue4);
            } else {
               int[] recoveredValue14 = this.spr_u2156__u21AE_((java.lang.String)(recoveredValue10));
               int[] recoveredValue15 = recoveredValue14;
               this.spr_u250C__u21AE_((int[])(recoveredValue15), (byte[])(recoveredValue4), (int)(16));
               return (byte[])(recoveredValue4);
            }
         } else {
            byte[] recoveredValue16 = new byte[16];
            byte[] recoveredValue17 = recoveredValue16;
            int[] recoveredValue18 = this.spr_u2156__u21AE_((java.lang.String)(arg0));
            int[] recoveredValue19 = recoveredValue18;
            this.spr_u250C__u21AE_((int[])(recoveredValue18), (byte[])(recoveredValue17), (int)(0));
            return (byte[])(recoveredValue17);
         }
      } else {
         boolean recoveredValue20 = com.spire.presentation.packages.sprqta.spr_u233A__u201D_((java.lang.String)(arg0));
         if ((recoveredValue20 ? 1 : 0) == 0) {
            boolean recoveredValue21 = com.spire.presentation.packages.sprqta.spr_u2023__u2021_((java.lang.String)(arg0));
            if ((recoveredValue21 ? 1 : 0) != 0) {
               int recoveredValue22 = ((java.lang.String)(arg0)).indexOf((int)(47));
               int recoveredValue23 = recoveredValue22;
               if (recoveredValue22 >= 0) {
                  byte[] recoveredValue24 = new byte[8];
                  byte[] recoveredValue25 = recoveredValue24;
                  java.lang.String recoveredValue26 = ((java.lang.String)(arg0)).substring((int)(0), (int)(recoveredValue23));
                  this.spr_u25CF__u21AE_((java.lang.String)(recoveredValue26), (byte[])(recoveredValue25), (int)(0));
                  int recoveredValue27 = (recoveredValue23 + 1);
                  java.lang.String recoveredValue28 = ((java.lang.String)(arg0)).substring((int)(recoveredValue27));
                  java.lang.String recoveredValue29 = recoveredValue28;
                  int recoveredValue30 = ((java.lang.String)(recoveredValue28)).indexOf((int)(46));
                  if (recoveredValue30 <= 0) {
                     this.spr_u253A__u21AE_((java.lang.String)(recoveredValue29), (byte[])(recoveredValue25), (int)(4));
                     return (byte[])(recoveredValue25);
                  } else {
                     this.spr_u25CF__u21AE_((java.lang.String)(recoveredValue29), (byte[])(recoveredValue25), (int)(4));
                     return (byte[])(recoveredValue25);
                  }
               } else {
                  byte[] recoveredValue31 = new byte[4];
                  byte[] recoveredValue32 = recoveredValue31;
                  this.spr_u25CF__u21AE_((java.lang.String)(arg0), (byte[])(recoveredValue32), (int)(0));
                  return (byte[])(recoveredValue32);
               }
            } else {
               boolean recoveredValue33 = com.spire.presentation.packages.sprqta.spr_u258E__u201D_((java.lang.String)(arg0));
               if ((recoveredValue33 ? 1 : 0) == 0) {
                  return (byte[])(null);
               } else {
                  int recoveredValue34 = ((java.lang.String)(arg0)).indexOf((int)(47));
                  int recoveredValue35 = recoveredValue34;
                  if (recoveredValue34 >= 0) {
                     byte[] recoveredValue36 = new byte[8];
                     byte[] recoveredValue37 = recoveredValue36;
                     java.lang.String recoveredValue38 = ((java.lang.String)(arg0)).substring((int)(0), (int)(recoveredValue35));
                     this.spr_u25CF__u21AE_((java.lang.String)(recoveredValue38), (byte[])(recoveredValue37), (int)(0));
                     int recoveredValue39 = (recoveredValue35 + 1);
                     java.lang.String recoveredValue40 = ((java.lang.String)(arg0)).substring((int)(recoveredValue39));
                     java.lang.String recoveredValue41 = recoveredValue40;
                     int recoveredValue42 = ((java.lang.String)(recoveredValue40)).indexOf((int)(46));
                     if (recoveredValue42 <= 0) {
                        this.spr_u253A__u21AE_((java.lang.String)(recoveredValue41), (byte[])(recoveredValue37), (int)(4));
                        return (byte[])(recoveredValue37);
                     } else {
                        this.spr_u25CF__u21AE_((java.lang.String)(recoveredValue41), (byte[])(recoveredValue37), (int)(4));
                        return (byte[])(recoveredValue37);
                     }
                  } else {
                     byte[] recoveredValue43 = new byte[4];
                     byte[] recoveredValue44 = recoveredValue43;
                     this.spr_u25CF__u21AE_((java.lang.String)(arg0), (byte[])(recoveredValue44), (int)(0));
                     return (byte[])(recoveredValue44);
                  }
               }
            }
         } else {
            int recoveredValue45 = ((java.lang.String)(arg0)).indexOf((int)(47));
            int recoveredValue46 = recoveredValue45;
            if (recoveredValue45 >= 0) {
               byte[] recoveredValue47 = new byte[32];
               byte[] recoveredValue48 = recoveredValue47;
               java.lang.String recoveredValue49 = ((java.lang.String)(arg0)).substring((int)(0), (int)(recoveredValue46));
               int[] recoveredValue50 = this.spr_u2156__u21AE_((java.lang.String)(recoveredValue49));
               int[] recoveredValue51 = recoveredValue50;
               this.spr_u250C__u21AE_((int[])(recoveredValue50), (byte[])(recoveredValue48), (int)(0));
               int recoveredValue52 = (recoveredValue46 + 1);
               java.lang.String recoveredValue53 = ((java.lang.String)(arg0)).substring((int)(recoveredValue52));
               java.lang.String recoveredValue54 = recoveredValue53;
               int recoveredValue55 = ((java.lang.String)(recoveredValue53)).indexOf((int)(58));
               if (recoveredValue55 <= 0) {
                  int[] recoveredValue56 = this.spr_u322F__u20E0__u21A0_((java.lang.String)(recoveredValue54));
                  int[] recoveredValue57 = recoveredValue56;
                  this.spr_u250C__u21AE_((int[])(recoveredValue57), (byte[])(recoveredValue48), (int)(16));
                  return (byte[])(recoveredValue48);
               } else {
                  int[] recoveredValue58 = this.spr_u2156__u21AE_((java.lang.String)(recoveredValue54));
                  int[] recoveredValue59 = recoveredValue58;
                  this.spr_u250C__u21AE_((int[])(recoveredValue59), (byte[])(recoveredValue48), (int)(16));
                  return (byte[])(recoveredValue48);
               }
            } else {
               byte[] recoveredValue60 = new byte[16];
               byte[] recoveredValue61 = recoveredValue60;
               int[] recoveredValue62 = this.spr_u2156__u21AE_((java.lang.String)(arg0));
               int[] recoveredValue63 = recoveredValue62;
               this.spr_u250C__u21AE_((int[])(recoveredValue62), (byte[])(recoveredValue61), (int)(0));
               return (byte[])(recoveredValue61);
            }
         }
      }
   }

   private void spr_u253A__u21AE_(java.lang.String arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = java.lang.Integer.parseInt((java.lang.String)(arg0));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 == recoveredValue1) {
            return;
         } else {
            int recoveredValue6 = (recoveredValue3 / 8);
            int recoveredValue7 = (recoveredValue6 + arg2);
            byte recoveredValue8 = arg1[recoveredValue7];
            int recoveredValue9 = (recoveredValue3 % 8);
            int recoveredValue10 = (7 - recoveredValue9);
            int recoveredValue11 = (1 << recoveredValue10);
            int recoveredValue12 = (recoveredValue8 | recoveredValue11);
            byte recoveredValue13 = (byte)(recoveredValue12);
            int recoveredValue14 = recoveredValue3 + (1);
            arg1[recoveredValue7] = recoveredValue13;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue14);
            recoveredValue3 = recoveredValue15;
            recoveredValue4 = recoveredValue16;
            continue looprecoveredValue5;
         }
      }
   }

   private int[] spr_u322F__u20E0__u21A0_(java.lang.String arg0) {
      int[] recoveredValue0 = new int[8];
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = java.lang.Integer.parseInt((java.lang.String)(arg0));
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 == recoveredValue3) {
            return (int[])(recoveredValue1);
         } else {
            int recoveredValue8 = (recoveredValue5 / 16);
            int recoveredValue9 = recoveredValue1[recoveredValue8];
            int recoveredValue10 = (recoveredValue5 % 16);
            int recoveredValue11 = (15 - recoveredValue10);
            int recoveredValue12 = (1 << recoveredValue11);
            int recoveredValue13 = (recoveredValue9 | recoveredValue12);
            int recoveredValue14 = recoveredValue5 + (1);
            recoveredValue1[recoveredValue8] = recoveredValue13;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue14);
            recoveredValue5 = recoveredValue15;
            recoveredValue6 = recoveredValue16;
            continue looprecoveredValue7;
         }
      }
   }

   private void spr_u25CF__u21AE_(java.lang.String arg0, byte[] arg1, int arg2) {
      java.util.StringTokenizer recoveredValue3 = new java.util.StringTokenizer((java.lang.String)(arg0), (java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("bk"))))));
      java.util.StringTokenizer recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      java.util.StringTokenizer recoveredValue7 = (java.util.StringTokenizer)(recoveredValue4);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.StringTokenizer)(recoveredValue7)).hasMoreTokens();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return;
         } else {
            int recoveredValue10 = (arg2 + recoveredValue6);
            int recoveredValue11 = recoveredValue6 + (1);
            java.lang.String recoveredValue12 = ((java.util.StringTokenizer)(recoveredValue4)).nextToken();
            int recoveredValue13 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue12));
            byte recoveredValue14 = (byte)(recoveredValue13);
            arg1[recoveredValue10] = recoveredValue14;
            int recoveredValue15 = (int)(recoveredValue11);
            java.util.StringTokenizer recoveredValue16 = (java.util.StringTokenizer)(recoveredValue4);
            recoveredValue6 = recoveredValue15;
            recoveredValue7 = recoveredValue16;
            continue looprecoveredValue8;
         }
      }
   }

   private void spr_u250C__u21AE_(int[] arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         if (recoveredValue2 == recoveredValue4) {
            return;
         } else {
            int recoveredValue5 = (recoveredValue1 * 2);
            int recoveredValue6 = (recoveredValue5 + arg2);
            int recoveredValue7 = arg0[recoveredValue1];
            int recoveredValue8 = (recoveredValue7 >> 8);
            byte recoveredValue9 = (byte)(recoveredValue8);
            arg1[recoveredValue6] = recoveredValue9;
            int recoveredValue10 = (recoveredValue1 * 2);
            int recoveredValue11 = (recoveredValue10 + 1);
            int recoveredValue12 = (recoveredValue11 + arg2);
            int recoveredValue13 = arg0[recoveredValue1];
            byte recoveredValue14 = (byte)(recoveredValue13);
            int recoveredValue15 = recoveredValue1 + (1);
            arg1[recoveredValue12] = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(recoveredValue15);
            recoveredValue1 = recoveredValue16;
            recoveredValue2 = recoveredValue17;
            continue looprecoveredValue3;
         }
      }
   }

   private int[] spr_u2156__u21AE_(java.lang.String arg0) {
      java.util.StringTokenizer recoveredValue2 = new java.util.StringTokenizer((java.lang.String)(arg0), (java.lang.String)((":")), (boolean)(((1 & 1) != 0)));
      java.util.StringTokenizer recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int[] recoveredValue5 = new int[8];
      int[] recoveredValue6 = recoveredValue5;
      char recoveredValue7 = ((java.lang.String)(arg0)).charAt((int)(0));
      if (recoveredValue7 != 58) {
         int recoveredValue8 = -1;
         int recoveredValue9 = (int)(recoveredValue4);
         int recoveredValue10 = (int)(recoveredValue8);
         looprecoveredValue11: while (true) {
            boolean recoveredValue12 = ((java.util.StringTokenizer)(recoveredValue3)).hasMoreTokens();
            if ((recoveredValue12 ? 1 : 0) == 0) {
               int recoveredValue13 = recoveredValue6.length;
               if (recoveredValue9 == recoveredValue13) {
                  return (int[])(recoveredValue6);
               } else {
                  int recoveredValue14 = recoveredValue6.length;
                  int recoveredValue15 = (recoveredValue9 - recoveredValue10);
                  int recoveredValue16 = (recoveredValue14 - recoveredValue15);
                  int recoveredValue17 = (recoveredValue9 - recoveredValue10);
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(recoveredValue10), (java.lang.Object)(recoveredValue6), (int)(recoveredValue16), (int)(recoveredValue17));
                  int recoveredValue18 = recoveredValue10;
                  int recoveredValue19 = (int)(recoveredValue18);
                  int recoveredValue20 = (int)(recoveredValue10);
                  looprecoveredValue21: while (true) {
                     int recoveredValue22 = recoveredValue6.length;
                     int recoveredValue23 = (recoveredValue9 - recoveredValue10);
                     int recoveredValue24 = (recoveredValue22 - recoveredValue23);
                     if (recoveredValue20 == recoveredValue24) {
                        return (int[])(recoveredValue6);
                     } else {
                        int recoveredValue25 = recoveredValue19 + (1);
                        recoveredValue6[recoveredValue19] = 0;
                        int recoveredValue26 = (int)(recoveredValue25);
                        int recoveredValue27 = (int)(recoveredValue25);
                        recoveredValue19 = recoveredValue26;
                        recoveredValue20 = recoveredValue27;
                        continue looprecoveredValue21;
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue28 = ((java.util.StringTokenizer)(recoveredValue3)).nextToken();
               java.lang.String recoveredValue29 = recoveredValue28;
               java.lang.String recoveredValue30 = ":";
               boolean recoveredValue31 = ((java.lang.String)(recoveredValue28)).equals((java.lang.Object)(recoveredValue30));
               if ((recoveredValue31 ? 1 : 0) == 0) {
                  int recoveredValue32 = ((java.lang.String)(recoveredValue29)).indexOf((int)(46));
                  if (recoveredValue32 >= 0) {
                     java.util.StringTokenizer recoveredValue35 = new java.util.StringTokenizer((java.lang.String)(recoveredValue29), (java.lang.String)((".")));
                     java.util.StringTokenizer recoveredValue36 = recoveredValue35;
                     java.lang.String recoveredValue37 = ((java.util.StringTokenizer)(recoveredValue36)).nextToken();
                     int recoveredValue38 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue37));
                     int recoveredValue39 = recoveredValue9 + (1);
                     int recoveredValue40 = (recoveredValue38 << 8);
                     java.lang.String recoveredValue41 = ((java.util.StringTokenizer)(recoveredValue36)).nextToken();
                     int recoveredValue42 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue41));
                     int recoveredValue43 = (recoveredValue40 | recoveredValue42);
                     recoveredValue6[recoveredValue9] = recoveredValue43;
                     java.lang.String recoveredValue44 = ((java.util.StringTokenizer)(recoveredValue36)).nextToken();
                     int recoveredValue45 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue44));
                     int recoveredValue46 = recoveredValue39 + (1);
                     int recoveredValue47 = (recoveredValue45 << 8);
                     java.lang.String recoveredValue48 = ((java.util.StringTokenizer)(recoveredValue36)).nextToken();
                     int recoveredValue49 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue48));
                     int recoveredValue50 = (recoveredValue47 | recoveredValue49);
                     recoveredValue6[recoveredValue39] = recoveredValue50;
                     int recoveredValue51 = (int)(recoveredValue46);
                     int recoveredValue52 = (int)(recoveredValue10);
                     recoveredValue9 = recoveredValue51;
                     recoveredValue10 = recoveredValue52;
                     continue looprecoveredValue11;
                  } else {
                     int recoveredValue53 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue29), (int)(16));
                     int recoveredValue54 = recoveredValue9 + (1);
                     recoveredValue6[recoveredValue9] = recoveredValue53;
                     boolean recoveredValue55 = ((java.util.StringTokenizer)(recoveredValue3)).hasMoreTokens();
                     if ((recoveredValue55 ? 1 : 0) == 0) {
                        int recoveredValue56 = (int)(recoveredValue54);
                        int recoveredValue57 = (int)(recoveredValue10);
                        recoveredValue9 = recoveredValue56;
                        recoveredValue10 = recoveredValue57;
                        continue looprecoveredValue11;
                     } else {
                        java.lang.String recoveredValue58 = ((java.util.StringTokenizer)(recoveredValue3)).nextToken();
                        int recoveredValue59 = (int)(recoveredValue54);
                        int recoveredValue60 = (int)(recoveredValue10);
                        recoveredValue9 = recoveredValue59;
                        recoveredValue10 = recoveredValue60;
                        continue looprecoveredValue11;
                     }
                  }
               } else {
                  int recoveredValue61 = recoveredValue9;
                  int recoveredValue62 = recoveredValue9 + (1);
                  recoveredValue6[recoveredValue9] = 0;
                  int recoveredValue63 = (int)(recoveredValue62);
                  int recoveredValue64 = (int)(recoveredValue61);
                  recoveredValue9 = recoveredValue63;
                  recoveredValue10 = recoveredValue64;
                  continue looprecoveredValue11;
               }
            }
         }
      } else {
         char recoveredValue65 = ((java.lang.String)(arg0)).charAt((int)(1));
         if (recoveredValue65 != 58) {
            int recoveredValue66 = -1;
            int recoveredValue67 = (int)(recoveredValue4);
            int recoveredValue68 = (int)(recoveredValue66);
            looprecoveredValue69: while (true) {
               boolean recoveredValue70 = ((java.util.StringTokenizer)(recoveredValue3)).hasMoreTokens();
               if ((recoveredValue70 ? 1 : 0) == 0) {
                  int recoveredValue71 = recoveredValue6.length;
                  if (recoveredValue67 == recoveredValue71) {
                     return (int[])(recoveredValue6);
                  } else {
                     int recoveredValue72 = recoveredValue6.length;
                     int recoveredValue73 = (recoveredValue67 - recoveredValue68);
                     int recoveredValue74 = (recoveredValue72 - recoveredValue73);
                     int recoveredValue75 = (recoveredValue67 - recoveredValue68);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(recoveredValue68), (java.lang.Object)(recoveredValue6), (int)(recoveredValue74), (int)(recoveredValue75));
                     int recoveredValue76 = recoveredValue68;
                     int recoveredValue77 = (int)(recoveredValue76);
                     int recoveredValue78 = (int)(recoveredValue68);
                     looprecoveredValue79: while (true) {
                        int recoveredValue80 = recoveredValue6.length;
                        int recoveredValue81 = (recoveredValue67 - recoveredValue68);
                        int recoveredValue82 = (recoveredValue80 - recoveredValue81);
                        if (recoveredValue78 == recoveredValue82) {
                           return (int[])(recoveredValue6);
                        } else {
                           int recoveredValue83 = recoveredValue77 + (1);
                           recoveredValue6[recoveredValue77] = 0;
                           int recoveredValue84 = (int)(recoveredValue83);
                           int recoveredValue85 = (int)(recoveredValue83);
                           recoveredValue77 = recoveredValue84;
                           recoveredValue78 = recoveredValue85;
                           continue looprecoveredValue79;
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue86 = ((java.util.StringTokenizer)(recoveredValue3)).nextToken();
                  java.lang.String recoveredValue87 = recoveredValue86;
                  java.lang.String recoveredValue88 = ":";
                  boolean recoveredValue89 = ((java.lang.String)(recoveredValue86)).equals((java.lang.Object)(recoveredValue88));
                  if ((recoveredValue89 ? 1 : 0) == 0) {
                     int recoveredValue90 = ((java.lang.String)(recoveredValue87)).indexOf((int)(46));
                     if (recoveredValue90 >= 0) {
                        java.util.StringTokenizer recoveredValue93 = new java.util.StringTokenizer((java.lang.String)(recoveredValue87), (java.lang.String)((".")));
                        java.util.StringTokenizer recoveredValue94 = recoveredValue93;
                        java.lang.String recoveredValue95 = ((java.util.StringTokenizer)(recoveredValue94)).nextToken();
                        int recoveredValue96 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue95));
                        int recoveredValue97 = recoveredValue67 + (1);
                        int recoveredValue98 = (recoveredValue96 << 8);
                        java.lang.String recoveredValue99 = ((java.util.StringTokenizer)(recoveredValue94)).nextToken();
                        int recoveredValue100 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue99));
                        int recoveredValue101 = (recoveredValue98 | recoveredValue100);
                        recoveredValue6[recoveredValue67] = recoveredValue101;
                        java.lang.String recoveredValue102 = ((java.util.StringTokenizer)(recoveredValue94)).nextToken();
                        int recoveredValue103 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue102));
                        int recoveredValue104 = recoveredValue97 + (1);
                        int recoveredValue105 = (recoveredValue103 << 8);
                        java.lang.String recoveredValue106 = ((java.util.StringTokenizer)(recoveredValue94)).nextToken();
                        int recoveredValue107 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue106));
                        int recoveredValue108 = (recoveredValue105 | recoveredValue107);
                        recoveredValue6[recoveredValue97] = recoveredValue108;
                        int recoveredValue109 = (int)(recoveredValue104);
                        int recoveredValue110 = (int)(recoveredValue68);
                        recoveredValue67 = recoveredValue109;
                        recoveredValue68 = recoveredValue110;
                        continue looprecoveredValue69;
                     } else {
                        int recoveredValue111 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue87), (int)(16));
                        int recoveredValue112 = recoveredValue67 + (1);
                        recoveredValue6[recoveredValue67] = recoveredValue111;
                        boolean recoveredValue113 = ((java.util.StringTokenizer)(recoveredValue3)).hasMoreTokens();
                        if ((recoveredValue113 ? 1 : 0) == 0) {
                           int recoveredValue114 = (int)(recoveredValue112);
                           int recoveredValue115 = (int)(recoveredValue68);
                           recoveredValue67 = recoveredValue114;
                           recoveredValue68 = recoveredValue115;
                           continue looprecoveredValue69;
                        } else {
                           java.lang.String recoveredValue116 = ((java.util.StringTokenizer)(recoveredValue3)).nextToken();
                           int recoveredValue117 = (int)(recoveredValue112);
                           int recoveredValue118 = (int)(recoveredValue68);
                           recoveredValue67 = recoveredValue117;
                           recoveredValue68 = recoveredValue118;
                           continue looprecoveredValue69;
                        }
                     }
                  } else {
                     int recoveredValue119 = recoveredValue67;
                     int recoveredValue120 = recoveredValue67 + (1);
                     recoveredValue6[recoveredValue67] = 0;
                     int recoveredValue121 = (int)(recoveredValue120);
                     int recoveredValue122 = (int)(recoveredValue119);
                     recoveredValue67 = recoveredValue121;
                     recoveredValue68 = recoveredValue122;
                     continue looprecoveredValue69;
                  }
               }
            }
         } else {
            java.lang.String recoveredValue123 = ((java.util.StringTokenizer)(recoveredValue3)).nextToken();
            int recoveredValue124 = -1;
            int recoveredValue125 = (int)(recoveredValue4);
            int recoveredValue126 = (int)(recoveredValue124);
            looprecoveredValue127: while (true) {
               boolean recoveredValue128 = ((java.util.StringTokenizer)(recoveredValue3)).hasMoreTokens();
               if ((recoveredValue128 ? 1 : 0) == 0) {
                  int recoveredValue129 = recoveredValue6.length;
                  if (recoveredValue125 == recoveredValue129) {
                     return (int[])(recoveredValue6);
                  } else {
                     int recoveredValue130 = recoveredValue6.length;
                     int recoveredValue131 = (recoveredValue125 - recoveredValue126);
                     int recoveredValue132 = (recoveredValue130 - recoveredValue131);
                     int recoveredValue133 = (recoveredValue125 - recoveredValue126);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(recoveredValue126), (java.lang.Object)(recoveredValue6), (int)(recoveredValue132), (int)(recoveredValue133));
                     int recoveredValue134 = recoveredValue126;
                     int recoveredValue135 = (int)(recoveredValue134);
                     int recoveredValue136 = (int)(recoveredValue126);
                     looprecoveredValue137: while (true) {
                        int recoveredValue138 = recoveredValue6.length;
                        int recoveredValue139 = (recoveredValue125 - recoveredValue126);
                        int recoveredValue140 = (recoveredValue138 - recoveredValue139);
                        if (recoveredValue136 == recoveredValue140) {
                           return (int[])(recoveredValue6);
                        } else {
                           int recoveredValue141 = recoveredValue135 + (1);
                           recoveredValue6[recoveredValue135] = 0;
                           int recoveredValue142 = (int)(recoveredValue141);
                           int recoveredValue143 = (int)(recoveredValue141);
                           recoveredValue135 = recoveredValue142;
                           recoveredValue136 = recoveredValue143;
                           continue looprecoveredValue137;
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue144 = ((java.util.StringTokenizer)(recoveredValue3)).nextToken();
                  java.lang.String recoveredValue145 = recoveredValue144;
                  java.lang.String recoveredValue146 = ":";
                  boolean recoveredValue147 = ((java.lang.String)(recoveredValue144)).equals((java.lang.Object)(recoveredValue146));
                  if ((recoveredValue147 ? 1 : 0) == 0) {
                     int recoveredValue148 = ((java.lang.String)(recoveredValue145)).indexOf((int)(46));
                     if (recoveredValue148 >= 0) {
                        java.util.StringTokenizer recoveredValue151 = new java.util.StringTokenizer((java.lang.String)(recoveredValue145), (java.lang.String)((".")));
                        java.util.StringTokenizer recoveredValue152 = recoveredValue151;
                        java.lang.String recoveredValue153 = ((java.util.StringTokenizer)(recoveredValue152)).nextToken();
                        int recoveredValue154 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue153));
                        int recoveredValue155 = recoveredValue125 + (1);
                        int recoveredValue156 = (recoveredValue154 << 8);
                        java.lang.String recoveredValue157 = ((java.util.StringTokenizer)(recoveredValue152)).nextToken();
                        int recoveredValue158 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue157));
                        int recoveredValue159 = (recoveredValue156 | recoveredValue158);
                        recoveredValue6[recoveredValue125] = recoveredValue159;
                        java.lang.String recoveredValue160 = ((java.util.StringTokenizer)(recoveredValue152)).nextToken();
                        int recoveredValue161 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue160));
                        int recoveredValue162 = recoveredValue155 + (1);
                        int recoveredValue163 = (recoveredValue161 << 8);
                        java.lang.String recoveredValue164 = ((java.util.StringTokenizer)(recoveredValue152)).nextToken();
                        int recoveredValue165 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue164));
                        int recoveredValue166 = (recoveredValue163 | recoveredValue165);
                        recoveredValue6[recoveredValue155] = recoveredValue166;
                        int recoveredValue167 = (int)(recoveredValue162);
                        int recoveredValue168 = (int)(recoveredValue126);
                        recoveredValue125 = recoveredValue167;
                        recoveredValue126 = recoveredValue168;
                        continue looprecoveredValue127;
                     } else {
                        int recoveredValue169 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue145), (int)(16));
                        int recoveredValue170 = recoveredValue125 + (1);
                        recoveredValue6[recoveredValue125] = recoveredValue169;
                        boolean recoveredValue171 = ((java.util.StringTokenizer)(recoveredValue3)).hasMoreTokens();
                        if ((recoveredValue171 ? 1 : 0) == 0) {
                           int recoveredValue172 = (int)(recoveredValue170);
                           int recoveredValue173 = (int)(recoveredValue126);
                           recoveredValue125 = recoveredValue172;
                           recoveredValue126 = recoveredValue173;
                           continue looprecoveredValue127;
                        } else {
                           java.lang.String recoveredValue174 = ((java.util.StringTokenizer)(recoveredValue3)).nextToken();
                           int recoveredValue175 = (int)(recoveredValue170);
                           int recoveredValue176 = (int)(recoveredValue126);
                           recoveredValue125 = recoveredValue175;
                           recoveredValue126 = recoveredValue176;
                           continue looprecoveredValue127;
                        }
                     }
                  } else {
                     int recoveredValue177 = recoveredValue125;
                     int recoveredValue178 = recoveredValue125 + (1);
                     recoveredValue6[recoveredValue125] = 0;
                     int recoveredValue179 = (int)(recoveredValue178);
                     int recoveredValue180 = (int)(recoveredValue177);
                     recoveredValue125 = recoveredValue179;
                     recoveredValue126 = recoveredValue180;
                     continue looprecoveredValue127;
                  }
               }
            }
         }
      }
   }
}
