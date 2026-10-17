package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.entity.CellRange;
import com.spire.presentation.charts.entity.ChartCategory;
import com.spire.presentation.charts.entity.ChartDataPoint;
import com.spire.presentation.charts.entity.ChartSeriesDataFormat;
import com.spire.presentation.collections.CellRanges;
import com.spire.presentation.collections.ChartCategoryCollection;
import com.spire.presentation.collections.ChartSeriesFormatCollection;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprwuba {
   public sprebca spr_u201C_;
   private ChartCategoryCollection spr_u2018_;
   public spryrba spr_u2020_;
   private int spr_u2026_;
   private ChartSeriesFormatCollection spr_u203C_;
   private int spr_u201D_ = 0;
   public boolean spr_u2031_;

   public boolean spr_u251B__u3027_/* $VF was: spr┛〧 */(sprjtba sprjtba) throws sprftaa {
      sprwvn sprwvn = null;
      if (sprjtba.spr_u201C_ != null && sprjtba.spr_u201C_.spr_u201D_ != null) {
         Iterator iterator = spr_u246B__u3027_/* $VF was: spr⑫〧 */(sprjtba.spr_u201C_.spr_u201D_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */()).iterator();

         while (iterator.hasNext()) {
            String s1 = (String)((Object[])iterator.next())[0];
            if (this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s1) == null) {
               return false;
            }
         }
      }

      String a;
      sprsdca sprsdca;
      if ((sprsdca = sprjtba.spr_u2556__u3020_/* $VF was: spr╖〠 */()) != null
         && this.spr_u2018_.size() == 0
         && !sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(a = sprsdca.spr_u222B__u3027_/* $VF was: spr∫〧 */())) {
         Iterator iterator2 = spr_u246B__u3027_/* $VF was: spr⑫〧 */(a).iterator();

         while (iterator2.hasNext()) {
            String s2 = (String)((Object[])iterator2.next())[0];
            if (this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s2) == null) {
               return false;
            }
         }
      }

      sprvoba sprvobax;
      if ((sprvobax = sprjtba.spr_u2551__u00AC_/* $VF was: spr║¬ */()) != null) {
         String s5 = null;

         try {
            s5 = sprvobax.spr_u222B__u3027_/* $VF was: spr∫〧 */();
         } catch (IllegalAccessException illegalaccessexception1) {
            illegalaccessexception1.printStackTrace();
         } catch (InvocationTargetException invocationtargetexception1) {
            invocationtargetexception1.printStackTrace();
         } catch (InstantiationException instantiationexception1) {
            instantiationexception1.printStackTrace();
         }

         if ("".equals(s5)) {
            return false;
         }

         Iterator iterator1 = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s5).iterator();

         while (iterator1.hasNext()) {
            String s3 = (String)((Object[])iterator1.next())[0];
            if (this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s3) == null) {
               return false;
            }
         }
      }

      sprvoba sprvobax__local79_15;
      if ((sprvobax__local79_15 = sprjtba.spr_u2507__u3027_/* $VF was: spr┇〧 */()) != null) {
         String s6 = null;

         try {
            s6 = sprvobax__local79_15.spr_u222B__u3027_/* $VF was: spr∫〧 */();
         } catch (IllegalAccessException illegalaccessexception) {
            illegalaccessexception.printStackTrace();
         } catch (InvocationTargetException invocationtargetexception) {
            invocationtargetexception.printStackTrace();
         } catch (InstantiationException instantiationexception) {
            instantiationexception.printStackTrace();
         }

         if ("".equals(s6)) {
            return false;
         }

         Iterator iterator3 = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s6).iterator();

         while (iterator3.hasNext()) {
            String s4 = (String)((Object[])iterator3.next())[0];
            if (this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s4) == null) {
               return false;
            }
         }
      }

      return true;
   }

   public static sprwvn spr_u25A9__u3020_/* $VF was: spr▩〠 */(String s, int i) {
      sprwvn sprwvn = new sprwvn();
      char[] achar = new char[2];
      boolean flag = true;
      achar[0] = 44;
      achar[1] = 59;
      String[] a;
      if ((a = sprraia.spr_u215C__u21C6__uFEFF__u2014_/* $VF was: spr⅜⇆﻿— */(s, achar, (short)1)).length != 0 && s.contains("!")) {
         int j = 1;
         String[] ax = a;
         int k = a.length;

         int l;
         for (int k3 = l = 0; k3 < k; k3 = ++l) {
            String axx;
            String s2 = axx = ax[l];
            if (s2.indexOf("(") == 0) {
               s2 = s2.substring(1, 1 + (s2.length() - 1));
            }

            if (s2.lastIndexOf(")") == s2.length() - 1) {
               s2 = s2.substring(0, 0 + (s2.length() - 1));
            }

            if (s2.indexOf("[") > -1 && s2.indexOf("]") > s2.indexOf("[")) {
               s2 = sprraia.spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(s2, s2.indexOf("["), s2.indexOf("]") - s2.indexOf("[") + 1);
            }

            char[] exclamationSep = new char[1];
            flag = true;
            exclamationSep[0] = '!';
            char[] achar1 = exclamationSep;
            String[] axxx;
            String axxxx;
            String s5 = axxxx = (axxx = sprraia.spr_u215C__u21C6__uFEFF__u2014_/* $VF was: spr⅜⇆﻿— */(s2, achar1, (short)1))[0];

            while (s5.startsWith(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("!"))) {
               s5 = axxxx = axxxx.substring(1);
            }

            String s6 = axxxx;

            while (s6.endsWith(sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("4"))) {
               s6 = axxxx = axxxx.substring(0, 0 + (axxxx.length() - 1));
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axxxx);
            char[] colonSep = new char[1];
            boolean flag1 = true;
            colonSep[0] = 58;
            char[] achar2 = colonSep;
            String[] axxxxx = sprraia.spr_u215C__u21C6__uFEFF__u2014_/* $VF was: spr⅜⇆﻿— */(axxx[1], achar2, (short)1);
            if (!spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("uT\u0013@").equals(axxx[1])) {
               if (axxxxx.length <= 1) {
                  int i3 = 0;
                  int j3 = 0;
                  int[] aint6 = new int[1];
                  flag = true;
                  aint6[0] = i3;
                  int[] aint4 = aint6;
                  int[] aint6b = new int[1];
                  flag = true;
                  aint6b[0] = j3;
                  int[] aint5 = aint6b;
                  spr_u2328__u3027_/* $VF was: spr⌨〧 */(axxx[1], aint4, aint5);
                  i3 = aint4[0];
                  j3 = aint5[0];
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, i3);
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, j3);
               } else {
                  int i1 = 0;
                  int j1 = 0;
                  int k1 = 0;
                  int l1 = 0;
                  int[] aint6 = new int[1];
                  flag = true;
                  aint6[0] = i1;
                  int[] aint = aint6;
                  int[] aint6b = new int[1];
                  flag = true;
                  aint6b[0] = j1;
                  int[] axxxxxx = aint6b;
                  spr_u2328__u3027_/* $VF was: spr⌨〧 */(axxxxx[0], aint, axxxxxx);
                  i1 = aint[0];
                  j1 = aint6b[0];
                  int[] aint7 = new int[1];
                  flag1 = true;
                  aint7[0] = k1;
                  int[] aint2 = aint7;
                  aint7 = new int[1];
                  flag1 = true;
                  aint7[0] = l1;
                  int[] axxxxxxx = aint7;
                  spr_u2328__u3027_/* $VF was: spr⌨〧 */(axxxxx[1], aint2, axxxxxxx);
                  k1 = aint2[0];
                  l1 = axxxxxxx[0];
                  int i2 = k1 - i1 + 1;
                  int axxxxxxxx;
                  j = axxxxxxxx = l1 - j1 + 1;
                  if (i > 1000 && axxxxxxxx > i) {
                     axxxxxxxx = i;
                  }

                  int axxxxxxxxx;
                  int axxxxxxxxxx;
                  for (int l3 = axxxxxxxxx = 0; l3 < axxxxxxxx; l3 = ++axxxxxxxxx) {
                     for (int i4 = axxxxxxxxxx = 0; i4 < i2; i4 = axxxxxxxxxx) {
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, i1 + axxxxxxxxxx);
                        axxxxxxxxxx++;
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, j1 + axxxxxxxxx);
                     }
                  }
               }
            }
         }

         sprwvn sprwvnx = new sprwvn();
         Object[] aobject = null;
         l = 0;

         for (Object object : sprwvn) {
            if (String.class == object.getClass()) {
               String s4 = (String)object;
               if (aobject == null || !s4.equals(aobject[0])) {
                  Object[] rangeEntry = new Object[4];
                  rangeEntry[0] = s4;
                  rangeEntry[1] = new sprwvn();
                  rangeEntry[2] = new sprwvn();
                  rangeEntry[3] = j;
                  aobject = rangeEntry;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, aobject);
               }
            } else {
               if (l % 2 != 0) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */((sprwvn)aobject[1], (Integer)object);
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */((sprwvn)aobject[2], (Integer)object);
               }

               l++;
            }
         }

         return sprwvnx;
      } else {
         return sprwvn;
      }
   }

   public CellRanges spr_u232D__u3020_/* $VF was: spr⌭〠 */(sprwvn sprwvn) {
      return this.spr_u250A__u3020_/* $VF was: spr┊〠 */(sprwvn, -1);
   }

   public CellRanges spr_u250A__u3020_/* $VF was: spr┊〠 */(sprwvn sprwvn, int i) {
      CellRanges cellranges = new CellRanges();
      Iterator iterator = sprwvn.iterator();

      while (iterator.hasNext()) {
         Object a;
         String s = (String)((Object[])(a = iterator.next()))[0];
         int ax;
         int k = ax = ((sprwvn)((Object[])a)[1]).size();
         if (i > 0 && k > 0) {
            ax = i;
         }

         if (this.spr_u2026_ > 0 && this.spr_u2026_ < ax) {
            ax = this.spr_u2026_;
         }

         int axx;
         for (int k1 = axx = 0; k1 < ax; k1 = ++axx) {
            int i1 = (Integer)((sprwvn)((Object[])a)[1]).get(axx);
            int j1 = (Integer)((sprwvn)((Object[])a)[2]).get(axx);
            sprolba axxx;
            sprolba sprolbax = axxx = this.spr_u2020_
               .spr_u250E__u3004_/* $VF was: spr┎〄 */()
               .spr_u251A_/* $VF was: spr┚ */(s)
               .spr_u257E__u2516_/* $VF was: spr╾┖ */()
               .spr_u21AE__u2013_/* $VF was: spr↮– */(i1, j1);
            sprolbax.spr_u25A5__u2109_/* $VF was: spr▥℉ */();
            if (sprolbax.spr_u253F__u2516_/* $VF was: spr┿┖ */()) {
               if (i > 0 && ax + 1 <= k) {
                  ax++;
               }
            } else {
               cellranges.add(new CellRange(axxx));
            }
         }
      }

      return cellranges;
   }

   public sprwuba(sprebca sprebca, spryrba spryrba) {
      this.spr_u2020_ = spryrba;
      this.spr_u201C_ = sprebca;
      this.spr_u2018_ = new ChartCategoryCollection(sprebca);
      this.spr_u203C_ = new ChartSeriesFormatCollection(sprebca);
   }

   public sprkrba spr_u2551__u3020_/* $VF was: spr║〠 */() {
      return new sprkrba(this.spr_u2020_);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static spryrba spr_u2446__u3027_/* $VF was: spr⑆〧 */(spreoba spreoba, spryrba spryrba, boolean i) throws Exception {
      spryrba spryrbax = spryrba;
      String[] s23 = new String[17];
      boolean flag3 = true;
      s23[0] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("R");
      s23[1] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("D");
      s23[2] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("P");
      s23[3] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("B");
      s23[4] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("V");
      s23[5] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("@");
      s23[6] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("T");
      s23[7] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("N");
      s23[8] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z");
      s23[9] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("L");
      s23[10] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("X");
      s23[11] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("J");
      s23[12] = "M";
      s23[13] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("]");
      s23[14] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("I");
      s23[15] = "P";
      s23[16] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("B");
      String[] astring = s23;

      int a;
      for (int l7 = a = 0; l7 < spreoba.spr_u201D_.size(); l7 = ++a) {
         sprjtba sprjtba = (sprjtba)spreoba.spr_u201D_.get(a);

         try {
            sprjtba sprjtbax = sprjtba;
            label377: {
               if (sprjtba.spr_u201C_ != null && sprjtba.spr_u201C_.spr_u201D_ != null) {
                  Iterator iterator = spr_u246B__u3027_/* $VF was: spr⑫〧 */(sprjtba.spr_u201C_.spr_u201D_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */()).iterator();

                  while (iterator.hasNext()) {
                     Object ax;
                     String s = (String)((Object[])(ax = iterator.next()))[0];
                     sprslba axx;
                     sprkpba axxx;
                     if ((axxx = (axx = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */()).spr_u251A_/* $VF was: spr┚ */(s)) == null) {
                        axxx = axx.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s);
                     }

                     int k = (Integer)((sprwvn)((Object[])ax)[1]).get(0);
                     int l = (Integer)((sprwvn)((Object[])ax)[2]).get(0);
                     sprolba sprolba = axxx.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(k, l);
                     if (sprjtba.spr_u201C_.spr_u201D_.spr_u203C_ != null && sprjtba.spr_u201C_.spr_u201D_.spr_u203C_.spr_u2031_.size() > 0) {
                        String s14 = ((sprbuba)sprjtba.spr_u201C_.spr_u201D_.spr_u203C_.spr_u2031_.get(0)).spr_u201D_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                        sprjtbax = sprjtba;
                        sprolba.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s14);
                        break label377;
                     }

                     if (sprjtba.spr_u201C_.spr_u203C_ != null) {
                        sprjtbax = sprjtba;
                        String s1 = sprjtba.spr_u201C_.spr_u203C_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                        sprolba.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s1);
                        break label377;
                     }
                  }
               }

               sprjtbax = sprjtba;
            }

            sprjtba sprjtbaxxx = sprjtba;
            label362: {
               sprsdca sprsdca;
               if ((sprsdca = sprjtbax.spr_u2556__u3020_/* $VF was: spr╖〠 */()) != null) {
                  String s4 = sprsdca.spr_u222B__u3027_/* $VF was: spr∫〧 */();
                  if ("".equals(s4)) {
                     sprjtbaxxx = sprjtba;
                     spr_u2509__u3027_/* $VF was: spr┉〧 */(spryrbax, sprsdca.spr_u2031_, sprsdca.spr_u2020_, 0);
                     break label362;
                  }

                  sprwvn ax;
                  if ((ax = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s4)).size() == 1) {
                     Object object1;
                     String s7 = (String)((Object[])(object1 = ax.get(0)))[0];
                     sprslba sprslbaxxxx;
                     sprkpba sprkpbaxxxx;
                     if ((sprkpbaxxxx = (sprslbaxxxx = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */()).spr_u251A_/* $VF was: spr┚ */(s7)) == null) {
                        sprkpbaxxxx = sprslbaxxxx.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s7);
                     }

                     int l2 = ((sprwvn)((Object[])object1)[1]).size();
                     int i3 = 1;
                     if (sprsdca.spr_u201D_ != null && sprsdca.spr_u201D_.spr_u2026_ != null) {
                        i3 = sprsdca.spr_u201D_.spr_u2026_.spr_u2031_.size();
                     }

                     int j3 = l2 / i3;

                     int axx;
                     for (int i8 = axx = 0; i8 < l2; i8 = ++axx) {
                        int j1 = (Integer)((sprwvn)((Object[])object1)[1]).get(axx);
                        int k1 = (Integer)((sprwvn)((Object[])object1)[2]).get(axx);
                        sprolba sprolba = sprkpbaxxxx.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(j1, k1);
                        sprsdca sprsdcax;
                        if (sprsdca.spr_u2018_ != null) {
                           if (axx >= sprsdca.spr_u2018_.spr_u203C_.spr_u2031_.size()) {
                              break;
                           }

                           String s17 = ((sprbuba)sprsdca.spr_u2018_.spr_u203C_.spr_u2031_.get(axx)).spr_u201D_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                           sprsdcax = sprsdca;
                           sprolba.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s17);
                        } else {
                           label410: {
                              label344:
                              if (sprsdca.spr_u203C_ != null && axx + 1 <= sprsdca.spr_u203C_.spr_u2031_.spr_u2026_.size()) {
                                 String s2 = ((sprvsba)sprsdca.spr_u203C_.spr_u2031_.spr_u2026_.get(axx)).spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();

                                 try {
                                    sprolba.spr_u2586__u2109_/* $VF was: spr▆℉ */(sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s2, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
                                 } catch (Exception exception4) {
                                    spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception4);
                                    sprolba.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s2);
                                    break label344;
                                 }

                                 sprsdcax = sprsdca;
                                 break label410;
                              }

                              sprsdcax = sprsdca;
                           }
                        }

                        if (sprsdcax.spr_u201D_ != null) {
                           int j6 = axx % i3;

                           for (Object columnEntry : ((sprtbca)sprsdca.spr_u201D_.spr_u2026_.spr_u2031_.get(j6)).spr_u201D_) {
                              sprbuba sprbuba = (sprbuba)columnEntry;
                              int l1 = axx / i3;
                              if (sprbuba.spr_u2031_ == l1) {
                                 String s3 = sprbuba.spr_u201D_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                                 sprolba.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s3);
                                 break;
                              }
                           }
                        }
                     }
                  } else {
                     String s5 = sprsdca.spr_u222B__u3027_/* $VF was: spr∫〧 */();
                     sprkpba sprkpbaxxxxxx = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s5);
                     int j2;
                     if (sprsdca.spr_u2018_ != null) {
                        for (int j8 = j2 = 0; j8 < sprsdca.spr_u2018_.spr_u203C_.spr_u2031_.size(); j8 = j2) {
                           sprolba sprolba = sprkpbaxxxxxx.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(0, j2 + 1);
                           String s12 = ((sprbuba)sprsdca.spr_u2018_.spr_u203C_.spr_u2031_.get(j2)).spr_u201D_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                           j2++;
                           sprolba.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s12);
                        }
                     }
                  }
               }

               sprjtbaxxx = sprjtba;
            }

            label321: {
               sprvoba sprvobax;
               if ((sprvobax = sprjtbaxxx.spr_u2551__u00AC_/* $VF was: spr║¬ */()) != null) {
                  String s6 = sprvobax.spr_u222B__u3027_/* $VF was: spr∫〧 */();
                  if ("".equals(s6)) {
                     sprjtba = sprjtba;
                     spr_u2509__u3027_/* $VF was: spr┉〧 */(spryrbax, sprvobax.spr_u00AE_, sprvobax.spr_u203C_, 1);
                     break label321;
                  }

                  Iterator iterator1 = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s6).iterator();

                  while (iterator1.hasNext()) {
                     Object object2;
                     String s10 = (String)((Object[])(object2 = iterator1.next()))[0];
                     sprslba sprslbaxx;
                     sprkpba sprkpbax;
                     if ((sprkpbax = (sprslbaxx = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */()).spr_u251A_/* $VF was: spr┚ */(s10)) == null) {
                        sprkpbax = sprslbaxx.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s10);
                     }

                     int k3 = ((sprwvn)((Object[])object2)[1]).size();

                     int l3;
                     for (int k8 = l3 = 0; k8 < k3; k8 = ++l3) {
                        int i4 = (Integer)((sprwvn)((Object[])object2)[1]).get(l3);
                        int k4 = (Integer)((sprwvn)((Object[])object2)[2]).get(l3);
                        sprolba sprolba = sprkpbax.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(i4, k4);
                        Iterator iterator5 = sprvobax.spr_u00B6_.spr_u2031_.spr_u2026_.iterator();

                        while (iterator5.hasNext()) {
                           sprvsba ax;
                           if ((ax = (sprvsba)iterator5.next()).spr_u2031_ == l3) {
                              String s18 = "";
                              sprolba sprolbax;
                              if (ax.spr_u2026_ != null) {
                                 s18 = ax.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                                 sprolbax = sprolba;
                              } else {
                                 if (!"".equals(ax.spr_u203C_)) {
                                    s18 = ax.spr_u203C_;
                                 }

                                 sprolbax = sprolba;
                              }

                              sprolbax.spr_u2586__u2109_/* $VF was: spr▆℉ */(sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s18, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
                              if (sprvobax.spr_u00B6_.spr_u2031_.spr_u203C_ != null) {
                              }
                              break;
                           }
                        }
                     }
                  }
               }

               sprjtba = sprjtba;
            }

            sprvoba sprvobaxxx;
            if ((sprvobaxxx = sprjtba.spr_u2519__u3020_/* $VF was: spr┙〠 */()) != null) {
               String s8 = sprvobaxxx.spr_u222B__u3027_/* $VF was: spr∫〧 */();
               if ("".equals(s8)) {
                  throw new sprftaa(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\"t?h1&5g8&8i\"&4cvc;v\"\u007f"));
               }

               String parseText = s8;
               sprwvn sprwvnxxx;
               label296: {
                  sprwvn sprwvn;
                  label295: {
                     label398: {
                        label293: {
                           label418: {
                              int i2 = 0;
                              if (sprvobaxxx.spr_u00B6_ != null && sprvobaxxx.spr_u00B6_.spr_u2031_ != null) {
                                 parseText = s8;
                                 i2 = sprvobaxxx.spr_u00B6_.spr_u2031_.spr_u2026_.size();
                              } else {
                                 if (sprvobaxxx.spr_u2019_ != null && sprvobaxxx.spr_u2019_.spr_u203C_ != null) {
                                    i2 = sprvobaxxx.spr_u2019_.spr_u203C_.spr_u2031_.size();
                                 }

                                 try {
                                    parseText = s8;
                                 } catch (Exception exception3) {
                                    parseText = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */(">@qv|g(487b#d7+)=h)n=h(n");
                                    Object[] aobject3 = new Object[2];
                                    boolean flag4 = true;
                                    aobject3[0] = astring[2 * a];
                                    aobject3[1] = i2 + 1;
                                    s8 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(parseText, aobject3);
                                    if (sprvobaxxx.spr_u00B6_ == null) {
                                       break label293;
                                    }
                                    break label418;
                                 }
                              }

                              try {
                                 sprwvn = spr_u25A9__u3020_/* $VF was: spr▩〠 */(parseText, i2);
                                 break label295;
                              } catch (Exception exception2) {
                                 parseText = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */(">@qv|g(487b#d7+)=h)n=h(n");
                                 Object[] aobject = new Object[2];
                                 boolean flag = true;
                                 aobject[0] = astring[2 * a];
                                 aobject[1] = i2 + 1;
                                 s8 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(parseText, aobject);
                                 if (sprvobaxxx.spr_u00B6_ == null) {
                                    break label293;
                                 }
                              }
                           }

                           if (sprvobaxxx.spr_u00B6_.spr_u2026_ != null) {
                              parseText = s8;
                              sprvobaxxx.spr_u00B6_.spr_u2026_.spr_u2517__u253B_/* $VF was: spr┗┻ */(s8);
                              break label398;
                           }
                        }

                        if (sprvobaxxx.spr_u2019_ != null && sprvobaxxx.spr_u2019_.spr_u2026_ != null) {
                           sprvobaxxx.spr_u2019_.spr_u2026_.spr_u2517__u253B_/* $VF was: spr┗┻ */(s8);
                        }

                        parseText = s8;
                     }

                     sprwvnxxx = spr_u246B__u3027_/* $VF was: spr⑫〧 */(parseText);
                     break label296;
                  }

                  sprwvnxxx = sprwvn;
               }

               Iterator iterator2 = sprwvnxxx.iterator();

               while (iterator2.hasNext()) {
                  Object object3;
                  String s13 = (String)((Object[])(object3 = iterator2.next()))[0];
                  sprslba sprslba;
                  sprkpba sprkpbaxxxxx;
                  if ((sprkpbaxxxxx = (sprslba = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */()).spr_u251A_/* $VF was: spr┚ */(s13)) == null) {
                     sprkpbaxxxxx = sprslba.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s13);
                  }

                  int j4 = ((sprwvn)((Object[])object3)[1]).size();

                  int l4;
                  for (int l8 = l4 = 0; l8 < j4; l8 = ++l4) {
                     int k5 = (Integer)((sprwvn)((Object[])object3)[1]).get(l4);
                     int k6 = (Integer)((sprwvn)((Object[])object3)[2]).get(l4);
                     sprolba sprolba = sprkpbaxxxxx.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(k5, k6);
                     if (sprvobaxxx.spr_u00B6_ != null && sprvobaxxx.spr_u00B6_.spr_u2031_.spr_u2026_.size() > l4) {
                        String s20 = ((sprvsba)sprvobaxxx.spr_u00B6_.spr_u2031_.spr_u2026_.get(l4)).spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                        sprolba.spr_u2586__u2109_/* $VF was: spr▆℉ */(sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s20, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
                     } else if (sprvobaxxx.spr_u2019_ != null && sprvobaxxx.spr_u2019_.spr_u203C_.spr_u2031_.size() > l4) {
                        String s19 = ((sprbuba)sprvobaxxx.spr_u2019_.spr_u203C_.spr_u2031_.get(l4)).spr_u201D_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                        sprolba.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s19);
                     }
                  }
               }
            }

            sprvoba sprvobax;
            if ((sprvobax = sprjtba.spr_u2507__u3027_/* $VF was: spr┇〧 */()) != null) {
               String s9 = sprvobax.spr_u222B__u3027_/* $VF was: spr∫〧 */();
               if ("".equals(s9)) {
                  throw new sprftaa(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\"t?h1&5g8&8i\"&4cvc;v\"\u007f"));
               }

               String parseText2 = s9;
               sprwvn sprwvnx;
               label253: {
                  sprwvn sprwvn;
                  label252: {
                     label403: {
                        label250: {
                           label419: {
                              int k2 = 0;
                              if (sprvobax.spr_u00B6_ != null && sprvobax.spr_u00B6_.spr_u2031_ != null) {
                                 parseText2 = s9;
                                 k2 = sprvobax.spr_u00B6_.spr_u2031_.spr_u2026_.size();
                              } else {
                                 if (sprvobax.spr_u2019_ != null && sprvobax.spr_u2019_.spr_u203C_ != null) {
                                    k2 = sprvobax.spr_u2019_.spr_u203C_.spr_u2031_.size();
                                 }

                                 try {
                                    parseText2 = s9;
                                 } catch (Exception exception1) {
                                    parseText2 = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */(">@qv|g(487b#d7+)=h)n=h(n");
                                    Object[] aobject1 = new Object[2];
                                    boolean flag1 = true;
                                    aobject1[0] = astring[2 * a + 1];
                                    aobject1[1] = k2 + 1;
                                    s9 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(parseText2, aobject1);
                                    if (sprvobax.spr_u00B6_ == null) {
                                       break label250;
                                    }
                                    break label419;
                                 }
                              }

                              try {
                                 sprwvn = spr_u25A9__u3020_/* $VF was: spr▩〠 */(parseText2, k2);
                                 break label252;
                              } catch (Exception exception) {
                                 parseText2 = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */(">@qv|g(487b#d7+)=h)n=h(n");
                                 Object[] aobject2 = new Object[2];
                                 boolean flag2 = true;
                                 aobject2[0] = astring[2 * a + 1];
                                 aobject2[1] = k2 + 1;
                                 s9 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(parseText2, aobject2);
                                 if (sprvobax.spr_u00B6_ == null) {
                                    break label250;
                                 }
                              }
                           }

                           if (sprvobax.spr_u00B6_.spr_u2026_ != null) {
                              parseText2 = s9;
                              sprvobax.spr_u00B6_.spr_u2026_.spr_u2517__u253B_/* $VF was: spr┗┻ */(s9);
                              break label403;
                           }
                        }

                        if (sprvobax.spr_u2019_ != null && sprvobax.spr_u2019_.spr_u2026_ != null) {
                           sprvobax.spr_u2019_.spr_u2026_.spr_u2517__u253B_/* $VF was: spr┗┻ */(s9);
                        }

                        parseText2 = s9;
                     }

                     sprwvnx = spr_u246B__u3027_/* $VF was: spr⑫〧 */(parseText2);
                     break label253;
                  }

                  sprwvnx = sprwvn;
               }

               Iterator iterator3 = sprwvnx.iterator();

               while (iterator3.hasNext()) {
                  Object object4;
                  String s15 = (String)((Object[])(object4 = iterator3.next()))[0];
                  sprslba sprslbaxxx;
                  sprkpba sprkpba;
                  if ((sprkpba = (sprslbaxxx = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */()).spr_u251A_/* $VF was: spr┚ */(s15)) == null) {
                     sprkpba = sprslbaxxx.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s15);
                  }

                  int i5 = ((sprwvn)((Object[])object4)[1]).size();

                  int l5;
                  for (int i9 = l5 = 0; i9 < i5; i9 = ++l5) {
                     int l6 = (Integer)((sprwvn)((Object[])object4)[1]).get(l5);
                     int j7 = (Integer)((sprwvn)((Object[])object4)[2]).get(l5);
                     sprolba sprolba = sprkpba.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(l6, j7);
                     if (sprvobax.spr_u00B6_ != null && sprvobax.spr_u00B6_.spr_u2031_.spr_u2026_.size() > l5) {
                        String s21 = ((sprvsba)sprvobax.spr_u00B6_.spr_u2031_.spr_u2026_.get(l5)).spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                        sprolba.spr_u2586__u2109_/* $VF was: spr▆℉ */(sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s21, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
                     }
                  }
               }
            }

            sprvoba sprvobaxx;
            if ((sprvobaxx = sprjtba.spr_u2528__u3027_/* $VF was: spr┨〧 */()) != null) {
               String s11 = sprvobaxx.spr_u222B__u3027_/* $VF was: spr∫〧 */();
               if ("".equals(s11)) {
                  throw new sprftaa(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\"t?h1&5g8&8i\"&4cvc;v\"\u007f"));
               }

               Iterator iterator4 = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s11).iterator();

               while (iterator4.hasNext()) {
                  Object object5;
                  String s16 = (String)((Object[])(object5 = iterator4.next()))[0];
                  sprslba sprslbaxxxxx;
                  sprkpba sprkpbaxx;
                  if ((sprkpbaxx = (sprslbaxxxxx = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */()).spr_u251A_/* $VF was: spr┚ */(s16)) == null) {
                     sprkpbaxx = sprslbaxxxxx.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s16);
                  }

                  int j5 = ((sprwvn)((Object[])object5)[1]).size();

                  int i6;
                  for (int j9 = i6 = 0; j9 < j5; j9 = ++i6) {
                     int i7 = (Integer)((sprwvn)((Object[])object5)[1]).get(i6);
                     int k7 = (Integer)((sprwvn)((Object[])object5)[2]).get(i6);
                     sprolba sprolba = sprkpbaxx.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(i7, k7);
                     if (sprvobaxx.spr_u00B6_.spr_u2031_.spr_u2026_.size() > i6) {
                        String s22 = ((sprvsba)sprvobaxx.spr_u00B6_.spr_u2031_.spr_u2026_.get(i6)).spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                        sprolba.spr_u2586__u2109_/* $VF was: spr▆℉ */(sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s22, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
                     }
                  }
               }
            }
         } catch (Exception exception5) {
            a--;
            spreoba.spr_u201D_.remove(sprjtba);
         }
      }

      spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2534_/* $VF was: spr┴ */(0).spr_u2122__u3020_/* $VF was: spr™〠 */(false);
      return spryrbax;
   }

   public void spr_u222D__u3027_/* $VF was: spr∭〧 */(sprjtba sprjtba, ChartType charttype) throws Exception {
      ChartSeriesDataFormat chartseriesdataformat = new ChartSeriesDataFormat(this.spr_u201C_, sprjtba, charttype);
      sprwvn sprwvn;
      sprjtba sprjtbax;
      if (sprjtba.spr_u201C_ != null && sprjtba.spr_u201C_.spr_u201D_ != null) {
         sprjtbax = sprjtba;
         sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(sprjtba.spr_u201C_.spr_u201D_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      } else if (sprjtba.spr_u2551__u00AC_/* $VF was: spr║¬ */() != null) {
         sprjtbax = sprjtba;
         sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(sprjtba.spr_u2551__u00AC_/* $VF was: spr║¬ */().spr_u222B__u3027_/* $VF was: spr∫〧 */());
      } else {
         sprwvn = new sprwvn();
         sprjtbax = sprjtba;
      }

      if (sprjtbax.spr_u201C_ == null && sprjtba instanceof spryoba) {
         chartseriesdataformat.spr_u232D_ = false;
      }

      label424: {
         if (sprwvn.size() == 0) {
            if (sprjtba.spr_u201C_ != null
               && sprjtba.spr_u201C_.spr_u201D_ != null
               && sprjtba.spr_u201C_.spr_u201D_.spr_u2026_ != null
               && sprjtba.spr_u201C_.spr_u201D_.spr_u203C_.spr_u203C_ != null
               && sprjtba.spr_u201C_.spr_u201D_.spr_u203C_.spr_u203C_.spr_u2031_ > 0) {
               String s = sprjtba.spr_u201C_.spr_u201D_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
               sprkpba a;
               if ((a = this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s)) == null) {
                  a = this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s);
               }

               CellRanges cellranges = new CellRanges();
               sprolba ax;
               (ax = a.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(sprjtba.spr_u2018_.spr_u201D_ + 1, 0))
                  .spr_u25CD__u2506_/* $VF was: spr◍┆ */(((sprbuba)sprjtba.spr_u201C_.spr_u201D_.spr_u203C_.spr_u2031_.get(0)).spr_u201D_.spr_u201D__u253B_/* $VF was: spr”┻ */());
               sprjtbax = sprjtba;
               cellranges.add(new CellRange(ax));
               chartseriesdataformat.spr_u222D_ = cellranges;
               break label424;
            }
         } else {
            chartseriesdataformat.spr_u222D_ = this.spr_u232D__u3020_/* $VF was: spr⌭〠 */(sprwvn);
         }

         sprjtbax = sprjtba;
      }

      label415: {
         sprsdca sprsdca;
         if ((sprsdca = sprjtbax.spr_u2556__u3020_/* $VF was: spr╖〠 */()) != null && sprsdca.spr_u2031_ == null && this.spr_u2018_.size() == 0) {
            String s1 = sprsdca.spr_u222B__u3027_/* $VF was: spr∫〧 */();
            this.spr_u2018_.spr_u2538__u3020_/* $VF was: spr┸〠 */(sprsdca.spr_u2517__u3020_/* $VF was: spr┗〠 */());
            if ("".equals(s1)) {
               sprjtbax = sprjtba;
               this.spr_u2021__u3027_/* $VF was: spr‡〧 */(sprsdca);
               break label415;
            }

            if (sprsdca.spr_u203C_ != null && sprsdca.spr_u203C_.spr_u2031_ != null && sprsdca.spr_u203C_.spr_u2031_.spr_u203C_ != null) {
               this.spr_u2018_.spr_u203C_ = sprsdca.spr_u203C_.spr_u2031_.spr_u203C_.spr_u201D__u253B_/* $VF was: spr”┻ */();
            }

            if ((sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s1)).size() == 0) {
               int i2 = 0;
               String s3 = "";
               sprwuba sprwuba;
               if (sprsdca.spr_u203C_ != null && sprsdca.spr_u203C_.spr_u2026_ != null && sprsdca.spr_u203C_.spr_u2031_.spr_u201D_ != null && sprsdca.spr_u203C_.spr_u2031_.spr_u201D_.spr_u2031_ > 0) {
                  s3 = sprsdca.spr_u203C_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                  i2 = sprsdca.spr_u203C_.spr_u2031_.spr_u201D_.spr_u2031_;
                  sprwuba = this;
               } else {
                  if (sprsdca.spr_u2018_ != null && sprsdca.spr_u2018_.spr_u2026_ != null && sprsdca.spr_u2018_.spr_u203C_.spr_u203C_ != null && sprsdca.spr_u2018_.spr_u203C_.spr_u203C_.spr_u2031_ > 0) {
                     s3 = sprsdca.spr_u2018_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                     i2 = sprsdca.spr_u2018_.spr_u203C_.spr_u203C_.spr_u2031_;
                  }

                  sprwuba = this;
               }

               sprkpba a;
               if ((a = sprwuba.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s3)) == null) {
                  a = this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s3);
               }

               int ax;
               for (int i5 = ax = 0; i5 < i2; i5 = ax) {
                  sprolba sprolba = a.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(0, ax + 1);
                  ChartCategory axx = new ChartCategory(this.spr_u201C_);
                  axx.spr_u2020__u3027_/* $VF was: spr†〧 */(sprolba);
                  axx.spr_u2546__u2510_/* $VF was: spr╆┐ */(1);
                  ax++;
                  this.spr_u2018_.spr_u252C__u3020_/* $VF was: spr┬〠 */(axx);
               }
            }

            Iterator iterator1 = sprwvn.iterator();

            while (iterator1.hasNext()) {
               Object object;
               String s4 = (String)((Object[])(object = iterator1.next()))[0];
               int l2 = ((sprwvn)((Object[])object)[1]).size();
               int i3 = (Integer)((Object[])object)[3];
               int k3 = l2 / i3;

               int a;
               for (int j5 = a = 0; j5 < l2; j5 = ++a) {
                  int k = (Integer)((sprwvn)((Object[])object)[1]).get(a);
                  int l = (Integer)((sprwvn)((Object[])object)[2]).get(a);
                  sprkpba sprkpbaxxx = this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s4);
                  sprolba ax = sprkpbaxxx.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(k, l);
                  Iterator iterator = sprkpbaxxx.spr_u2026_.iterator();

                  while (iterator.hasNext()) {
                     sprrfba axx;
                     if ((axx = (sprrfba)iterator.next()).spr_u2526__u257D_/* $VF was: spr┦╽ */()
                        && !ax.spr_u253F__u2516_/* $VF was: spr┿┖ */()
                        && l + 1 >= axx.spr_u252E__u253D_/* $VF was: spr┮┽ */()
                        && l + 1 <= axx.spr_u25D0__u253E_/* $VF was: spr◐┾ */()) {
                        ax.spr_u222E__u2516_/* $VF was: spr∮┖ */(true);
                     }
                  }

                  if (!ax.spr_u253F__u2516_/* $VF was: spr┿┖ */()) {
                     ChartCategory chartcategory1 = new ChartCategory(this.spr_u201C_);
                     chartcategory1.spr_u2020__u3027_/* $VF was: spr†〧 */(ax);
                     chartcategory1.spr_u2546__u2510_/* $VF was: spr╆┐ */(a / k3);
                     this.spr_u2018_.spr_u252C__u3020_/* $VF was: spr┬〠 */(chartcategory1);
                  }
               }
            }
         }

         sprjtbax = sprjtba;
      }

      sprvoba sprvobaxxxxx;
      if ((sprvobaxxxxx = sprjtbax.spr_u2551__u00AC_/* $VF was: spr║¬ */()) != null) {
         String s2 = sprvobaxxxxx.spr_u222B__u3027_/* $VF was: spr∫〧 */();
         sprvoba sprvobax;
         if ("".equals(s2)) {
            sprvobax = sprvobaxxxxx;
            this.spr_u2507__u3020_/* $VF was: spr┇〠 */(chartseriesdataformat, sprvobaxxxxx);
         } else {
            label455: {
               if ((sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s2)).size() == 0) {
                  if (sprvobaxxxxx.spr_u00B6_ != null
                     && sprvobaxxxxx.spr_u00B6_.spr_u2026_ != null
                     && sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u201D_ != null
                     && sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u201D_.spr_u2031_ > 0) {
                     CellRanges cellranges1 = new CellRanges();
                     String s5 = sprvobaxxxxx.spr_u00B6_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                     sprkpba sprkpbax;
                     if ((sprkpbax = this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s5)) == null) {
                        sprkpbax = this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s5);
                     }

                     int j3 = sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u201D_.spr_u2031_;

                     int l3;
                     for (int k5 = l3 = 0; k5 < j3; k5 = l3) {
                        sprolba sprolbax;
                        (sprolbax = sprkpbax.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(l3 + 1, 0))
                           .spr_u25CD__u2506_/* $VF was: spr◍┆ */(((sprvsba)sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u2026_.get(0)).spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */());
                        l3++;
                        cellranges1.add(new CellRange(sprolbax));
                     }

                     chartseriesdataformat.spr_u2031_ = cellranges1;
                     sprvobax = sprvobaxxxxx;
                     break label455;
                  }
               } else {
                  if (this.spr_u2031_) {
                     if (sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u201D_ != null && sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u201D_.spr_u2031_ > 0) {
                        sprvobax = sprvobaxxxxx;
                        chartseriesdataformat.spr_u2031_ = this.spr_u250A__u3020_/* $VF was: spr┊〠 */(sprwvn, sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u201D_.spr_u2031_);
                        break label455;
                     }

                     chartseriesdataformat.spr_u2031_ = this.spr_u250A__u3020_/* $VF was: spr┊〠 */(sprwvn, sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u2026_.size());
                     sprvobax = sprvobaxxxxx;
                     break label455;
                  }

                  if (sprvobaxxxxx != null
                     && sprvobaxxxxx.spr_u00B6_ != null
                     && sprvobaxxxxx.spr_u00B6_.spr_u2026_ != null
                     && sprvobaxxxxx.spr_u00B6_.spr_u2031_ != null
                     && sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u201D_ != null
                     && sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u201D_.spr_u2031_ > 0) {
                     sprvobax = sprvobaxxxxx;
                     chartseriesdataformat.spr_u2031_ = this.spr_u250A__u3020_/* $VF was: spr┊〠 */(sprwvn, sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u201D_.spr_u2031_);
                     break label455;
                  }

                  chartseriesdataformat.spr_u2031_ = this.spr_u232D__u3020_/* $VF was: spr⌭〠 */(sprwvn);
               }

               sprvobax = sprvobaxxxxx;
            }
         }

         if (sprvobax.spr_u00B6_ != null && sprvobaxxxxx.spr_u00B6_.spr_u2031_ != null && sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u203C_ != null) {
            chartseriesdataformat.spr_u222E_ = sprvobaxxxxx.spr_u00B6_.spr_u2031_.spr_u203C_.spr_u201D__u253B_/* $VF was: spr”┻ */();
         }

         chartseriesdataformat.spr_u2031_.spr_u2031_ = this.spr_u201C_;
      }

      if (charttype == ChartType.BUBBLE
         || charttype == ChartType.BUBBLE_3_D
         || charttype == ChartType.SCATTER_MARKERS
         || charttype == ChartType.SCATTER_SMOOTH_LINES_AND_MARKERS
         || charttype == ChartType.SCATTER_SMOOTH_LINES
         || charttype == ChartType.SCATTER_STRAIGHT_LINES
         || charttype == ChartType.SCATTER_STRAIGHT_LINES_AND_MARKERS) {
         sprvoba sprvobax = null;
         sprvoba sprvobax__local1002_18 = null;
         sprvoba sprvobaxx = null;
         sprvoba sprvobaxxx;
         if (charttype != ChartType.BUBBLE_3_D && charttype != ChartType.BUBBLE) {
            sprvobax__local1002_18 = ((sprpuba)sprjtba).spr_u2018_;
            sprvobax__local1002_18 = ((sprpuba)sprjtba).spr_u203C_;
            sprvobaxxx = sprvobax__local1002_18;
         } else {
            sprvobax__local1002_18 = ((sprepba)sprjtba).spr_u2018_;
            sprvobax__local1002_18 = ((sprepba)sprjtba).spr_u201D_;
            sprvobaxx = ((sprepba)sprjtba).spr_u2031_;
            sprvobaxxx = sprvobax__local1002_18;
         }

         if (sprvobaxxx != null) {
            String s7 = sprvobax__local1002_18.spr_u222B__u3027_/* $VF was: spr∫〧 */();
            if ("".equals(s7)) {
               throw new sprftaa(sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("@map}~3zrw3w|m3{v9vtcmj"));
            }

            sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s7);
            Iterator iterator2 = ((sprkyq)this.spr_u201C_.spr_uFEFF__u2014_).spr_u2022_.iterator();

            while (iterator2.hasNext()) {
               Object object1;
               if ((object1 = iterator2.next()) instanceof sprnyja && ((sprnyja)object1).getValue() instanceof spredz) {
                  object1 = ((sprnyja)object1).getValue();
               }

               spredz spredz;
               if (object1 instanceof spredz
                  && (
                     (spredz = (spredz)object1).spr_u2503__u2590_/* $VF was: spr┃▐ */().equals("oleObject")
                        || spredz.spr_u2503__u2590_/* $VF was: spr┃▐ */().equals(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("v7e=g1c"))
                           && spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().equals(sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("WFU_"))
                  )
                  && sprvobax__local1002_18.spr_u00B6_ != null
                  && sprvobax__local1002_18.spr_u00B6_.spr_u2031_ != null
                  && sprvobax__local1002_18.spr_u00B6_.spr_u2031_.spr_u2026_ != null) {
                  this.spr_u2026_ = sprvobax__local1002_18.spr_u00B6_.spr_u2031_.spr_u2026_.size();
               }
            }

            chartseriesdataformat.spr_u21A1_ = this.spr_u232D__u3020_/* $VF was: spr⌭〠 */(sprwvn);
            chartseriesdataformat.spr_u21A1_.spr_u2031_ = this.spr_u201C_;
         }

         if (sprvobax__local1002_18 != null) {
            String s8 = sprvobax__local1002_18.spr_u222B__u3027_/* $VF was: spr∫〧 */();
            if ("".equals(s8)) {
               throw new sprftaa(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\"t?h1&5g8&8i\"&4cvc;v\"\u007f"));
            }

            sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s8);
            Iterator iterator3 = ((sprkyq)this.spr_u201C_.spr_uFEFF__u2014_).spr_u2022_.iterator();

            while (iterator3.hasNext()) {
               Object object2;
               if ((object2 = iterator3.next()) instanceof spredz) {
                  spredz spredz = (spredz)object2;
                  if ((
                        "oleObject".equals(spredz.spr_u2503__u2590_/* $VF was: spr┃▐ */())
                           || sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("cxprr~v").equals(spredz.spr_u2503__u2590_/* $VF was: spr┃▐ */())
                              && spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018S\u001aJ").equals(spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())
                     )
                     && sprvobax__local1002_18.spr_u00B6_ != null
                     && sprvobax__local1002_18.spr_u00B6_.spr_u2031_ != null
                     && sprvobax__local1002_18.spr_u00B6_.spr_u2031_.spr_u2026_ != null) {
                     this.spr_u2026_ = sprvobax__local1002_18.spr_u00B6_.spr_u2031_.spr_u2026_.size();
                  }
               }
            }

            chartseriesdataformat.spr_u00A7_ = this.spr_u232D__u3020_/* $VF was: spr⌭〠 */(sprwvn);
            chartseriesdataformat.spr_u00A7_.spr_u2031_ = this.spr_u201C_;
         }

         if (sprvobaxx != null) {
            String s9 = sprvobaxx.spr_u222B__u3027_/* $VF was: spr∫〧 */();
            if (!"".equals(s9)) {
               sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s9);
               chartseriesdataformat.spr_u2042_ = this.spr_u232D__u3020_/* $VF was: spr⌭〠 */(sprwvn);
            } else if (sprwvn.size() == 1) {
               String s10 = ((sprvsba)sprvobaxx.spr_u203C_.spr_u2031_.get(0)).spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
               Object object3;
               String s11 = (String)((Object[])(object3 = sprwvn.get(0)))[0];
               if (((sprwvn)((Object[])object3)[1]).size() == 1) {
                  int i4 = (Integer)((sprwvn)((Object[])object3)[1]).get(0);
                  int i1 = (Integer)((sprwvn)((Object[])object3)[2]).get(0);
                  sprkpba sprkpba = this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s11);
                  int j1 = 0;

                  sprolba sprolbaxxxx;
                  while ((sprolbaxxxx = sprkpba.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(i4, i1 + ++j1)).spr_u2540_/* $VF was: spr╀ */() != null) {
                  }

                  sprolbaxxxx.spr_u224C__u252C_/* $VF was: spr≌┬ */(Integer.parseInt(s10));
                  ((sprwvn)((Object[])object3)[2]).set(0, i1 + j1);
                  chartseriesdataformat.spr_u2042_ = this.spr_u232D__u3020_/* $VF was: spr⌭〠 */(sprwvn);
               }
            }

            chartseriesdataformat.spr_u2042_.spr_u2031_ = this.spr_u201C_;
         }
      }

      if (charttype == ChartType.LINE_MARKERS
         || charttype == ChartType.LINE_MARKERS_100_PERCENT_STACKED
         || charttype == ChartType.RADAR_MARKERS
         || charttype == ChartType.SCATTER_MARKERS
         || charttype == ChartType.SCATTER_SMOOTH_LINES_AND_MARKERS
         || charttype == ChartType.SCATTER_STRAIGHT_LINES_AND_MARKERS
         || charttype == ChartType.LINE_MARKERS_STACKED) {
         sprjtba sprjtbaxx = sprjtba;
         sprdvba sprdvba;
         if ((sprdvba = sprjtba.spr_u253A__u3020_/* $VF was: spr┺〠 */()) != null) {
            chartseriesdataformat.spr_uFE3C_ = sprdvba.spr_u2031_;
         }

         sprqpba sprqpba;
         if ((sprqpba = sprjtbaxx.spr_u232D__u3027_/* $VF was: spr⌭〧 */()) != null) {
            chartseriesdataformat.spr_u2510_ = sprqpba.spr_u201D_;
         }
      }

      if (spryoba.class == sprjtba.getClass()) {
         spryoba spryoba;
         if ((spryoba = (spryoba)sprjtba).spr_u203C_ != null) {
            chartseriesdataformat.spr_u2046_ = spryoba.spr_u203C_.spr_u2031_;
         }

         int j2;
         sprwvn dataPoints = ((sprjtba)spryoba).spr_u2031_;
         for (int l5 = j2 = 0; l5 < dataPoints.size(); l5 = ++j2) {
            if (dataPoints.get(j2) instanceof sprwfca && ((sprwfca)dataPoints.get(j2)).spr_u201C_ == null) {
               chartseriesdataformat.getDataPoints().get(j2).setDistance(chartseriesdataformat.getDistance());
            }
         }
      }

      if (sprjtba instanceof sprepba && ((sprepba)sprjtba).spr_u201D_ != null) {
         sprhfr sprhfr = sprjtba.spr_u201D_;
         int k2 = 0;

         for (sprhfr sprhfrx = sprhfr;
            sprhfrx.spr_u25CF__u253A_/* $VF was: spr●┺ */() != null && k2 < sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */();
            sprhfrx = sprhfr
         ) {
            if (sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("p#vag")
               .equals(sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(k2).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               String s6 = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */(">r\"vl)yu5n3k7uxk?e$i%i0rxe9kyi0`?e3)2t7q?h1)d6g4ye>g$r");
               sprhfr sprhfrxx;
               if ((
                     sprhfrxx = ((sprhfr)sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(k2))
                        .spr_u2120__u253A_/* $VF was: spr℠┺ */(sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("wxgx\u007fxq|\u007fjAx}~v"), s6)
                  )
                  != null) {
                  chartseriesdataformat.setDataLabelRanges(new CellRanges());
                  sprhfr sprhfrxxx;
                  if ((sprhfrxxx = sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("f", s6)) == null) {
                     break;
                  }

                  Iterator iterator4 = spr_u246B__u3027_/* $VF was: spr⑫〧 */(sprhfrxxx.spr_u201D__u253B_/* $VF was: spr”┻ */()).iterator();

                  while (iterator4.hasNext()) {
                     Object object4;
                     String s12 = (String)((Object[])(object4 = iterator4.next()))[0];
                     int j4 = ((sprwvn)((Object[])object4)[1]).size();
                     int k4 = (Integer)((Object[])object4)[3];

                     int a;
                     for (int i6 = a = 0; i6 < j4; i6 = a) {
                        int l4 = (Integer)((sprwvn)((Object[])object4)[1]).get(a);
                        int l1 = (Integer)((sprwvn)((Object[])object4)[2]).get(a);
                        sprolba sprolba = this.spr_u2020_
                           .spr_u250E__u3004_/* $VF was: spr┎〄 */()
                           .spr_u251A_/* $VF was: spr┚ */(s12)
                           .spr_u257E__u2516_/* $VF was: spr╾┖ */()
                           .spr_u21AE__u2013_/* $VF was: spr↮– */(l4, l1);
                        CellRanges cellranges2 = chartseriesdataformat.spr_u2242__u3027_/* $VF was: spr≂〧 */();
                        a++;
                        cellranges2.add(new CellRange(sprolba));
                     }
                  }
                  break;
               }
            }

            k2++;
         }

         chartseriesdataformat.spr_u21C6_ = sprjtba.spr_u201D_;
      }

      this.spr_u203C_.spr_u2544__u3020_/* $VF was: spr╄〠 */(chartseriesdataformat);
   }

   public sprwuba(sprebca sprebca, spryfz spryfz, int i) throws Exception {
      this.spr_u201C_ = sprebca;
      this.spr_u201D_ = i;
      spryfz.spr_u2592__u2590_/* $VF was: spr▒▐ */(this.spr_u201C_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u246B_);
      sprpdja sprpdja;
      sprwuba sprwuba;
      if (spryfz.spr_u2026_.length > 1.0E8) {
         sprpdja = new sprpdja();
         sprwuba = this;
      } else {
         sprpdja = new sprpdja(spryfz.spr_u2026_);
         sprwuba = this;
      }

      sprwuba.spr_u2020_ = new spryrba(sprpdja, i);
      this.spr_u2018_ = new ChartCategoryCollection(sprebca);
      this.spr_u203C_ = new ChartSeriesFormatCollection(sprebca);
   }

   public static spryrba spr_u254B__u3020_/* $VF was: spr╋〠 */(sprhfca sprhfca, spryrba spryrba) throws Exception {
      spreoba spreoba = (spreoba)sprhfca.spr_u201C_.spr_u203C_.spr_u201D_.get(0);
      spryrba spryrbax = spryrba;
      String[] astring = new String[17];
      boolean flag = true;
      astring[0] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("G");
      astring[1] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q");
      astring[2] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("E");
      astring[3] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("W");
      astring[4] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("C");
      astring[5] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("U");
      astring[6] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("A");
      astring[7] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("[");
      astring[8] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("O");
      astring[9] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y");
      astring[10] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("M");
      astring[11] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("_");
      astring[12] = "M";
      astring[13] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("H");
      astring[14] = sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\");
      astring[15] = "P";
      astring[16] = spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("W");

      int a;
      for (int l5 = a = 0; l5 < spreoba.spr_u201D_.size(); l5 = ++a) {
         sprjtba ax;
         if ((ax = (sprjtba)spreoba.spr_u201D_.get(a)).spr_u201C_ != null && ax.spr_u201C_.spr_u201D_ != null) {
            Iterator iterator = spr_u246B__u3027_/* $VF was: spr⑫〧 */(ax.spr_u201C_.spr_u201D_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */()).iterator();

            while (iterator.hasNext()) {
               Object axx;
               String s = (String)((Object[])(axx = iterator.next()))[0];
               sprslba axxx;
               sprkpba axxxx;
               if ((axxxx = (axxx = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */()).spr_u251A_/* $VF was: spr┚ */(s)) == null) {
                  axxxx = axxx.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s);
               }

               int j = (Integer)((sprwvn)((Object[])axx)[1]).get(0);
               int k = (Integer)((sprwvn)((Object[])axx)[2]).get(0);
               sprolba sprolba = axxxx.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(j, k);
               if (ax.spr_u201C_.spr_u201D_.spr_u203C_ != null && ax.spr_u201C_.spr_u201D_.spr_u203C_.spr_u2031_.size() > 0) {
                  String s7 = ((sprbuba)ax.spr_u201C_.spr_u201D_.spr_u203C_.spr_u2031_.get(0)).spr_u201D_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                  sprolba.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s7);
                  break;
               }

               if (ax.spr_u201C_.spr_u203C_ != null) {
                  String s1 = ax.spr_u201C_.spr_u203C_.spr_u201D__u253B_/* $VF was: spr”┻ */();
                  sprolba.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s1);
                  break;
               }
            }
         }
      }

      if (sprhfca.spr_u00B6_ != null) {
         for (int i6 = a = 0; i6 < sprhfca.spr_u00B6_.spr_u203C_.length; i6 = ++a) {
            sprtgca sprtgca;
            if ((sprtgca = sprhfca.spr_u00B6_.spr_u203C_[a]).spr_u2031_ != null) {
               String s3;
               if ((s3 = sprtgca.spr_u2031_.spr_u2020_.spr_u201D__u253B_/* $VF was: spr”┻ */()).equals("")) {
                  throw new sprftaa(sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("@map}~3zrw3w|m3{v9vtcmj"));
               }

               sprwvn ax;
               if ((ax = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s3)).size() != 1) {
                  throw new sprftaa(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\"t?h1&5g8&8i\"&4cvc;v\"\u007f"));
               }

               Object object1;
               String s5 = (String)((Object[])(object1 = ax.get(0)))[0];
               sprslba sprslbaxx;
               sprkpba sprkpba;
               if ((sprkpba = (sprslbaxx = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */()).spr_u251A_/* $VF was: spr┚ */(s5)) == null) {
                  sprkpba = sprslbaxx.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s5);
               }

               int j2 = ((sprwvn)((Object[])object1)[1]).size();
               int l2 = sprtgca.spr_u2031_.spr_u2031_.length;
               int j3 = j2 / l2;

               int l3;
               for (int j6 = l3 = 0; j6 < j2; j6 = ++l3) {
                  int l = (Integer)((sprwvn)((Object[])object1)[1]).get(l3);
                  int i1 = (Integer)((sprwvn)((Object[])object1)[2]).get(l3);
                  sprolba axx = sprkpba.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(l, i1);
                  int j1 = l2 - l3 % l2 - 1;
                  sprtcca axxx;
                  sprhfr[] axxxx;
                  int k1 = (axxxx = (axxx = sprtgca.spr_u2031_.spr_u2031_[j1]).spr_u203C_).length;

                  int axxxxx;
                  for (int k6 = axxxxx = 0; k6 < k1; k6 = ++axxxxx) {
                     sprhfr sprhfr = axxxx[axxxxx];
                     int i2 = l3 / l2;
                     if (sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("idx", "", 0) == i2) {
                        String s2 = sprhfr.spr_u201D__u253B_/* $VF was: spr”┻ */();
                        axx.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s2);
                        break;
                     }
                  }
               }
            }

            if (sprtgca.spr_u2026_ != null) {
               String s4;
               if ((s4 = sprtgca.spr_u2026_.spr_u2020_.spr_u201D__u253B_/* $VF was: spr”┻ */()).equals("")) {
                  throw new sprftaa(sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("@map}~3zrw3w|m3{v9vtcmj"));
               }

               sprwvn sprwvnx;
               if ((sprwvnx = spr_u246B__u3027_/* $VF was: spr⑫〧 */(s4)).size() != 1) {
                  throw new sprftaa(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\"t?h1&5g8&8i\"&4cvc;v\"\u007f"));
               }

               Object object2;
               String s6 = (String)((Object[])(object2 = sprwvnx.get(0)))[0];
               sprslba sprslba;
               sprkpba sprkpbax;
               if ((sprkpbax = (sprslba = spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */()).spr_u251A_/* $VF was: spr┚ */(s6)) == null) {
                  sprkpbax = sprslba.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s6);
               }

               int k2 = ((sprwvn)((Object[])object2)[1]).size();
               int i3 = sprtgca.spr_u2026_.spr_u2031_.length;
               int k3 = k2 / i3;

               int i4;
               for (int l6 = i4 = 0; l6 < k2; l6 = ++i4) {
                  int j4 = (Integer)((sprwvn)((Object[])object2)[1]).get(i4);
                  int k4 = (Integer)((sprwvn)((Object[])object2)[2]).get(i4);
                  sprolba sprolba = sprkpbax.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(j4, k4);
                  int l4 = i3 - i4 % i3 - 1;
                  sprtcca sprtcca;
                  sprhfr[] asprhfr1;
                  int i5 = (asprhfr1 = (sprtcca = sprtgca.spr_u2026_.spr_u2031_[l4]).spr_u203C_).length;

                  int j5;
                  for (int i7 = j5 = 0; i7 < i5; i7 = ++j5) {
                     sprhfr sprhfr = asprhfr1[j5];
                     int k5 = i4 / i3;
                     if (sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("idx", "", 0) == k5) {
                        String s8 = sprhfr.spr_u201D__u253B_/* $VF was: spr”┻ */();
                        sprolba.spr_u2586__u2109_/* $VF was: spr▆℉ */(sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s8, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
                        break;
                     }
                  }
               }
            }
         }
      }

      spryrbax.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2534_/* $VF was: spr┴ */(0).spr_u2122__u3020_/* $VF was: spr™〠 */(false);
      return spryrbax;
   }

   public void spr_u2242__u3020_/* $VF was: spr≂〠 */(sprjtba sprjtba, ChartType charttype, int i, sprxyba sprxyba) throws Exception {
      ChartSeriesDataFormat chartseriesdataformat = new ChartSeriesDataFormat(this.spr_u201C_, sprjtba, charttype);
      sprwvn sprwvn;
      ChartSeriesDataFormat chartseriesdataformat1;
      if (sprjtba.spr_u201C_ != null && sprjtba.spr_u201C_.spr_u201D_ != null) {
         sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(sprjtba.spr_u201C_.spr_u201D_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         chartseriesdataformat1 = chartseriesdataformat;
      } else if (sprjtba.spr_u2551__u00AC_/* $VF was: spr║¬ */() != null) {
         sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(sprjtba.spr_u2551__u00AC_/* $VF was: spr║¬ */().spr_u222B__u3027_/* $VF was: spr∫〧 */());
         chartseriesdataformat1 = chartseriesdataformat;
      } else {
         sprwvn = new sprwvn();
         chartseriesdataformat1 = chartseriesdataformat;
      }

      chartseriesdataformat1.spr_u222D_ = this.spr_u232D__u3020_/* $VF was: spr⌭〠 */(sprwvn);
      sprtgca a;
      if ((a = sprxyba.spr_u21AE__u3020_/* $VF was: spr↮〠 */(String.valueOf(i))) != null && a.spr_u2031_ != null) {
         if ((sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(a.spr_u2031_.spr_u2020_.spr_u201D__u253B_/* $VF was: spr”┻ */())).size() != 1) {
            throw new sprftaa(sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("@map}~3zrw3w|m3{v9vtcmj"));
         }

         Object ax;
         String s1 = (String)((Object[])(ax = sprwvn.get(0)))[0];
         sprkpba sprkpba = this.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u251A_/* $VF was: spr┚ */(s1);
         int j = ((sprwvn)((Object[])ax)[1]).size();
         int k = a.spr_u2031_.spr_u2031_.length;

         int axx;
         for (int l1 = axx = 0; l1 < a.spr_u2031_.spr_u2031_.length; l1 = ++axx) {
            if ("0".equals(a.spr_u2031_.spr_u2031_[axx].spr_u2031_)) {
               k--;
            }
         }

         for (int i2 = axx = 0; i2 < j; i2 = axx) {
            int i1 = (Integer)((sprwvn)((Object[])ax)[1]).get(axx);
            int j1 = (Integer)((sprwvn)((Object[])ax)[2]).get(axx);
            sprolba sprolba = sprkpba.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u21AE__u2013_/* $VF was: spr↮– */(i1, j1);
            ChartCategory axxx = new ChartCategory(this.spr_u201C_);
            axxx.spr_u2020__u3027_/* $VF was: spr†〧 */(sprolba);
            ChartCategory chartcategory1;
            if ((Integer)((Object[])ax)[3] == j) {
               chartcategory1 = axxx;
               axxx.spr_u2546__u2510_/* $VF was: spr╆┐ */(0);
            } else {
               chartcategory1 = axxx;
               axxx.spr_u2546__u2510_/* $VF was: spr╆┐ */(axx % k);
            }

            chartcategory1.spr_u201D_ = true;
            axx++;
            this.spr_u2018_.spr_u252C__u3020_/* $VF was: spr┬〠 */(axxx);
         }

         this.spr_u2018_.spr_u2538__u3020_/* $VF was: spr┸〠 */(k);
      }

      if (a != null && a.spr_u2026_ != null) {
         String ax;
         if ((ax = a.spr_u2026_.spr_u2020_.spr_u201D__u253B_/* $VF was: spr”┻ */()).equals("")) {
            throw new sprftaa(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\"t?h1&5g8&8i\"&4cvc;v\"\u007f"));
         }

         sprwvn = spr_u246B__u3027_/* $VF was: spr⑫〧 */(ax);
         chartseriesdataformat.spr_u2031_ = this.spr_u232D__u3020_/* $VF was: spr⌭〠 */(sprwvn);
         if (a.spr_u2026_.spr_u2031_.length > 0) {
            chartseriesdataformat.spr_u222E_ = a.spr_u2026_.spr_u2031_[0].spr_u201D_;
         }

         chartseriesdataformat.spr_u2031_.spr_u2031_ = this.spr_u201C_;
      }

      int k1;
      if (charttype == ChartType.WATER_FALL && chartseriesdataformat.getValues() != null) {
         for (int k2 = k1 = 0; k2 < chartseriesdataformat.spr_u2031_.getCount(); k2 = k1) {
            sprwfca sprwfca = new sprwfca();
            sprwfca.spr_u00A9_ = new sprdfca();
            sprwfca.spr_u00A9_.spr_u201D_ = k1;
            ChartDataPoint chartdatapoint1 = new ChartDataPoint(chartseriesdataformat, sprwfca);
            if (((sprgdca)sprjtba).spr_u203C_.spr_u201C_.contains(k1)) {
               chartdatapoint1.spr_u2026_ = true;
            }

            k1++;
            chartseriesdataformat.spr_uFEFF__u2014_.add(chartdatapoint1);
         }
      } else {
         for (int j2 = k1 = 0; j2 < sprjtba.spr_u2031_.size(); j2 = k1) {
            sprwfca sprwfca = (sprwfca)sprjtba.spr_u2031_.get(k1);
            ChartDataPoint chartdatapoint = new ChartDataPoint(chartseriesdataformat, sprwfca);
            k1++;
            chartseriesdataformat.spr_uFEFF__u2014_.add(chartdatapoint);
         }
      }

      this.spr_u203C_.spr_u2544__u3020_/* $VF was: spr╄〠 */(chartseriesdataformat);
   }

   public sprwuba(sprebca sprebca, spryfz spryfz) throws Exception {
      this.spr_u201C_ = sprebca;
      spryfz.spr_u2592__u2590_/* $VF was: spr▒▐ */(this.spr_u201C_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u246B_);
      sprpdja a = new sprpdja(spryfz.spr_u2026_);
      this.spr_u2020_ = new spryrba(a);
      this.spr_u2018_ = new ChartCategoryCollection(sprebca);
      this.spr_u203C_ = new ChartSeriesFormatCollection(sprebca);
   }

   public static spryrba spr_u251A__u3027_/* $VF was: spr┚〧 */(spreoba spreoba, spryrba spryrba) throws Exception {
      return spr_u2446__u3027_/* $VF was: spr⑆〧 */(spreoba, spryrba, false);
   }

   public void spr_u2502__u3020_/* $VF was: spr│〠 */(sprpdja sprpdja) throws Exception {
      if (sprpdja != null) {
         this.spr_u2020_ = new spryrba(sprpdja);
      }
   }

   public sprpdja spr_u232C__u3027_/* $VF was: spr⌬〧 */() throws Exception {
      if (this.spr_u2020_ != null) {
         sprpdja sprpdja = new sprpdja();
         this.spr_u2020_.spr_u201D__u2019_/* $VF was: spr”’ */(sprpdja);
         sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         return sprpdja;
      } else {
         return null;
      }
   }

   public ChartCategoryCollection spr_u2020__u2109_/* $VF was: spr†℉ */() {
      return this.spr_u2018_;
   }

   public ChartSeriesFormatCollection spr_u201D__u3027_/* $VF was: spr”〧 */() {
      return this.spr_u203C_;
   }

   public static sprwvn spr_u246B__u3027_/* $VF was: spr⑫〧 */(String s) {
      return spr_u25A9__u3020_/* $VF was: spr▩〠 */(s, -1);
   }

   private static void spr_u2328__u3027_(String s, int[] first, int[] second) {
      String upper = s.toUpperCase();
      String[] parts = sprraia.spr_u215C__u21C6__uFEFF__u2014_(upper, new char[] {'$'}, (short)1);
      String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
      for (int index = 0; index < parts[0].length(); index++) {
         first[0] += (int)Math.pow(alphabet.length(), parts[0].length() - index - 1)
            * (alphabet.indexOf(parts[0].charAt(index)) + 1);
      }
      first[0]--;
      second[0] = Integer.parseInt(parts[1]) - 1;
   }

   private static void spr_u2509__u3027_(spryrba wbObj, sprdwba strLit, sprqtba numLit, int row) {
      if (wbObj == null) return;
      sprslba worksheets = wbObj.spr_u250E__u3004_();
      if (worksheets == null || worksheets.size() <= 0) return;
      sprkpba firstWorksheet = worksheets.spr_u2534_(0);
      if (firstWorksheet == null) return;
      spriuba cells = firstWorksheet.spr_u257E__u2516_();
      if (cells == null || cells.size() <= 0) return;

      if (strLit != null && strLit.spr_u203C_ != null) {
         for (int index = 0; index < strLit.spr_u203C_.spr_u2031_; index++) {
            sprolba cell = cells.spr_u21AE__u2013_(row, index + 1);
            sprbuba value = (sprbuba)strLit.spr_u2031_.get(index);
            if (cell != null && value.spr_u201D_ != null) {
               cell.spr_u25CD__u2506_(value.spr_u201D_.spr_u201D__u253B_());
            }
         }
      } else if (numLit != null && numLit.spr_u201D_ != null) {
         for (int index = 0; index < numLit.spr_u201D_.spr_u2031_; index++) {
            sprolba cell = cells.spr_u21AE__u2013_(row, index + 1);
            sprvsba value = (sprvsba)numLit.spr_u2031_.get(index);
            if (cell != null && value.spr_u2026_ != null) {
               cell.spr_u25CD__u2506_(value.spr_u2026_.spr_u201D__u253B_());
            }
         }
      }
   }

   private void spr_u2021__u3027_(sprsdca category) {
      sprqtba numeric = category.spr_u2020_;
      sprdwba textual = category.spr_u2031_;
      if (numeric != null) {
         if (numeric.spr_u2020_ != null) {
            this.spr_u2018_.spr_u203C_ = numeric.spr_u2020_.spr_u201D__u253B_();
         }
         if (numeric.spr_u201D_ != null) {
            for (int index = 0; index < numeric.spr_u201D_.spr_u2031_; index++) {
               this.spr_u2539__u3020_(index);
            }
         }
      } else if (textual != null && textual.spr_u203C_ != null) {
         for (int index = 0; index < textual.spr_u203C_.spr_u2031_; index++) {
            this.spr_u2539__u3020_(index);
         }
      }
   }

   private void spr_u2539__u3020_(int index) {
      if (this.spr_u2020_ == null) return;
      sprslba worksheets = this.spr_u2020_.spr_u250E__u3004_();
      if (worksheets == null || worksheets.size() == 0) return;
      sprkpba worksheet = worksheets.spr_u2534_(0);
      if (worksheet == null) return;
      spriuba cells = worksheet.spr_u257E__u2516_();
      if (cells == null || cells.size() == 0) return;
      int column = index + 1;
      sprolba cell = cells.spr_u21AE__u2013_(0, column);
      if (cell == null) return;
      Iterator iterator = worksheet.spr_u2026_.iterator();
      while (iterator.hasNext()) {
         sprrfba columnDefinition = (sprrfba)iterator.next();
         if (columnDefinition.spr_u2526__u257D_() || cell.spr_u253F__u2516_()) continue;
         if (column + 1 >= columnDefinition.spr_u252E__u253D_()
            && column + 1 <= columnDefinition.spr_u25D0__u253E_()) {
            cell.spr_u222E__u2516_(true);
         }
      }
      if (cell.spr_u253F__u2516_()) return;
      ChartCategory category = new ChartCategory(this.spr_u201C_);
      category.spr_u2020__u3027_(cell);
      category.spr_u2546__u2510_(1);
      this.spr_u2018_.spr_u252C__u3020_(category);
   }

   private void spr_u2507__u3020_(ChartSeriesDataFormat format, sprvoba bubble) {
      sprqtba numeric = bubble.spr_u203C_;
      sprdwba textual = bubble.spr_u00AE_;
      CellRanges ranges = new CellRanges();
      if (numeric != null && numeric.spr_u201D_ != null) {
         if (numeric.spr_u2020_ != null) {
            format.spr_u222E_ = numeric.spr_u2020_.spr_u201D__u253B_();
         }
         for (int index = 0; index < numeric.spr_u201D_.spr_u2031_; index++) {
            this.spr_u25A2__u3020_(ranges, index);
         }
      } else if (textual != null && textual.spr_u203C_ != null) {
         for (int index = 0; index < textual.spr_u203C_.spr_u2031_; index++) {
            this.spr_u25A2__u3020_(ranges, index);
         }
      }
      if (ranges.getCount() > 0) {
         format.spr_u2031_ = ranges;
      }
   }

   private void spr_u25A2__u3020_(CellRanges ranges, int index) {
      if (this.spr_u2020_ == null) return;
      sprslba worksheets = this.spr_u2020_.spr_u250E__u3004_();
      if (worksheets == null || worksheets.size() == 0) return;
      sprkpba worksheet = worksheets.spr_u2534_(0);
      if (worksheet == null) return;
      spriuba cells = worksheet.spr_u257E__u2516_();
      if (cells == null || cells.size() == 0) return;
      sprolba cell = cells.spr_u21AE__u2013_(1, index + 1);
      if (cell != null && !cell.spr_u253F__u2516_()) {
         ranges.add(new CellRange(cell));
      }
   }

    private static /* synthetic */ String[] spr_u2505__u3020_(String[] strArr) {
        int a;
        int a2 = 0;
        String[] a3 = strArr;
        int a4 = strArr.length;
        int n = a = 0;
        while (n < a4) {
            String a5 = a3[a];
            if ("".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_(a5))) {
                ++a2;
            }
            n = ++a;
        }
        a3 = new String[strArr.length - a2];
        a4 = 0;
        int n2 = a = 0;
        while (n2 < strArr.length) {
            if (!"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_(strArr[a]))) {
                a3[a4++] = strArr[a];
            }
            n2 = ++a;
        }
        return a3;
    }
}
