package com.spire.presentation.packages;

public class sprpnr extends sprgnr {
   public static final int spr_uFE34_ = 1;
   public static final int spr_u2042_ = 0;
   private static final int spr_u2030_ = 4;
   public int spr_uFE3C_;
   public static final int spr_u2023_ = 3;
   public static final int spr_u2013_ = 25;
   public int[] spr_uFEFF__u2014_;
   public int[] spr_u00AC_;
   public static final int spr_uFE3B_ = 0;
   public static final int spr_u203B_ = 0;
   public static final int spr_u00A7_ = 3;
   public static final int spr_u2046_ = 0;
   public int spr_u2122_;
   public static final int spr_u2021_ = 1;
   public int spr_u2022_;
   public int spr_u00AE_;
   public int[] spr_u00A9_;
   public static final int spr_u2019_ = 1;
   public int[] spr_u00B6_;
   public int[] spr_u201C_;
   public static final int spr_u2018_ = 10;
   public static final int spr_u2020_ = 2;
   public int spr_u2026_;
   public static final int spr_u203C_ = 1033;
   public int spr_u201D_;
   public int spr_u2031_;

   @Override
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) {
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)0);
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)1);
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)this.spr_u2031_);
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)this.spr_u2026_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(12L);
      this.spr_u3181__u2540_/* $VF was: sprㆁ╀ */(sprfgja);
   }

   public sprpnr(sprmzo sprmzo) {
      int a = (int)sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      if (sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() != 0) {
         throw new IllegalStateException(sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011K!]4@'Q!AdF)D4\u00050D&I!\u00052@6V-J*\u000b"));
      }

      int j = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();

      int ax;
      for (int k1 = ax = 0; k1 < j; k1 = ++ax) {
         this.spr_u2031_ = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
         this.spr_u2026_ = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axx = (int)sprmzo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         if (this.spr_u2031_ == 3 && (this.spr_u2026_ == 1 || this.spr_u2026_ == 0)) {
            int i1 = (int)sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
            int axxx = a + axx;
            sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(axxx);
            if (sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() == 4) {
               sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(axxx);
               this.spr_u258A__u2540_/* $VF was: spr▊╀ */(sprmzo);
               return;
            }

            sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(i1);
         }
      }

      throw new IllegalStateException(
         sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0019U\u0016T\f\u001b\u001eR\u0016_XZXI\u001dJ\rR\n^\u001c\u001b\u001bV\u0019KXO\u0019Y\u0014^V")
      );
   }

   public sprcrr spr_u250F__u2540_/* $VF was: spr┏╀ */(sprgir sprgir, String s) {
      sprcrr sprcrr = new sprcrr();
      int i = this.spr_u00B6_.length;
      int j = 0;
      if (s.toLowerCase().startsWith(sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("R-K#A-K#V"))
         || s.toLowerCase().startsWith(sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015Z\nW\u001dO\f"))) {
         boolean flag = true;
      }

      int a;
      int ax;
      for (int k2 = a = 0; k2 < i; k2 = ++a) {
         for (int j2 = ax = this.spr_u00AC_[a]; j2 <= this.spr_u00B6_[a]; j2 = ++ax) {
            int axx;
            sprgir sprgirx;
            if (ax == 65535) {
               axx = 0;
               sprgirx = sprgir;
            } else {
               label72: {
                  int axxx;
                  switch (axxx = this.spr_u201C_[a]) {
                     case 0:

                        if ((axx = ax + this.spr_u00A9_[a] & 65535) == 65535) {
                           axx = 0;
                           sprgirx = sprgir;
                           break label72;
                        }
                        break;
                     case 65535:
                        axx = 0;
                        sprgirx = sprgir;
                        break label72;
                     default:
                        int k1 = ax - this.spr_u00AC_[a];
                        int axxxx = this.spr_u201C_[a] / 2 + k1 - i + a;
                        if ((axx = this.spr_uFEFF__u2014_[axxxx]) != 0) {
                           axx = axx + this.spr_u00A9_[a] & 65535;
                           sprgirx = sprgir;
                           break label72;
                        }
                  }

                  sprgirx = sprgir;
               }
            }

            sprsmr sprsmr = sprgirx.spr_u2102__u251D_/* $VF was: sprℂ┝ */(axx);
            long i2 = ax;
            if (sprgir.spr_u201D_.length < 255 && ax > 61440 && ax != 65535) {
               i2 &= 4095L;
            }

            sprnir sprnir = new sprnir((char)i2, axx, sprsmr.spr_u2031_ & 65535, sprsmr.spr_u201D_);
            sprcrr.spr_u250A__u2540_/* $VF was: spr┊╀ */(sprnir);
            if (sprnir.spr_u2520__u2507_/* $VF was: spr┠┇ */() == 0) {
               sprcrr.spr_u253D__u2541_/* $VF was: spr┽╁ */(sprnir);
            }
         }
      }

      return sprcrr;
   }

   public void spr_u215F__u2524_/* $VF was: spr⅟┤ */(sprdsp sprdsp) {
      int a;
      if (sprdsp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(a = sprdsp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1) != 65535) {
         throw new IllegalStateException(
            sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bD7QdF,D6D'Q!WdL7\u00057P4U+V!AdQ+\u0005&@dQ,@d\u0015<C\"C\"\u0005lQ,@dH-V7L*BdF,D6D'Q!Wm\u000b")
         );
      }

      if ((Integer)sprdsp.spr_u253C__u250D_/* $VF was: spr┼┍ */(a) != 0) {
         throw new IllegalStateException(
            sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "?W\u0001K\u0010\u001b\u0011U\u001c^\u0000\u001b\u001eT\n\u001b\fS\u001d\u001b\u0015R\u000bH\u0011U\u001f\u001b\u001bS\u0019I\u0019X\f^\n\u001b\u0011HX^\u0000K\u001dX\f^\u001c\u001b\fTXY\u001d\u001b\u0002^\nTV"
            )
         );
      }

      int ax = sprdsp.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
      int k1 = 0;
      this.spr_uFE3C_ = ax * 2;
      this.spr_u2122_ = 2 << (int)Math.floor(Math.log(ax) / Math.log(2.0));
      this.spr_u2022_ = (int)(Math.log(this.spr_u2122_ / 2.0) / Math.log(2.0));
      this.spr_u201D_ = 2 * ax - this.spr_u2122_;
      int[] aint4 = new int[ax];
      boolean flag4 = true;
      this.spr_u00B6_ = aint4;
      int[] aint3 = new int[ax];
      boolean flag3 = true;
      this.spr_u00AC_ = aint3;
      int[] aint2 = new int[ax];
      boolean flag2 = true;
      this.spr_u00A9_ = aint2;
      int[] aint1 = new int[ax];
      boolean flag1 = true;
      this.spr_u201C_ = aint1;
      int[] aint = new int[0];
      boolean flag = true;
      this.spr_uFEFF__u2014_ = aint;

      for (int axx = 0; k1 < sprdsp.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k1 = axx) {
         int axxx = sprdsp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(axx);
         int i1 = (Integer)sprdsp.spr_u253C__u250D_/* $VF was: spr┼┍ */(axx);
         this.spr_u00B6_[axx] = axxx;
         this.spr_u00AC_[axx] = axxx;
         int l1 = axx;
         int j1 = i1 - axxx;
         axx++;
         this.spr_u00A9_[l1] = j1;
      }
   }

   private void spr_u3181__u2540_(com.spire.presentation.packages.sprfgja arg0) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprfgja)(arg0)).spr_u251A__u250B_();
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u25A6_();
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      ((com.spire.presentation.packages.sprfgja)(arg0)).spr_u252E__u252E_((short)((short)4));
      int recoveredValue5 = this.spr_uFE3C_;
      int recoveredValue6 = (recoveredValue5 * 4);
      int recoveredValue7 = (16 + recoveredValue6);
      int[] recoveredValue8 = this.spr_uFEFF__u2014_;
      int recoveredValue9 = recoveredValue8.length;
      int recoveredValue10 = (recoveredValue9 * 2);
      int recoveredValue11 = (recoveredValue7 + recoveredValue10);
      int recoveredValue12 = recoveredValue11;
      short recoveredValue13 = (short)(recoveredValue12);
      ((com.spire.presentation.packages.sprfgja)(arg0)).spr_u252E__u252E_((short)(recoveredValue13));
      int recoveredValue15 = this.spr_u00AE_;
      short recoveredValue16 = (short)(recoveredValue15);
      ((com.spire.presentation.packages.sprfgja)(arg0)).spr_u252E__u252E_((short)(recoveredValue16));
      int recoveredValue18 = this.spr_uFE3C_;
      short recoveredValue19 = (short)(recoveredValue18);
      ((com.spire.presentation.packages.sprfgja)(arg0)).spr_u252E__u252E_((short)(recoveredValue19));
      int recoveredValue21 = this.spr_u2122_;
      short recoveredValue22 = (short)(recoveredValue21);
      ((com.spire.presentation.packages.sprfgja)(arg0)).spr_u252E__u252E_((short)(recoveredValue22));
      int recoveredValue24 = this.spr_u2022_;
      short recoveredValue25 = (short)(recoveredValue24);
      ((com.spire.presentation.packages.sprfgja)(arg0)).spr_u252E__u252E_((short)(recoveredValue25));
      int recoveredValue27 = this.spr_u201D_;
      short recoveredValue28 = (short)(recoveredValue27);
      ((com.spire.presentation.packages.sprfgja)(arg0)).spr_u252E__u252E_((short)(recoveredValue28));
      int[] recoveredValue30 = this.spr_u00B6_;
      com.spire.presentation.packages.sprpnr.spr_u2582__u2540_((int[])(recoveredValue30), (com.spire.presentation.packages.sprfgja)(arg0));
      ((com.spire.presentation.packages.sprfgja)(arg0)).spr_u252E__u252E_((short)((short)0));
      int[] recoveredValue33 = this.spr_u00AC_;
      com.spire.presentation.packages.sprpnr.spr_u2582__u2540_((int[])(recoveredValue33), (com.spire.presentation.packages.sprfgja)(arg0));
      int[] recoveredValue35 = this.spr_u00A9_;
      com.spire.presentation.packages.sprpnr.spr_u2582__u2540_((int[])(recoveredValue35), (com.spire.presentation.packages.sprfgja)(arg0));
      int[] recoveredValue37 = this.spr_u201C_;
      com.spire.presentation.packages.sprpnr.spr_u2582__u2540_((int[])(recoveredValue37), (com.spire.presentation.packages.sprfgja)(arg0));
      int[] recoveredValue39 = this.spr_uFEFF__u2014_;
      com.spire.presentation.packages.sprpnr.spr_u2582__u2540_((int[])(recoveredValue39), (com.spire.presentation.packages.sprfgja)(arg0));
      return;
   }

   private void spr_u258A__u2540_(com.spire.presentation.packages.sprmzo arg0) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u25A6_();
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 4;
      int recoveredValue5 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
      if (!(recoveredValue5 == 4)) {
         java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprmky.spr_u2156__u201C_((java.lang.String)(("n\u0016^\u0000K\u001dX\f^\u001c\u001b\u001bV\u0019KXH\rY\fZ\u001aW\u001d\u001b\u001eT\nV\u0019OV"))))));
         throw recoveredValue9;
      }
      int recoveredValue10 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
      ((com.spire.presentation.packages.sprpnr)(this)).spr_u00AE_ = recoveredValue12;
      int recoveredValue13 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
      ((com.spire.presentation.packages.sprpnr)(this)).spr_uFE3C_ = recoveredValue13;
      int recoveredValue14 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
      ((com.spire.presentation.packages.sprpnr)(this)).spr_u2122_ = recoveredValue14;
      int recoveredValue15 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
      ((com.spire.presentation.packages.sprpnr)(this)).spr_u2022_ = recoveredValue15;
      int recoveredValue16 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
      ((com.spire.presentation.packages.sprpnr)(this)).spr_u201D_ = recoveredValue16;
      int recoveredValue17 = ((com.spire.presentation.packages.sprpnr)(this)).spr_uFE3C_;
      int recoveredValue18 = (recoveredValue17 / 2);
      int recoveredValue19 = recoveredValue18;
      int[] recoveredValue20 = com.spire.presentation.packages.sprpnr.spr_u203C__u2525_((com.spire.presentation.packages.sprmzo)(arg0), (int)(recoveredValue18));
      ((com.spire.presentation.packages.sprpnr)(this)).spr_u00B6_ = recoveredValue20;
      int recoveredValue21 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
      int[] recoveredValue22 = com.spire.presentation.packages.sprpnr.spr_u203C__u2525_((com.spire.presentation.packages.sprmzo)(arg0), (int)(recoveredValue19));
      ((com.spire.presentation.packages.sprpnr)(this)).spr_u00AC_ = recoveredValue22;
      int[] recoveredValue23 = com.spire.presentation.packages.sprpnr.spr_u201C__u251D_((com.spire.presentation.packages.sprmzo)(arg0), (int)(recoveredValue19));
      ((com.spire.presentation.packages.sprpnr)(this)).spr_u00A9_ = recoveredValue23;
      int[] recoveredValue24 = com.spire.presentation.packages.sprpnr.spr_u203C__u2525_((com.spire.presentation.packages.sprmzo)(arg0), (int)(recoveredValue19));
      ((com.spire.presentation.packages.sprpnr)(this)).spr_u201C_ = recoveredValue24;
      int recoveredValue25 = (recoveredValue3 + recoveredValue11);
      int recoveredValue26 = recoveredValue25;
      com.spire.presentation.packages.spreen recoveredValue27 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
      long recoveredValue28 = ((com.spire.presentation.packages.spreen)(recoveredValue27)).spr_u25A6_();
      int recoveredValue29 = (int)(recoveredValue28);
      int recoveredValue30 = (recoveredValue25 - recoveredValue29);
      int recoveredValue31 = (recoveredValue30 / 2);
      int recoveredValue32 = recoveredValue31;
      int recoveredValue33 = (recoveredValue26 + recoveredValue4);
      long recoveredValue34 = (long)(recoveredValue33);
      com.spire.presentation.packages.spreen recoveredValue35 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
      long recoveredValue36 = ((com.spire.presentation.packages.spreen)(recoveredValue35)).spr_u2031__u2013_();
      int recoveredValue37 = (recoveredValue34 > recoveredValue36 ? 1 : recoveredValue34 == recoveredValue36 ? 0 : -1);
      if (recoveredValue37 > 0) {
         int[] recoveredValue38 = com.spire.presentation.packages.sprpnr.spr_u203C__u2525_((com.spire.presentation.packages.sprmzo)(arg0), (int)(recoveredValue32));
         ((com.spire.presentation.packages.sprpnr)(this)).spr_uFEFF__u2014_ = recoveredValue38;
         return;
      } else {
         int recoveredValue39 = (recoveredValue4 / 2);
         int recoveredValue40 = (recoveredValue32 + recoveredValue39);
         int recoveredValue41 = recoveredValue40;
         int[] recoveredValue42 = com.spire.presentation.packages.sprpnr.spr_u203C__u2525_((com.spire.presentation.packages.sprmzo)(arg0), (int)(recoveredValue41));
         ((com.spire.presentation.packages.sprpnr)(this)).spr_uFEFF__u2014_ = recoveredValue42;
         return;
      }
   }

   private static void spr_u2582__u2540_(int[] arg0, com.spire.presentation.packages.sprfgja arg1) {
      int[] recoveredValue0 = arg0;
      int recoveredValue1 = arg0.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            return;
         } else {
            int recoveredValue7 = recoveredValue4 + (1);
            int recoveredValue8 = recoveredValue0[recoveredValue4];
            short recoveredValue9 = (short)(recoveredValue8);
            ((com.spire.presentation.packages.sprfgja)(arg1)).spr_u252E__u252E_((short)(recoveredValue9));
            int recoveredValue10 = (int)(recoveredValue7);
            int recoveredValue11 = (int)(recoveredValue7);
            recoveredValue4 = recoveredValue10;
            recoveredValue5 = recoveredValue11;
            continue looprecoveredValue6;
         }
      }
   }

   private static int[] spr_u201C__u251D_(com.spire.presentation.packages.sprmzo arg0, int arg1) {
      int[] recoveredValue0 = new int[arg1];
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg1) {
            return (int[])(recoveredValue1);
         } else {
            short recoveredValue6 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2592__u2503_();
            int recoveredValue7 = recoveredValue3 + (1);
            recoveredValue1[recoveredValue3] = recoveredValue6;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(recoveredValue7);
            recoveredValue3 = recoveredValue8;
            recoveredValue4 = recoveredValue9;
            continue looprecoveredValue5;
         }
      }
   }

   private static int[] spr_u203C__u2525_(com.spire.presentation.packages.sprmzo arg0, int arg1) {
      int[] recoveredValue0 = new int[arg1];
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg1) {
            return (int[])(recoveredValue1);
         } else {
            int recoveredValue6 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
            int recoveredValue7 = recoveredValue3 + (1);
            recoveredValue1[recoveredValue3] = recoveredValue6;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(recoveredValue7);
            recoveredValue3 = recoveredValue8;
            recoveredValue4 = recoveredValue9;
            continue looprecoveredValue5;
         }
      }
   }
}
