package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class sprkyq extends sprywq {
   public static final String spr_u224C_ = "http://schemas.microsoft.com/office/powerpoint/2012/main";
   private static final String spr_u232D_ = "http://schemas.microsoft.com/office/powerpoint/2007/7/12/main";
   private static final String spr_u222E_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
   public boolean spr_u232C_ = false;
   public boolean spr_u224B_;
   public static final String spr_uFE34_ = "http://schemas.openxmlformats.org/officeDocument/2006/extended-properties";
   public static char[] spr_u2042_;
   public static final String spr_u2030_ = "http://www.w3.org/XML/1998/namespace";
   public static final String spr_uFE3C_ = "http://schemas.microsoft.com/office/drawing/2016/SVG/main";
   public static final String spr_u2023_ = "http://schemas.openxmlformats.org/markup-compatibility/2006";
   private static char[] spr_u2013_ = "http://schemas.microsoft.com/office/powerpoint/2010/main".toCharArray();
   public sprfdha spr_uFEFF__u2014_;
   public static final String spr_u00AC_ = "http://schemas.microsoft.com/office/drawing/2010/main";
   private static String[] spr_uFE3B_;
   public static final String spr_u203B_ = "urn:schemas-microsoft-com:vml";
   public static String[] spr_u00A7_;
   public sprqkz spr_u2046_;
   public static spralq spr_u2122_ = new spralq();
   public static final String spr_u2021_ = "http://schemas.microsoft.com/office/drawing/2018/hyperlinkcolor";
   public sprpcz spr_u2022_;
   public spryfz spr_u00AE_;
   public static final String spr_u00A9_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
   public static final String spr_u2019_ = "http://schemas.openxmlformats.org/drawingml/2006/main";
   public static final String spr_u00B6_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
   public boolean spr_u201C_ = false;
   public boolean spr_u2018_ = false;
   private static final sprusca spr_u2020_;
   public static final String spr_u2026_ = "http://schemas.microsoft.com/office/powerpoint/2015/09/main";
   public static final String spr_u203C_ = "http://schemas.openxmlformats.org/presentationml/2006/main";
   public static spralq spr_u201D_ = new spralq();
   public static final String spr_u2031_ = "http://schemas.microsoft.com/office/2006/activeX";

   public sprhfr[] spr_u2587__u253B_/* $VF was: spr▇┻ */(String[] astring, String s) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s)) {
            String[] ax = astring;
            int i = astring.length;

            int axx;
            for (int k = axx = 0; k < i; k = ++axx) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax[axx], a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
                  break;
               }
            }
         }
      }

      return (sprhfr[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn), sprhfr.class);
   }

   public sprhfr spr_u2523__u253B_/* $VF was: spr┣┻ */(String[] astring, String s) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s)) {
            String[] ax = astring;
            int i = astring.length;

            int axx;
            for (int k = axx = 0; k < i; k = ++axx) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax[axx], a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  return a;
               }
            }
         }
      }

      return null;
   }

   public abstract sprpyy spr_u2586__u253B_/* $VF was: spr▆┻ */();

   public sprhfr spr_u257D__u253A_/* $VF was: spr╽┺ */(String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr a;
      if ((a = this.spr_u2532__u253B_/* $VF was: spr┲┻ */(s, s1)) == null) {
         a = (sprhfr)this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().createElement(this.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1), s, s1);
      }

      return a;
   }

   public sprpcz spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */() {
      return this.spr_u2022_;
   }

   static {
      String[] astring1 = new String[20];
      boolean flag1 = true;
      astring1[0] = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      astring1[1] = "r";
      astring1[2] = "http://schemas.openxmlformats.org/presentationml/2006/main";
      astring1[3] = "p";
      astring1[4] = "http://schemas.microsoft.com/office/2006/activeX";
      astring1[5] = sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$/");
      astring1[6] = "http://schemas.openxmlformats.org/drawingml/2006/main";
      astring1[7] = "a";
      astring1[8] = "http://schemas.microsoft.com/office/powerpoint/2010/main";
      astring1[9] = "p14";
      astring1[10] = "urn:schemas-microsoft-com:vml";
      astring1[11] = "v";
      astring1[12] = "http://schemas.openxmlformats.org/markup-compatibility/2006";
      astring1[13] = sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\t");
      astring1[14] = "http://schemas.openxmlformats.org/officeDocument/2006/extended-properties";
      astring1[15] = "";
      astring1[16] = "http://schemas.microsoft.com/office/powerpoint/2012/main";
      astring1[17] = "p15";
      astring1[18] = "http://schemas.microsoft.com/office/powerpoint/2018/8/main";
      astring1[19] = sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";fso");
      spr_uFE3B_ = astring1;
      astring1 = new String[6];
      flag1 = true;
      astring1[0] = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      astring1[1] = "http://schemas.openxmlformats.org/presentationml/2006/main";
      astring1[2] = "http://schemas.openxmlformats.org/drawingml/2006/main";
      astring1[3] = "http://schemas.microsoft.com/office/powerpoint/2010/main";
      astring1[4] = "http://schemas.microsoft.com/office/powerpoint/2012/main";
      astring1[5] = "http://schemas.microsoft.com/office/2006/activeX";
      spr_u00A7_ = astring1;
      String s = sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("J1\u0007%\u0004:P1\u0007%Wk\u0011y\u0017kJ1\u0007%P:\u001a(\t,Wk\u001a;\u000f:\u000f;\u001c,H");
      Object[] aobject = new Object[1];
      boolean flag2 = true;
      aobject[0] = "http://www.w3.org/XML/1998/namespace";
      spr_u2042_ = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject).toCharArray();

      byte a;
      for (byte b1 = a = 0; b1 < spr_uFE3B_.length; b1 = a) {
         spr_u2122_.put(spr_uFE3B_[a], spr_uFE3B_[a + 1]);
         String s1 = spr_uFE3B_[a + 1];
         byte b2 = a;
         a += 2;
         spr_u201D_.put(s1, spr_uFE3B_[b2]);
      }

      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "Choice";
      astring[1] = "Fallback";
      spr_u2020_ = new sprusca(astring);
   }

   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() throws Exception {
      if (this.spr_u2046_ != null && this.spr_u2022_ != null && this.spr_u00AE_ != null) {
         String a = sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(this.spr_u00AE_.spr_u2018_);
         spryfz ax;
         if ((ax = this.spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(a)) == null) {
            ax = new spryfz(a);
            ax.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
            this.spr_u2046_.spr_u2586__u2591_/* $VF was: spr▆░ */(ax);
         }

         ax.spr_u2020_ = this.spr_u2022_;
      }

      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
            a.spr_u254B__u253A_/* $VF was: spr╋┺ */();
         }
      }
   }

   public sprkyq(sprqkz sprqkz) {
      this.spr_u224B_ = false;
      this.spr_u2046_ = sprqkz;
   }

   public void spr_u2328__u253B_/* $VF was: spr⌨┻ */(sprpcz sprpcz) {
      this.spr_u2022_ = sprpcz;
   }

   public static sprwuy spr_u2509__u253B_/* $VF was: spr┉┻ */(spreen spreen, boolean i) throws Exception {
      return spr_u233A__u253B_/* $VF was: spr⌺┻ */(spreen, (boolean)i, true);
   }

   public void spr_u222B__u253B_/* $VF was: spr∫┻ */() {
   }

   @Override
   public sprqwq createElement(String s, String s1, String s2) {
      sprqwq sprqwq = null;

      try {
         try {
            sprqwq = this.spr_u2586__u253B_/* $VF was: spr▆┻ */().spr_u25D0__u258F_/* $VF was: spr◐▏ */(s, s1, s2, this);
         } catch (InvocationTargetException invocationtargetexception) {
            invocationtargetexception.printStackTrace();
         } catch (InstantiationException instantiationexception) {
            instantiationexception.printStackTrace();
         }
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
      }

      return sprqwq != null ? sprqwq : new spraez(s, s1, s2, this);
   }

   public static spreen spr_u2444__u253B_/* $VF was: spr⑄┻ */(spreen spreen) throws Exception {
      spridja a;
      sprszca sprszca = (a = new spridja(spreen)).spr_u2531__u2326__uFEFF__u2014_/* $VF was: spr┱⌦﻿— */();
      sprpdja sprpdja = new sprpdja();
      sprmcja sprmcja = new sprmcja(sprpdja, sprszca);
      int l = 0;

      sprmcja sprmcjax;
      while (true) {
         int i;
         if ((i = a.spr_u00A7_/* $VF was: spr§ */()) < 0) {
            sprmcjax = sprmcja;
            break;
         }

         sprmcja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */((char)i);
         if (i == 60) {
            sprmcja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */((char)(i = a.spr_u00A7_/* $VF was: spr§ */()));
            if (i == 33) {
               if ((i = a.spr_u00A7_/* $VF was: spr§ */()) < 0) {
                  sprmcjax = sprmcja;
                  break;
               }

               if (i == 91) {
                  int k;
                  if ((k = a.spr_u00A7_/* $VF was: spr§ */()) < 0) {
                     sprmcjax = sprmcja;
                     sprmcja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */((char)i);
                     break;
                  }

                  if (k == 67) {
                     spridja spridjax = a;
                     sprmcja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */((char)i);
                     sprmcja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */((char)k);
                     boolean flag = true;

                     while ((i = spridjax.spr_u00A7_/* $VF was: spr§ */()) >= 0) {
                        sprmcja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */((char)i);
                        if (i == 93) {
                           if (flag) {
                              break;
                           }

                           flag = true;
                           spridjax = a;
                        } else {
                           flag = false;
                           spridjax = a;
                        }
                     }
                  } else {
                     StringBuilder stringbuilder1;
                     (stringbuilder1 = new StringBuilder()).append((char)i);
                     stringbuilder1.append((char)k);
                     byte ax = 32;
                     char c3 = (char)ax;

                     while (c3 != ']' && (i = a.spr_u00A7_/* $VF was: spr§ */()) >= 0) {
                        stringbuilder1.append((char)i);
                        int c1 = (char)i;
                        c3 = (char)c1;
                     }

                     spridja spridjax = a;

                     while ((i = spridjax.spr_u2579__u2506_/* $VF was: spr╹┆ */()) >= 0 && (i <= 32 || i == 45)) {
                        spridjax = a;
                        a.spr_u00A7_/* $VF was: spr§ */();
                        stringbuilder1.append((char)i);
                     }

                     sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("zfw"));
                     sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(
                        sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprkfha.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(stringbuilder1.toString()))
                     );
                     sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("JdG"));
                  }
               } else if (i == 45) {
                  StringBuilder ax = new StringBuilder();
                  ax.append((char)i);
                  if ((i = a.spr_u00A7_/* $VF was: spr§ */()) < 0) {
                     sprmcjax = sprmcja;
                     break;
                  }

                  ax.append((char)i);

                  while (true) {
                     if ((i = a.spr_u00A7_/* $VF was: spr§ */()) >= 0) {
                        ax.append((char)i);
                        if (i <= 32) {
                           continue;
                        }

                        l = i;
                        break;
                     }

                     l = i;
                     break;
                  }

                  if (l == 91) {
                     char c0;
                     for (char c2 = c0 = ' '; c2 != ']' && c0 != '-' && (i = a.spr_u00A7_/* $VF was: spr§ */()) >= 0; c2 = c0) {
                        ax.append((char)i);
                        c0 = (char)i;
                     }

                     spridja spridjax = a;

                     while ((i = spridjax.spr_u2579__u2506_/* $VF was: spr╹┆ */()) >= 0 && (i <= 32 || i == 45)) {
                        spridjax = a;
                        a.spr_u00A7_/* $VF was: spr§ */();
                        ax.append((char)i);
                     }

                     sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("zfw"));
                     sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(
                        sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprkfha.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(ax.toString()))
                     );
                     sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("JdG"));
                  } else {
                     int j = 0;
                     spridja spridjax = a;

                     while (true) {
                        if ((i = spridjax.spr_u00A7_/* $VF was: spr§ */()) >= 0) {
                           if (i != 62 || j < 2) {
                              ax.append((char)i);
                              if (i == 45) {
                                 spridjax = a;
                                 j++;
                              } else {
                                 j = 0;
                                 spridjax = a;
                              }
                              continue;
                           }

                           sprmcjax = sprmcja;
                        } else {
                           sprmcjax = sprmcja;
                        }

                        sprmcjax.spr_u251D__u250B_/* $VF was: spr┝┋ */(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("zfw"));
                        sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(
                           sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprkfha.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(ax.toString()))
                        );
                        sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("JdG"));
                        if (i >= 0) {
                           sprmcja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */((char)i);
                        }
                        break;
                     }
                  }
               }
            }
         }
      }

      sprmcjax.spr_u222D__u00AE_/* $VF was: spr∭® */();
      sprpdja.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      return sprpdja;
   }

   public sprhfr spr_u252F__u253B_/* $VF was: spr┯┻ */() {
      return (sprhfr)super.spr_u252F__u253B_/* $VF was: spr┯┻ */();
   }

   public static sprwuy spr_u233A__u253B_/* $VF was: spr⌺┻ */(spreen spreen, boolean i, boolean j) throws Exception {
      int k = 1;
      boolean[] aboolean1 = new boolean[1];
      boolean flag = true;
      aboolean1[0] = true;
      boolean[] aboolean = aboolean1;
      return spr_u2519__u253B_/* $VF was: spr┙┻ */(spreen, (boolean)i, (boolean)j, aboolean);
   }

   public void spr_u215B__u253A_/* $VF was: spr⅛┺ */() {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
            a.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         }
      }
   }

   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() throws sprpvaa {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
            a.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         }
      }
   }

      public static void spr_u2593__u253B_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) throws java.lang.Exception {
      com.spire.presentation.packages.spridja recoveredValue1 = new com.spire.presentation.packages.spridja((com.spire.presentation.packages.spreen)(arg0));
      com.spire.presentation.packages.spridja recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprszca recoveredValue3 = ((com.spire.presentation.packages.spridja)(recoveredValue1)).spr_u2531__u2326__uFEFF__u2014_();
      com.spire.presentation.packages.sprszca recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmcja recoveredValue6 = new com.spire.presentation.packages.sprmcja((com.spire.presentation.packages.spreen)(arg1), (com.spire.presentation.packages.sprszca)(recoveredValue4));
      com.spire.presentation.packages.sprmcja recoveredValue7 = recoveredValue6;
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
         int recoveredValue10 = recoveredValue9;
         if (recoveredValue9 < 0) {
            ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u222D__u00AE_();
            return;
         } else {
            char recoveredValue11 = (char)(recoveredValue10);
            ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue11));
            if (recoveredValue10 != 33) {
               continue looprecoveredValue8;
            } else {
               int recoveredValue12 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
               int recoveredValue13 = recoveredValue12;
               if (recoveredValue12 >= 0) {
                  if (recoveredValue13 != 91) {
                     if (recoveredValue13 != 45) {
                        continue looprecoveredValue8;
                     } else {
                        java.lang.StringBuilder recoveredValue15 = new java.lang.StringBuilder();
                        java.lang.StringBuilder recoveredValue16 = recoveredValue15;
                        int recoveredValue17 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                        int recoveredValue18 = (int)(recoveredValue13);
                        com.spire.presentation.packages.spridja recoveredValue19 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                        looprecoveredValue20: while (true) {
                           int recoveredValue21 = ((com.spire.presentation.packages.spridja)(recoveredValue19)).spr_u00A7_();
                           int recoveredValue22 = recoveredValue21;
                           if (recoveredValue21 < 0) {
                              char recoveredValue23 = (char)(recoveredValue22);
                              java.lang.StringBuilder recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue16)).append((char)(recoveredValue23));
                              int recoveredValue25 = (int)(recoveredValue22);
                              com.spire.presentation.packages.spridja recoveredValue26 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                              looprecoveredValue27: while (true) {
                                 int recoveredValue28 = ((com.spire.presentation.packages.spridja)(recoveredValue26)).spr_u00A7_();
                                 int recoveredValue29 = recoveredValue28;
                                 if (recoveredValue28 < 32) {
                                    com.spire.presentation.packages.sprszca recoveredValue30 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                    java.lang.String recoveredValue31 = ((java.lang.StringBuilder)(recoveredValue16)).toString();
                                    byte[] recoveredValue32 = com.spire.presentation.packages.sprpkja.spr_u2550__u2444__uFEFF__u2014_((java.lang.String)(recoveredValue31));
                                    java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprszca)(recoveredValue30)).spr_u2532__u2518_((byte[])(recoveredValue32));
                                    ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u251D__u250B_((java.lang.String)(recoveredValue33));
                                    int recoveredValue34 = (int)(recoveredValue29);
                                    com.spire.presentation.packages.spridja recoveredValue35 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                    looprecoveredValue36: while (true) {
                                       int recoveredValue37 = ((com.spire.presentation.packages.spridja)(recoveredValue35)).spr_u2579__u2506_();
                                       int recoveredValue38 = recoveredValue37;
                                       if (recoveredValue37 <= 0) {
                                          continue looprecoveredValue8;
                                       } else {
                                          if (recoveredValue38 == 62) {
                                             continue looprecoveredValue8;
                                          } else {
                                             int recoveredValue39 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                             int recoveredValue40 = (int)(recoveredValue38);
                                             com.spire.presentation.packages.spridja recoveredValue41 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                             recoveredValue34 = recoveredValue40;
                                             recoveredValue35 = recoveredValue41;
                                             continue looprecoveredValue36;
                                          }
                                       }
                                    }
                                 } else {
                                    if (recoveredValue29 == 45) {
                                       com.spire.presentation.packages.sprszca recoveredValue42 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                       java.lang.String recoveredValue43 = ((java.lang.StringBuilder)(recoveredValue16)).toString();
                                       byte[] recoveredValue44 = com.spire.presentation.packages.sprpkja.spr_u2550__u2444__uFEFF__u2014_((java.lang.String)(recoveredValue43));
                                       java.lang.String recoveredValue45 = ((com.spire.presentation.packages.sprszca)(recoveredValue42)).spr_u2532__u2518_((byte[])(recoveredValue44));
                                       ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u251D__u250B_((java.lang.String)(recoveredValue45));
                                       int recoveredValue46 = (int)(recoveredValue29);
                                       com.spire.presentation.packages.spridja recoveredValue47 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                       looprecoveredValue48: while (true) {
                                          int recoveredValue49 = ((com.spire.presentation.packages.spridja)(recoveredValue47)).spr_u2579__u2506_();
                                          int recoveredValue50 = recoveredValue49;
                                          if (recoveredValue49 <= 0) {
                                             continue looprecoveredValue8;
                                          } else {
                                             if (recoveredValue50 == 62) {
                                                continue looprecoveredValue8;
                                             } else {
                                                int recoveredValue51 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                int recoveredValue52 = (int)(recoveredValue50);
                                                com.spire.presentation.packages.spridja recoveredValue53 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                recoveredValue46 = recoveredValue52;
                                                recoveredValue47 = recoveredValue53;
                                                continue looprecoveredValue48;
                                             }
                                          }
                                       }
                                    } else {
                                       char recoveredValue54 = (char)(recoveredValue29);
                                       java.lang.StringBuilder recoveredValue55 = ((java.lang.StringBuilder)(recoveredValue16)).append((char)(recoveredValue54));
                                       int recoveredValue56 = (int)(recoveredValue29);
                                       com.spire.presentation.packages.spridja recoveredValue57 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                       recoveredValue25 = recoveredValue56;
                                       recoveredValue26 = recoveredValue57;
                                       continue looprecoveredValue27;
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue22 > 32) {
                                 char recoveredValue58 = (char)(recoveredValue22);
                                 java.lang.StringBuilder recoveredValue59 = ((java.lang.StringBuilder)(recoveredValue16)).append((char)(recoveredValue58));
                                 int recoveredValue60 = (int)(recoveredValue22);
                                 com.spire.presentation.packages.spridja recoveredValue61 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                 looprecoveredValue62: while (true) {
                                    int recoveredValue63 = ((com.spire.presentation.packages.spridja)(recoveredValue61)).spr_u00A7_();
                                    int recoveredValue64 = recoveredValue63;
                                    if (recoveredValue63 < 32) {
                                       com.spire.presentation.packages.sprszca recoveredValue65 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                       java.lang.String recoveredValue66 = ((java.lang.StringBuilder)(recoveredValue16)).toString();
                                       byte[] recoveredValue67 = com.spire.presentation.packages.sprpkja.spr_u2550__u2444__uFEFF__u2014_((java.lang.String)(recoveredValue66));
                                       java.lang.String recoveredValue68 = ((com.spire.presentation.packages.sprszca)(recoveredValue65)).spr_u2532__u2518_((byte[])(recoveredValue67));
                                       ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u251D__u250B_((java.lang.String)(recoveredValue68));
                                       int recoveredValue69 = (int)(recoveredValue64);
                                       com.spire.presentation.packages.spridja recoveredValue70 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                       looprecoveredValue71: while (true) {
                                          int recoveredValue72 = ((com.spire.presentation.packages.spridja)(recoveredValue70)).spr_u2579__u2506_();
                                          int recoveredValue73 = recoveredValue72;
                                          if (recoveredValue72 <= 0) {
                                             continue looprecoveredValue8;
                                          } else {
                                             if (recoveredValue73 == 62) {
                                                continue looprecoveredValue8;
                                             } else {
                                                int recoveredValue74 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                int recoveredValue75 = (int)(recoveredValue73);
                                                com.spire.presentation.packages.spridja recoveredValue76 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                recoveredValue69 = recoveredValue75;
                                                recoveredValue70 = recoveredValue76;
                                                continue looprecoveredValue71;
                                             }
                                          }
                                       }
                                    } else {
                                       if (recoveredValue64 == 45) {
                                          com.spire.presentation.packages.sprszca recoveredValue77 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                          java.lang.String recoveredValue78 = ((java.lang.StringBuilder)(recoveredValue16)).toString();
                                          byte[] recoveredValue79 = com.spire.presentation.packages.sprpkja.spr_u2550__u2444__uFEFF__u2014_((java.lang.String)(recoveredValue78));
                                          java.lang.String recoveredValue80 = ((com.spire.presentation.packages.sprszca)(recoveredValue77)).spr_u2532__u2518_((byte[])(recoveredValue79));
                                          ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u251D__u250B_((java.lang.String)(recoveredValue80));
                                          int recoveredValue81 = (int)(recoveredValue64);
                                          com.spire.presentation.packages.spridja recoveredValue82 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                          looprecoveredValue83: while (true) {
                                             int recoveredValue84 = ((com.spire.presentation.packages.spridja)(recoveredValue82)).spr_u2579__u2506_();
                                             int recoveredValue85 = recoveredValue84;
                                             if (recoveredValue84 <= 0) {
                                                continue looprecoveredValue8;
                                             } else {
                                                if (recoveredValue85 == 62) {
                                                   continue looprecoveredValue8;
                                                } else {
                                                   int recoveredValue86 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                   int recoveredValue87 = (int)(recoveredValue85);
                                                   com.spire.presentation.packages.spridja recoveredValue88 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                   recoveredValue81 = recoveredValue87;
                                                   recoveredValue82 = recoveredValue88;
                                                   continue looprecoveredValue83;
                                                }
                                             }
                                          }
                                       } else {
                                          char recoveredValue89 = (char)(recoveredValue64);
                                          java.lang.StringBuilder recoveredValue90 = ((java.lang.StringBuilder)(recoveredValue16)).append((char)(recoveredValue89));
                                          int recoveredValue91 = (int)(recoveredValue64);
                                          com.spire.presentation.packages.spridja recoveredValue92 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                          recoveredValue60 = recoveredValue91;
                                          recoveredValue61 = recoveredValue92;
                                          continue looprecoveredValue62;
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue93 = (int)(recoveredValue22);
                                 com.spire.presentation.packages.spridja recoveredValue94 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                 recoveredValue18 = recoveredValue93;
                                 recoveredValue19 = recoveredValue94;
                                 continue looprecoveredValue20;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue95 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                     int recoveredValue96 = recoveredValue95;
                     if (recoveredValue95 >= 0) {
                        if (recoveredValue96 != 67) {
                           continue looprecoveredValue8;
                        } else {
                           char recoveredValue97 = (char)(recoveredValue13);
                           ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue97));
                           char recoveredValue98 = (char)(recoveredValue96);
                           ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue98));
                           int recoveredValue99 = 1;
                           int recoveredValue100 = (int)(recoveredValue13);
                           int recoveredValue101 = (int)(recoveredValue99);
                           com.spire.presentation.packages.spridja recoveredValue102 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                           looprecoveredValue103: while (true) {
                              int recoveredValue104 = ((com.spire.presentation.packages.spridja)(recoveredValue102)).spr_u00A7_();
                              int recoveredValue105 = recoveredValue104;
                              if (recoveredValue104 < 0) {
                                 continue looprecoveredValue8;
                              } else {
                                 char recoveredValue106 = (char)(recoveredValue105);
                                 ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue106));
                                 if (recoveredValue105 != 93) {
                                    int recoveredValue107 = 0;
                                    int recoveredValue108 = (int)(recoveredValue105);
                                    int recoveredValue109 = (int)(recoveredValue107);
                                    com.spire.presentation.packages.spridja recoveredValue110 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                    recoveredValue100 = recoveredValue108;
                                    recoveredValue101 = recoveredValue109;
                                    recoveredValue102 = recoveredValue110;
                                    continue looprecoveredValue103;
                                 } else {
                                    if (recoveredValue101 == 0) {
                                       int recoveredValue111 = 1;
                                       int recoveredValue112 = (int)(recoveredValue105);
                                       int recoveredValue113 = (int)(recoveredValue111);
                                       com.spire.presentation.packages.spridja recoveredValue114 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                       recoveredValue100 = recoveredValue112;
                                       recoveredValue101 = recoveredValue113;
                                       recoveredValue102 = recoveredValue114;
                                       continue looprecoveredValue103;
                                    } else {
                                       continue looprecoveredValue8;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        char recoveredValue115 = (char)(recoveredValue13);
                        ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue115));
                        ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u222D__u00AE_();
                        return;
                     }
                  }
               } else {
                  ((com.spire.presentation.packages.sprmcja)(recoveredValue7)).spr_u222D__u00AE_();
                  return;
               }
            }
         }
      }
   }


   public sprhfr spr_u2532__u253B_/* $VF was: spr┲┻ */(String s, String s1) {
      sprnxga a;
      return (a = this.spr_u2030__u253B_/* $VF was: spr‰┻ */(s, s1)).spr_u2593__u00AC_/* $VF was: spr▓¬ */() < 1
         ? null
         : spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a.spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(0), sprhfr.class);
   }

   public static sprwuy spr_u2519__u253B_/* $VF was: spr┙┻ */(spreen spreen, boolean i, boolean j, boolean[] aboolean) throws Exception {
      sprifz sprifz = new sprifz(spreen);
      sprwuy sprwuy = new sprwuy();
      sprpgz sprpgz = new sprpgz(null);
      sprqmz sprqmz = new sprqmz(null);
      aboolean[0] = true;
      int j3 = 0;
      int k3 = 0;
      int i4 = 0;
      sprrmz currentFinal = null;

      int a;
      label640:
      while ((a = sprifz.spr_u00A7_/* $VF was: spr§ */()) >= 0) {
         if (a == 60) {
            int l = sprifz.spr_u25A6_/* $VF was: spr▦ */() - 1;
            int i1 = 0;
            new StringBuilder();
            int j1 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();
            int k1 = 32;
            int l1 = 0;
            StringBuilder headerBuilder;
            String s;
            int l7;
            switch (j1) {
               case 33:

                  char c2;
                  if ((c2 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */()) != '[') {
                     if (c2 == '!') {
                        if (sprifz.spr_u00A7_/* $VF was: spr§ */() != 45 || sprifz.spr_u00A7_/* $VF was: spr§ */() != 45) {
                           throw new DocumentReadException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00129%$%k>%w(8&:.9?y"));
                        }

                        char c5 = c2;

                        while (c5 != '-' && k1 != 45) {
                           k1 = c2;
                           if ((l1 = sprifz.spr_u00A7_/* $VF was: spr§ */()) < 0) {
                              throw new DocumentReadException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0006,i\u0003'J*\u0005$\u0007,\u0004=D"));
                           }

                           c5 = c2 = (char)l1;
                        }

                        if (sprifz.spr_u00A7_/* $VF was: spr§ */() != 62) {
                           throw new DocumentReadException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00129%$%k>%w(8&:.9?y"));
                        }
                     }
                     continue;
                  }

                  while ((l1 = sprifz.spr_u00A7_/* $VF was: spr§ */()) != 91 && l1 > 0) {
                  }

                  char c4 = c2;

                  while (c4 != ']' && k1 != 93) {
                     k1 = c2;
                     if ((l1 = sprifz.spr_u00A7_/* $VF was: spr§ */()) < 0) {
                        throw new DocumentReadException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0006,i\u0003'J*\u0005$\u0007,\u0004=D"));
                     }

                     c4 = c2 = (char)l1;
                  }
                  continue;
               case 47:
                  sprrmz sprrmzxx;
                  if ((sprrmzxx = sprpgz.spr_u2579__u2506_/* $VF was: spr╹┆ */()).spr_u2018_ != null) {
                  for (int j7 = j3 = 0; j7 < sprrmzxx.spr_u2018_.length(); j7 = ++j3) {
                        if (sprifz.spr_u00A7_/* $VF was: spr§ */() != sprrmzxx.spr_u2018_.charAt(j3)) {
                           String s9 = sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "$&\u0004i\u0007(\u001e*\u0002 \u0004.J,\u0006,\u0007,\u0004=J*\u0006&\u0019,J=\u000b.Pi\u000f1\u001a,\t=\u000f-JuE2Z4P2[4T"
                           );
                           Object[] aobject3 = new Object[2];
                           boolean flag3 = true;
                           aobject3[0] = sprrmzxx.spr_u2018_;
                           aobject3[1] = sprrmzxx.spr_u201C_;
                           throw new DocumentReadException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s9, aobject3));
                        }
                     }

                     if (sprifz.spr_u00A7_/* $VF was: spr§ */() != 58) {
                        String s8 = sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019$9k:*#(?\"9,w.;.:.9?w(;$$.w?6,mk23'.4?2/wwx0g6m0f6i");
                        Object[] aobject2 = new Object[2];
                        boolean flag2 = true;
                        aobject2[0] = sprrmzxx.spr_u2018_;
                        aobject2[1] = sprrmzxx.spr_u201C_;
                        throw new DocumentReadException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s8, aobject2));
                     }
                  }

                  for (int k7 = k3 = 0; k7 < sprrmzxx.spr_u201C_.length(); k7 = ++k3) {
                     if (sprifz.spr_u00A7_/* $VF was: spr§ */() != sprrmzxx.spr_u201C_.charAt(k3)) {
                        String s6 = sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "$&\u0004i\u0007(\u001e*\u0002 \u0004.J,\u0006,\u0007,\u0004=J*\u0006&\u0019,J=\u000b.Pi\u000f1\u001a,\t=\u000f-JuE2Z4T"
                        );
                        Object[] aobject = new Object[1];
                        boolean flag = true;
                        aobject[0] = sprrmzxx.spr_u201C_;
                        throw new DocumentReadException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s6, aobject));
                     }
                  }

                  char c1;
                  char c3 = c1 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();

                  while (c3 <= ' ') {
                     c3 = c1 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();
                  }

                  if (c1 != '>') {
                     String s7 = sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019$9k:*#(?\"9,w.;.:.9?w(;$$.w?6,mk23'.4?2/wwx0g6i");
                     Object[] aobject1 = new Object[1];
                     boolean flag1 = true;
                     aobject1[0] = sprrmzxx.spr_u201C_;
                     throw new DocumentReadException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s7, aobject1));
                  }

                  i1 = sprifz.spr_u25A6_/* $VF was: spr▦ */();
                  if (sprrmzxx.spr_u2018_ != null
                     && "http://schemas.openxmlformats.org/markup-compatibility/2006".equals(sprpgz.spr_u250E__u2591_/* $VF was: spr┎░ */(sprrmzxx.spr_u2018_))
                     && ("Choice".equals(sprrmzxx.spr_u201C_) || "Fallback".equals(sprrmzxx.spr_u201C_))
                     && sprrmzxx.spr_u2021_ == 0) {
                     sprrmz sprrmzx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(1);
                     if (!"AlternateContent".equals(sprrmzx.spr_u201C_) || !sprrmz.spr_u2556__u2591_/* $VF was: spr╖░ */(sprrmzx)) {
                        sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(sprrmzxx.spr_u2031_, i1 - sprrmzxx.spr_u2031_);
                     }
                  }

                  label340: {
                     if (sprrmzxx.spr_u2020_) {
                        if (!sprpgz.spr_u2326__u2591_/* $VF was: spr⌦░ */(sprrmzxx.spr_u2018_, sprrmzxx.spr_u201C_)) {
                           sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(sprrmzxx.spr_u2031_, i1 - sprrmzxx.spr_u2031_);
                           sprpgz = sprpgz;
                           break label340;
                        }

                        sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(sprrmzxx.spr_u2031_, sprrmzxx.spr_u00AE_ - sprrmzxx.spr_u2031_);
                        sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(l, i1 - l);
                     }

                     sprpgz = sprpgz;
                  }

                  sprpgz.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
                  continue;
               case 63:
                  l7 = j1;

                  while (true) {
                     if (l7 == 62 && k1 == 63) {
                        continue label640;
                     }

                     k1 = j1;
                     if ((l1 = sprifz.spr_u00A7_/* $VF was: spr§ */()) < 0) {
                        throw new DocumentReadException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0018\rw\"9k'98(28$\"9,w/>92(#\"!.y"));
                     }

                     l7 = j1 = (char)l1;
                  }
               default:
                  headerBuilder = new StringBuilder();
                  s = null;
                  l7 = j1;
            }

            while (l7 > 32 && j1 != 47 && j1 != 62 && j1 != 58) {
               headerBuilder.append((char)j1);
               l1 = sprifz.spr_u00A7_/* $VF was: spr§ */();
               if (l1 < 0) {
                  throw new DocumentReadException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0018;\u0005;J \u0004i\u000f%\u000f$\u000f'\u001ei\u0004(\u0007,D"));
               }

               l7 = j1 = (char)l1;
            }

            String s1 = headerBuilder.toString();
            int i2 = 0;
            if (j1 == 58) {
               headerBuilder = new StringBuilder();
               j1 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();
               s = s1;
               l7 = j1;

               while (l7 > 32 && j1 != 47 && j1 != 62) {
                  headerBuilder.append((char)j1);
                  l1 = sprifz.spr_u00A7_/* $VF was: spr§ */();
                  if (l1 < 0) {
                     throw new DocumentReadException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e%989w\"9k2'2&2%#k9*:.y"));
                  }

                  l7 = j1 = (char)l1;
               }

               s1 = headerBuilder.toString();
            }

            if (i && sprpgz.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
               sprwuy.spr_u25A9__u258F_/* $VF was: spr▩▏ */(spr_u2042_, sprifz.spr_u25A6_/* $VF was: spr▦ */() - 1);
            }

            l7 = j1;

            while (l7 <= 32) {
               l7 = j1 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();
            }

            sprrmz ax = new sprrmz(s, s1);
            sprqmz.spr_u222D_/* $VF was: spr∭ */();

            while (j1 != 47 && j1 != 62) {
               StringBuilder attrBuilder = new StringBuilder();
               String s2 = null;
               int j2 = sprifz.spr_u25A6_/* $VF was: spr▦ */() - 1;
               l7 = j1;

               while (l7 > 32 && j1 != 61 && j1 != 58) {
                  attrBuilder.append((char)j1);
                  l1 = sprifz.spr_u00A7_/* $VF was: spr§ */();
                  if (l1 < 0) {
                     throw new DocumentReadException(
                        sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0018;\u0005;J \u0004i\u000b=\u001e;\u0003+\u001f=\u000fi\u0004(\u0007,D")
                     );
                  }

                  l7 = j1 = (char)l1;
               }

               String s3 = attrBuilder.toString();
               if (j1 == 58) {
                  attrBuilder = new StringBuilder();
                  j1 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();
                  s2 = s3;
                  l7 = j1;

                  while (l7 > 32 && j1 != 61) {
                     attrBuilder.append((char)j1);
                     l1 = sprifz.spr_u00A7_/* $VF was: spr§ */();
                     if (l1 < 0) {
                        throw new DocumentReadException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e%989w\"9k6?#9>)\"?2k9*:.y"));
                     }

                     l7 = j1 = (char)l1;
                  }

                  s3 = attrBuilder.toString();
               }

               l7 = j1;

               while (l7 <= 32) {
                  l7 = j1 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();
               }

               if (j1 != 61) {
                  throw new DocumentReadException(
                     sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0018;\u0005;J \u0004i\u000b=\u001e;\u0003+\u001f=\u000fi\u00190\u0004=\u000b1D")
                  );
               }

               char c0;
               int k6 = c0 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();

               while (k6 <= 32) {
                  k6 = c0 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();
               }

               if (c0 != '\'' && c0 != '"') {
                  throw new DocumentReadException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e%989w\"9k6?#9>)\"?2k$29?63y"));
               }

               int k2 = sprifz.spr_u25A6_/* $VF was: spr▦ */();
               attrBuilder = new StringBuilder();

               for (int l6 = l1 = sprifz.spr_u00A7_/* $VF was: spr§ */(); l6 >= 0 && l1 != c0; l6 = l1) {
                  attrBuilder.append((char)l1);
                  l1 = sprifz.spr_u00A7_/* $VF was: spr§ */();
               }

               if (l1 != c0) {
                  throw new DocumentReadException(
                     sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0004,\u00129\u000f*\u001e,\u000ei/\u0006,i\u0003'J(\u001e=\u0018 \b<\u001e,J?\u000b%\u001f,D")
                  );
               }

               int axx = sprifz.spr_u25A6_/* $VF was: spr▦ */() - 1;
               String axxx = attrBuilder.toString();
               k6 = j1 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();

               while (k6 <= 32) {
                  k6 = j1 = (char)sprifz.spr_u00A7_/* $VF was: spr§ */();
               }

               int i3 = sprifz.spr_u25A6_/* $VF was: spr▦ */() - 1;
               if ("xmlns".equals(s2)) {
                  if ("http://schemas.microsoft.com/office/powerpoint/2007/7/12/main".equals(axxx)) {
                     sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(k2, axx - k2);
                     sprwuy.spr_u25A9__u258F_/* $VF was: spr▩▏ */(spr_u2013_, k2);
                  }

                  ax.spr_u2122__u2591_/* $VF was: spr™░ */(s3, axxx);
               } else {
                  sprqmz.spr_u257E__u2591_/* $VF was: spr╾░ */(s2, s3, axxx, j2, i3, sprwuy, (boolean)j);
               }
            }

            if (j1 == 47) {
               if (sprifz.spr_u00A7_/* $VF was: spr§ */() != 62) {
                  throw new DocumentReadException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00129%$%k>%w.;.:.9?y"));
               }

               i2 = 1;
            }

            i1 = sprifz.spr_u25A6_/* $VF was: spr▦ */();
            ax.spr_u2031_ = l;
            ax.spr_u00AE_ = i1;
            sprpgz.spr_u25A4__u2590_/* $VF was: spr▤▐ */(ax);
            if ("transition".equals(ax.spr_u201C_)) {
               sprrmz sprrmzx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(1);
               if ("Choice".equals(sprrmzx.spr_u201C_)) {
                  sprrmz sprrmzxx;
                  sprrmz sprrmzxxx = sprrmzxx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(2);
                  sprwuy.spr_u322F__u20E0__u258F_/* $VF was: spr㈯⃠▏ */(sprrmzxx.spr_u2031_);
                  sprrmzx.spr_u2020_ = false;
                  sprrmzx.spr_u2021_ = 1;
                  sprrmzxxx.spr_u2020_ = false;
                  sprrmzxxx.spr_u2021_ = 1;
               }
            }

            if (ax.spr_u201C_.equals(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t&\u0004=\u000f'\u001e\u0019\u000b;\u001e"))) {
               sprrmz sprrmzx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(1);
               if ("Choice".equals(sprrmzx.spr_u201C_)) {
                  sprrmz sprrmzxx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(2);
                  sprwuy.spr_u322F__u20E0__u258F_/* $VF was: spr㈯⃠▏ */(sprrmzxx.spr_u2031_);
                  sprrmzx.spr_u2021_ = 1;
                  sprrmzx.spr_u2020_ = false;
                  sprrmzxx.spr_u2021_ = 1;
                  sprrmzxx.spr_u2020_ = false;
                  sprrmz.spr_u2519__u2591_/* $VF was: spr┙░ */(sprrmzxx, true);
               }
            }

            label512: {
               if (ax.spr_u2018_ != null && "http://schemas.openxmlformats.org/markup-compatibility/2006".equals(sprpgz.spr_u250E__u2591_/* $VF was: spr┎░ */(ax.spr_u2018_))) {
                  switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(ax.spr_u201C_)) {
                     case 0:

                        sprrmz sprrmzx2 = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(1);
                        if (!"AlternateContent".equals(sprrmzx2.spr_u201C_)) {
                           throw new DocumentReadException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b?$>(2k2'2&2%#k1$\"%3k9$#k \"##>%w\n;?299*#\"!.\u0014$9?2%#"));
                        }

                        if (sprrmz.spr_u2556__u2591_/* $VF was: spr╖░ */(sprrmzx2)) {
                           sprrmz.spr_u2519__u2591_/* $VF was: spr┙░ */(ax, true);
                        }

                        int j4;
                        if (sprrmzx2.spr_u2021_ != 0) {
                           ax.spr_u2021_ = 0;
                        } else {
                           for (l7 = j4 = 0; l7 < sprqmz.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l7 = ++j4) {
                              sprlqz sprlqzx;
                              if ((sprlqzx = sprqmz.spr_u2534_/* $VF was: spr┴ */(j4)).spr_u203C_ == null && "Requires".equals(sprlqzx.spr_u2020_)) {
                                 ax.spr_u2021_ = 1;
                                 int j5 = 0;

                                 while (true) {
                                    if (j5 >= sprlqzx.spr_u2026_.length()) {
                                       currentFinal = ax;
                                       break;
                                    }

                                    l7 = j5;

                                    while (l7 < sprlqzx.spr_u2026_.length() && sprlqzx.spr_u2026_.charAt(j5) <= ' ') {
                                       l7 = ++j5;
                                    }

                                    int i6 = j5;
                                    l7 = j5;

                                    while (l7 < sprlqzx.spr_u2026_.length() && sprlqzx.spr_u2026_.charAt(j5) > ' ') {
                                       l7 = ++j5;
                                    }

                                    if (j5 > i6 && !sprpgz.spr_u25D1__u2590_/* $VF was: spr◑▐ */(sprlqzx.spr_u2026_.substring(i6, i6 + (j5 - i6)))) {
                                       currentFinal = ax;
                                       ax.spr_u2021_ = 0;
                                       break;
                                    }
                                 }

                                 if (currentFinal.spr_u2021_ != 0) {
                           sprrmzx2.spr_u2021_ = 1;
                                 }
                              }
                           }
                        }
                        break;
                     case 1:
                        sprrmz sprrmzx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(1);
                        if (!"AlternateContent".equals(sprrmzx.spr_u201C_)) {
                           throw new DocumentReadException(
                              sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                 "\u000f\u000b%\u0006+\u000b*\u0001i\u000f%\u000f$\u000f'\u001ei\f&\u001f'\u000ei\u0004&\u001ei\u001d \u001e!\u0003'J\b\u0006=\u000f;\u0004(\u001e \u001c,)&\u0004=\u000f'\u001e"
                              )
                           );
                        }

                        if (sprrmz.spr_u2556__u2591_/* $VF was: spr╖░ */(sprrmzx)) {
                           sprrmz.spr_u2519__u2591_/* $VF was: spr┙░ */(ax, true);
                        }

                        if (sprrmzx.spr_u2021_ != 0) {
                           ax.spr_u2021_ = 0;
                           currentFinal = ax;
                           break label512;
                        }

                        ax.spr_u2021_ = 1;
                        sprrmzx.spr_u2021_ = 1;
                  }
               }

               currentFinal = ax;
            }

            if (currentFinal.spr_u201C_.equals("timing") && sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(1).spr_u201C_ == "Choice") {
               sprrmz sprrmzx;
               sprrmz sprrmzxx = sprrmzx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(2);
               ax.spr_u2020_ = true;
               sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(ax.spr_u2031_, ax.spr_u00AE_ - ax.spr_u2031_);
               sprrmzx.spr_u2021_ = 0;
               sprrmzx.spr_u2020_ = true;
               sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(sprrmzxx.spr_u2031_, sprrmzx.spr_u00AE_ - sprrmzx.spr_u2031_);
            }

            if ("m".equals(ax.spr_u201C_)) {
               aboolean[0] = false;
               sprrmz sprrmzx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(4);
               if ("Choice".equals(sprrmzx.spr_u201C_)) {
                  sprrmz sprrmzxx;
                  sprrmz sprrmzxxx = sprrmzxx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(5);
                  sprwuy.spr_u322F__u20E0__u258F_/* $VF was: spr㈯⃠▏ */(sprrmzxx.spr_u2031_);
                  sprrmzx.spr_u2021_ = 1;
                  sprrmzx.spr_u2020_ = false;
                  sprrmzxxx.spr_u2021_ = 1;
                  sprrmzxxx.spr_u2020_ = false;
               }
            }

            sprrmz sprrmzx;
            if (ax.spr_u201C_.equals("chart") && sprpgz.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 5 && (sprrmzx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(4)).spr_u201C_.equals("Choice")) {
               sprrmz sprrmzxx;
               sprrmz sprrmzxxx = sprrmzxx = sprpgz.spr_u253F__u2591_/* $VF was: spr┿░ */(5);
               sprwuy.spr_u322F__u20E0__u258F_/* $VF was: spr㈯⃠▏ */(sprrmzxx.spr_u2031_);
               sprrmzx.spr_u2021_ = 1;
               sprrmzx.spr_u2020_ = false;
               sprrmzxxx.spr_u2021_ = 1;
               sprrmzxxx.spr_u2020_ = false;
            }

            if (s != null && sprpgz.spr_u254B__u2591_/* $VF was: spr╋░ */(s) && !sprrmz.spr_u2556__u2591_/* $VF was: spr╖░ */(ax)) {
               int l3 = 1;
               int k4;
               if (ax.spr_u2121__u2590_/* $VF was: spr℡▐ */() > 1) {
                  for (int i7 = k4 = 1; i7 < ax.spr_u2121__u2590_/* $VF was: spr℡▐ */(); i7 = ++k4) {
                     if (!sprpgz.spr_u254B__u2591_/* $VF was: spr╋░ */(sprrmz.spr_u3004__u2591_/* $VF was: spr〄░ */(ax)[k4].spr_u2031_)) {
                        l3 = 0;
                        break;
                     }
                  }
               }

               if (sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&4").equals(s)) {
                  l3 = 1;
               }

               if (l3 != 0) {
                  ax.spr_u2020_ = true;
                  sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(ax.spr_u2031_, ax.spr_u00AE_ - ax.spr_u2031_);
               }
            }

            for (l7 = i4 = 0; l7 < sprqmz.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l7 = ++i4) {
               sprlqz sprlqz;
               if ((sprlqz = sprqmz.spr_u2534_/* $VF was: spr┴ */(i4)).spr_u203C_ != null) {
                  if (sprpgz.spr_u254B__u2591_/* $VF was: spr╋░ */(sprlqz.spr_u203C_)) {
                     sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(sprlqz.spr_u201D_, sprlqz.spr_u2031_ - sprlqz.spr_u201D_);
                  }

                  if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(
                        sprpgz.spr_u250E__u2591_/* $VF was: spr┎░ */(sprlqz.spr_u203C_), "http://schemas.openxmlformats.org/markup-compatibility/2006", true
                     )
                     == 0) {
                     if ("Ignorable".equals(sprlqz.spr_u2020_)) {
                        int i5 = 0;

                        while (i5 < sprlqz.spr_u2026_.length()) {
                           l7 = i5;

                           while (l7 < sprlqz.spr_u2026_.length() && sprlqz.spr_u2026_.charAt(i5) <= ' ') {
                              l7 = ++i5;
                           }

                           int l5 = i5;
                           l7 = i5;

                           while (l7 < sprlqz.spr_u2026_.length() && sprlqz.spr_u2026_.charAt(i5) > ' ') {
                              l7 = ++i5;
                           }

                           if (i5 > l5) {
                              ax.spr_u2157__u2591_/* $VF was: spr⅗░ */(sprpgz.spr_u250E__u2591_/* $VF was: spr┎░ */(sprlqz.spr_u2026_.substring(l5, l5 + (i5 - l5))));
                           }
                        }
                     } else if ("ProcessContent".equals(sprlqz.spr_u2020_)) {
                        int l4 = 0;

                        while (l4 < sprlqz.spr_u2026_.length()) {
                           l7 = l4;

                           while (l7 < sprlqz.spr_u2026_.length() && sprlqz.spr_u2026_.charAt(l4) <= ' ') {
                              l7 = ++l4;
                           }

                           int k5 = l4;
                           l7 = l4;

                           while (l7 < sprlqz.spr_u2026_.length() && sprlqz.spr_u2026_.charAt(l4) > ' ' && sprlqz.spr_u2026_.charAt(l4) != ':') {
                              l7 = ++l4;
                           }

                           int j6 = l4++;
                           l7 = l4;

                           while (l7 < sprlqz.spr_u2026_.length() && sprlqz.spr_u2026_.charAt(l4) > ' ') {
                              l7 = ++l4;
                           }

                           if (l4 > j6 + 1 && j6 > k5) {
                              String s5 = sprlqz.spr_u2026_.substring(j6 + 1, j6 + 1 + (l4 - j6 - 1));
                              ax.spr_u2046__u2592_/* $VF was: spr⁆▒ */(
                                 sprpgz.spr_u250E__u2591_/* $VF was: spr┎░ */(sprlqz.spr_u2026_.substring(k5, k5 + (j6 - k5))), "*".equals(s5) ? null : s5
                              );
                           }
                        }
                     }
                  }
               }
            }

            if (i2 != 0) {
               sprpgz.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
            }
         }
      }

      return sprwuy;
   }
}
