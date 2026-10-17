package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.util.Iterator;
import java.util.Locale;

public class sprzpr {
   private sprpnr spr_u21A0_;
   private static final int spr_u233B_ = 1;
   private sprpdja spr_u224C_;
   private sprpqr spr_u232D_;
   private sprhjr spr_u222E_;
   private sprruo spr_u232C_;
   private static spralq spr_u224B_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprigka.spr_u2155__u2444__uFEFF__u2014_/* $VF was: spr⅕⑄﻿— */(), spralq.class);
   private static final int spr_uFE34_ = 1033;
   private static spralq spr_u2042_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprigka.spr_u2155__u2444__uFEFF__u2014_/* $VF was: spr⅕⑄﻿— */(), spralq.class);
   private static final int spr_u2030_ = 3;
   private static spralq spr_uFE3C_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprigka.spr_u2155__u2444__uFEFF__u2014_/* $VF was: spr⅕⑄﻿— */(), spralq.class);
   public spragp spr_u2023_;
   private static spralq spr_u2013_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprigka.spr_u2155__u2444__uFEFF__u2014_/* $VF was: spr⅕⑄﻿— */(), spralq.class);
   private sprgir spr_uFEFF__u2014_;
   private static final sprusca spr_u00AC_;
   private spralq spr_uFE3B_;
   private static final int spr_u203B_ = 0;
   private static String[] spr_u00A7_;
   public static sprwvn spr_u2046_ = new sprwvn();
   private static int[] spr_u2122_;
   private static spralq spr_u2021_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprigka.spr_u2155__u2444__uFEFF__u2014_/* $VF was: spr⅕⑄﻿— */(), spralq.class);
   private sprgmr spr_u2022_;
   public sprmzo spr_u00AE_;
   private sprdsp spr_u00A9_ = new sprdsp();
   private static spralq spr_u2019_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprigka.spr_u2155__u2444__uFEFF__u2014_/* $VF was: spr⅕⑄﻿— */(), spralq.class);
   private static String[] spr_u00B6_;
   private sprpdja spr_u201C_;
   private sprxlr spr_u2018_;
   public static String spr_u2020_;
   public static sprhdn spr_u2026_ = null;
   private sprpdja spr_u203C_;
   private sprumr spr_u201D_;
   public static sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2592__u2540_/* $VF was: spr▒╀ */() throws Exception {
      String s = "";
      if (spr_u2046_.size() != 0) {
         for (Object __recoveredObject47 : spr_u2046_) { String s1 = (String)__recoveredObject47;
            try {
               String[] a;
               int i = (a = sprsyia.spr_u2018__u2326__uFEFF__u2014_/* $VF was: spr‘⌦﻿— */(s1)).length;

               for (int j = 0; j < i; j++) {
                  String ax = a[j];
                  Iterator iterator = this.spr_u2593__u2540_/* $VF was: spr▓╀ */(ax).iterator();

                  while (iterator.hasNext()) {
                     Object axx;
                     if ((axx = iterator.next()) != null && !spr_u224B_.containsKey((String)axx)) {
                        spr_u224B_.put((String)axx, ax);
                     }
                  }
               }
            } catch (Exception exception2) {
            }
         }
      }

      if (spr_u2031_.size() > 0) {
         for (Object __recoveredObject69 : spr_u2031_) { String s4 = (String)__recoveredObject69;
            try {
               Iterator iterator1 = this.spr_u2593__u2540_/* $VF was: spr▓╀ */(s4).iterator();

               while (iterator1.hasNext()) {
                  Object object2;
                  if ((object2 = iterator1.next()) != null && !spr_u224B_.containsKey((String)object2)) {
                     spr_u224B_.put((String)object2, s4);
                  }
               }
            } catch (Exception exception1) {
            }
         }
      }

      try {
         sprzdja[] asprzdja = new sprigja(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("4||<t'i|")).spr_u224B__u222C_/* $VF was: spr≋∬ */();
         int k = asprzdja.length;

         for (int l = 0; l < k; l++) {
            sprzdja sprzdja;
            String s3 = (sprzdja = asprzdja[l]).spr_u2551__u250C_/* $VF was: spr║┌ */();

            Iterator iterator2;
            for (Iterator iterator3 = iterator2 = this.spr_u2593__u2540_/* $VF was: spr▓╀ */(s3).iterator(); iterator3.hasNext(); iterator3 = iterator2) {
               Object object1 = iterator2.next();
               spr_u224B_.put((String)object1, s3);
            }
         }
      } catch (Exception exception) {
      }
   }

   public int spr_u233A__u2540_/* $VF was: spr⌺╀ */() {
      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */("cmap");
      int a = (int)this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      if ((this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) != 0) {
         throw new IllegalStateException(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("CVs@f]uLs\\6[{Yf\u0018bYtTs\u0018`]dK\u007fWx\u0016"));
      }

      int j = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();

      int ax;
      for (int i2 = ax = 0; i2 < (j & 65535); i2 = ++ax) {
         int axx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int j1 = this.spr_u00AE_.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         if ((axx & 65535) == 3 && ((axxx & 65535) == 1 || (axxx & 65535) == 0)) {
            int k1 = (int)this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
            int axxxx = a + j1;
            this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(axxxx);
            if ((this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) == 4) {
               return axxxx;
            }

            this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(k1);
         }
      }

      return -1;
   }

   public static sprklr spr_u2554__u2540_/* $VF was: spr╔╀ */(String s, int i, boolean j) throws Exception {
      sprklr sprklr = null;

      try {
         if (s.startsWith(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u001dR\u0010H\fW2j\f"))) {
            s = "Wingdings";
         }

         sprklr = spr_u2515__u2540_/* $VF was: spr┕╀ */(spr_u2540__u2541_/* $VF was: spr╀╁ */(s), i, (boolean)j);
      } catch (Exception exception) {
         return (sprklr = spr_u2515__u2540_/* $VF was: spr┕╀ */("Arial", i, (boolean)j)) == null ? spr_u2515__u2540_/* $VF was: spr┕╀ */("Arial", i, (boolean)j) : sprklr;
      }

      return sprklr == null ? spr_u2515__u2540_/* $VF was: spr┕╀ */("Arial", i, (boolean)j) : sprklr;
   }

   public static String spr_u2540__u2541_/* $VF was: spr╀╁ */(String s) {
      synchronized (spr_u2021_) {
         char[] achar = new char[1];
         boolean flag = true;
         achar[0] = 0;
         s = sprraia.spr_u250E__u222B__uFEFF__u2014_/* $VF was: spr┎∫﻿— */(s, achar);
         String a;
         if ((a = (String)spr_u2021_.get(s)) != null) {
            return a;
         }

         Iterator iterator = spr_uFE3C_.keySet().iterator();

         String s3;
         label50:
         while (true) {
            for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
               String ax;
               if ((ax = (String)iterator.next()).toLowerCase().equals(s.toLowerCase())) {
                  s3 = a = ax;
                  break label50;
               }

               spralq axx;
               if ((axx = (spralq)spr_uFE3C_.get(ax)).size() != 0) {
                  if (!axx.containsKey(s)) {
                     continue label50;
                  }

                  s3 = a = ax;
                  break label50;
               }
            }

            s3 = a;
            break;
         }

         if (s3 != null && a.length() > 0) {
            spr_u2021_.put(s, a);
            return a;
         } else {
            return s;
         }
      }
   }

   public void spr_u222E__u2541_/* $VF was: spr∮╁ */(sprfzo sprfzo, sprdsp sprdsp, spreen spreen, boolean i, boolean j) throws Exception {
      if (sprfzo == null) {
         throw new NullPointerException("font");
      }

      if (sprdsp == null) {
         throw new NullPointerException(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("cKs\\QToH~K"));
      }

      if (spreen == null) {
         throw new NullPointerException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("7i'I'h6{>"));
      }

      spreen spreenx = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(sprfzo.spr_u2509__u2021_/* $VF was: spr┉‡ */());

      try {
         this.spr_u00AE_ = new sprmzo(spreenx);
         long k = 0L;
         if (sprfzo.spr_u2509__u2021_/* $VF was: spr┉‡ */().toLowerCase().endsWith(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lb["))) {
            long l = this.spr_u2545__u2540_/* $VF was: spr╅╀ */(this.spr_u00AE_);

            long a;
            for (long j2 = a = 0L; (j2 & 4294967295L) < (l & 4294967295L); j2 = ++a) {
               long k1 = 12L + (a & 4294967295L) * 4L;
               spreenx.spr_u2509__u2502_/* $VF was: spr┉│ */(k1, 0);
               spreenx.spr_u2509__u2502_/* $VF was: spr┉│ */(k = this.spr_u00AE_.spr_u00AC__u2518_/* $VF was: spr¬┘ */(), 0);
               this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
               this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
               this.spr_u2516__u2524_/* $VF was: spr┖┤ */();
               if (((String)this.spr_uFE3B_.get(4)).equals(sprfzo.spr_u2543__u250E_/* $VF was: spr╃┎ */())) {
                  break;
               }
            }
         } else {
            k = 0L;
         }

         spreenx.spr_u2509__u2502_/* $VF was: spr┉│ */(k, 0);
         this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
         this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
         this.spr_u25A1__u251C_/* $VF was: spr□├ */();
         this.spr_u215E__u251C_/* $VF was: spr⅞├ */();
         this.spr_u215C__u2540_/* $VF was: spr⅜╀ */();
         int l1 = this.spr_u2018_.spr_u00AE_ == 0 ? 1 : 0;
         sprsnr a;
         int i2 = (a = new sprsnr(this.spr_u00AE_, l1 != 0, this.spr_uFEFF__u2014_))
            .spr_u2242__u2541_/* $VF was: spr≂╁ */(this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("loca"), this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("glyf"), sprdsp);
         this.spr_u203C_ = a.spr_u2120__u251D_/* $VF was: spr℠┝ */();
         this.spr_u224C_ = a.spr_u00AE__u2525_/* $VF was: spr®┥ */();
         this.spr_u201C_ = a.spr_u2589__u2524_/* $VF was: spr▉┤ */();
         this.spr_u232D_.spr_u2020_ = i2;
         this.spr_u201D_.spr_u00AE_ = i2;
         this.spr_u232C_ = new sprruo(spreen);
         int ax = this.spr_u2591__u2540_/* $VF was: spr░╀ */();
         this.spr_u232C_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(ax);
         this.spr_u2584__u2540_/* $VF was: spr▄╀ */();
         this.spr_u232C_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         this.spr_u2591__u2540_/* $VF was: spr░╀ */();
      } finally {
         if (spreenx != null) {
            spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static void spr_u222F__u2541_/* $VF was: spr∯╁ */(String s) {
      spr_u2046_ = new sprwvn();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(spr_u2046_, s);
   }

   public void spr_u2515__u2524_/* $VF was: spr┕┤ */() {
      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */("OS/2");
      this.spr_u2022_ = new sprgmr(this.spr_u00AE_);
   }

   public sprwvn spr_u2593__u2540_/* $VF was: spr▓╀ */(String s) throws Exception {
      sprwvn a = new sprwvn();
      String s7 = spr_u2020_ = s;
      String s1 = "";
      String ax = "";
      spreen spreen = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s7);

      try {
         this.spr_u00AE_ = new sprmzo(spreen);
         spralq spralq = null;
         switch (spr_u00AC_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprazia.spr_u2541__u2326__uFEFF__u2014_/* $VF was: spr╁⌦﻿— */(s).toLowerCase())) {
            case 0:

               long j = this.spr_u2545__u2540_/* $VF was: spr╅╀ */(this.spr_u00AE_);

               long k;
               for (long l = k = 0L; (l & 4294967295L) < (j & 4294967295L); l = ++k) {
                  long i = 12L + (k & 4294967295L) * 4L;
                  spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
                  spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(this.spr_u00AE_.spr_u00AC__u2518_/* $VF was: spr¬┘ */(), 0);
                  this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
                  this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
                  spralq = this.spr_u252D__u2541_/* $VF was: spr┭╁ */();
                  if (spralq.containsKey(1033)) {
                     ax = (String)((spralq)spralq.get(1033)).get(1);
                  }

                  Iterator iterator1 = spralq.values().iterator();

                  while (iterator1.hasNext()) {
                     spralq spralqx;
                     String s6 = (String)(spralqx = (spralq)iterator1.next()).get(2);
                     String s5 = "";
                     if (spralqx.get(1) != null) {
                        s5 = (String)spralqx.get(1);
                     }

                     if (s5.length() > 0 && !s1.equals(s5)) {
                        if (!spr_uFE3C_.containsKey(ax)) {
                           spr_uFE3C_.put(ax, new spralq());
                        }

                        spralq spralqx__local311_32 = (spralq)spr_uFE3C_.get(ax);
                        if (!ax.equals(s5)) {
                           spralqx__local311_32.put(s5, 0);
                        }

                        s1 = s5;
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(
                           a, new StringBuilder().insert(0, ax).append(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("0w")).append(spralqx__local311_32.get(2)).toString()
                        );
                     }
                  }
               }
               break;
            case 1:
            case 2:
               this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
               this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
               if ((spralq = this.spr_u252D__u2541_/* $VF was: spr┭╁ */()).containsKey(1033)) {
                  ax = (String)((spralq)spralq.get(1033)).get(1);

                  try {
                     if (sprxmr.spr_u2031_ < spreen.spr_u2031__u2013_/* $VF was: spr‱– */()) {
                        spralq spralqx = (spralq)spralq.get(1033);
                        if ("regular".equals(((String)spralqx.get(2)).toLowerCase())) {
                           sprxmr.spr_u203C_ = (String)spralqx.get(1);
                           sprxmr.spr_u2031_ = spreen.spr_u2031__u2013_/* $VF was: spr‱– */();
                           sprxmr.spr_u201D_ = (String)spralqx.get(2);
                        }
                     }
                  } catch (Exception exception) {
                  }
               }

               Iterator iterator = spralq.values().iterator();

               while (iterator.hasNext()) {
                  spralq axx;
                  String s3 = (String)(axx = (spralq)iterator.next()).get(2);
                  String s4 = "";
                  if (axx.get(1) != null) {
                     s4 = (String)axx.get(1);
                  }

                  if (s4.length() > 0 && s4.length() > 0 && !s1.equals(s4)) {
                     if (!spr_uFE3C_.containsKey(ax)) {
                        spr_uFE3C_.put(ax, new spralq());
                     }

                     spralq spralqx = (spralq)spr_uFE3C_.get(ax);
                     if (!ax.equals(s4)) {
                        spralqx.put(s4, 0);
                     }

                     s1 = s4;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(
                        a, new StringBuilder().insert(0, ax).append(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u001c")).append(axx.get(2)).toString()
                     );
                  }
               }
         }

         return a;
      } finally {
         if (spreen != null) {
            spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public void spr_u2516__u2524_/* $VF was: spr┖┤ */() {
      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */("name");
      int a = (int)this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      if ((this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) != 0) {
         throw new UnsupportedOperationException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=q=u$tst2w6:'{1v6:5u!w2n}"));
      }

      int ax = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
      int axx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
      this.spr_uFE3B_ = new spralq();

      int axxx;
      for (int l2 = axxx = 0; l2 < (ax & 65535); l2 = ++axxx) {
         int axxxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axxxxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axxxxxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axxxxxxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axxxxxxxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int j2 = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         if ((axxxx & 65535) == 3 && ((axxxxx & 65535) == 1 || (axxxxx & 65535) == 0) && (axxxxxx & 65535) == 1033) {
            int axxxxxxxxx = (int)this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
            this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(a + (axx & 65535) + (j2 & 65535));
            byte[] axxxxxxxxxx = this.spr_u00AE_.spr_u2046__u2514_/* $VF was: spr⁆└ */(axxxxxxxx);
            if (!this.spr_uFE3B_.spr_u2444__u00A9_/* $VF was: spr⑄© */(axxxxxxx & 65535)) {
               this.spr_uFE3B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(axxxxxxx & 65535, sprszca.spr_u233B__u215C_/* $VF was: spr⌻⅜ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(axxxxxxxxxx));
            }

            this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(axxxxxxxxx);
         }
      }
   }

   public sprklr spr_u2109__u251C_/* $VF was: spr℉├ */(String s, String s1) throws Exception {
      synchronized (spr_u2042_) {
         sprklr a;
         if ((a = (sprklr)spr_u2042_.get(new StringBuilder().insert(0, s).append(s1).toString())) == null) {
            a = this.spr_u2026__u2541_/* $VF was: spr…╁ */(s, s1);
            a.spr_u2327__u2505_/* $VF was: spr⌧┅ */(s);
            a.spr_u2153__u2540_/* $VF was: spr⅓╀ */(this.spr_u2022_);
            spr_u2042_.put(new StringBuilder().insert(0, s).append(s1).toString(), a);
         }

         return a;
      }
   }

   public byte[] spr_u258A__u251D_/* $VF was: spr▊┝ */(String s) {
      sprwor a = this.spr_u233B__u2524_/* $VF was: spr⌻┤ */(s);
      this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(a.spr_u2020_);
      return this.spr_u00AE_.spr_u2046__u2514_/* $VF was: spr⁆└ */(a.spr_u203C_);
   }

   public long spr_u2545__u2540_/* $VF was: spr╅╀ */(sprmzo sprmzo) {
      sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(8);
      return sprmzo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
   }

   public void spr_u253F__u2524_/* $VF was: spr┿┤ */() {
      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */("head");
      this.spr_u2018_ = new sprxlr(this.spr_u00AE_);
   }

   public void spr_u250B__u2540_/* $VF was: spr┋╀ */(String s) {
      try {
         sprwor a = this.spr_u233B__u2524_/* $VF was: spr⌻┤ */(s);
         this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(a.spr_u2020_);
         byte[] abyte = this.spr_u00AE_.spr_u2046__u2514_/* $VF was: spr⁆└ */(a.spr_u203C_);
         a.spr_u2020_ = (int)this.spr_u232C_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
         this.spr_u232C_.spr_u2581__u2513_/* $VF was: spr▁┓ */(abyte, 0, abyte.length);
         this.spr_u253A__u2540_/* $VF was: spr┺╀ */();
      } catch (Exception exception) {
      }
   }

   public void spr_u2539__u2540_/* $VF was: spr┹╀ */() {
      int a = this.spr_u00AE_.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2023_ = new spragp();
      int ax = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
      int axx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
      int axxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
      int i1 = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();

      int axxxx;
      for (int k1 = axxxx = 0; k1 < ax; k1 = axxxx) {
         sprwor sprwor = new sprwor(this.spr_u00AE_);
         axxxx++;
         this.spr_u2023_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprwor.spr_u2026_, sprwor);
      }
   }

   static {
      String[] astring1 = new String[9];
      boolean flag = true;
      astring1[0] = "head";
      astring1[1] = "hhea";
      astring1[2] = "maxp";
      astring1[3] = "hmtx";
      astring1[4] = "fpgm";
      astring1[5] = "prep";
      astring1[6] = "cvt ";
      astring1[7] = "loca";
      astring1[8] = "glyf";
      spr_u00A7_ = astring1;
      astring1 = new String[4];
      flag = true;
      astring1[0] = "OS/2";
      astring1[1] = "name";
      astring1[2] = "cmap";
      astring1[3] = "post";
      spr_u00B6_ = astring1;
      int[] aint = new int[21];
      flag = true;
      aint[0] = 0;
      aint[1] = 0;
      aint[2] = 1;
      aint[3] = 1;
      aint[4] = 2;
      aint[5] = 2;
      aint[6] = 2;
      aint[7] = 2;
      aint[8] = 3;
      aint[9] = 3;
      aint[10] = 3;
      aint[11] = 3;
      aint[12] = 3;
      aint[13] = 3;
      aint[14] = 3;
      aint[15] = 3;
      aint[16] = 4;
      aint[17] = 4;
      aint[18] = 4;
      aint[19] = 4;
      aint[20] = 4;
      spr_u2122_ = aint;
      String[] astring = new String[3];
      boolean flag1 = true;
      astring[0] = sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("8Lb[");
      astring[1] = sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("4<n5");
      astring[2] = ".ttf";
      spr_u00AC_ = new sprusca(astring);
   }

   public String spr_u2510__u2541_/* $VF was: spr┐╁ */(sprcjr sprcjr) {
      return (String)this.spr_uFE3B_.get(sprcjr.spr_u2540_/* $VF was: spr╀ */());
   }

   public sprzpr(boolean i) {
      Font[] a;
      int j = (a = GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts()).length;

      int ax;
      for (int l = ax = 0; l < j; l = ax) {
         Font font = a[ax];
         String s = a[ax].getFontName(Locale.ENGLISH);
         String axx = sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u007fTsvwUs\u0005");
         String s3 = font.toString();
         String s2 = s3.substring(s3.indexOf(axx) + axx.length());
         ax++;
         spr_u224B_.put(s.toLowerCase(), s2);
      }
   }

   public void spr_u2046__u251D_/* $VF was: spr⁆┝ */(String s) {
      sprwor a = this.spr_u233B__u2524_/* $VF was: spr⌻┤ */(s);
      this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(a.spr_u2020_);
   }

   public void spr_u253A__u2540_/* $VF was: spr┺╀ */() {
      sprmvo.spr_u2102__u2516_/* $VF was: sprℂ┖ */(this.spr_u232C_.spr_u251A__u250B_/* $VF was: spr┚┋ */(), 4);
   }

   public spralq spr_u252D__u2541_/* $VF was: spr┭╁ */() {
      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */("name");
      int a = (int)this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      if ((this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) != 0) {
         throw new UnsupportedOperationException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=q=u$tst2w6:'{1v6:5u!w2n}"));
      }

      int ax = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
      int k = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
      spralq spralq = new spralq();
      spralq spralqx = null;

      int axx;
      for (int l2 = axx = 0; l2 < (ax & 65535); l2 = ++axx) {
         int axxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axxxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axxxxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axxxxxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int axxxxxxx = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         int j2 = this.spr_u00AE_.spr_u201C__u2514_/* $VF was: spr“└ */();
         if (((axxxx & 65535) == 1 || (axxxx & 65535) == 0) && (axxxxx & 65535) != 0) {
            sprzpr sprzpr;
            if (!spralq.containsKey(axxxxx)) {
               spralqx = new spralq();
               sprzpr = this;
               spralq.put(axxxxx, spralqx);
            } else {
               spralqx = (spralq)spralq.get(axxxxx);
               sprzpr = this;
            }

            int k2 = (int)sprzpr.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
            this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(a + (k & 65535) + (j2 & 65535));
            byte[] abyte = this.spr_u00AE_.spr_u2046__u2514_/* $VF was: spr⁆└ */(axxxxxxx);
            if (!spralqx.containsKey(axxxxxx & 65535)) {
               spralqx.put(axxxxxx & 65535, sprszca.spr_u233B__u215C_/* $VF was: spr⌻⅜ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte));
            }

            this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(k2);
         }
      }

      return spralq;
   }

   public void spr_u2156__u2540_/* $VF was: spr⅖╀ */() throws Exception {
      String s = "";
      if (spr_u2046_.size() != 0) {
         for (Object __recoveredObject599 : spr_u2046_) { String s1 = (String)__recoveredObject599;
            try {
               String[] a;
               int i = (a = sprsyia.spr_u2018__u2326__uFEFF__u2014_/* $VF was: spr‘⌦﻿— */(s1)).length;

               for (int j = 0; j < i; j++) {
                  String ax;
                  s = ax = a[j];
                  Iterator iterator = this.spr_u2593__u2540_/* $VF was: spr▓╀ */(ax).iterator();

                  while (iterator.hasNext()) {
                     Object axx;
                     if ((axx = iterator.next()) != null && !spr_u224B_.containsKey((String)axx)) {
                        spr_u224B_.put((String)axx, ax);
                     }
                  }
               }
            } catch (Exception exception1) {
            }
         }
      }

      if (spr_u2031_.size() > 0) {
         try {
            Iterator iterator1 = spr_u2031_.iterator();

            while (iterator1.hasNext()) {
               String s3;
               s = s3 = (String)iterator1.next();
               Iterator iterator2 = this.spr_u2593__u2540_/* $VF was: spr▓╀ */(s3).iterator();

               while (iterator2.hasNext()) {
                  Object object1;
                  if ((object1 = iterator2.next()) != null && !spr_u224B_.containsKey((String)object1)) {
                     spr_u224B_.put((String)object1, s3);
                  }
               }
            }
         } catch (Exception exception) {
            throw new AppException(
               new StringBuilder()
                  .insert(0, sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("qxNwT\u007f\\6~yVb\u0018pQz]xY{]"))
                  .append(s)
                  .append(" ")
                  .append(exception.getStackTrace())
                  .toString()
            );
         }
      }
   }

   public void spr_u2580__u2540_/* $VF was: spr▀╀ */(String s, sprpdja sprpdja) throws Exception {
      sprwor a;
      (a = this.spr_u233B__u2524_/* $VF was: spr⌻┤ */(s)).spr_u2020_ = (int)this.spr_u232C_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u232C_.spr_u2581__u2513_/* $VF was: spr▁┓ */(sprpdja.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, (int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */());
      a.spr_u2031_ = sprwor.spr_u2339__u251D_/* $VF was: spr⌹┝ */(sprpdja.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, (int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */());
      a.spr_u203C_ = (int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */();
      this.spr_u253A__u2540_/* $VF was: spr┺╀ */();
   }

   public static String spr_u322E__u20DE__u2540_/* $VF was: spr㈮⃞╀ */() {
      return spr_u2046_.size() == 0 ? "" : (String)spr_u2046_.get(0);
   }

   public sprklr spr_u215D__u251C_/* $VF was: spr⅝├ */() {
      sprklr a = new sprklr();
      a.spr_u2327__u2506_/* $VF was: spr⌧┆ */(this.spr_u2018_.spr_u2021_);
      a.spr_u2446__u2524_/* $VF was: spr⑆┤ */(this.spr_u2018_.spr_u00A9_);
      a.spr_u251E__u251C_/* $VF was: spr┞├ */(this.spr_u2018_.spr_u201C_);
      a.spr_u222E__u251D_/* $VF was: spr∮┝ */(this.spr_u2018_.spr_u2031_);
      a.spr_u251A__u2524_/* $VF was: spr┚┤ */(this.spr_u2018_.spr_u2022_);
      a.spr_u201C__u250E_/* $VF was: spr“┎ */(this.spr_u2121__u2540_/* $VF was: spr℡╀ */(sprcjr.spr_u2026_));
      a.spr_u2522__u2540_/* $VF was: spr┢╀ */(this.spr_u2121__u2540_/* $VF was: spr℡╀ */(sprcjr.spr_u2019_));
      a.spr_u2046__u2541_/* $VF was: spr⁆╁ */(this.spr_u2121__u2540_/* $VF was: spr℡╀ */(sprcjr.spr_u203C_));
      a.spr_u2157__u251D_/* $VF was: spr⅗┝ */(this.spr_u2510__u2541_/* $VF was: spr┐╁ */(sprcjr.spr_u201C_));
      a.spr_u253E__u2540_/* $VF was: spr┾╀ */(this.spr_u201D_.spr_u2046_);
      a.spr_u2506__u2540_/* $VF was: spr┆╀ */(Math.abs(this.spr_u201D_.spr_u2031_));
      a.spr_u2504__u2540_/* $VF was: spr┄╀ */(a.spr_u252F__u00AC_/* $VF was: spr┯¬ */() + a.spr_u258F__u00AC_/* $VF was: spr▏¬ */() + this.spr_u201D_.spr_u2018_);
      a.spr_u2524__u251C_/* $VF was: spr┤├ */((float)(-Math.atan2(this.spr_u201D_.spr_u203C_, this.spr_u201D_.spr_u00B6_) * 180.0 / Math.PI));
      a.spr_u2538__u2540_/* $VF was: spr┸╀ */(this.spr_u201D_.spr_u201C_);
      a.spr_u2247__u2507_/* $VF was: spr≇┇ */(this.spr_u2018_.spr_u2019_);
      a.spr_u2514__u2524_/* $VF was: spr└┤ */(this.spr_u2022_.spr_u2021_);
      a.spr_u2510__u2524_/* $VF was: spr┐┤ */(this.spr_u2022_.spr_u203C_);
      a.spr_u25A7__u251D_/* $VF was: spr▧┝ */(this.spr_u2022_.spr_uFEFF__u2014_);
      a.spr_u2547__u251C_/* $VF was: spr╇├ */(this.spr_u2022_.spr_u2020_);
      a.spr_u2511__u2524_/* $VF was: spr┑┤ */(this.spr_u2022_.spr_u2022_);
      a.spr_u2557__u2524_/* $VF was: spr╗┤ */(this.spr_u2022_.spr_u2031_);
      a.spr_u2243__u2513_/* $VF was: spr≃┓ */(this.spr_u2022_.spr_u2156__u00AE_/* $VF was: spr⅖® */());
      a.spr_u2502__u2524_/* $VF was: spr│┤ */(this.spr_u2022_.spr_uFE3C_);
      a.spr_u2555__u2540_/* $VF was: spr╕╀ */(this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("loca"));
      a.spr_u233E__u2541_/* $VF was: spr⌾╁ */(this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("glyf"));
      sprwor ax = this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("VDMX");
      a.spr_u2507__u2524_/* $VF was: spr┇┤ */(this.spr_u2018_.spr_u00AE_ == 0);
      a.spr_u2154__u2540_/* $VF was: spr⅔╀ */(this.spr_u21A0_.spr_u250F__u2540_/* $VF was: spr┏╀ */(this.spr_uFEFF__u2014_, a.spr_u2543__u250E_/* $VF was: spr╃┎ */()));
      a.spr_u258E__u2540_/* $VF was: spr▎╀ */(this.spr_u21A0_);
      a.spr_u253C__u2540_/* $VF was: spr┼╀ */(new sprijr(this.spr_u00AE_, this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("hdmx"), a.spr_u2440__u2506_/* $VF was: spr⑀┆ */().size() + 1));
      a.spr_u2517__u2540_/* $VF was: spr┗╀ */(this.spr_uFEFF__u2014_);
      sprwor axx;
      if ((axx = this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("CFF ")) != null) {
         a.spr_u2543__u2524_/* $VF was: spr╃┤ */(true);
         this.spr_u00AE_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(axx.spr_u2020_);
         a.spr_u2544__u2541_/* $VF was: spr╄╁ */(new sprwkr(this.spr_u00AE_).spr_u203C__u2526_/* $VF was: spr‼┦ */());
      }

      int i = 4;
      int j = 8;
      a.spr_u258C__u251C_/* $VF was: spr▌├ */((this.spr_u2022_.spr_u00AE_ & 65535 & i) != 0 && (this.spr_u2022_.spr_u00AE_ & 65535 & j) == 0);
      return a;
   }

   public static boolean spr_u2536__u2540_/* $VF was: spr┶╀ */() {
      return spr_u322E__u20DE__u2540_/* $VF was: spr㈮⃞╀ */() != null && spr_u322E__u20DE__u2540_/* $VF was: spr㈮⃞╀ */().length() > 0;
   }

   public sprdsp spr_u322B__u20E1__u2540_/* $VF was: spr㈫⃡╀ */(sprklr sprklr) {
      sprdsp sprdsp = new sprdsp();
      int i = sprklr.spr_u2526__u251C_/* $VF was: spr┦├ */().spr_uFE3C_ / 2;

      int a;
      for (int l1 = a = 0; l1 < i; l1 = ++a) {
         int ax = sprklr.spr_u2526__u251C_/* $VF was: spr┦├ */().spr_u00AC_[a];
         int l = sprklr.spr_u2526__u251C_/* $VF was: spr┦├ */().spr_u00B6_[a];

         int axx;
         for (int k1 = axx = ax; k1 <= l; k1 = axx) {
            int j1 = (char)axx;
            sprnir sprnir = sprklr.spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u2019__u2541_/* $VF was: spr’╁ */((char)j1);
            axx++;
            sprdsp.spr_u222B__u2514_/* $VF was: spr∫└ */(j1, sprnir.spr_u2520__u2507_/* $VF was: spr┠┇ */());
         }
      }

      return sprdsp;
   }

   public sprwor spr_u233B__u2524_/* $VF was: spr⌻┤ */(String s) {
      sprwor a;
      return (a = (sprwor)this.spr_u2023_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) == null ? null : a;
   }

   public void spr_u25A1__u251C_/* $VF was: spr□├ */() {
      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */("hhea");
      this.spr_u201D_ = new sprumr(this.spr_u00AE_);
   }

   public void spr_u2584__u2540_/* $VF was: spr▄╀ */() throws Exception {
      this.spr_u250B__u2540_/* $VF was: spr┋╀ */("head");
      this.spr_u2580__u2540_/* $VF was: spr▀╀ */("hhea", this.spr_u201D_.spr_u2523__u2524_/* $VF was: spr┣┤ */());
      this.spr_u2580__u2540_/* $VF was: spr▀╀ */("maxp", this.spr_u232D_.spr_u2523__u2524_/* $VF was: spr┣┤ */());
      this.spr_u2580__u2540_/* $VF was: spr▀╀ */("hmtx", this.spr_u201C_);
      this.spr_u250B__u2540_/* $VF was: spr┋╀ */("fpgm");
      this.spr_u250B__u2540_/* $VF was: spr┋╀ */("prep");
      this.spr_u250B__u2540_/* $VF was: spr┋╀ */("cvt ");
      this.spr_u2580__u2540_/* $VF was: spr▀╀ */("loca", this.spr_u203C_);
      this.spr_u2580__u2540_/* $VF was: spr▀╀ */("glyf", this.spr_u224C_);
   }

   public void spr_u215C__u2540_/* $VF was: spr⅜╀ */() {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u007f6~sn<:!\u007f2~sr<h:`<t'{?:;\u007f2~6hs|:h n}"));
      }

      if (this.spr_u232D_ == null) {
         throw new IllegalStateException(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("vs]r\u0018bW6JsYr\u0018{YnQ{M{\u0018fJy^\u007fTs\u0018pQdKb\u0016"));
      }

      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */("hmtx");
      this.spr_uFEFF__u2014_ = new sprgir(this.spr_u00AE_, this.spr_u201D_.spr_u00AE_ & 65535, this.spr_u232D_.spr_u2020_ & 65535);
   }

   public int spr_u2591__u2540_/* $VF was: spr░╀ */() {
      this.spr_u232C_.spr_u2536__u2517_/* $VF was: spr┶┗ */(65536);
      int i = spr_u00A7_.length;
      this.spr_u232C_.spr_u251B__u2517_/* $VF was: spr┛┗ */(i);
      int j = spr_u2122_[i];
      int a = (1 << j) * 16;
      this.spr_u232C_.spr_u251B__u2517_/* $VF was: spr┛┗ */(a);
      this.spr_u232C_.spr_u251B__u2517_/* $VF was: spr┛┗ */(j);
      int ax = i * 16 - a;
      this.spr_u232C_.spr_u251B__u2517_/* $VF was: spr┛┗ */(ax);
      int i1 = (int)this.spr_u232C_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + i * 16;

      int axx;
      for (int k1 = axx = 0; k1 < i; k1 = ++axx) {
         sprwor axxx;
         if ((axxx = this.spr_u233B__u2524_/* $VF was: spr⌻┤ */(spr_u00A7_[axx])) != null) {
            axxx.spr_u2590__u251C_/* $VF was: spr▐├ */(this.spr_u232C_);
         }
      }

      return i1;
   }

   public String spr_u2121__u2540_/* $VF was: spr℡╀ */(sprcjr sprcjr) {
      String a;
      if ((a = this.spr_u2510__u2541_/* $VF was: spr┐╁ */(sprcjr)) == null) {
         throw new IllegalStateException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("H6k&\u007f n6~s{st2w6: n!s=}sn;{'::ist<nsj!\u007f \u007f=nss=:'r6:5u=n}"));
      } else {
         return a;
      }
   }

   public void spr_u2109__u2540_/* $VF was: spr℉╀ */() {
      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */("cmap");
      this.spr_u21A0_ = new sprpnr(this.spr_u00AE_);
   }

   public static boolean spr_u25A2__u2540_/* $VF was: spr▢╀ */(String s, int i, String s1) throws Exception {
      sprklr a;
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = spr_u2554__u2540_/* $VF was: spr╔╀ */(s, i, false)).spr_u2543__u250E_/* $VF was: spr╃┎ */(), spr_u2540__u2541_/* $VF was: spr╀╁ */(s))) {
         return false;
      }

      int ax;
      for (int k = ax = 0; k < s1.length(); k = ++ax) {
         if (s1.charAt(ax) != '\n' && s1.charAt(ax) != '\r' && !a.spr_u2440__u2506_/* $VF was: spr⑀┆ */().containsKey(s1.charAt(ax))) {
            return false;
         }
      }

      return true;
   }

   public void spr_u215E__u251C_/* $VF was: spr⅞├ */() {
      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */("maxp");
      this.spr_u232D_ = new sprpqr(this.spr_u00AE_);
   }

   public spralq spr_u252A__u2540_/* $VF was: spr┪╀ */(sprklr sprklr, sprdsp sprdsp, int i) throws Exception {
      if (sprklr == null) {
         throw new NullPointerException("font");
      }

      if (sprdsp == null) {
         throw new NullPointerException(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("yTrlyvsOQToH~qx\\s@sK"));
      }

      long j = 0L;
      spreen spreen = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(sprklr.spr_u2509__u2021_/* $VF was: spr┉‡ */());

      try {
         this.spr_u00AE_ = new sprmzo(spreen);
         if (!sprklr.spr_u2509__u2021_/* $VF was: spr┉‡ */().toLowerCase().endsWith(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("'n0"))) {
            j = 0L;
            spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(j, 0);
            this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
            this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
            int j1 = this.spr_u2018_.spr_u00AE_ == 0 ? 1 : 0;
            return new sprsnr(this.spr_u00AE_, j1 != 0, this.spr_uFEFF__u2014_)
               .spr_u2243__u2541_/* $VF was: spr≃╁ */(this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("loca"), this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("glyf"), sprdsp, i);
         }

         long k = this.spr_u2545__u2540_/* $VF was: spr╅╀ */(this.spr_u00AE_);

         long a;
         for (long k1 = a = 0L; (k1 & 4294967295L) < (k & 4294967295L); k1 = ++a) {
            j = 12L + (a & 4294967295L) * 4L;
            spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(j, 0);
            spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(j = this.spr_u00AE_.spr_u00AC__u2518_/* $VF was: spr¬┘ */(), 0);
            this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
            this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
            Iterator ax = this.spr_u252D__u2541_/* $VF was: spr┭╁ */().values().iterator();

            while (ax.hasNext()) {
               if (((String)((spralq)ax.next()).get(4)).equals(sprklr.spr_u2543__u250E_/* $VF was: spr╃┎ */())) {
                  spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(j, 0);
                  this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
                  this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
                  int i1 = this.spr_u2018_.spr_u00AE_ == 0 ? 1 : 0;
                  return new sprsnr(this.spr_u00AE_, i1 != 0, this.spr_uFEFF__u2014_)
                     .spr_u2243__u2541_/* $VF was: spr≃╁ */(this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("loca"), this.spr_u233B__u2524_/* $VF was: spr⌻┤ */("glyf"), sprdsp, i);
               }
            }
         }
      } finally {
         if (spreen != null) {
            spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }

      return null;
   }

   public sprklr spr_u2026__u2541_/* $VF was: spr…╁ */(String s, String s1) throws Exception {
      long i = 0L;
      spr_u2020_ = s;
      spreen spreen = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s);

      try {
         this.spr_u00AE_ = new sprmzo(spreen);
         if (s.toLowerCase().endsWith(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lb["))) {
            long j = this.spr_u2545__u2540_/* $VF was: spr╅╀ */(this.spr_u00AE_);

            long a;
            for (long i1 = a = 0L; (i1 & 4294967295L) < (j & 4294967295L); i1 = ++a) {
               long l = 12L + (a & 4294967295L) * 4L;
               spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(l, 0);
               spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(i = this.spr_u00AE_.spr_u00AC__u2518_/* $VF was: spr¬┘ */(), 0);
               this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
               this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
               Iterator ax = this.spr_u252D__u2541_/* $VF was: spr┭╁ */().values().iterator();

               while (ax.hasNext()) {
                  if (((String)((spralq)ax.next()).get(4)).equals(s1)) {
                     spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
                     this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
                     this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
                     this.spr_u2516__u2524_/* $VF was: spr┖┤ */();
                     this.spr_u2515__u2524_/* $VF was: spr┕┤ */();
                     this.spr_u25A1__u251C_/* $VF was: spr□├ */();
                     this.spr_u215E__u251C_/* $VF was: spr⅞├ */();
                     this.spr_u215C__u2540_/* $VF was: spr⅜╀ */();
                     this.spr_u2109__u2540_/* $VF was: spr℉╀ */();
                     return this.spr_u215D__u251C_/* $VF was: spr⅝├ */();
                  }
               }
            }
         } else {
            i = 0L;
         }

         spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
         this.spr_u2539__u2540_/* $VF was: spr┹╀ */();
         this.spr_u253F__u2524_/* $VF was: spr┿┤ */();
         this.spr_u2516__u2524_/* $VF was: spr┖┤ */();
         this.spr_u2515__u2524_/* $VF was: spr┕┤ */();
         this.spr_u25A1__u251C_/* $VF was: spr□├ */();
         this.spr_u215E__u251C_/* $VF was: spr⅞├ */();
         this.spr_u215C__u2540_/* $VF was: spr⅜╀ */();
         this.spr_u2109__u2540_/* $VF was: spr℉╀ */();
         return this.spr_u215D__u251C_/* $VF was: spr⅝├ */();
      } finally {
         if (spreen != null) {
            spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static sprehr spr_u2444__u251F_/* $VF was: spr⑄┟ */(String s) throws Exception {
      sprehr sprehr = new sprehr(s);
      Iterator iterator = spr_u224B_.keySet().iterator();

      label44:
      while (true) {
         for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
            String a = (String)iterator.next();
            if (!a.substring(0, 0 + a.indexOf(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("0w"))).equals(s)) {
               continue label44;
            }

            String ax;
            String axx;
            int i = !sprznp.spr_u00A9__u252A_/* $VF was: spr©┪ */(axx = sprazia.spr_u2541__u2326__uFEFF__u2014_/* $VF was: spr╁⌦﻿— */(ax = (String)spr_u224B_.get(a)), ".ttf")
                  && !sprznp.spr_u00A9__u252A_/* $VF was: spr©┪ */(axx, sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("8Lb["))
                  && !sprznp.spr_u00A9__u252A_/* $VF was: spr©┪ */(axx, sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("4<n5"))
               ? 0
               : 1;
            if (i != 0) {
               sprzpr sprzpr = new sprzpr(false);

               try {
                  sprklr sprklr = sprzpr.spr_u2109__u251C_/* $VF was: spr℉├ */(ax, s);
                  sprehr.spr_u2547__u2540_/* $VF was: spr╇╀ */(sprklr);
               } catch (Exception exception) {
               }
               continue label44;
            }
         }

         return sprehr;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void spr_u2581__u2540_(com.spire.presentation.packages.sprklr arg0, com.spire.presentation.packages.sprdsp arg1, com.spire.presentation.packages.sprdsp arg2, com.spire.presentation.packages.spreen arg3, boolean arg4, boolean arg5) throws java.lang.Exception {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue2 = new java.lang.NullPointerException((java.lang.String)(("font")));
         throw recoveredValue2;
      }
      if (!(arg2 != null)) {
         java.lang.NullPointerException recoveredValue6 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprmcm.spr_u2156__u201C_((java.lang.String)(("yTrlyvsOQToH~qx\\s@sK"))))));
         throw recoveredValue6;
      }
      if (!(arg3 != null)) {
         java.lang.NullPointerException recoveredValue10 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("7i'I'h6{>"))))));
         throw recoveredValue10;
      }
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u2509__u2021_();
      com.spire.presentation.packages.sprgfja recoveredValue12 = com.spire.presentation.packages.sprbhja.spr_u203C__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue11));
      com.spire.presentation.packages.sprgfja recoveredValue13 = recoveredValue12;
      long recoveredValue189;
      int recoveredValue190;
      com.spire.presentation.packages.sprsnr recoveredValue191;
      int recoveredValue192;
      long recoveredValue193;
      tryExitrecoveredValue14: {
tryExitrecoveredValue15: {
try {
         com.spire.presentation.packages.sprmzo recoveredValue17 = new com.spire.presentation.packages.sprmzo((com.spire.presentation.packages.spreen)(recoveredValue13));
         ((com.spire.presentation.packages.sprzpr)(this)).spr_u00AE_ = recoveredValue17;
         long recoveredValue18 = 0L;
         java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u2509__u2021_();
         java.lang.String recoveredValue20 = ((java.lang.String)(recoveredValue19)).toLowerCase();
         java.lang.String recoveredValue21 = "Lb[";
         java.lang.String recoveredValue22 = com.spire.presentation.packages.sprmcm.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
         boolean recoveredValue23 = ((java.lang.String)(recoveredValue20)).endsWith((java.lang.String)(recoveredValue22));
         if ((recoveredValue23 ? 1 : 0) == 0) {
            long recoveredValue24 = 0L;
            long recoveredValue25 = ((com.spire.presentation.packages.spreen)(recoveredValue13)).spr_u2509__u2502_((long)(recoveredValue24), (int)(0));
            ((com.spire.presentation.packages.sprzpr)(this)).spr_u2539__u2540_();
            if ((arg5 ? 1 : 0) != 0) {
               java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u2509__u2021_();
               com.spire.presentation.packages.sprmvo.spr_u232B__u251A_((java.lang.String)(recoveredValue26), (com.spire.presentation.packages.spreen)(arg3));
               recoveredValue193 = (long)(recoveredValue24);
               break tryExitrecoveredValue15;
            } else {
               boolean recoveredValue28 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u222B__u2510_();
               if ((recoveredValue28 ? 1 : 0) == 0) {
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u253F__u2524_();
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u25A1__u251C_();
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u215E__u251C_();
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u215C__u2540_();
                  joinrecoveredValue29: {
            if ((arg4 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue29;
                  } else {
                     ((com.spire.presentation.packages.sprzpr)(this)).spr_u2109__u2540_();
                     this.spr_u2556__u2524_();
                     
                     break joinrecoveredValue29;
                  }
                  }
                  com.spire.presentation.packages.sprxlr recoveredValue32 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u2018_;
                  short recoveredValue33 = ((com.spire.presentation.packages.sprxlr)(recoveredValue32)).spr_u00AE_;
                  int recoveredValue37;
                  joinrecoveredValue34: {
            if (recoveredValue33 != 0) {
                     recoveredValue37 = (int)(0);
                     break joinrecoveredValue34;
                  } else {
                     recoveredValue37 = (int)(1);
                     break joinrecoveredValue34;
                  }
                  }
                  int recoveredValue38 = recoveredValue37;
                  com.spire.presentation.packages.sprsnr recoveredValue42 = new com.spire.presentation.packages.sprsnr((com.spire.presentation.packages.sprmzo)((((com.spire.presentation.packages.sprzpr)(this)).spr_u00AE_)), (boolean)(((recoveredValue38 & 1) != 0)), (com.spire.presentation.packages.sprgir)((((com.spire.presentation.packages.sprzpr)(this)).spr_uFEFF__u2014_)));
                  com.spire.presentation.packages.sprsnr recoveredValue43 = recoveredValue42;
                  java.lang.String recoveredValue44 = "loca";
                  com.spire.presentation.packages.sprwor recoveredValue45 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u233B__u2524_((java.lang.String)(recoveredValue44));
                  java.lang.String recoveredValue46 = "glyf";
                  com.spire.presentation.packages.sprwor recoveredValue47 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u233B__u2524_((java.lang.String)(recoveredValue46));
                  int recoveredValue48 = ((com.spire.presentation.packages.sprsnr)(recoveredValue42)).spr_u2242__u2541_((com.spire.presentation.packages.sprwor)(recoveredValue45), (com.spire.presentation.packages.sprwor)(recoveredValue47), (com.spire.presentation.packages.sprdsp)(arg2));
                  int recoveredValue49 = recoveredValue48;
                  int recoveredValue50 = (recoveredValue48 & 65535);
                  int recoveredValue51 = ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u2593__u00AC_();
                  if (!(recoveredValue50 == recoveredValue51)) {
                     java.lang.IllegalStateException recoveredValue55 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("\u0006t6b#\u007f0n6~so \u007f7:4v*j;isy<o=nr"))))));
                     throw recoveredValue55;
                  }
                  com.spire.presentation.packages.sprpdja recoveredValue56 = ((com.spire.presentation.packages.sprsnr)(recoveredValue43)).spr_u2120__u251D_();
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u203C_ = recoveredValue56;
                  com.spire.presentation.packages.sprpdja recoveredValue57 = ((com.spire.presentation.packages.sprsnr)(recoveredValue43)).spr_u00AE__u2525_();
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u224C_ = recoveredValue57;
                  com.spire.presentation.packages.sprpdja recoveredValue58 = ((com.spire.presentation.packages.sprsnr)(recoveredValue43)).spr_u2589__u2524_();
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u201C_ = recoveredValue58;
                  com.spire.presentation.packages.sprpqr recoveredValue59 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232D_;
                  ((com.spire.presentation.packages.sprpqr)(recoveredValue59)).spr_u2020_ = recoveredValue49;
                  com.spire.presentation.packages.sprumr recoveredValue60 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.sprumr)(recoveredValue60)).spr_u00AE_ = recoveredValue49;
                  joinrecoveredValue61: {
            if ((arg4 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue61;
                  } else {
                     com.spire.presentation.packages.sprpnr recoveredValue63 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u21A0_;
                     ((com.spire.presentation.packages.sprpnr)(recoveredValue63)).spr_u215F__u2524_((com.spire.presentation.packages.sprdsp)(arg1));
                     com.spire.presentation.packages.sprhjr recoveredValue64 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u222E_;
                     ((com.spire.presentation.packages.sprhjr)(recoveredValue64)).spr_u215F__u2524_((com.spire.presentation.packages.sprdsp)(arg2));
                     
                     break joinrecoveredValue61;
                  }
                  }
                  this.spr_u2507__u2541_((boolean)(arg4), (com.spire.presentation.packages.spreen)(arg3));
                  recoveredValue189 = (long)(recoveredValue24);
recoveredValue190 = (int)(recoveredValue38);
recoveredValue191 = (com.spire.presentation.packages.sprsnr)(recoveredValue43);
recoveredValue192 = (int)(recoveredValue49);
                  break tryExitrecoveredValue14;
               } else {
                  java.lang.String recoveredValue67 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u2509__u2021_();
                  com.spire.presentation.packages.sprmvo.spr_u232B__u251A_((java.lang.String)(recoveredValue67), (com.spire.presentation.packages.spreen)(arg3));
                  recoveredValue193 = (long)(recoveredValue24);
                  break tryExitrecoveredValue15;
               }
            }
         } else {
            com.spire.presentation.packages.sprmzo recoveredValue69 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u00AE_;
            long recoveredValue70 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u2545__u2540_((com.spire.presentation.packages.sprmzo)(recoveredValue69));
            long recoveredValue71 = recoveredValue70;
            long recoveredValue72 = 0L;
            long recoveredValue73 = (long)(recoveredValue18);
            long recoveredValue74 = (long)(recoveredValue72);
            long recoveredValue75 = (long)(0L);
            looprecoveredValue76: while (true) {
               long recoveredValue77 = (recoveredValue75 & 4294967295L);
               long recoveredValue78 = (recoveredValue71 & 4294967295L);
               int recoveredValue79 = (recoveredValue77 > recoveredValue78 ? 1 : recoveredValue77 == recoveredValue78 ? 0 : -1);
               if (recoveredValue79 >= 0) {
                  long recoveredValue80 = ((com.spire.presentation.packages.spreen)(recoveredValue13)).spr_u2509__u2502_((long)(recoveredValue73), (int)(0));
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u2539__u2540_();
                  if ((arg5 ? 1 : 0) != 0) {
                     java.lang.String recoveredValue81 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u2509__u2021_();
                     com.spire.presentation.packages.sprmvo.spr_u232B__u251A_((java.lang.String)(recoveredValue81), (com.spire.presentation.packages.spreen)(arg3));
                     recoveredValue193 = (long)(recoveredValue73);
                     break tryExitrecoveredValue15;
                  } else {
                     boolean recoveredValue83 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u222B__u2510_();
                     if ((recoveredValue83 ? 1 : 0) == 0) {
                        ((com.spire.presentation.packages.sprzpr)(this)).spr_u253F__u2524_();
                        ((com.spire.presentation.packages.sprzpr)(this)).spr_u25A1__u251C_();
                        ((com.spire.presentation.packages.sprzpr)(this)).spr_u215E__u251C_();
                        ((com.spire.presentation.packages.sprzpr)(this)).spr_u215C__u2540_();
                        joinrecoveredValue84: {
                  if ((arg4 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue84;
                        } else {
                           ((com.spire.presentation.packages.sprzpr)(this)).spr_u2109__u2540_();
                           this.spr_u2556__u2524_();
                           
                           break joinrecoveredValue84;
                        }
                        }
                        com.spire.presentation.packages.sprxlr recoveredValue87 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u2018_;
                        short recoveredValue88 = ((com.spire.presentation.packages.sprxlr)(recoveredValue87)).spr_u00AE_;
                        int recoveredValue92;
                        joinrecoveredValue89: {
                  if (recoveredValue88 != 0) {
                           recoveredValue92 = (int)(0);
                           break joinrecoveredValue89;
                        } else {
                           recoveredValue92 = (int)(1);
                           break joinrecoveredValue89;
                        }
                        }
                        int recoveredValue93 = recoveredValue92;
                        com.spire.presentation.packages.sprsnr recoveredValue97 = new com.spire.presentation.packages.sprsnr((com.spire.presentation.packages.sprmzo)((((com.spire.presentation.packages.sprzpr)(this)).spr_u00AE_)), (boolean)(((recoveredValue93 & 1) != 0)), (com.spire.presentation.packages.sprgir)((((com.spire.presentation.packages.sprzpr)(this)).spr_uFEFF__u2014_)));
                        com.spire.presentation.packages.sprsnr recoveredValue98 = recoveredValue97;
                        java.lang.String recoveredValue99 = "loca";
                        com.spire.presentation.packages.sprwor recoveredValue100 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u233B__u2524_((java.lang.String)(recoveredValue99));
                        java.lang.String recoveredValue101 = "glyf";
                        com.spire.presentation.packages.sprwor recoveredValue102 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u233B__u2524_((java.lang.String)(recoveredValue101));
                        int recoveredValue103 = ((com.spire.presentation.packages.sprsnr)(recoveredValue97)).spr_u2242__u2541_((com.spire.presentation.packages.sprwor)(recoveredValue100), (com.spire.presentation.packages.sprwor)(recoveredValue102), (com.spire.presentation.packages.sprdsp)(arg2));
                        int recoveredValue104 = recoveredValue103;
                        int recoveredValue105 = (recoveredValue103 & 65535);
                        int recoveredValue106 = ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u2593__u00AC_();
                        if (!(recoveredValue105 == recoveredValue106)) {
                           java.lang.IllegalStateException recoveredValue110 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("\u0006t6b#\u007f0n6~so \u007f7:4v*j;isy<o=nr"))))));
                           throw recoveredValue110;
                        }
                        com.spire.presentation.packages.sprpdja recoveredValue111 = ((com.spire.presentation.packages.sprsnr)(recoveredValue98)).spr_u2120__u251D_();
                        ((com.spire.presentation.packages.sprzpr)(this)).spr_u203C_ = recoveredValue111;
                        com.spire.presentation.packages.sprpdja recoveredValue112 = ((com.spire.presentation.packages.sprsnr)(recoveredValue98)).spr_u00AE__u2525_();
                        ((com.spire.presentation.packages.sprzpr)(this)).spr_u224C_ = recoveredValue112;
                        com.spire.presentation.packages.sprpdja recoveredValue113 = ((com.spire.presentation.packages.sprsnr)(recoveredValue98)).spr_u2589__u2524_();
                        ((com.spire.presentation.packages.sprzpr)(this)).spr_u201C_ = recoveredValue113;
                        com.spire.presentation.packages.sprpqr recoveredValue114 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232D_;
                        ((com.spire.presentation.packages.sprpqr)(recoveredValue114)).spr_u2020_ = recoveredValue104;
                        com.spire.presentation.packages.sprumr recoveredValue115 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u201D_;
                        ((com.spire.presentation.packages.sprumr)(recoveredValue115)).spr_u00AE_ = recoveredValue104;
                        joinrecoveredValue116: {
                  if ((arg4 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue116;
                        } else {
                           com.spire.presentation.packages.sprpnr recoveredValue118 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u21A0_;
                           ((com.spire.presentation.packages.sprpnr)(recoveredValue118)).spr_u215F__u2524_((com.spire.presentation.packages.sprdsp)(arg1));
                           com.spire.presentation.packages.sprhjr recoveredValue119 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u222E_;
                           ((com.spire.presentation.packages.sprhjr)(recoveredValue119)).spr_u215F__u2524_((com.spire.presentation.packages.sprdsp)(arg2));
                           
                           break joinrecoveredValue116;
                        }
                        }
                        this.spr_u2507__u2541_((boolean)(arg4), (com.spire.presentation.packages.spreen)(arg3));
                        recoveredValue189 = (long)(recoveredValue73);
recoveredValue190 = (int)(recoveredValue93);
recoveredValue191 = (com.spire.presentation.packages.sprsnr)(recoveredValue98);
recoveredValue192 = (int)(recoveredValue104);
                        break tryExitrecoveredValue14;
                     } else {
                        java.lang.String recoveredValue122 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u2509__u2021_();
                        com.spire.presentation.packages.sprmvo.spr_u232B__u251A_((java.lang.String)(recoveredValue122), (com.spire.presentation.packages.spreen)(arg3));
                        recoveredValue193 = (long)(recoveredValue73);
                        break tryExitrecoveredValue15;
                     }
                  }
               } else {
                  long recoveredValue124 = (recoveredValue74 & 4294967295L);
                  long recoveredValue125 = (recoveredValue124 * 4L);
                  long recoveredValue126 = (12L + recoveredValue125);
                  long recoveredValue127 = recoveredValue126;
                  long recoveredValue128 = ((com.spire.presentation.packages.spreen)(recoveredValue13)).spr_u2509__u2502_((long)(recoveredValue127), (int)(0));
                  com.spire.presentation.packages.sprmzo recoveredValue129 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u00AE_;
                  long recoveredValue130 = ((com.spire.presentation.packages.sprmzo)(recoveredValue129)).spr_u00AC__u2518_();
                  long recoveredValue131 = recoveredValue130;
                  long recoveredValue132 = ((com.spire.presentation.packages.spreen)(recoveredValue13)).spr_u2509__u2502_((long)(recoveredValue130), (int)(0));
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u2539__u2540_();
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u253F__u2524_();
                  ((com.spire.presentation.packages.sprzpr)(this)).spr_u2516__u2524_();
                  com.spire.presentation.packages.spralq recoveredValue133 = ((com.spire.presentation.packages.sprzpr)(this)).spr_uFE3B_;
                  java.lang.Integer recoveredValue134 = java.lang.Integer.valueOf((int)(4));
                  java.lang.Object recoveredValue135 = ((com.spire.presentation.packages.spralq)(recoveredValue133)).get((java.lang.Object)(recoveredValue134));
                  java.lang.String recoveredValue136 = (java.lang.String)((java.lang.Object)(recoveredValue135));
                  java.lang.String recoveredValue137 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u2543__u250E_();
                  boolean recoveredValue138 = ((java.lang.String)(recoveredValue136)).equals((java.lang.Object)(recoveredValue137));
                  if ((recoveredValue138 ? 1 : 0) == 0) {
                     long recoveredValue139 = (recoveredValue74 + 1L);
                     long recoveredValue140 = recoveredValue139;
                     long recoveredValue141 = (long)(recoveredValue131);
                     long recoveredValue142 = (long)(recoveredValue140);
                     long recoveredValue143 = (long)(recoveredValue139);
                     recoveredValue73 = recoveredValue141;
                     recoveredValue74 = recoveredValue142;
                     recoveredValue75 = recoveredValue143;
                     continue looprecoveredValue76;
                  } else {
                     long recoveredValue144 = ((com.spire.presentation.packages.spreen)(recoveredValue13)).spr_u2509__u2502_((long)(recoveredValue131), (int)(0));
                     ((com.spire.presentation.packages.sprzpr)(this)).spr_u2539__u2540_();
                     if ((arg5 ? 1 : 0) != 0) {
                        java.lang.String recoveredValue145 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u2509__u2021_();
                        com.spire.presentation.packages.sprmvo.spr_u232B__u251A_((java.lang.String)(recoveredValue145), (com.spire.presentation.packages.spreen)(arg3));
                        recoveredValue193 = (long)(recoveredValue131);
                        break tryExitrecoveredValue15;
                     } else {
                        boolean recoveredValue147 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u222B__u2510_();
                        if ((recoveredValue147 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprzpr)(this)).spr_u253F__u2524_();
                           ((com.spire.presentation.packages.sprzpr)(this)).spr_u25A1__u251C_();
                           ((com.spire.presentation.packages.sprzpr)(this)).spr_u215E__u251C_();
                           ((com.spire.presentation.packages.sprzpr)(this)).spr_u215C__u2540_();
                           joinrecoveredValue148: {
                     if ((arg4 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue148;
                           } else {
                              ((com.spire.presentation.packages.sprzpr)(this)).spr_u2109__u2540_();
                              this.spr_u2556__u2524_();
                              
                              break joinrecoveredValue148;
                           }
                           }
                           com.spire.presentation.packages.sprxlr recoveredValue151 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u2018_;
                           short recoveredValue152 = ((com.spire.presentation.packages.sprxlr)(recoveredValue151)).spr_u00AE_;
                           int recoveredValue156;
                           joinrecoveredValue153: {
                     if (recoveredValue152 != 0) {
                              recoveredValue156 = (int)(0);
                              break joinrecoveredValue153;
                           } else {
                              recoveredValue156 = (int)(1);
                              break joinrecoveredValue153;
                           }
                           }
                           int recoveredValue157 = recoveredValue156;
                           com.spire.presentation.packages.sprsnr recoveredValue161 = new com.spire.presentation.packages.sprsnr((com.spire.presentation.packages.sprmzo)((((com.spire.presentation.packages.sprzpr)(this)).spr_u00AE_)), (boolean)(((recoveredValue157 & 1) != 0)), (com.spire.presentation.packages.sprgir)((((com.spire.presentation.packages.sprzpr)(this)).spr_uFEFF__u2014_)));
                           com.spire.presentation.packages.sprsnr recoveredValue162 = recoveredValue161;
                           java.lang.String recoveredValue163 = "loca";
                           com.spire.presentation.packages.sprwor recoveredValue164 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u233B__u2524_((java.lang.String)(recoveredValue163));
                           java.lang.String recoveredValue165 = "glyf";
                           com.spire.presentation.packages.sprwor recoveredValue166 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u233B__u2524_((java.lang.String)(recoveredValue165));
                           int recoveredValue167 = ((com.spire.presentation.packages.sprsnr)(recoveredValue161)).spr_u2242__u2541_((com.spire.presentation.packages.sprwor)(recoveredValue164), (com.spire.presentation.packages.sprwor)(recoveredValue166), (com.spire.presentation.packages.sprdsp)(arg2));
                           int recoveredValue168 = recoveredValue167;
                           int recoveredValue169 = (recoveredValue167 & 65535);
                           int recoveredValue170 = ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u2593__u00AC_();
                           if (!(recoveredValue169 == recoveredValue170)) {
                              java.lang.IllegalStateException recoveredValue174 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("\u0006t6b#\u007f0n6~so \u007f7:4v*j;isy<o=nr"))))));
                              throw recoveredValue174;
                           }
                           com.spire.presentation.packages.sprpdja recoveredValue175 = ((com.spire.presentation.packages.sprsnr)(recoveredValue162)).spr_u2120__u251D_();
                           ((com.spire.presentation.packages.sprzpr)(this)).spr_u203C_ = recoveredValue175;
                           com.spire.presentation.packages.sprpdja recoveredValue176 = ((com.spire.presentation.packages.sprsnr)(recoveredValue162)).spr_u00AE__u2525_();
                           ((com.spire.presentation.packages.sprzpr)(this)).spr_u224C_ = recoveredValue176;
                           com.spire.presentation.packages.sprpdja recoveredValue177 = ((com.spire.presentation.packages.sprsnr)(recoveredValue162)).spr_u2589__u2524_();
                           ((com.spire.presentation.packages.sprzpr)(this)).spr_u201C_ = recoveredValue177;
                           com.spire.presentation.packages.sprpqr recoveredValue178 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232D_;
                           ((com.spire.presentation.packages.sprpqr)(recoveredValue178)).spr_u2020_ = recoveredValue168;
                           com.spire.presentation.packages.sprumr recoveredValue179 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u201D_;
                           ((com.spire.presentation.packages.sprumr)(recoveredValue179)).spr_u00AE_ = recoveredValue168;
                           joinrecoveredValue180: {
                     if ((arg4 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue180;
                           } else {
                              com.spire.presentation.packages.sprpnr recoveredValue182 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u21A0_;
                              ((com.spire.presentation.packages.sprpnr)(recoveredValue182)).spr_u215F__u2524_((com.spire.presentation.packages.sprdsp)(arg1));
                              com.spire.presentation.packages.sprhjr recoveredValue183 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u222E_;
                              ((com.spire.presentation.packages.sprhjr)(recoveredValue183)).spr_u215F__u2524_((com.spire.presentation.packages.sprdsp)(arg2));
                              
                              break joinrecoveredValue180;
                           }
                           }
                           this.spr_u2507__u2541_((boolean)(arg4), (com.spire.presentation.packages.spreen)(arg3));
                           recoveredValue189 = (long)(recoveredValue131);
recoveredValue190 = (int)(recoveredValue157);
recoveredValue191 = (com.spire.presentation.packages.sprsnr)(recoveredValue162);
recoveredValue192 = (int)(recoveredValue168);
                           break tryExitrecoveredValue14;
                        } else {
                           java.lang.String recoveredValue186 = ((com.spire.presentation.packages.sprklr)(arg0)).spr_u2509__u2021_();
                           com.spire.presentation.packages.sprmvo.spr_u232B__u251A_((java.lang.String)(recoveredValue186), (com.spire.presentation.packages.spreen)(arg3));
                           recoveredValue193 = (long)(recoveredValue131);
                           break tryExitrecoveredValue15;
                        }
                     }
                  }
               }
            }
         }
      } catch (java.lang.Throwable recoveredValue188) {
         if (recoveredValue13 == null) {
            throw recoveredValue188;
         } else {
            ((com.spire.presentation.packages.spreen)(recoveredValue13)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue188;
         }
      }
      }
      if (!(recoveredValue13 == null)) {
         ((com.spire.presentation.packages.spreen)(recoveredValue13)).spr_u222C__uFEFF__u2014_();
         return;
      }
      return;

      }
      if (!(recoveredValue13 == null)) {
         ((com.spire.presentation.packages.spreen)(recoveredValue13)).spr_u222C__uFEFF__u2014_();
         return;
      }
      return;

   }


   public static sprklr spr_u2515__u2540_/* $VF was: spr┕╀ */(String s, int i, boolean j) throws Exception {
      sprehr a;
      synchronized (spr_u2019_) {
         if ((a = (sprehr)spr_u2019_.get(s)) == null) {
            if ((a = spr_u2444__u251F_/* $VF was: spr⑄┟ */(s)) == null) {
               return null;
            }

            spr_u2019_.put(s, a);
         }
      }

      return a.spr_u3180__u251C_/* $VF was: sprㆀ├ */(i, (boolean)j);
   }

   private void spr_u2507__u2541_(boolean arg0, com.spire.presentation.packages.spreen arg1) throws java.lang.Exception {
      com.spire.presentation.packages.sprruo recoveredValue1 = new com.spire.presentation.packages.sprruo((com.spire.presentation.packages.spreen)(arg1));
      this.spr_u232C_ = recoveredValue1;
      int recoveredValue2 = this.spr_u258C__u2540_((boolean)(arg0));
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprruo recoveredValue4 = this.spr_u232C_;
      com.spire.presentation.packages.spreen recoveredValue5 = ((com.spire.presentation.packages.sprruo)(recoveredValue4)).spr_u251A__u250B_();
      long recoveredValue6 = (long)(recoveredValue3);
      ((com.spire.presentation.packages.spreen)(recoveredValue5)).spr_u25CF__u2501_((long)(recoveredValue6));
      this.spr_u2522__u2541_((boolean)(arg0));
      com.spire.presentation.packages.sprruo recoveredValue7 = this.spr_u232C_;
      com.spire.presentation.packages.spreen recoveredValue8 = ((com.spire.presentation.packages.sprruo)(recoveredValue7)).spr_u251A__u250B_();
      ((com.spire.presentation.packages.spreen)(recoveredValue8)).spr_u25CF__u2501_((long)(0L));
      int recoveredValue9 = this.spr_u258C__u2540_((boolean)(arg0));
      return;
   }

   private void spr_u2556__u2524_() {
      java.lang.String recoveredValue0 = "post";
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u2046__u251D_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprhjr recoveredValue3 = new com.spire.presentation.packages.sprhjr((com.spire.presentation.packages.sprmzo)((((com.spire.presentation.packages.sprzpr)(this)).spr_u00AE_)));
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u222E_ = recoveredValue3;
      return;
   }

   private void spr_u2522__u2541_(boolean arg0) throws java.lang.Exception {
      java.lang.String recoveredValue0 = "glyf";
      java.lang.String recoveredValue1 = "loca";
      java.lang.String recoveredValue2 = "cvt ";
      java.lang.String recoveredValue3 = "prep";
      java.lang.String recoveredValue4 = "fpgm";
      java.lang.String recoveredValue5 = "hmtx";
      java.lang.String recoveredValue6 = "maxp";
      java.lang.String recoveredValue7 = "hhea";
      java.lang.String recoveredValue8 = "head";
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u250B__u2540_((java.lang.String)(recoveredValue8));
      com.spire.presentation.packages.sprumr recoveredValue9 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u201D_;
      com.spire.presentation.packages.sprpdja recoveredValue10 = ((com.spire.presentation.packages.sprumr)(recoveredValue9)).spr_u2523__u2524_();
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u2580__u2540_((java.lang.String)(recoveredValue7), (com.spire.presentation.packages.sprpdja)(recoveredValue10));
      com.spire.presentation.packages.sprpqr recoveredValue11 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232D_;
      com.spire.presentation.packages.sprpdja recoveredValue12 = ((com.spire.presentation.packages.sprpqr)(recoveredValue11)).spr_u2523__u2524_();
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u2580__u2540_((java.lang.String)(recoveredValue6), (com.spire.presentation.packages.sprpdja)(recoveredValue12));
      com.spire.presentation.packages.sprpdja recoveredValue13 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u201C_;
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u2580__u2540_((java.lang.String)(recoveredValue5), (com.spire.presentation.packages.sprpdja)(recoveredValue13));
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u250B__u2540_((java.lang.String)(recoveredValue4));
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u250B__u2540_((java.lang.String)(recoveredValue3));
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u250B__u2540_((java.lang.String)(recoveredValue2));
      com.spire.presentation.packages.sprpdja recoveredValue14 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u203C_;
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u2580__u2540_((java.lang.String)(recoveredValue1), (com.spire.presentation.packages.sprpdja)(recoveredValue14));
      com.spire.presentation.packages.sprpdja recoveredValue15 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u224C_;
      ((com.spire.presentation.packages.sprzpr)(this)).spr_u2580__u2540_((java.lang.String)(recoveredValue0), (com.spire.presentation.packages.sprpdja)(recoveredValue15));
      if ((arg0 ? 1 : 0) == 0) {
         return;
      } else {
         java.lang.String recoveredValue16 = "post";
         java.lang.String recoveredValue17 = "cmap";
         java.lang.String recoveredValue18 = "name";
         java.lang.String recoveredValue19 = "OS/2";
         ((com.spire.presentation.packages.sprzpr)(this)).spr_u250B__u2540_((java.lang.String)(recoveredValue19));
         ((com.spire.presentation.packages.sprzpr)(this)).spr_u250B__u2540_((java.lang.String)(recoveredValue18));
         com.spire.presentation.packages.sprpnr recoveredValue20 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u21A0_;
         com.spire.presentation.packages.sprpdja recoveredValue21 = ((com.spire.presentation.packages.sprpnr)(recoveredValue20)).spr_u2523__u2524_();
         ((com.spire.presentation.packages.sprzpr)(this)).spr_u2580__u2540_((java.lang.String)(recoveredValue17), (com.spire.presentation.packages.sprpdja)(recoveredValue21));
         com.spire.presentation.packages.sprhjr recoveredValue22 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u222E_;
         com.spire.presentation.packages.sprpdja recoveredValue23 = ((com.spire.presentation.packages.sprhjr)(recoveredValue22)).spr_u2523__u2524_();
         ((com.spire.presentation.packages.sprzpr)(this)).spr_u2580__u2540_((java.lang.String)(recoveredValue16), (com.spire.presentation.packages.sprpdja)(recoveredValue23));
         return;
      }
   }

   private int spr_u258C__u2540_(boolean arg0) {
      com.spire.presentation.packages.sprruo recoveredValue0 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
      ((com.spire.presentation.packages.sprruo)(recoveredValue0)).spr_u2536__u2517_((int)(65536));
      com.spire.presentation.packages.sprwvn recoveredValue2 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue3 = recoveredValue2;
      java.lang.String[] recoveredValue4 = com.spire.presentation.packages.sprzpr.spr_u00A7_;
      this.spr_u251F__u2540_((java.lang.String[])(recoveredValue4), (com.spire.presentation.packages.sprwvn)(recoveredValue3));
      if ((arg0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprruo recoveredValue5 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
         short recoveredValue7 = (short)(recoveredValue6);
         ((com.spire.presentation.packages.sprruo)(recoveredValue5)).spr_u2501__u2517_((int)(recoveredValue7));
         int[] recoveredValue8 = com.spire.presentation.packages.sprzpr.spr_u2122_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
         int recoveredValue10 = recoveredValue8[recoveredValue9];
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = (1 << recoveredValue11);
         int recoveredValue13 = (recoveredValue12 * 16);
         int recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprruo recoveredValue15 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         short recoveredValue16 = (short)(recoveredValue14);
         ((com.spire.presentation.packages.sprruo)(recoveredValue15)).spr_u2501__u2517_((int)(recoveredValue16));
         com.spire.presentation.packages.sprruo recoveredValue17 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         short recoveredValue18 = (short)(recoveredValue11);
         ((com.spire.presentation.packages.sprruo)(recoveredValue17)).spr_u2501__u2517_((int)(recoveredValue18));
         int recoveredValue19 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
         int recoveredValue20 = (recoveredValue19 * 16);
         int recoveredValue21 = (recoveredValue20 - recoveredValue14);
         int recoveredValue22 = recoveredValue21;
         com.spire.presentation.packages.sprruo recoveredValue23 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         short recoveredValue24 = (short)(recoveredValue22);
         ((com.spire.presentation.packages.sprruo)(recoveredValue23)).spr_u2501__u2517_((int)(recoveredValue24));
         com.spire.presentation.packages.sprruo recoveredValue25 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         com.spire.presentation.packages.spreen recoveredValue26 = ((com.spire.presentation.packages.sprruo)(recoveredValue25)).spr_u251A__u250B_();
         long recoveredValue27 = ((com.spire.presentation.packages.spreen)(recoveredValue26)).spr_u25A6_();
         int recoveredValue28 = (int)(recoveredValue27);
         int recoveredValue29 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
         int recoveredValue30 = (recoveredValue29 * 16);
         int recoveredValue31 = (recoveredValue28 + recoveredValue30);
         int recoveredValue32 = recoveredValue31;
         java.util.Iterator recoveredValue33 = ((java.lang.Iterable)(recoveredValue3)).iterator();
         java.util.Iterator recoveredValue34 = recoveredValue33;
         java.util.Iterator recoveredValue35 = (java.util.Iterator)(recoveredValue33);
         looprecoveredValue36: while (true) {
            boolean recoveredValue37 = ((java.util.Iterator)(recoveredValue35)).hasNext();
            if ((recoveredValue37 ? 1 : 0) == 0) {
               return (int)(recoveredValue32);
            } else {
               java.lang.Object recoveredValue38 = ((java.util.Iterator)(recoveredValue34)).next();
               com.spire.presentation.packages.sprwor recoveredValue39 = (com.spire.presentation.packages.sprwor)(recoveredValue38);
               com.spire.presentation.packages.sprruo recoveredValue40 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
               ((com.spire.presentation.packages.sprwor)(recoveredValue39)).spr_u2590__u251C_((com.spire.presentation.packages.sprruo)(recoveredValue40));
               java.util.Iterator recoveredValue41 = (java.util.Iterator)(recoveredValue34);
               recoveredValue35 = recoveredValue41;
               continue looprecoveredValue36;
            }
         }
      } else {
         java.lang.String[] recoveredValue42 = com.spire.presentation.packages.sprzpr.spr_u00B6_;
         this.spr_u251F__u2540_((java.lang.String[])(recoveredValue42), (com.spire.presentation.packages.sprwvn)(recoveredValue3));
         com.spire.presentation.packages.sprruo recoveredValue43 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         int recoveredValue44 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
         short recoveredValue45 = (short)(recoveredValue44);
         ((com.spire.presentation.packages.sprruo)(recoveredValue43)).spr_u2501__u2517_((int)(recoveredValue45));
         int[] recoveredValue46 = com.spire.presentation.packages.sprzpr.spr_u2122_;
         int recoveredValue47 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
         int recoveredValue48 = recoveredValue46[recoveredValue47];
         int recoveredValue49 = recoveredValue48;
         int recoveredValue50 = (1 << recoveredValue49);
         int recoveredValue51 = (recoveredValue50 * 16);
         int recoveredValue52 = recoveredValue51;
         com.spire.presentation.packages.sprruo recoveredValue53 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         short recoveredValue54 = (short)(recoveredValue52);
         ((com.spire.presentation.packages.sprruo)(recoveredValue53)).spr_u2501__u2517_((int)(recoveredValue54));
         com.spire.presentation.packages.sprruo recoveredValue55 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         short recoveredValue56 = (short)(recoveredValue49);
         ((com.spire.presentation.packages.sprruo)(recoveredValue55)).spr_u2501__u2517_((int)(recoveredValue56));
         int recoveredValue57 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
         int recoveredValue58 = (recoveredValue57 * 16);
         int recoveredValue59 = (recoveredValue58 - recoveredValue52);
         int recoveredValue60 = recoveredValue59;
         com.spire.presentation.packages.sprruo recoveredValue61 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         short recoveredValue62 = (short)(recoveredValue60);
         ((com.spire.presentation.packages.sprruo)(recoveredValue61)).spr_u2501__u2517_((int)(recoveredValue62));
         com.spire.presentation.packages.sprruo recoveredValue63 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
         com.spire.presentation.packages.spreen recoveredValue64 = ((com.spire.presentation.packages.sprruo)(recoveredValue63)).spr_u251A__u250B_();
         long recoveredValue65 = ((com.spire.presentation.packages.spreen)(recoveredValue64)).spr_u25A6_();
         int recoveredValue66 = (int)(recoveredValue65);
         int recoveredValue67 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
         int recoveredValue68 = (recoveredValue67 * 16);
         int recoveredValue69 = (recoveredValue66 + recoveredValue68);
         int recoveredValue70 = recoveredValue69;
         java.util.Iterator recoveredValue71 = ((java.lang.Iterable)(recoveredValue3)).iterator();
         java.util.Iterator recoveredValue72 = recoveredValue71;
         java.util.Iterator recoveredValue73 = (java.util.Iterator)(recoveredValue71);
         looprecoveredValue74: while (true) {
            boolean recoveredValue75 = ((java.util.Iterator)(recoveredValue73)).hasNext();
            if ((recoveredValue75 ? 1 : 0) == 0) {
               return (int)(recoveredValue70);
            } else {
               java.lang.Object recoveredValue76 = ((java.util.Iterator)(recoveredValue72)).next();
               com.spire.presentation.packages.sprwor recoveredValue77 = (com.spire.presentation.packages.sprwor)(recoveredValue76);
               com.spire.presentation.packages.sprruo recoveredValue78 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u232C_;
               ((com.spire.presentation.packages.sprwor)(recoveredValue77)).spr_u2590__u251C_((com.spire.presentation.packages.sprruo)(recoveredValue78));
               java.util.Iterator recoveredValue79 = (java.util.Iterator)(recoveredValue72);
               recoveredValue73 = recoveredValue79;
               continue looprecoveredValue74;
            }
         }
      }
   }

   private void spr_u251F__u2540_(java.lang.String[] arg0, com.spire.presentation.packages.sprwvn arg1) {
      java.lang.String[] recoveredValue0 = arg0;
      int recoveredValue1 = arg0.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            return;
         } else {
            java.lang.String recoveredValue7 = recoveredValue0[recoveredValue4];
            java.lang.String recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprwor recoveredValue9 = ((com.spire.presentation.packages.sprzpr)(this)).spr_u233B__u2524_((java.lang.String)(recoveredValue8));
            com.spire.presentation.packages.sprwor recoveredValue10 = recoveredValue9;
            if (recoveredValue9 == null) {
               int recoveredValue11 = recoveredValue4 + (1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue4 = recoveredValue12;
               recoveredValue5 = recoveredValue13;
               continue looprecoveredValue6;
            } else {
               int recoveredValue14 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(arg1), (java.lang.Object)(recoveredValue10));
               int recoveredValue15 = recoveredValue4 + (1);
               int recoveredValue16 = (int)(recoveredValue15);
               int recoveredValue17 = (int)(recoveredValue15);
               recoveredValue4 = recoveredValue16;
               recoveredValue5 = recoveredValue17;
               continue looprecoveredValue6;
            }
         }
      }
   }
}
