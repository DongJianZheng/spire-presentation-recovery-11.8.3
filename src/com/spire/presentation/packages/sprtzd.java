package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;

public class sprtzd extends sprvva {
   private static final long spr_u2026_ = 72057594037927808L;
   private byte[] spr_u203C_;
   private static sprtzd[][] spr_u201D_;
   public String spr_u2031_;

   public sprtzd(byte[] abyte) {
      StringBuffer stringbuffer = new StringBuffer();
      long i = 0L;
      BigInteger biginteger = null;
      boolean flag = true;

      int j;
      for (int l = j = 0; l != abyte.length; l = ++j) {
         int k = abyte[j] & 255;
         if (i <= 72057594037927808L) {
            i += k & 127;
            if ((k & 128) == 0) {
               if (flag) {
                  if (i < 40L) {
                     stringbuffer.append('0');
                  } else if (i < 80L) {
                     stringbuffer.append('1');
                     i -= 40L;
                  } else {
                     stringbuffer.append('2');
                     i -= 80L;
                  }

                  flag = false;
               }

               stringbuffer.append('.');
               stringbuffer.append(i);
               i = 0L;
            } else {
               i <<= 7;
            }
         } else {
            if (biginteger == null) {
               biginteger = BigInteger.valueOf(i);
            }

            biginteger = biginteger.or(BigInteger.valueOf(k & 127));
            if ((k & 128) == 0) {
               if (flag) {
                  stringbuffer.append('2');
                  biginteger = biginteger.subtract(BigInteger.valueOf(80L));
                  flag = false;
               }

               stringbuffer.append('.');
               stringbuffer.append(biginteger);
               biginteger = null;
               i = 0L;
            } else {
               biginteger = biginteger.shiftLeft(7);
            }
         }
      }

      this.spr_u2031_ = stringbuffer.toString();
      this.spr_u203C_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      return !(sprvva instanceof sprtzd) ? false : this.spr_u2031_.equals(((sprtzd)sprvva).spr_u2031_);
   }

   public static sprtzd spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprtzd)
         ? spr_u224B__u201D_/* $VF was: spr≋” */(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public synchronized byte[] spr_u224B__uFE3B_() {
      byte[] recoveredValue0 = this.spr_u203C_;
      if (recoveredValue0 != null) {
         byte[] recoveredValue1 = this.spr_u203C_;
         return (byte[])(recoveredValue1);
      } else {
         java.io.ByteArrayOutputStream recoveredValue3 = new java.io.ByteArrayOutputStream();
         java.io.ByteArrayOutputStream recoveredValue4 = recoveredValue3;
         this.spr_u3004__u21AE_((java.io.ByteArrayOutputStream)(recoveredValue4));
         byte[] recoveredValue5 = ((java.io.ByteArrayOutputStream)(recoveredValue3)).toByteArray();
         this.spr_u203C_ = recoveredValue5;
         byte[] recoveredValue6 = this.spr_u203C_;
         return (byte[])(recoveredValue6);
      }
   }

   public static sprtzd spr_u224B__u201D_/* $VF was: spr≋” */(byte[] abyte) {
      if (abyte.length < 3) {
         return new sprtzd(abyte);
      }

      int i = abyte[abyte.length - 2] & 255;
      int j = abyte[abyte.length - 1] & 127;
      sprtzd sprtzd;
      synchronized (spr_u201D_) {
         sprtzd[] asprtzd;
         if ((asprtzd = spr_u201D_[i]) == null) {
            sprtzd[][] asprtzd3 = spr_u201D_;
            sprtzd[] asprtzd4 = new sprtzd[128];
            boolean flag1 = true;
            asprtzd = asprtzd3[i] = asprtzd4;
         }

         if ((sprtzd = asprtzd[j]) == null) {
            return asprtzd[j] = new sprtzd(abyte);
         }

         if (sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, sprtzd.spr_u224B__uFE3B_/* $VF was: spr≋︻ */())) {
            return sprtzd;
         }

         i = i + 1 & 0xFF;
         if ((asprtzd = spr_u201D_[i]) == null) {
            sprtzd[][] asprtzd1 = spr_u201D_;
            sprtzd[] asprtzd2 = new sprtzd[128];
            boolean flag = true;
            asprtzd = asprtzd1[i] = asprtzd2;
         }

         if ((sprtzd = asprtzd[j]) == null) {
            return asprtzd[j] = new sprtzd(abyte);
         }

         if (sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, sprtzd.spr_u224B__uFE3B_/* $VF was: spr≋︻ */())) {
            return sprtzd;
         }

         j = j + 1 & 127;
         if ((sprtzd = asprtzd[j]) == null) {
            return asprtzd[j] = new sprtzd(abyte);
         }
      }

      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, sprtzd.spr_u224B__uFE3B_/* $VF was: spr≋︻ */()) ? sprtzd : new sprtzd(abyte);
   }

   public sprtzd(sprtzd sprtzd, String s) {
      if (!spr_u224B__u21C7_/* $VF was: spr≋⇇ */(s, 0)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0004v\u0019j\u0017$"))
               .append(s)
               .append(sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u007fge(p(gi}au(^AU(szpfr`"))
               .toString()
         );
      }

      this.spr_u2031_ = new StringBuilder().insert(0, sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */()).append(".").append(s).toString();
   }

   public static sprtzd spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprtzd) {
         return (sprtzd)object;
      }

      if (object instanceof spra && ((spra)object).spr_u201C_/* $VF was: spr“ */() instanceof sprtzd) {
         return (sprtzd)((spra)object).spr_u201C_/* $VF was: spr“ */();
      }

      if (object instanceof byte[]) {
         byte[] abyte = (byte[])object;

         try {
            return (sprtzd)spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "b\u0011m\u001ca\u0014$\u0004kPg\u001fj\u0003p\u0002q\u0013pPk\u0012n\u0015g\u0004$\u0019`\u0015j\u0004m\u0016m\u0015vPb\u0002k\u001d$\u0012}\u0004a+YJ$"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("a}dtopd1gsbtke(xf1ot|Xfb|pfrm+(")).append(object.getClass().getName()).toString()
         );
      }
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException {
      int i = this.spr_u224B__uFE3B_/* $VF was: spr≋︻ */().length;
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(i) + i;
   }

   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return this.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public sprtzd spr_uFE34__u21AE_/* $VF was: spr︴↮ */(String s) {
      return new sprtzd(this, s);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      byte[] abyte;
      byte[] abyte1 = abyte = this.spr_u224B__uFE3B_/* $VF was: spr≋︻ */();
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(6);
      sprope.spr_u224B__u222B_/* $VF was: spr≋∫ */(abyte1.length);
      sprope.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public sprtzd(String s) {
      if (s == null) {
         throw new IllegalArgumentException(
            sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0019`\u0015j\u0004m\u0016m\u0015vW$\u0013e\u001ej\u001fpPf\u0015$\u001eq\u001ch")
         );
      }

      if (!spr_u2547__u21AE_/* $VF was: spr╇↮ */(s)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("{ezxfv("))
               .append(s)
               .append(sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001ek\u0004$\u0011jPK9@"))
               .toString()
         );
      }

      this.spr_u2031_ = s;
   }

   public boolean spr_uFE3B__u21C7_/* $VF was: spr︻⇇ */(sprtzd sprtzd) {
      String s = this.spr_u2539__u2018_/* $VF was: spr┹‘ */();
      String s1 = sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */();
      return s.length() > s1.length() && s.charAt(s1.length()) == '.' && s.startsWith(s1);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   static {
      sprtzd[][] asprtzd = new sprtzd[256][];
      boolean flag = true;
      spr_u201D_ = asprtzd;
   }

   private static boolean spr_u2547__u21AE_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (recoveredValue0 < 3) {
         return ((0 & 1) != 0);
      } else {
         char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(1));
         if (recoveredValue1 == 46) {
            char recoveredValue2 = ((java.lang.String)(arg0)).charAt((int)(0));
            char recoveredValue3 = recoveredValue2;
            if (recoveredValue2 < 48) {
               return ((0 & 1) != 0);
            } else {
               if (recoveredValue3 <= 50) {
                  boolean recoveredValue4 = com.spire.presentation.packages.sprtzd.spr_u224B__u21C7_((java.lang.String)(arg0), (int)(2));
                  return recoveredValue4;
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }

   private void spr_u3004__u21AE_(java.io.ByteArrayOutputStream arg0) {
      com.spire.presentation.packages.sprkue recoveredValue2 = new com.spire.presentation.packages.sprkue((java.lang.String)((((com.spire.presentation.packages.sprtzd)(this)).spr_u2031_)));
      com.spire.presentation.packages.sprkue recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprkue)(recoveredValue2)).spr_u3028__u21AE_();
      int recoveredValue5 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue4));
      int recoveredValue6 = (recoveredValue5 * 40);
      int recoveredValue7 = recoveredValue6;
      java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprkue)(recoveredValue2)).spr_u3028__u21AE_();
      java.lang.String recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((java.lang.String)(recoveredValue8)).length();
      if (recoveredValue10 > 18) {
         java.math.BigInteger recoveredValue12 = new java.math.BigInteger((java.lang.String)(recoveredValue9));
         long recoveredValue13 = (long)(recoveredValue7);
         java.math.BigInteger recoveredValue14 = java.math.BigInteger.valueOf((long)(recoveredValue13));
         java.math.BigInteger recoveredValue15 = ((java.math.BigInteger)(recoveredValue12)).add((java.math.BigInteger)(recoveredValue14));
         this.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue15));
         looprecoveredValue16: while (true) {
            boolean recoveredValue17 = ((com.spire.presentation.packages.sprkue)(recoveredValue3)).spr_u2031__u21AE_();
            if ((recoveredValue17 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprkue)(recoveredValue3)).spr_u3028__u21AE_();
               java.lang.String recoveredValue19 = recoveredValue18;
               int recoveredValue20 = ((java.lang.String)(recoveredValue18)).length();
               if (recoveredValue20 > 18) {
                  java.math.BigInteger recoveredValue22 = new java.math.BigInteger((java.lang.String)(recoveredValue19));
                  this.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue22));
                  continue looprecoveredValue16;
               } else {
                  long recoveredValue23 = java.lang.Long.parseLong((java.lang.String)(recoveredValue19));
                  this.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue23));
                  continue looprecoveredValue16;
               }
            }
         }
      } else {
         long recoveredValue24 = (long)(recoveredValue7);
         long recoveredValue25 = java.lang.Long.parseLong((java.lang.String)(recoveredValue9));
         long recoveredValue26 = (recoveredValue24 + recoveredValue25);
         this.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue26));
         boolean recoveredValue27 = ((com.spire.presentation.packages.sprkue)(recoveredValue3)).spr_u2031__u21AE_();
         if ((recoveredValue27 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.String recoveredValue28 = ((com.spire.presentation.packages.sprkue)(recoveredValue3)).spr_u3028__u21AE_();
            java.lang.String recoveredValue29 = recoveredValue28;
            int recoveredValue30 = ((java.lang.String)(recoveredValue28)).length();
            if (recoveredValue30 > 18) {
               java.math.BigInteger recoveredValue32 = new java.math.BigInteger((java.lang.String)(recoveredValue29));
               this.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue32));
               looprecoveredValue33: while (true) {
                  boolean recoveredValue34 = ((com.spire.presentation.packages.sprkue)(recoveredValue3)).spr_u2031__u21AE_();
                  if ((recoveredValue34 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.String recoveredValue35 = ((com.spire.presentation.packages.sprkue)(recoveredValue3)).spr_u3028__u21AE_();
                     java.lang.String recoveredValue36 = recoveredValue35;
                     int recoveredValue37 = ((java.lang.String)(recoveredValue35)).length();
                     if (recoveredValue37 > 18) {
                        java.math.BigInteger recoveredValue39 = new java.math.BigInteger((java.lang.String)(recoveredValue36));
                        this.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue39));
                        continue looprecoveredValue33;
                     } else {
                        long recoveredValue40 = java.lang.Long.parseLong((java.lang.String)(recoveredValue36));
                        this.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue40));
                        continue looprecoveredValue33;
                     }
                  }
               }
            } else {
               long recoveredValue41 = java.lang.Long.parseLong((java.lang.String)(recoveredValue29));
               this.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue41));
               looprecoveredValue42: while (true) {
                  boolean recoveredValue43 = ((com.spire.presentation.packages.sprkue)(recoveredValue3)).spr_u2031__u21AE_();
                  if ((recoveredValue43 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprkue)(recoveredValue3)).spr_u3028__u21AE_();
                     java.lang.String recoveredValue45 = recoveredValue44;
                     int recoveredValue46 = ((java.lang.String)(recoveredValue44)).length();
                     if (recoveredValue46 > 18) {
                        java.math.BigInteger recoveredValue48 = new java.math.BigInteger((java.lang.String)(recoveredValue45));
                        this.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue48));
                        continue looprecoveredValue42;
                     } else {
                        long recoveredValue49 = java.lang.Long.parseLong((java.lang.String)(recoveredValue45));
                        this.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue49));
                        continue looprecoveredValue42;
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u224B__u21C7_(java.lang.String arg0, int arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = ((java.lang.String)(arg0)).length();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue2);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue4 + (-1);
         if (recoveredValue6 < arg1) {
            return ((recoveredValue3 & 1) != 0);
         } else {
            char recoveredValue7 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
            char recoveredValue8 = recoveredValue7;
            if (48 > recoveredValue8) {
               if (recoveredValue8 != 46) {
                  return ((0 & 1) != 0);
               } else {
                  if (recoveredValue3 != 0) {
                     int recoveredValue9 = 0;
                     int recoveredValue10 = (int)(recoveredValue9);
                     int recoveredValue11 = (int)(recoveredValue6);
                     recoveredValue3 = recoveredValue10;
                     recoveredValue4 = recoveredValue11;
                     continue looprecoveredValue5;
                  } else {
                     return ((0 & 1) != 0);
                  }
               }
            } else {
               if (recoveredValue8 > 57) {
                  if (recoveredValue8 != 46) {
                     return ((0 & 1) != 0);
                  } else {
                     if (recoveredValue3 != 0) {
                        int recoveredValue12 = 0;
                        int recoveredValue13 = (int)(recoveredValue12);
                        int recoveredValue14 = (int)(recoveredValue6);
                        recoveredValue3 = recoveredValue13;
                        recoveredValue4 = recoveredValue14;
                        continue looprecoveredValue5;
                     } else {
                        return ((0 & 1) != 0);
                     }
                  }
               } else {
                  int recoveredValue15 = 1;
                  int recoveredValue16 = (int)(recoveredValue15);
                  int recoveredValue17 = (int)(recoveredValue6);
                  recoveredValue3 = recoveredValue16;
                  recoveredValue4 = recoveredValue17;
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }

   private void spr_u2120__u21A0_(java.io.ByteArrayOutputStream arg0, java.math.BigInteger arg1) {
      int recoveredValue0 = ((java.math.BigInteger)(arg1)).bitLength();
      int recoveredValue1 = (recoveredValue0 + 6);
      int recoveredValue2 = (recoveredValue1 / 7);
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != 0) {
         java.math.BigInteger recoveredValue4 = arg1;
         byte[] recoveredValue5 = new byte[recoveredValue3];
         byte[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = (recoveredValue3 - 1);
         int recoveredValue8 = recoveredValue7;
         java.math.BigInteger recoveredValue9 = (java.math.BigInteger)(recoveredValue4);
         int recoveredValue10 = (int)(recoveredValue8);
         int recoveredValue11 = (int)(recoveredValue7);
         looprecoveredValue12: while (true) {
            if (recoveredValue11 < 0) {
               int recoveredValue13 = (recoveredValue3 - 1);
               byte recoveredValue14 = recoveredValue6[recoveredValue13];
               int recoveredValue15 = (recoveredValue14 & 127);
               byte recoveredValue16 = (byte)(recoveredValue15);
               recoveredValue6[recoveredValue13] = recoveredValue16;
               int recoveredValue17 = recoveredValue6.length;
               ((java.io.ByteArrayOutputStream)(arg0)).write((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue17));
               return;
            } else {
               int recoveredValue18 = ((java.math.BigInteger)(recoveredValue9)).intValue();
               int recoveredValue19 = (recoveredValue18 & 127);
               int recoveredValue20 = (recoveredValue19 | 128);
               byte recoveredValue21 = (byte)(recoveredValue20);
               int recoveredValue22 = recoveredValue10 + (-1);
               recoveredValue6[recoveredValue10] = recoveredValue21;
               java.math.BigInteger recoveredValue23 = ((java.math.BigInteger)(recoveredValue9)).shiftRight((int)(7));
               java.math.BigInteger recoveredValue24 = recoveredValue23;
               java.math.BigInteger recoveredValue25 = (java.math.BigInteger)(recoveredValue24);
               int recoveredValue26 = (int)(recoveredValue22);
               int recoveredValue27 = (int)(recoveredValue22);
               recoveredValue9 = recoveredValue25;
               recoveredValue10 = recoveredValue26;
               recoveredValue11 = recoveredValue27;
               continue looprecoveredValue12;
            }
         }
      } else {
         ((java.io.ByteArrayOutputStream)(arg0)).write((int)(0));
         return;
      }
   }

   private void spr_u222C__u21C7_(java.io.ByteArrayOutputStream arg0, long arg1) {
      byte[] recoveredValue0 = new byte[9];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 8;
      int recoveredValue3 = (int)(arg1);
      int recoveredValue4 = (recoveredValue3 & 127);
      byte recoveredValue5 = (byte)(recoveredValue4);
      recoveredValue1[recoveredValue2] = recoveredValue5;
      long recoveredValue6 = (long)(arg1);
      int recoveredValue7 = (int)(recoveredValue2);
      long recoveredValue8 = (long)(arg1);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = (recoveredValue8 > 128L ? 1 : recoveredValue8 == 128L ? 0 : -1);
         if (recoveredValue10 < 0) {
            int recoveredValue11 = (9 - recoveredValue7);
            ((java.io.ByteArrayOutputStream)(arg0)).write((byte[])(recoveredValue1), (int)(recoveredValue7), (int)(recoveredValue11));
            return;
         } else {
            int recoveredValue12 = recoveredValue7 + (-1);
            long recoveredValue13 = (recoveredValue6 >> 7);
            long recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (recoveredValue15 & 127);
            int recoveredValue17 = (recoveredValue16 | 128);
            byte recoveredValue18 = (byte)(recoveredValue17);
            recoveredValue1[recoveredValue12] = recoveredValue18;
            long recoveredValue19 = (long)(recoveredValue14);
            int recoveredValue20 = (int)(recoveredValue12);
            long recoveredValue21 = (long)(recoveredValue14);
            recoveredValue6 = recoveredValue19;
            recoveredValue7 = recoveredValue20;
            recoveredValue8 = recoveredValue21;
            continue looprecoveredValue9;
         }
      }
   }
}
