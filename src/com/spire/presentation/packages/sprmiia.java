package com.spire.presentation.packages;

public class sprmiia implements sprxt {
   private byte[] spr_u2020_;
   private boolean spr_u2026_ = false;
   private spriwia spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_ = false;

   @Override
   public void finalize() throws Throwable {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(false);
      super.finalize();
   }

   public boolean spr_u252D__u2243__uFEFF__u2014_/* $VF was: spr┭≃﻿— */() {
      return this.spr_u203C_.spr_u252D__u2243__uFEFF__u2014_/* $VF was: spr┭≃﻿— */();
   }

   public int spr_u2554__u2243__uFEFF__u2014_/* $VF was: spr╔≃﻿— */(sprmja sprmja) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (sprmja == null) {
         throw new sprkyja(
            sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001G\u0019Z\u0003f\u0005G\u0015X\u0014\u0014\tG@U@Z\u0015X\f\u0014\u0012Q\u0006Q\u0012Q\u000eW\u0005")
         );
      } else {
         return this.spr_u203C_.spr_u2554__u2243__uFEFF__u2014_/* $VF was: spr╔≃﻿— */(sprmja);
      }
   }

   public int spr_u21AE__u224B__uFEFF__u2014_/* $VF was: spr↮≋﻿— */(byte[] abyte, int i, sprwxia sprwxia) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (abyte == null) {
         throw new sprkyja(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("gVqPn\u0011jB#_v]o"));
      }

      if (this.spr_u2031_) {
         if (sprwxia != null) {
            String[] astring = new String[2];
            boolean flag = true;
            astring[0] = sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0001Z\u000e[\u0014\u0014\u0013Q\u000eP@D\u0001W\u000bQ\u0014G@@\u000f\u0014\u0001Z@");
            astring[1] = sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("bCaXwCbCz\u0011k^pE#FkXoT#Rl_mT`EfU-");
            throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         } else {
            return this.spr_u246B__u224B__uFEFF__u2014_/* $VF was: spr⑫≋﻿— */(abyte, i, null);
         }
      } else {
         return this.spr_u246B__u224B__uFEFF__u2014_/* $VF was: spr⑫≋﻿— */(abyte, i, sprwxia);
      }
   }

   public sprmja spr_u2528__u2243__uFEFF__u2014_/* $VF was: spr┨≃﻿— */(byte[] abyte, int i, sprljda sprljda, Object object) {
      return this.spr_u253F__u224B__uFEFF__u2014_/* $VF was: spr┿≋﻿— */(abyte, i, null, sprljda, object);
   }

   public com.spire.presentation.packages.sprmja spr_u253F__u224B__uFEFF__u2014_(byte[] arg0, int arg1, com.spire.presentation.packages.sprwxia arg2, com.spire.presentation.packages.sprljda arg3, java.lang.Object arg4) {
      this.spr_u222C__u215C_();
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprzgg.spr_u2156__u201C_((java.lang.String)(("P\u0001@\u0001S\u0012U\r"))))));
         throw recoveredValue3;
      }
      com.spire.presentation.packages.sprmja recoveredValue4 = this.spr_u253F__u2243__uFEFF__u2014_((byte[])(arg0), (int)(arg1), (com.spire.presentation.packages.sprwxia)(arg2), (com.spire.presentation.packages.sprljda)(arg3), (java.lang.Object)(arg4));
      return (com.spire.presentation.packages.sprmja)(recoveredValue4);
   }

   public void spr_u25A0__u2243__uFEFF__u2014_/* $VF was: spr■≃﻿— */(boolean i) {
      this.spr_u203C_.spr_u25A0__u2243__uFEFF__u2014_/* $VF was: spr■≃﻿— */((boolean)i);
   }

   public sprmiia(int i, int j) {
      this.spr_u201D_ = 2;
      if (j != 2 && j != 23) {
         throw new sprquha(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EPnXoH#\\vBw\u0011aT#xmEfCMTwFlCh\u0011lC#xmEfCMTwFlChg5"), "family");
      }

      if (i >= 0 && i <= 65535) {
         this.spr_u201D_ = j;
         sprwxia sprwxia;
         sprmiia sprmiia;
         if (j == 2) {
            sprwxia = new sprwxia(sprdyia.spr_u2031_, i);
            sprmiia = this;
         } else {
            sprwxia = new sprwxia(sprdyia.spr_u00AE_, i);
            sprmiia = this;
         }

         sprmiia.spr_uFEFF__u2014__u224B__uFEFF__u2014_/* $VF was: spr﻿—≋﻿— */(sprwxia);
      } else {
         throw new sprawja(sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fF\u0014"));
      }
   }

   public sprmiia(int i, boolean j) {
      this.spr_u201D_ = 2;
      if (i != 2 && i != 23) {
         throw new sprquha(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EPnXoH#\\vBw\u0011aT#xmEfCMTwFlCh\u0011lC#xmEfCMTwFlChg5"), "family");
      }

      this.spr_u201D_ = i;
      this.spr_uFEFF__u2014__u224B__uFEFF__u2014_/* $VF was: spr﻿—≋﻿— */(null);
   }

   public boolean spr_u232B__u224B__uFEFF__u2014_/* $VF was: spr⌫≋﻿— */() {
      return this.spr_u203C_.spr_u232B__u224B__uFEFF__u2014_/* $VF was: spr⌫≋﻿— */();
   }

   public sprmja spr_u2578__u224B__uFEFF__u2014_/* $VF was: spr╸≋﻿— */(byte[] abyte, int i, String s, int j, sprljda sprljda, Object object) {
      return this.spr_u253F__u224B__uFEFF__u2014_/* $VF was: spr┿≋﻿— */(abyte, i, new sprwxia(spryvia.spr_u2506__u2327__uFEFF__u2014_/* $VF was: spr┆⌧﻿— */(s)[0], j), sprljda, object);
   }

   public void spr_u232D__u224B__uFEFF__u2014_/* $VF was: spr⌭≋﻿— */(spriwia spriwia) {
      this.spr_u203C_ = spriwia;
   }

      public void spr_u258E__u224B__uFEFF__u2014_(com.spire.presentation.packages.sprdyia arg0, com.spire.presentation.packages.sprdyia arg1) {
      this.spr_u222C__u215C_();
      int recoveredValue0 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u201D_;
      if (!(recoveredValue0 != 2)) {
         com.spire.presentation.packages.spriwia recoveredValue1 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
         com.spire.presentation.packages.sprnpia recoveredValue3 = new com.spire.presentation.packages.sprnpia((com.spire.presentation.packages.sprdyia)(arg0), (com.spire.presentation.packages.sprdyia)(arg1));
         ((com.spire.presentation.packages.spriwia)(recoveredValue1)).spr_u25D1__u224C__uFEFF__u2014_((int)(0), (int)(12), (java.lang.Object)(recoveredValue3));
         return;
      }
      com.spire.presentation.packages.sprtria recoveredValue5 = new com.spire.presentation.packages.sprtria((int)(10045));
      throw recoveredValue5;
   }


   public void spr_u2476__u2532_/* $VF was: spr⑶┲ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public byte[] spr_u2555__u224B__uFEFF__u2014_(com.spire.presentation.packages.sprmja arg0, com.spire.presentation.packages.sprwxia[] arg1) {
      this.spr_u222C__u215C_();
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprzgg.spr_u2156__u201C_((java.lang.String)(("\u0001G\u0019Z\u0003f\u0005G\u0015X\u0014\u0014\tG@U@Z\u0015X\f\u0014\u0012Q\u0006Q\u0012Q\u000eW\u0005"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u201D_;
      if (recoveredValue4 != 2) {
         com.spire.presentation.packages.sprwxia recoveredValue7 = new com.spire.presentation.packages.sprwxia((com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia.spr_u00AE_)), (int)(0));
         com.spire.presentation.packages.sprwxia recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.spryqia[] recoveredValue9 = new com.spire.presentation.packages.spryqia[1];
         ((java.lang.Object[])(recoveredValue9))[0] = recoveredValue8;
         com.spire.presentation.packages.spryqia[] recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.spriwia recoveredValue11 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
         int recoveredValue12 = ((com.spire.presentation.packages.spriwia)(recoveredValue11)).spr_u2507__u224B__uFEFF__u2014_((com.spire.presentation.packages.sprmja)(arg0), (com.spire.presentation.packages.spryqia[])(recoveredValue10));
         int recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.spryqia recoveredValue14 = recoveredValue10[0];
         com.spire.presentation.packages.spryqia recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprwxia recoveredValue16 = (com.spire.presentation.packages.sprwxia)((java.lang.Object)(recoveredValue15));
         ((java.lang.Object[])(arg1))[0] = recoveredValue16;
         byte[] recoveredValue17 = new byte[recoveredValue13];
         byte[] recoveredValue18 = recoveredValue17;
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u2020_;
         com.spire.presentation.packages.sprvvja recoveredValue20 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue19));
         com.spire.presentation.packages.sprvvja recoveredValue21 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue18));
         com.spire.presentation.packages.sprvvja.spr_u215D__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue20), (com.spire.presentation.packages.sprvvja)(recoveredValue21), (int)(recoveredValue13));
         return (byte[])(recoveredValue18);
      } else {
         com.spire.presentation.packages.sprwxia recoveredValue24 = new com.spire.presentation.packages.sprwxia((com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia.spr_u2031_)), (int)(0));
         com.spire.presentation.packages.sprwxia recoveredValue25 = recoveredValue24;
         com.spire.presentation.packages.spryqia[] recoveredValue26 = new com.spire.presentation.packages.spryqia[1];
         ((java.lang.Object[])(recoveredValue26))[0] = recoveredValue25;
         com.spire.presentation.packages.spryqia[] recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.spriwia recoveredValue28 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
         int recoveredValue29 = ((com.spire.presentation.packages.spriwia)(recoveredValue28)).spr_u2507__u224B__uFEFF__u2014_((com.spire.presentation.packages.sprmja)(arg0), (com.spire.presentation.packages.spryqia[])(recoveredValue27));
         int recoveredValue30 = recoveredValue29;
         com.spire.presentation.packages.spryqia recoveredValue31 = recoveredValue27[0];
         com.spire.presentation.packages.spryqia recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.sprwxia recoveredValue33 = (com.spire.presentation.packages.sprwxia)((java.lang.Object)(recoveredValue32));
         ((java.lang.Object[])(arg1))[0] = recoveredValue33;
         byte[] recoveredValue34 = new byte[recoveredValue30];
         byte[] recoveredValue35 = recoveredValue34;
         byte[] recoveredValue36 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u2020_;
         com.spire.presentation.packages.sprvvja recoveredValue37 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue36));
         com.spire.presentation.packages.sprvvja recoveredValue38 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue35));
         com.spire.presentation.packages.sprvvja.spr_u215D__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue37), (com.spire.presentation.packages.sprvvja)(recoveredValue38), (int)(recoveredValue30));
         return (byte[])(recoveredValue35);
      }
   }

   public byte[] spr_u2590__u2243__uFEFF__u2014_(com.spire.presentation.packages.sprwxia[] arg0) {
      this.spr_u222C__u215C_();
      byte[] recoveredValue0 = new byte[65536];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprwxia recoveredValue4 = new com.spire.presentation.packages.sprwxia((com.spire.presentation.packages.sprdyia)((com.spire.presentation.packages.sprdyia.spr_u2031_)), (int)(0));
      com.spire.presentation.packages.sprwxia recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.spryqia[] recoveredValue6 = new com.spire.presentation.packages.spryqia[1];
      ((java.lang.Object[])(recoveredValue6))[0] = recoveredValue5;
      com.spire.presentation.packages.spryqia[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.spriwia recoveredValue8 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
      int recoveredValue9 = ((com.spire.presentation.packages.spriwia)(recoveredValue8)).spr_u2120__u224C__uFEFF__u2014_((byte[])(recoveredValue1), (com.spire.presentation.packages.spryqia[])(recoveredValue7));
      int recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.spryqia recoveredValue11 = recoveredValue7[0];
      com.spire.presentation.packages.spryqia recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprvvja recoveredValue13 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
      int recoveredValue14 = ((com.spire.presentation.packages.sprvvja)(recoveredValue13)).spr_u2031__u2013_();
      if (recoveredValue10 >= recoveredValue14) {
         com.spire.presentation.packages.sprwxia recoveredValue15 = (com.spire.presentation.packages.sprwxia)(recoveredValue12);
         ((java.lang.Object[])(arg0))[0] = recoveredValue15;
         return (byte[])(recoveredValue1);
      } else {
         byte[] recoveredValue16 = this.spr_u2504__u224B__uFEFF__u2014_((byte[])(recoveredValue1), (int)(recoveredValue10));
         byte[] recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprwxia recoveredValue18 = (com.spire.presentation.packages.sprwxia)(recoveredValue12);
         ((java.lang.Object[])(arg0))[0] = recoveredValue18;
         return (byte[])(recoveredValue17);
      }
   }

   public void spr_u253C__u224B__uFEFF__u2014_/* $VF was: spr┼≋﻿— */(boolean i) {
      this.spr_u203C_.spr_u253C__u224B__uFEFF__u2014_/* $VF was: spr┼≋﻿— */((boolean)i);
   }

   public void spr_u252D__u224B__uFEFF__u2014_/* $VF was: spr┭≋﻿— */(short i) {
      this.spr_u203C_.spr_u252D__u224B__uFEFF__u2014_/* $VF was: spr┭≋﻿— */((short)i);
   }

   public boolean spr_u3180__u2243__uFEFF__u2014_/* $VF was: sprㆀ≃﻿— */() {
      return this.spr_u203C_.spr_u3180__u2243__uFEFF__u2014_/* $VF was: sprㆀ≃﻿— */();
   }

   public boolean spr_u258C__u2243__uFEFF__u2014_/* $VF was: spr▌≃﻿— */() {
      return this.spr_u203C_.spr_u258C__u2243__uFEFF__u2014_/* $VF was: spr▌≃﻿— */();
   }

   public void spr_u2540__u2243__uFEFF__u2014_/* $VF was: spr╀≃﻿— */(int i, sprdyia sprdyia) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (sprdyia == null) {
         throw new sprkyja(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("nDoEjRbBwpgUq"));
      }

      if (this.spr_u201D_ == 23) {
         this.spr_u203C_.spr_u25D1__u224C__uFEFF__u2014_/* $VF was: spr◑≌﻿— */(41, 12, new sprwsia(sprdyia, spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(i, 9)));
      } else {
         throw new sprtria(10045);
      }
   }

   public int spr_u252A__u224B__uFEFF__u2014_/* $VF was: spr┪≋﻿— */(byte[] abyte, int i) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (abyte == null) {
         throw new sprkyja(sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004S\u0012U\r"));
      } else if (!this.spr_u2031_) {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("LAfCbEj^m\u0011m^w\u0011b]o^tTg\u0011l_#");
         astring[1] = sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u000fZMW\u000fZ\u000eQ\u0003@\u0005P@G\u000fW\u000bQ\u0014GN");
         throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      } else {
         return this.spr_u246B__u224B__uFEFF__u2014_/* $VF was: spr⑫≋﻿— */(abyte, i, null);
      }
   }

   public void spr_u250B__u224B__uFEFF__u2014_/* $VF was: spr┋≋﻿— */(sprdyia sprdyia, int i) {
      if (sprdyia == null) {
         throw new sprkyja(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("PgUq"));
      }

      if (i >= 0 && i <= 65535) {
         this.spr_u2444__u224B__uFEFF__u2014_/* $VF was: spr⑄≋﻿— */(new sprwxia(sprdyia, i));
      } else {
         throw new sprawja(sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fF\u0014"));
      }
   }

   public static sprmiia spr_u232C__u224B__uFEFF__u2014_/* $VF was: spr⌬≋﻿— */(int i) {
      return new sprmiia(i, 0.0F);
   }

   public spriwia spr_u2582__u2446_/* $VF was: spr▂⑆ */() {
      return this.spr_u203C_;
   }

   public sprmja spr_u215A__u2243__uFEFF__u2014_/* $VF was: spr⅚≃﻿— */(sprljda sprljda, Object object) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      byte[] abyte = new byte[8192];
      boolean flag1 = true;
      this.spr_u2020_ = abyte;
      sprwxia sprwxia;
      if (this.spr_u201D_ == 2) {
         sprwxia = new sprwxia(sprdyia.spr_u2031_, 0);
      } else {
         sprwxia = new sprwxia(sprdyia.spr_u00AE_, 0);
      }

      spryqia[] aspryqia1 = new spryqia[1];
      boolean flag = true;
      aspryqia1[0] = sprwxia;
      spryqia[] aspryqia = aspryqia1;
      return this.spr_u203C_.spr_u2031__u2247__uFEFF__u2014_/* $VF was: spr‱≇﻿— */(this.spr_u2020_, 0, 8192, 0, aspryqia, sprljda, object);
   }

   public void spr_u00A7__u224B__uFEFF__u2014_/* $VF was: spr§≋﻿— */(boolean i) {
      this.spr_u203C_.spr_u00A7__u224B__uFEFF__u2014_/* $VF was: spr§≋﻿— */((boolean)i);
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   public void spr_u2515__u2243__uFEFF__u2014_/* $VF was: spr┕≃﻿— */(sprdyia sprdyia) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (sprdyia == null) {
         throw new sprkyja(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("nDoEjRbBwpgUq"));
      }

      if (this.spr_u201D_ == 2) {
         this.spr_u203C_.spr_u25D1__u224C__uFEFF__u2014_/* $VF was: spr◑≌﻿— */(0, 13, new sprnpia(sprdyia));
      } else {
         this.spr_u203C_.spr_u25D1__u224C__uFEFF__u2014_/* $VF was: spr◑≌﻿— */(41, 13, new sprwsia(sprdyia));
      }
   }

   public sprmiia(int i, float f) {
      this.spr_u201D_ = 2;
      if (i >= 0 && i <= 65535) {
         this.spr_u201D_ = 2;
         this.spr_uFEFF__u2014__u224B__uFEFF__u2014_/* $VF was: spr﻿—≋﻿— */(new sprwxia(sprdyia.spr_u2031_, i));
      } else {
         throw new sprawja(sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fF\u0014"));
      }
   }

   public short spr_u258B__u215F_/* $VF was: spr▋⅟ */() {
      return this.spr_u203C_.spr_u258B__u215F_/* $VF was: spr▋⅟ */();
   }

   public void spr_u2553__u2243__uFEFF__u2014_/* $VF was: spr╓≃﻿— */(sprdyia sprdyia) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (sprdyia == null) {
         throw new sprkyja(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("nDoEjRbBwpgUq"));
      }

      if (this.spr_u201D_ == 2) {
         this.spr_u203C_.spr_u25D1__u224C__uFEFF__u2014_/* $VF was: spr◑≌﻿— */(0, 12, new sprnpia(sprdyia));
      } else {
         this.spr_u203C_.spr_u25D1__u224C__uFEFF__u2014_/* $VF was: spr◑≌﻿— */(41, 12, new sprwsia(sprdyia));
      }
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.dispose();
   }

   public static sprmiia spr_u2019__u224B__uFEFF__u2014_/* $VF was: spr’≋﻿— */(int i) {
      return new sprmiia(i, false);
   }

   public sprmiia(String s, int i) {
      this.spr_u201D_ = 2;
      if (s == null) {
         throw new sprkyja(sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u000fG\u0014Z\u0001Y\u0005"));
      }

      if (i >= 0 && i <= 65535) {
         this.spr_uFEFF__u2014__u224B__uFEFF__u2014_/* $VF was: spr﻿—≋﻿— */(null);
         this.spr_u252B__u224B__uFEFF__u2014_/* $VF was: spr┫≋﻿— */(s, i);
      } else {
         throw new sprawja(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("AlCw"));
      }
   }

   public int spr_u3028__u2243__uFEFF__u2014_/* $VF was: spr〨≃﻿— */() {
      return this.spr_u203C_.spr_u3028__u2243__uFEFF__u2014_/* $VF was: spr〨≃﻿— */();
   }

   public void spr_u252B__u224B__uFEFF__u2014_/* $VF was: spr┫≋﻿— */(String s, int i) {
      if (i >= 0 && i <= 65535) {
         sprdyia[] asprdyia = spryvia.spr_u2506__u2327__uFEFF__u2014_/* $VF was: spr┆⌧﻿— */(s);

         int j;
         for (int k = j = 0; k < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprdyia).spr_u2031__u2013_/* $VF was: spr‱– */(); k = ++j) {
            try {
               this.spr_u201D_ = asprdyia[j].spr_u25A0__u2122_/* $VF was: spr■™ */();
               this.spr_u2444__u224B__uFEFF__u2014_/* $VF was: spr⑄≋﻿— */(new sprwxia(asprdyia[j], i));
               return;
            } catch (RuntimeException runtimeexception) {
               if (j == sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprdyia).spr_u2031__u2013_/* $VF was: spr‱– */() - 1) {
                  if (this.spr_u203C_ != null) {
                     this.spr_u203C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                     this.spr_u203C_ = null;
                  }

                  throw runtimeexception;
               }
            }
         }
      } else {
         throw new sprawja(sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fF\u0014"));
      }
   }

   public boolean spr_u258B__u224B__uFEFF__u2014_/* $VF was: spr▋≋﻿— */() {
      return this.spr_u2031_;
   }

   public int spr_u2519__u224B__uFEFF__u2014_/* $VF was: spr┙≋﻿— */(byte[] abyte, int i, String s, int j) {
      return this.spr_u21AE__u224B__uFEFF__u2014_/* $VF was: spr↮≋﻿— */(abyte, i, new sprwxia(spryvia.spr_u2506__u2327__uFEFF__u2014_/* $VF was: spr┆⌧﻿— */(s)[0], j));
   }

   public void spr_u251D__u2243__uFEFF__u2014_/* $VF was: spr┝≃﻿— */(sprdyia sprdyia, int i) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (sprdyia == null) {
         throw new sprkyja(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("nDoEjRbBwpgUq"));
      }

      if (i >= 0 && i <= 255) {
         this.spr_u2553__u2243__uFEFF__u2014_/* $VF was: spr╓≃﻿— */(sprdyia);
         if (this.spr_u201D_ == 2) {
            this.spr_u203C_.spr_u2551__u224B__uFEFF__u2014_/* $VF was: spr║≋﻿— */(0, 10, i);
         } else {
            this.spr_u203C_.spr_u2551__u224B__uFEFF__u2014_/* $VF was: spr║≋﻿— */(41, 10, i);
         }
      } else {
         throw new sprawja(sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\tY\u0005`\u000fx\tB\u0005"));
      }
   }

   public sprmiia() {
      this(2, false);
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u2026_) {
         this.spr_u2026_ = true;
         if (i) {
            if (this.spr_u203C_ != null) {
               this.spr_u203C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }

            this.spr_u203C_ = null;
         }
      }
   }

   public void spr_u00AC__u224B__uFEFF__u2014_/* $VF was: spr¬≋﻿— */(sprdyia sprdyia, int i) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (sprdyia == null) {
         throw new sprkyja(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("nDoEjRbBwpgUq"));
      }

      if (this.spr_u201D_ == 23) {
         this.spr_u203C_.spr_u25D1__u224C__uFEFF__u2014_/* $VF was: spr◑≌﻿— */(41, 13, new sprwsia(sprdyia, spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(i, 9)));
      }
   }

   public sprmiia(sprwxia sprwxia) {
      this.spr_u201D_ = 2;
      if (sprwxia == null) {
         throw new sprkyja(sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f[\u0003U\fq0"));
      }

      this.spr_u201D_ = sprwxia.spr_u25A0__u2122_/* $VF was: spr■™ */();
      this.spr_uFEFF__u2014__u224B__uFEFF__u2014_/* $VF was: spr﻿—≋﻿— */(sprwxia);
   }

   public void spr_u215D__u2243__uFEFF__u2014_/* $VF was: spr⅝≃﻿— */(boolean i) {
      this.spr_u203C_.spr_u215D__u2243__uFEFF__u2014_/* $VF was: spr⅝≃﻿— */((boolean)i);
   }

   public void spr_u2444__u224B__uFEFF__u2014_(com.spire.presentation.packages.sprwxia arg0) {
      this.spr_u222C__u215C_();
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprxgk.spr_u2156__u201C_((java.lang.String)(("TmUS^j_w"))))));
         throw recoveredValue3;
      }
      this.spr_u250C__u224B__uFEFF__u2014_((com.spire.presentation.packages.sprwxia)(arg0));
      ((com.spire.presentation.packages.sprmiia)(this)).spr_u2031_ = ((1 & 1) != 0);
      return;
   }

   
       private /* synthetic */ void spr_u222C__u215C_() {
           if (this.spr_u2026_) {
               throw new sprofia(sprriia.spr_u233E__u2022_((Object)this).spr_u2551__u250C_());
           }
       }

   private void spr_uFEFF__u2014__u224B__uFEFF__u2014_(spryqia arg0) {
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u222C__uFEFF__u2014_();
         this.spr_u203C_ = null;
      }

      this.spr_u203C_ = new spriwia(this.spr_u201D_, 2, 17);
      if (arg0 != null) {
         this.spr_u203C_.spr_u252F__u224B__uFEFF__u2014_(arg0);
      }

   }

   private int spr_u246B__u224B__uFEFF__u2014_(byte[] arg0, int arg1, sprwxia arg2) {
      try {
         return arg2 == null ? this.spr_u203C_.spr_u253E__u224B__uFEFF__u2014_(arg0, 0, arg1, 0) : this.spr_u203C_.spr_u2021__u224C__uFEFF__u2014_(arg0, 0, arg1, 0, arg2);
      } catch (sprtria var5) {
         if (var5.spr_u224C__u222B_() == 10013) {
            this.spr_u203C_.spr_u2551__u224B__uFEFF__u2014_(65535, 32, 1);
            return arg2 == null ? this.spr_u203C_.spr_u253E__u224B__uFEFF__u2014_(arg0, 0, arg1, 0) : this.spr_u203C_.spr_u2021__u224C__uFEFF__u2014_(arg0, 0, arg1, 0, arg2);
         } else {
            throw var5;
         }
      }
   }

   private byte[] spr_u2504__u224B__uFEFF__u2014_(byte[] arg0, int arg1) {
      byte[] recoveredValue0 = new byte[arg1];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvvja recoveredValue2 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprvvja recoveredValue3 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue2), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue3), (int)(0), (int)(arg1));
      return (byte[])(recoveredValue1);
   }

   private void spr_u250C__u224B__uFEFF__u2014_(com.spire.presentation.packages.sprwxia arg0) {
      try {
         com.spire.presentation.packages.spriwia recoveredValue0 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
         ((com.spire.presentation.packages.spriwia)(recoveredValue0)).spr_u3020__u224B__uFEFF__u2014_((com.spire.presentation.packages.spryqia)(arg0));
         return;
      } catch (com.spire.presentation.packages.sprtria recoveredValue1) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprtria)(recoveredValue1)).spr_u224C__u222B_();
         if (recoveredValue2 != 10013) {
            throw recoveredValue1;
         } else {
            com.spire.presentation.packages.spriwia recoveredValue3 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
            ((com.spire.presentation.packages.spriwia)(recoveredValue3)).spr_u2551__u224B__uFEFF__u2014_((int)(65535), (int)(32), (int)(1));
            com.spire.presentation.packages.spriwia recoveredValue4 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
            ((com.spire.presentation.packages.spriwia)(recoveredValue4)).spr_u3020__u224B__uFEFF__u2014_((com.spire.presentation.packages.spryqia)(arg0));
            return;
         }
      }
   }

   private com.spire.presentation.packages.sprmja spr_u253F__u2243__uFEFF__u2014_(byte[] arg0, int arg1, com.spire.presentation.packages.sprwxia arg2, com.spire.presentation.packages.sprljda arg3, java.lang.Object arg4) {
      try {
         if (!(arg2 != null)) {
            com.spire.presentation.packages.spriwia recoveredValue0 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
            com.spire.presentation.packages.sprmja recoveredValue1 = ((com.spire.presentation.packages.spriwia)(recoveredValue0)).spr_u2510__u224C__uFEFF__u2014_((byte[])(arg0), (int)(0), (int)(arg1), (int)(0), (com.spire.presentation.packages.sprljda)(arg3), (java.lang.Object)(arg4));
            return (com.spire.presentation.packages.sprmja)(recoveredValue1);
         }
         com.spire.presentation.packages.spriwia recoveredValue2 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
         com.spire.presentation.packages.sprmja recoveredValue3 = ((com.spire.presentation.packages.spriwia)(recoveredValue2)).spr_u2018__u2247__uFEFF__u2014_((byte[])(arg0), (int)(0), (int)(arg1), (int)(0), (com.spire.presentation.packages.spryqia)(arg2), (com.spire.presentation.packages.sprljda)(arg3), (java.lang.Object)(arg4));
         return (com.spire.presentation.packages.sprmja)(recoveredValue3);
      } catch (com.spire.presentation.packages.sprtria recoveredValue4) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprtria)(recoveredValue4)).spr_u224C__u222B_();
         if (!(recoveredValue5 != 10013)) {
            com.spire.presentation.packages.spriwia recoveredValue6 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
            ((com.spire.presentation.packages.spriwia)(recoveredValue6)).spr_u2551__u224B__uFEFF__u2014_((int)(65535), (int)(32), (int)(1));
            if (!(arg2 != null)) {
               com.spire.presentation.packages.spriwia recoveredValue7 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
               com.spire.presentation.packages.sprmja recoveredValue8 = ((com.spire.presentation.packages.spriwia)(recoveredValue7)).spr_u2510__u224C__uFEFF__u2014_((byte[])(arg0), (int)(0), (int)(arg1), (int)(0), (com.spire.presentation.packages.sprljda)(arg3), (java.lang.Object)(arg4));
               return (com.spire.presentation.packages.sprmja)(recoveredValue8);
            }
            com.spire.presentation.packages.spriwia recoveredValue9 = ((com.spire.presentation.packages.sprmiia)(this)).spr_u203C_;
            com.spire.presentation.packages.sprmja recoveredValue10 = ((com.spire.presentation.packages.spriwia)(recoveredValue9)).spr_u2018__u2247__uFEFF__u2014_((byte[])(arg0), (int)(0), (int)(arg1), (int)(0), (com.spire.presentation.packages.spryqia)(arg2), (com.spire.presentation.packages.sprljda)(arg3), (java.lang.Object)(arg4));
            return (com.spire.presentation.packages.sprmja)(recoveredValue10);
         }
         throw recoveredValue4;
      }
   }
}
