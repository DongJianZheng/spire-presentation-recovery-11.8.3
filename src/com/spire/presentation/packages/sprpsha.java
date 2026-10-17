package com.spire.presentation.packages;

public final class sprpsha extends sprrtda implements sprcra {
   private sprgyda spr_u00B6_;
   private static final sprusca spr_u201C_;
   private boolean spr_u2018_;
   private sprkvda spr_u2020_;
   private boolean spr_u2026_;
   private static final int spr_u203C_ = 1;
   private boolean spr_u201D_ = true;
   private boolean spr_u2031_;

   public byte[] spr_u2519__u222D__uFEFF__u2014_/* $VF was: spr┙∭﻿— */(byte[] abyte, Object object) {
      if (abyte == null) {
         throw new sprkyja(sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("C[GHD\\"));
      } else {
         return this.spr_u25D1__u222B__uFEFF__u2014_/* $VF was: spr◑∫﻿— */(abyte, 0, abyte.length, object);
      }
   }

   public boolean spr_u2540__u222D__uFEFF__u2014_/* $VF was: spr╀∭﻿— */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2545__u222D__uFEFF__u2014_/* $VF was: spr╅∭﻿— */(byte[] abyte, Object object, byte[] abyte1) {
      if (abyte == null) {
         throw new sprkyja(sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'%#6 \""));
      }

      if (abyte1 == null) {
         throw new sprkyja(sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("]HIOOU[SK"));
      }

      spryhda spryhda = this.spr_u2580__u2530_/* $VF was: spr▀┰ */(object);
      return sproaea.spr_u251A__u215E_/* $VF was: spr┚⅞ */(this, spryhda, spryhda.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte), abyte1);
   }

   @Override
   public byte[] spr_u2509__u215E_/* $VF was: spr┉⅞ */(byte[] abyte) {
      return this.spr_u2020_.spr_u2509__u215E_/* $VF was: spr┉⅞ */(abyte);
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "1.3.14.3.2.26";
      astring[1] = "1.2.840.113549.2.5";
      astring[2] = "2.16.840.1.101.3.4.2.1";
      astring[3] = "2.16.840.1.101.3.4.2.2";
      astring[4] = "2.16.840.1.101.3.4.2.3";
      spr_u201C_ = new sprusca(astring);
   }

   public byte[] spr_u215F__u222D__uFEFF__u2014_/* $VF was: spr⅟∭﻿— */(spreen spreen, Object object) {
      spryhda spryhda = this.spr_u2580__u2530_/* $VF was: spr▀┰ */(object);
      return sproaea.spr_u25A8__u215E_/* $VF was: spr▨⅞ */(this, spryhda, spryhda.spr_u2538__u215B_/* $VF was: spr┸⅛ */(spreen));
   }

   public sprpsha(int i, sprzdia sprzdia) {
      this.spr_u250A__u222D__uFEFF__u2014_/* $VF was: spr┊∭﻿— */(i, sprzdia);
   }

   public void spr_u3004__u222D__uFEFF__u2014_/* $VF was: spr〄∭﻿— */(boolean i) {
      this.spr_u2026_ = (boolean)i;
      if (this.spr_u2026_) {
         this.spr_u2544__u222D__uFEFF__u2014_/* $VF was: spr╄∭﻿— */(this.spr_u2020_, null);
      }
   }

   public byte[] spr_u2527__u222D__uFEFF__u2014_/* $VF was: spr┧∭﻿— */(byte[] abyte, String s) {
      if (abyte == null) {
         throw new sprkyja(sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\"2\r168"));
      }

      String s1 = s == null ? "SHA1" : this.spr_u2579__u222D__uFEFF__u2014_/* $VF was: spr╹∭﻿— */(s);
      spryhda spryhda = com.spire.presentation.packages.spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s1);
      return sproaea.spr_u25A8__u215E_/* $VF was: spr▨⅞ */(this, spryhda, abyte);
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u2031_) {
         if (this.spr_u2018_ && !this.spr_u2026_) {
            this.spr_u00B6_.spr_u2042__u2540_/* $VF was: spr⁂╀ */();
         }

         if (this.spr_u2020_ != null) {
            this.spr_u2020_.spr_u222D_/* $VF was: spr∭ */();
         }

         this.spr_u2031_ = true;
      }
   }

   @Override
   public int spr_u251B__u2022_() {
      com.spire.presentation.packages.sprkvda recoveredValue0 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u2020_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprkvda recoveredValue1 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u2020_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprkvda)(recoveredValue1)).spr_u251B__u2022_();
         return (int)(recoveredValue2);
      } else {
         int recoveredValue3 = ((com.spire.presentation.packages.sprcxda)(this)).spr_u201D_;
         return (int)(recoveredValue3);
      }
   }

   public sprpsha() {
      this.spr_u250A__u222D__uFEFF__u2014_/* $VF was: spr┊∭﻿— */(1024, null);
   }

   public boolean spr_u222F__u215F_/* $VF was: spr∯⅟ */() {
      return this.spr_u2020_.spr_u222F__u215F_/* $VF was: spr∯⅟ */();
   }

   @Override
   public byte[] spr_u233C__u215E_/* $VF was: spr⌼⅞ */(byte[] abyte) {
      if (!this.spr_u2020_.spr_u222E__u215E_/* $VF was: spr∮⅞ */()) {
         throw new sprlcia(sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("gOMNCQBDZD\u000eQ\\HX@ZD\u000eJKX\u000e\f\u000eLGR]H@F\u000eb|u\u0000"));
      } else {
         return this.spr_u2020_.spr_u233C__u215E_/* $VF was: spr⌼⅞ */(abyte);
      }
   }

   public boolean spr_u2501__u222D__uFEFF__u2014_/* $VF was: spr━∭﻿— */(byte[] abyte, String s, byte[] abyte1) {
      if (abyte == null) {
         throw new sprkyja(sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\FLiORF"));
      }

      if (abyte1 == null) {
         throw new sprkyja(sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("77'\u0003,7+11%75"));
      }

      String s1 = s == null ? "SHA1" : this.spr_u2579__u222D__uFEFF__u2014_/* $VF was: spr╹∭﻿— */(s);
      spryhda spryhda = com.spire.presentation.packages.spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s1);
      return sproaea.spr_u251A__u215E_/* $VF was: spr┚⅞ */(this, spryhda, abyte, abyte1);
   }

   @Override
   public byte[] spr_u06E9__u2019_/* $VF was: spr۩’ */(boolean i) {
      byte[] b = null;
      (i ? (b = sprmuda.spr_u232C__u215F_/* $VF was: spr⌬⅟ */(this)) : (b = sprmuda.spr_u2586__u215E_/* $VF was: spr▆⅞ */(this)))[5] = -92;
      return (byte[])b;
   }

   @Override
   public String spr_u25D0__u215B_/* $VF was: spr◐⅛ */() {
      return sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("|ro\f~jmr\u001f\feDWdV");
   }

   public sprpsha(sprzdia sprzdia) {
      this.spr_u250A__u222D__uFEFF__u2014_/* $VF was: spr┊∭﻿— */(1024, sprzdia);
   }

   @Override
   public sprrbia spr_u2515__u2019_/* $VF was: spr┕’ */() {
      return new sprrbia(this.spr_u00B6_.spr_u25D1_/* $VF was: spr◑ */());
   }

   public byte[] spr_u2512__u222D__uFEFF__u2014_/* $VF was: spr┒∭﻿— */(byte[] abyte, boolean i) {
      Object object = null;
      return (i ? new sprbsha(this.spr_u2020_) : new sprewha(this.spr_u2020_)).spr_u2502__u222C__uFEFF__u2014_/* $VF was: spr│∬﻿— */(abyte);
   }

   @Override
   public void spr_u2516__u2018_/* $VF was: spr┖‘ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("EDWcBNL"));
      }

      sprrtda sprrtda;
      if ((sprrtda = sprmuda.spr_u233E__u215E_/* $VF was: spr⌾⅞ */(abyte)) instanceof sprpsha) {
         sprftha sprftha = sprrtda.spr_u2593__u215E_/* $VF was: spr▓⅞ */(!((sprpsha)sprrtda).spr_u222F__u215F_/* $VF was: spr∯⅟ */()).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         this.spr_u2158__u215E_/* $VF was: spr⅘⅞ */(sprftha.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      } else {
         try {
            sprftha sprfthaxx = sprrtda.spr_u2593__u215E_/* $VF was: spr▓⅞ */(true).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
            this.spr_u2158__u215E_/* $VF was: spr⅘⅞ */(sprfthaxx.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
         } catch (Exception exception) {
            sprftha sprfthax = sprrtda.spr_u2593__u215E_/* $VF was: spr▓⅞ */(false).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
            this.spr_u2158__u215E_/* $VF was: spr⅘⅞ */(sprfthax.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
         }
      }
   }

   public byte[] spr_u25D1__u222B__uFEFF__u2014_/* $VF was: spr◑∫﻿— */(byte[] abyte, int i, int j, Object object) {
      spryhda spryhda = this.spr_u2580__u2530_/* $VF was: spr▀┰ */(object);
      return sproaea.spr_u25A8__u215E_/* $VF was: spr▨⅞ */(this, spryhda, spryhda.spr_u2159__u215B_/* $VF was: spr⅙⅛ */(abyte, i, j));
   }

   @Override
   public sprftha spr_u2593__u215E_/* $VF was: spr▓⅞ */(boolean i) {
      if (i && !this.spr_u201D_) {
         throw new sprlcia(sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3$>+?1p (5?7$e 793115e; )"));
      } else {
         return this.spr_u2020_.spr_u2593__u215E_/* $VF was: spr▓⅞ */((boolean)i);
      }
   }

   public byte[] spr_u2542__u222C__uFEFF__u2014_/* $VF was: spr╂∬﻿— */(byte[] abyte, boolean i) {
      Object object = null;
      return (i ? new spraxha(this.spr_u2020_) : new sprgrha(this.spr_u2020_)).spr_u2583__u222C__uFEFF__u2014_/* $VF was: spr▃∬﻿— */(abyte);
   }

   public sprpsha(int i) {
      this.spr_u250A__u222D__uFEFF__u2014_/* $VF was: spr┊∭﻿— */(i, null);
   }

   @Override
   public String spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return "http://www.w3.org/2000/09/xmldsig#rsa-sha1";
   }

   @Override
   public void spr_u2158__u215E_/* $VF was: spr⅘⅞ */(sprftha sprftha) {
      this.spr_u2020_.spr_u2158__u215E_/* $VF was: spr⅘⅞ */(sprftha.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   private void spr_u250A__u222D__uFEFF__u2014_(int arg0, com.spire.presentation.packages.sprzdia arg1) {
      com.spire.presentation.packages.sprfuha[] recoveredValue0 = new com.spire.presentation.packages.sprfuha[1];
      ((com.spire.presentation.packages.sprcxda)(this)).spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprfuha[] recoveredValue1 = ((com.spire.presentation.packages.sprcxda)(this)).spr_u2031_;
      com.spire.presentation.packages.sprfuha recoveredValue3 = new com.spire.presentation.packages.sprfuha((int)(384), (int)(16384), (int)(8));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue3;
      super.spr_u2339__u215F_((int)(arg0));
      com.spire.presentation.packages.sprkvda recoveredValue6 = new com.spire.presentation.packages.sprkvda((int)((((com.spire.presentation.packages.sprpsha)(this)).spr_u251B__u2022_())));
      ((com.spire.presentation.packages.sprpsha)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprkvda recoveredValue7 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u2020_;
      com.spire.presentation.packages.sprlyq recoveredValue8 = ((com.spire.presentation.packages.sprkvda)(recoveredValue7)).spr_u201D_;
      com.spire.presentation.packages.sprhvha recoveredValue10 = new com.spire.presentation.packages.sprhvha((com.spire.presentation.packages.sprpsha)(this));
      ((com.spire.presentation.packages.sprlyq)(recoveredValue8)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue10));
      if (arg1 == null) {
         ((com.spire.presentation.packages.sprpsha)(this)).spr_u2026_ = ((0 & 1) != 0);
         if (!(arg1 != null)) {
            com.spire.presentation.packages.sprzdia recoveredValue12 = new com.spire.presentation.packages.sprzdia((int)(1));
            com.spire.presentation.packages.sprzdia recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprgyda recoveredValue15 = new com.spire.presentation.packages.sprgyda((com.spire.presentation.packages.sprzdia)(recoveredValue13));
            ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_ = recoveredValue15;
            return;
         }
         com.spire.presentation.packages.sprgyda recoveredValue17 = new com.spire.presentation.packages.sprgyda((com.spire.presentation.packages.sprzdia)(arg1));
         ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_ = recoveredValue17;
         com.spire.presentation.packages.sprgyda recoveredValue18 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
         boolean recoveredValue19 = ((com.spire.presentation.packages.sprgyda)(recoveredValue18)).spr_u322E__u20DE__u322C__u20DD_();
         boolean recoveredValue20 = recoveredValue19;
         int recoveredValue21 = ((com.spire.presentation.packages.sprzdia)(arg1)).spr_u2528__u21C7_();
         int recoveredValue22 = (recoveredValue21 & 8);
         if (recoveredValue22 == 0) {
            int recoveredValue23 = 0;
            if (recoveredValue23 == 0) {
               com.spire.presentation.packages.sprgyda recoveredValue24 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
               java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprgyda)(recoveredValue24)).spr_u232B__u215E_();
               if (recoveredValue25 == null) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2018_ = ((1 & 1) != 0);
                  com.spire.presentation.packages.sprgyda recoveredValue26 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
                  java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprgyda)(recoveredValue26)).spr_u232B__u215E_();
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2517__u215E_((java.lang.String)(recoveredValue27));
                  return;
               }
            } else {
               if (!((recoveredValue20 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprlcia recoveredValue31 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprqnaa.spr_u2156__u201C_((java.lang.String)(("\u001b )651p!? #e>*$e5=96$"))))));
                  throw recoveredValue31;
               }
               com.spire.presentation.packages.sprgyda recoveredValue32 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
               java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprgyda)(recoveredValue32)).spr_u232B__u215E_();
               if (recoveredValue33 == null) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2018_ = ((1 & 1) != 0);
                  com.spire.presentation.packages.sprgyda recoveredValue34 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
                  java.lang.String recoveredValue35 = ((com.spire.presentation.packages.sprgyda)(recoveredValue34)).spr_u232B__u215E_();
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2517__u215E_((java.lang.String)(recoveredValue35));
                  return;
               }
            }
         } else {
            int recoveredValue36 = 1;
            if (recoveredValue36 == 0) {
               com.spire.presentation.packages.sprgyda recoveredValue37 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
               java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprgyda)(recoveredValue37)).spr_u232B__u215E_();
               if (recoveredValue38 == null) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2018_ = ((1 & 1) != 0);
                  com.spire.presentation.packages.sprgyda recoveredValue39 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
                  java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprgyda)(recoveredValue39)).spr_u232B__u215E_();
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2517__u215E_((java.lang.String)(recoveredValue40));
                  return;
               }
            } else {
               if (!((recoveredValue20 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprlcia recoveredValue44 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprqnaa.spr_u2156__u201C_((java.lang.String)(("\u001b )651p!? #e>*$e5=96$"))))));
                  throw recoveredValue44;
               }
               com.spire.presentation.packages.sprgyda recoveredValue45 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
               java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprgyda)(recoveredValue45)).spr_u232B__u215E_();
               if (recoveredValue46 == null) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2018_ = ((1 & 1) != 0);
                  com.spire.presentation.packages.sprgyda recoveredValue47 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
                  java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprgyda)(recoveredValue47)).spr_u232B__u215E_();
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2517__u215E_((java.lang.String)(recoveredValue48));
                  return;
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprpsha)(this)).spr_u2026_ = ((1 & 1) != 0);
         if (!(arg1 != null)) {
            com.spire.presentation.packages.sprzdia recoveredValue50 = new com.spire.presentation.packages.sprzdia((int)(1));
            com.spire.presentation.packages.sprzdia recoveredValue51 = recoveredValue50;
            com.spire.presentation.packages.sprgyda recoveredValue53 = new com.spire.presentation.packages.sprgyda((com.spire.presentation.packages.sprzdia)(recoveredValue51));
            ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_ = recoveredValue53;
            return;
         }
         com.spire.presentation.packages.sprgyda recoveredValue55 = new com.spire.presentation.packages.sprgyda((com.spire.presentation.packages.sprzdia)(arg1));
         ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_ = recoveredValue55;
         com.spire.presentation.packages.sprgyda recoveredValue56 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
         boolean recoveredValue57 = ((com.spire.presentation.packages.sprgyda)(recoveredValue56)).spr_u322E__u20DE__u322C__u20DD_();
         boolean recoveredValue58 = recoveredValue57;
         int recoveredValue59 = ((com.spire.presentation.packages.sprzdia)(arg1)).spr_u2528__u21C7_();
         int recoveredValue60 = (recoveredValue59 & 8);
         if (recoveredValue60 == 0) {
            int recoveredValue61 = 0;
            if (recoveredValue61 == 0) {
               com.spire.presentation.packages.sprgyda recoveredValue62 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
               java.lang.String recoveredValue63 = ((com.spire.presentation.packages.sprgyda)(recoveredValue62)).spr_u232B__u215E_();
               if (recoveredValue63 == null) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2018_ = ((1 & 1) != 0);
                  com.spire.presentation.packages.sprgyda recoveredValue64 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
                  java.lang.String recoveredValue65 = ((com.spire.presentation.packages.sprgyda)(recoveredValue64)).spr_u232B__u215E_();
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2517__u215E_((java.lang.String)(recoveredValue65));
                  return;
               }
            } else {
               if (!((recoveredValue58 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprlcia recoveredValue69 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprqnaa.spr_u2156__u201C_((java.lang.String)(("\u001b )651p!? #e>*$e5=96$"))))));
                  throw recoveredValue69;
               }
               com.spire.presentation.packages.sprgyda recoveredValue70 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
               java.lang.String recoveredValue71 = ((com.spire.presentation.packages.sprgyda)(recoveredValue70)).spr_u232B__u215E_();
               if (recoveredValue71 == null) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2018_ = ((1 & 1) != 0);
                  com.spire.presentation.packages.sprgyda recoveredValue72 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
                  java.lang.String recoveredValue73 = ((com.spire.presentation.packages.sprgyda)(recoveredValue72)).spr_u232B__u215E_();
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2517__u215E_((java.lang.String)(recoveredValue73));
                  return;
               }
            }
         } else {
            int recoveredValue74 = 1;
            if (recoveredValue74 == 0) {
               com.spire.presentation.packages.sprgyda recoveredValue75 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
               java.lang.String recoveredValue76 = ((com.spire.presentation.packages.sprgyda)(recoveredValue75)).spr_u232B__u215E_();
               if (recoveredValue76 == null) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2018_ = ((1 & 1) != 0);
                  com.spire.presentation.packages.sprgyda recoveredValue77 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
                  java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprgyda)(recoveredValue77)).spr_u232B__u215E_();
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2517__u215E_((java.lang.String)(recoveredValue78));
                  return;
               }
            } else {
               if (!((recoveredValue58 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprlcia recoveredValue82 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprqnaa.spr_u2156__u201C_((java.lang.String)(("\u001b )651p!? #e>*$e5=96$"))))));
                  throw recoveredValue82;
               }
               com.spire.presentation.packages.sprgyda recoveredValue83 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
               java.lang.String recoveredValue84 = ((com.spire.presentation.packages.sprgyda)(recoveredValue83)).spr_u232B__u215E_();
               if (recoveredValue84 == null) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2018_ = ((1 & 1) != 0);
                  com.spire.presentation.packages.sprgyda recoveredValue85 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u00B6_;
                  java.lang.String recoveredValue86 = ((com.spire.presentation.packages.sprgyda)(recoveredValue85)).spr_u232B__u215E_();
                  ((com.spire.presentation.packages.sprpsha)(this)).spr_u2517__u215E_((java.lang.String)(recoveredValue86));
                  return;
               }
            }
         }
      }
   }

   private spryhda spr_u2580__u2530_(Object arg0) {
      if (arg0 == null) {
         throw new sprkyja(sprsnn.spr_u2156__u201C_("IOMI"));
      } else {
         Object var2 = null;
         if (arg0 instanceof String) {
            return spryhda.spr_u252D__u215B_((String)arg0);
         } else if (arg0 instanceof spryhda) {
            spryhda var6;
            return var6 = (spryhda)arg0;
         } else if (arg0 instanceof Class) {
            try {
               spryhda var5 = (spryhda)((Class)arg0).newInstance();
               return var5;
            } catch (Exception var4) {
               throw new RuntimeException(var4);
            }
         } else {
            throw new sprquha(sprqnaa.spr_u2156__u201C_("-1)7"));
         }
      }
   }

   private String spr_u2579__u222D__uFEFF__u2014_(String arg0) {
      switch (spr_u201C_.spr_u2327__u2157_(arg0)) {
         case 0:

            return "SHA1";
         case 1:
            return "MD5";
         case 2:
            return "SHA256";
         case 3:
            return "SHA384";
         case 4:
            return "SHA512";
         default:
            throw new sprlcia((new StringBuilder()).insert(0, arg0).append(sprqnaa.spr_u2156__u201C_("p,#e1+p0>6%5 *\"15!p-168e1)7*\",$-=e6*\"e\u0002\u0016\u0011e#,7+9+7")).toString());
      }
   }

   public static void spr_u21C7__u222C__uFEFF__u2014_(com.spire.presentation.packages.sprpsha arg0, java.lang.Object arg1, com.spire.presentation.packages.sprrgn arg2) {
      arg0.spr_u2544__u222D__uFEFF__u2014_((java.lang.Object)(arg1), (com.spire.presentation.packages.sprrgn)(arg2));
      return;
   }

   private void spr_u2544__u222D__uFEFF__u2014_(java.lang.Object arg0, com.spire.presentation.packages.sprrgn arg1) {
      boolean recoveredValue0 = this.spr_u2026_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return;
      } else {
         boolean recoveredValue1 = this.spr_u2018_;
         if ((recoveredValue1 ? 1 : 0) != 0) {
            return;
         } else {
            com.spire.presentation.packages.sprgyda recoveredValue2 = this.spr_u00B6_;
            com.spire.presentation.packages.sprkvda recoveredValue3 = this.spr_u2020_;
            boolean recoveredValue4 = ((com.spire.presentation.packages.sprkvda)(recoveredValue3)).spr_u222F__u215F_();
            if ((recoveredValue4 ? 1 : 0) != 0) {
               java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u2122__u215F_((boolean)(((0 & 1) != 0)));
               ((com.spire.presentation.packages.sprgyda)(recoveredValue2)).spr_u215E__u215E_((java.lang.String)(recoveredValue5));
               com.spire.presentation.packages.sprgyda recoveredValue6 = this.spr_u00B6_;
               ((com.spire.presentation.packages.sprgyda)(recoveredValue6)).spr_u2513__u00A9_();
               this.spr_u2018_ = ((1 & 1) != 0);
               return;
            } else {
               java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprpsha)(this)).spr_u2122__u215F_((boolean)(((1 & 1) != 0)));
               ((com.spire.presentation.packages.sprgyda)(recoveredValue2)).spr_u215E__u215E_((java.lang.String)(recoveredValue7));
               com.spire.presentation.packages.sprgyda recoveredValue8 = this.spr_u00B6_;
               ((com.spire.presentation.packages.sprgyda)(recoveredValue8)).spr_u2513__u00A9_();
               this.spr_u2018_ = ((1 & 1) != 0);
               return;
            }
         }
      }
   }
}
