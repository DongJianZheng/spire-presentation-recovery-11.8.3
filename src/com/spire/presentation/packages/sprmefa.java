package com.spire.presentation.packages;

public final class sprmefa extends sprlrea implements sprnna {
   private byte spr_u00B6_;
   private int spr_u201C_;
   public static final int spr_u2018_ = 10;
   private byte spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   public static final int spr_u201D_ = 44;
   private int spr_u2031_;

   

   public void spr_u253D__u00AE__uFEFF__u2014_/* $VF was: spr┽®﻿— */(boolean i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      byte b0 = this.spr_u2020_;
      sprmefa sprmefa;
      if (i) {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) | 64);
         sprmefa = this;
      } else {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) & 191);
         sprmefa = this;
      }

      sprmefa.spr_u2020_ = b0;
   }

   @Override
   public int spr_u2554__u00A9_/* $VF was: spr╔© */() {
      sprwifa sprwifa;
      if ((sprwifa = this.spr_u2533__u2026__uFEFF__u2014_/* $VF was: spr┳…﻿— */()) == null) {
         return 0;
      }

      sprvna sprvna;
      return (sprvna = this.spr_u2031__u2026__uFEFF__u2014_/* $VF was: spr‱…﻿— */()) != null
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprwifa.spr_u06E9__u00A9__uFEFF__u2014_/* $VF was: spr۩©﻿— */(), 6) < sprvna.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */()
         ? sprvna.spr_u2554__u2018_/* $VF was: spr╔‘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprwifa.spr_u06E9__u00A9__uFEFF__u2014_/* $VF was: spr۩©﻿— */(), 6))
         : 0;
   }

   

   public sprwifa spr_u2533__u2026__uFEFF__u2014_/* $VF was: spr┳…﻿— */() {
      sprwifa sprwifa = null;
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u253F__u2517_/* $VF was: spr┿┗ */(), sprjgfa.class)) {
         sprnna[] asprnna = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u253F__u2517_/* $VF was: spr┿┗ */(), sprjgfa.class).spr_u2476__u2516_/* $VF was: spr⑶┖ */();

         int i;
         for (int j = i = 0; j < asprnna.length; j = ++i) {
            if (asprnna[i] == this) {
               sprnna sprnna;
               if (i > 0 && spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprnna = asprnna[i - 1], sprwifa.class)) {
                  sprwifa = (sprwifa)sprnna;
               }
               break;
            }
         }
      }

      return sprwifa;
   }

   public void spr_u2122__u2592_/* $VF was: spr™▒ */(int i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u203C_ = i;
   }

   public int spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u201C_;
   }

   @Override
   public int spr_u258F__u25A5_/* $VF was: spr▏▥ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00B6_, 6);
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2026_;
   }

   

   public void spr_u00B6__u2026__uFEFF__u2014_/* $VF was: spr¶…﻿— */(byte i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6)) {
         if ((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6) & 128) > 0 && this.spr_u2579__u2512_/* $VF was: spr╹┒ */() == null) {
            throw new sprawja(
               "value",
               sprvye.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "9\u0015\b]\u000b\u0011\f\u001a\u001e]\f\u000f\b]\u0004\u0013\u000e\u0012\u001f\u000f\b\u001e\u0019]\u001e\u0014\u0003\u001e\b]\u001d\u001c\u0001\u0018\u0019\t\b]\u0004\u000eM\u0013\u0002\tM\r\u001f\u0018\u001e\u0018\u0003\tM\u001f\u0018\tM\u001b\u0001\u001c\n\u000eM\u0014\u0003\u0019\u0004\u001e\f\t\b]\u0004\tM\u0014\u001eS"
               )
            );
         }

         if ((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6) & 128) == 0 && this.spr_u2579__u2512_/* $VF was: spr╹┒ */() != null) {
            throw new sprawja(
               "value", sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ddu,v`qkc,q~u,ybscb~uod,ce~ou,`m|idxu,y\u007f0|bici~x0nex0j|mw\u007f0e~hyoqxu,yx0ec,~cd\"")
            );
         }

         if (this.spr_u2579__u2512_/* $VF was: spr╹┒ */() != null
            && this.spr_u2579__u2512_/* $VF was: spr╹┒ */().spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */() != 2 << (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6) & 7)) {
            throw new sprawja(
               "value",
               sprvye.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ")\u0005\u0018M\u001b\u0001\u001c\n\u000eM\u001c\u001f\u0018M\u0014\u0003\u001e\u0002\u000f\u001f\u0018\u000e\tM\u000e\u0004\u0013\u000e\u0018M\r\f\u0011\b\t\u0019\u0018M\u0018\u0003\t\u001f\u0014\b\u000eM\u001e\u0002\b\u0003\tM\u0019\u0002]\u0003\u0012\u0019]\u000e\u0012\u001f\u000f\b\u000e\u001d\u0012\u0003\u0019M\t\u0002]\u000b\u0011\f\u001a\u001e]\b\u0013\u0019\u000f\u0004\u0018\u001e]\u000e\u0012\u0018\u0013\u0019S"
               )
            );
         }

         this.spr_u2020_ = (byte)i;
      }
   }

   

   

   

   public void spr_u25A5__u2026__uFEFF__u2014_/* $VF was: spr▥…﻿— */(byte i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6) > 8) {
         throw new sprawja("value", sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dc\u007f,rew,red\u007f0|u~0|ytu`>,Ddu,}mhe}m|,q`|cgit,y\u007f040nyxc\""));
      }

      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6) < 2) {
         throw new sprawja(
            "value",
            sprvye.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9\u0012\u0002]\u001e\u0010\f\u0011\u0001]\u000f\u0014\u0019\u000eM\r\b\u000fM\r\u0004\u0005\b\u0011C]9\u0015\b]\u0000\u0014\u0003\u0014\u0000\u001c\u0001]\f\u0011\u0001\u0012\u001a\u0018\t]\u0004\u000eMOM\u001f\u0004\t\u001eS"
            )
         );
      }

      this.spr_u00B6_ = (byte)i;
   }

      public static com.spire.presentation.packages.sprvna spr_u2547__u2026__uFEFF__u2014_(com.spire.presentation.packages.sprvna arg0, com.spire.presentation.packages.sprvna arg1) {
      java.lang.Object recoveredValue0 = null;
      if (arg0 == null) {
         if (arg1 == null) {
            if (!(recoveredValue0 != null)) {
               com.spire.presentation.packages.sprfbfa recoveredValue4 = new com.spire.presentation.packages.sprfbfa((java.lang.String)((com.spire.presentation.packages.sprbxba.spr_u2156__u201C_((java.lang.String)(("Oqb~cd,gcbg0{yxx,WEV,v~qau,`ehi|\u007f0\u007fybsi0|q`uxdi0ec,~cd,`~u\u007fubd,~iyxxib,yb0KYJ0e}mwi0b\u007f~0e~,WEV,v~qau\"0Xy|*,cidy`,sc|cb,`m|idxu,veb\u007fd\""))))));
               throw recoveredValue4;
            }
            return (com.spire.presentation.packages.sprvna)((com.spire.presentation.packages.sprvna)(recoveredValue0));
         } else {
            com.spire.presentation.packages.sprvna recoveredValue5 = arg1;
            if (!(recoveredValue5 != null)) {
               com.spire.presentation.packages.sprfbfa recoveredValue9 = new com.spire.presentation.packages.sprfbfa((java.lang.String)((com.spire.presentation.packages.sprbxba.spr_u2156__u201C_((java.lang.String)(("Oqb~cd,gcbg0{yxx,WEV,v~qau,`ehi|\u007f0\u007fybsi0|q`uxdi0ec,~cd,`~u\u007fubd,~iyxxib,yb0KYJ0e}mwi0b\u007f~0e~,WEV,v~qau\"0Xy|*,cidy`,sc|cb,`m|idxu,veb\u007fd\""))))));
               throw recoveredValue9;
            }
            return (com.spire.presentation.packages.sprvna)(recoveredValue5);
         }
      } else {
         com.spire.presentation.packages.sprvna recoveredValue10 = arg0;
         if (!(arg0 != null)) {
            com.spire.presentation.packages.sprfbfa recoveredValue14 = new com.spire.presentation.packages.sprfbfa((java.lang.String)((com.spire.presentation.packages.sprbxba.spr_u2156__u201C_((java.lang.String)(("Oqb~cd,gcbg0{yxx,WEV,v~qau,`ehi|\u007f0\u007fybsi0|q`uxdi0ec,~cd,`~u\u007fubd,~iyxxib,yb0KYJ0e}mwi0b\u007f~0e~,WEV,v~qau\"0Xy|*,cidy`,sc|cb,`m|idxu,veb\u007fd\""))))));
            throw recoveredValue14;
         }
         return (com.spire.presentation.packages.sprvna)(recoveredValue10);
      }
   }


   public static void spr_u00B6__u2018__uFEFF__u2014_/* $VF was: spr¶‘﻿— */(sprvsea sprvsea, sprcrfa sprcrfa, byte i) {
      sprvsea.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)44);
      sprvsea.spr_u25A1__u00A9_/* $VF was: spr□© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */(), 9)));
      sprvsea.spr_u25A1__u00A9_/* $VF was: spr□© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */(), 9)));
      sprvsea.spr_u25A1__u00A9_/* $VF was: spr□© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), 9)));
      sprvsea.spr_u25A1__u00A9_/* $VF was: spr□© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 9)));
      sprvsea.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
   }

   @Override
   public boolean spr_u2524__u2122__uFEFF__u2014_/* $VF was: spr┤™﻿— */() {
      sprwifa sprwifa;
      return (sprwifa = this.spr_u2533__u2026__uFEFF__u2014_/* $VF was: spr┳…﻿— */()) == null ? false : sprwifa.spr_u2524__u2122__uFEFF__u2014_/* $VF was: spr┤™﻿— */();
   }

   @Override
   public void spr_u250B__u2122__uFEFF__u2014_/* $VF was: spr┋™﻿— */(spreen spreen) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      sprvsea sprvsea = new sprvsea(spreen);

      try {
         spr_u00B6__u2018__uFEFF__u2014_/* $VF was: spr¶‘﻿— */(
            sprvsea,
            new sprcrfa(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u203C_, 8), spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201C_, 8), this.spr_u2031_, this.spr_u2026_),
            this.spr_u2020_
         );
         sprvna sprvna;
         if ((sprvna = this.spr_u2579__u2512_/* $VF was: spr╹┒ */()) != null) {
            sprbifa.spr_u06E9__u2026__uFEFF__u2014_/* $VF was: spr۩…﻿— */(sprvsea, sprvna);
         }

         spr_u21C6__u2026__uFEFF__u2014_/* $VF was: spr⇆…﻿— */(this, sprvsea, this.spr_u2031__u2026__uFEFF__u2014_/* $VF was: spr‱…﻿— */(), this.spr_u00B6_, this.spr_u2590__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▐﻿—﻿— */());
      } finally {
         if (sprvsea != null) {
            sprvsea.dispose();
         }
      }
   }

   public byte spr_u258D__u2026__uFEFF__u2014_/* $VF was: spr▍…﻿— */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u00B6_;
   }

   public void spr_u2579__u00A9__uFEFF__u2014_/* $VF was: spr╹©﻿— */(boolean i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      byte b0 = this.spr_u2020_;
      sprmefa sprmefa;
      if (i) {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) | 32);
         sprmefa = this;
      } else {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) & 223);
         sprmefa = this;
      }

      sprmefa.spr_u2020_ = b0;
   }

   public byte spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u2020_;
   }

   public boolean spr_u06E9__u00AE__uFEFF__u2014_/* $VF was: spr۩®﻿— */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 6) & 32) != 0;
   }

   public static void spr_u21C6__u2026__uFEFF__u2014_(com.spire.presentation.packages.sprtqea arg0, com.spire.presentation.packages.sprvsea arg1, com.spire.presentation.packages.sprvna arg2, byte arg3, boolean arg4) {
      if (!(arg2 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprvye.spr_u2156__u201C_((java.lang.String)(("\r\f\u0011\b\t\u0019\u0018"))))));
         throw recoveredValue3;
      }
      ((com.spire.presentation.packages.sprvsea)(arg1)).spr_u00AE__u2503_((byte)(arg3));
      com.spire.presentation.packages.sprmefa.spr_u3027__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprtqea)(arg0), (com.spire.presentation.packages.sprvsea)(arg1), (com.spire.presentation.packages.sprvna)(arg2), (byte)(arg3), (boolean)(arg4));
      return;
   }

   @Override
   public void spr_u25A4__u00A7__uFEFF__u2014_/* $VF was: spr▤§﻿— */(boolean i) {
      if (this.spr_u2533__u2026__uFEFF__u2014_/* $VF was: spr┳…﻿— */() != null) {
         this.spr_u2533__u2026__uFEFF__u2014_/* $VF was: spr┳…﻿— */().spr_u25A4__u00A7__uFEFF__u2014_/* $VF was: spr▤§﻿— */((boolean)i);
      } else if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u253F__u2517_/* $VF was: spr┿┗ */(), sprjgfa.class)) {
         sprnna[] asprnna = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u253F__u2517_/* $VF was: spr┿┗ */(), sprjgfa.class).spr_u2476__u2516_/* $VF was: spr⑶┖ */();

         int j;
         for (int k = j = 0; k < asprnna.length; k = ++j) {
            if (asprnna[j] == this) {
               sprjgfa sprjgfa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u253F__u2517_/* $VF was: spr┿┗ */(), sprjgfa.class);
               sprwifa sprwifa = new sprwifa();
               sprwifa.spr_u25A4__u00A7__uFEFF__u2014_/* $VF was: spr▤§﻿— */((boolean)i);
               sprjgfa.spr_u2526__u2026__uFEFF__u2014_/* $VF was: spr┦…﻿— */(j, sprwifa);
            }
         }
      } else {
         throw new sprfifa(
            sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Ddu,r`\u007fo{,tcu\u007f0b\u007fx0nu`\u007fbw,dc0m~u0e}mwi0m~h0xbm~\u007f`mbi~x0o\u007f`\u007f~0o\u007fy|h0b\u007fx0nu,cid\""
            )
         );
      }
   }

   public static byte spr_u2593__u2026__uFEFF__u2014_/* $VF was: spr▓…﻿— */(sprvna sprvna, boolean i, boolean j) {
      byte b0 = 0;
      if (sprvna != null) {
         if (sprvna.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */() == 1) {
            throw new sprawja(
               sprvye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0012\u0001\u0012\u001f-\f\u0011\b\t\u0019\u0018"),
               sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "Ddu,sc|cb,`m|idxu,}ycx0o\u007fbdmyb0i~xbeu\u007f0o\u007fy~x0iayq`0x\u007f,ddu,`cgib,\u007fj0>>,]e~e}m|,ubd~yic,scebd,q~u,\",qbt,}mhe}m|,\"9&\""
               )
            );
         }

         byte b1 = 0;

         int k;
         for (int l = k = sprvna.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */(); l > 2; l = k) {
            if ((k & 1) == 1) {
               throw new sprawja(
                  sprvye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0012\u0001\u0012\u001f-\f\u0011\b\t\u0019\u0018"),
                  sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "Ddu,sc|cb,`m|idxu,}ycx0o\u007fbdmyb0i~xbeu\u007f0o\u007fy~x0iayq`0x\u007f,ddu,`cgib,\u007fj0>>,]e~e}m|,ubd~yic,scebd,q~u,\",qbt,}mhe}m|,\"9&\""
                  )
               );
            }

            k >>= 1;
            b1++;
         }

         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6)), 6) | 128);
      }

      if (i) {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) | 32);
      }

      if (j) {
         b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) | 64);
      }

      return b0;
   }

      public void spr_u2242__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprvna arg0, com.spire.presentation.packages.sprvna arg1) {
      byte recoveredValue0 = ((com.spire.presentation.packages.sprmefa)(this)).spr_u2020_;
      java.lang.Byte recoveredValue1 = java.lang.Byte.valueOf((byte)(recoveredValue0));
      int recoveredValue2 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue1), (int)(6));
      int recoveredValue3 = (recoveredValue2 & 32);
      if (recoveredValue3 <= 0) {
         byte recoveredValue4 = ((com.spire.presentation.packages.sprmefa)(this)).spr_u2020_;
         java.lang.Byte recoveredValue5 = java.lang.Byte.valueOf((byte)(recoveredValue4));
         int recoveredValue6 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue5), (int)(6));
         int recoveredValue7 = (recoveredValue6 & 64);
         if (recoveredValue7 <= 0) {
            byte recoveredValue8 = com.spire.presentation.packages.sprmefa.spr_u2593__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg1), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
            ((com.spire.presentation.packages.sprmefa)(this)).spr_u2020_ = recoveredValue8;
            super.spr_u2242__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg0), (com.spire.presentation.packages.sprvna)(arg1));
            return;
         } else {
            byte recoveredValue9 = com.spire.presentation.packages.sprmefa.spr_u2593__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg1), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
            ((com.spire.presentation.packages.sprmefa)(this)).spr_u2020_ = recoveredValue9;
            super.spr_u2242__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg0), (com.spire.presentation.packages.sprvna)(arg1));
            return;
         }
      } else {
         byte recoveredValue10 = ((com.spire.presentation.packages.sprmefa)(this)).spr_u2020_;
         java.lang.Byte recoveredValue11 = java.lang.Byte.valueOf((byte)(recoveredValue10));
         int recoveredValue12 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue11), (int)(6));
         int recoveredValue13 = (recoveredValue12 & 64);
         if (recoveredValue13 <= 0) {
            byte recoveredValue14 = com.spire.presentation.packages.sprmefa.spr_u2593__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg1), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
            ((com.spire.presentation.packages.sprmefa)(this)).spr_u2020_ = recoveredValue14;
            super.spr_u2242__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg0), (com.spire.presentation.packages.sprvna)(arg1));
            return;
         } else {
            byte recoveredValue15 = com.spire.presentation.packages.sprmefa.spr_u2593__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg1), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
            ((com.spire.presentation.packages.sprmefa)(this)).spr_u2020_ = recoveredValue15;
            super.spr_u2242__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg0), (com.spire.presentation.packages.sprvna)(arg1));
            return;
         }
      }
   }


   

   @Override
   public void spr_u2518__u00B6__uFEFF__u2014_/* $VF was: spr┘¶﻿— */(int i) {
      sprwifa sprwifax = this.spr_u2533__u2026__uFEFF__u2014_/* $VF was: spr┳…﻿— */();
      sprvna sprvna = this.spr_u2031__u2026__uFEFF__u2014_/* $VF was: spr‱…﻿— */();
      int j = i;
      if (sprwifax == null) {
         if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u253F__u2517_/* $VF was: spr┿┗ */(), sprjgfa.class)) {
            throw new sprfifa(
               sprvye.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "9\u0015\b]\u000f\u0011\u0002\u001e\u0006]\t\u0012\b\u000eM\u0013\u0002\tM\u001f\b\u0011\u0002\u0013\n]\u0019\u0012M\u001c\u0003\u0004M\u0014\u0000\u001c\n\u0018M\u001c\u0003\u0019M\t\u001f\u001c\u0003\u000e\u001d\u001c\u001f\u0018\u0003\tM\u001e\u0002\u0011\u0002\u000fM\u001e\u0002\b\u0001\u0019M\u0013\u0002\tM\u001f\b]\u001e\u0018\u0019S"
               )
            );
         }

         sprnna[] asprnna = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u253F__u2517_/* $VF was: spr┿┗ */(), sprjgfa.class).spr_u2476__u2516_/* $VF was: spr⑶┖ */();

         int k;
         for (int l = k = 0; l < asprnna.length; l = ++k) {
            if (asprnna[k] == this) {
               sprjgfa sprjgfa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u253F__u2517_/* $VF was: spr┿┗ */(), sprjgfa.class);
               sprwifa sprwifax__local378_24 = new sprwifa();
               sprwifax__local378_24.spr_u2327__u2026__uFEFF__u2014_/* $VF was: spr⌧…﻿— */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprvna.spr_u00A9__u2019_/* $VF was: spr©’ */(j), 9));
               sprwifax__local378_24.spr_u25A4__u00A7__uFEFF__u2014_/* $VF was: spr▤§﻿— */(true);
               sprjgfa.spr_u2526__u2026__uFEFF__u2014_/* $VF was: spr┦…﻿— */(k, sprwifax__local378_24);
               return;
            }
         }
      }

      if (sprvna != null) {
         sprwifax.spr_u2327__u2026__uFEFF__u2014_/* $VF was: spr⌧…﻿— */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprvna.spr_u00A9__u2019_/* $VF was: spr©’ */(j), 9));
      }
   }

   public void spr_u2030__u2592_/* $VF was: spr‰▒ */(int i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u201C_ = i;
   }

   public boolean spr_u2590__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▐﻿—﻿— */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 6) & 64) != 0;
   }

   public int spr_u2580__u2509_/* $VF was: spr▀┉ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u203C_;
   }

   @Override
   public void spr_u251D__u00B6__uFEFF__u2014_/* $VF was: spr┝¶﻿— */(int i, int j) {
      this.spr_u2031_ = i;
      this.spr_u2026_ = j;
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2031_;
   }

   private sprvna spr_u2031__u2026__uFEFF__u2014_() {
      sprvna var1 = null;
      if (this.spr_u253F__u2517_() != null) {
         var1 = this.spr_u253F__u2517_().spr_u2579__u2512_();
      }

      return spr_u2547__u2026__uFEFF__u2014_(this.spr_u2579__u2512_(), var1);
   }

   private void spr_u252D__u2026__uFEFF__u2014_(com.spire.presentation.packages.sprvna arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5, boolean arg6, byte arg7) {
      byte recoveredValue0 = com.spire.presentation.packages.sprmefa.spr_u2593__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg0), (boolean)(arg5), (boolean)(arg6));
      this.spr_u2020_ = recoveredValue0;
      this.spr_u203C_ = arg1;
      this.spr_u201C_ = arg2;
      java.lang.Byte recoveredValue1 = java.lang.Byte.valueOf((byte)(arg7));
      int recoveredValue2 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue1), (int)(6));
      if (recoveredValue2 <= 8) {
         java.lang.Byte recoveredValue3 = java.lang.Byte.valueOf((byte)(arg7));
         int recoveredValue4 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue3), (int)(6));
         if (recoveredValue4 >= 2) {
            this.spr_u00B6_ = arg7;
            this.spr_u2031_ = arg3;
            this.spr_u2026_ = arg4;
            return;
         } else {
            this.spr_u00B6_ = (byte)2;
            this.spr_u2031_ = arg3;
            this.spr_u2026_ = arg4;
            return;
         }
      } else {
         this.spr_u00B6_ = (byte)8;
         this.spr_u2031_ = arg3;
         this.spr_u2026_ = arg4;
         return;
      }
   }


   public sprmefa(com.spire.presentation.packages.sprtqea arg0, int arg1, int arg2) {
      this((com.spire.presentation.packages.sprtqea)(arg0), (int)(arg1), (int)(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (byte)((byte)(8)));
      return;
   }

   public sprmefa(com.spire.presentation.packages.sprqgfa arg0, int arg1, int arg2, int arg3, int arg4, com.spire.presentation.packages.sprvna arg5, boolean arg6, boolean arg7, byte arg8) {
      super((com.spire.presentation.packages.sprvna)(arg5));
      java.lang.Integer recoveredValue0 = java.lang.Integer.valueOf((int)(arg3));
      int recoveredValue1 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue0), (int)(8));
      java.lang.Integer recoveredValue2 = java.lang.Integer.valueOf((int)(arg4));
      int recoveredValue3 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue2), (int)(8));
      this.spr_u252D__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg5), (int)(arg1), (int)(arg2), (int)(recoveredValue1), (int)(recoveredValue3), (boolean)(arg6), (boolean)(arg7), (byte)(arg8));
      if (arg0 == null) {
         return;
      } else {
         ((com.spire.presentation.packages.sprmefa)(this)).spr_uFE3B__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprgha)(arg0));
         ((com.spire.presentation.packages.sprqgfa)(arg0)).spr_u3180__u00B6__uFEFF__u2014_((com.spire.presentation.packages.sprmefa)(this));
         return;
      }
   }

   public sprmefa(int arg0, int arg1, int arg2, int arg3) {
      this((com.spire.presentation.packages.sprqgfa)(null), (int)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (com.spire.presentation.packages.sprvna)(null), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (byte)((byte)(8)));
      return;
   }

   public sprmefa(int arg0, int arg1) {
      this((int)(0), (int)(0), (int)(arg0), (int)(arg1));
      return;
   }

   public sprmefa(com.spire.presentation.packages.sprtqea arg0) {
      this((com.spire.presentation.packages.sprtqea)(arg0), (int)(0), (int)(0), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (byte)((byte)(8)));
      return;
   }

   public sprmefa(com.spire.presentation.packages.sprtqea arg0, int arg1, int arg2, boolean arg3, boolean arg4, byte arg5) {
      super();
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("image")));
         throw recoveredValue2;
      }
      com.spire.presentation.packages.sprvkfa recoveredValue4 = new com.spire.presentation.packages.sprvkfa((com.spire.presentation.packages.sprtqea)(arg0));
      this.spr_u252F__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvkfa)(recoveredValue4), (int)(arg1), (int)(arg2), (boolean)(arg3), (boolean)(arg4), (byte)(arg5));
      return;
   }

   public sprmefa(int arg0, int arg1, int arg2, int arg3, com.spire.presentation.packages.sprvna arg4, boolean arg5, boolean arg6, byte arg7) {
      this((com.spire.presentation.packages.sprqgfa)(null), (int)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (com.spire.presentation.packages.sprvna)(arg4), (boolean)(arg5), (boolean)(arg6), (byte)(arg7));
      return;
   }

   private void spr_u252F__u2026__uFEFF__u2014_(com.spire.presentation.packages.sprvkfa arg0, int arg1, int arg2, boolean arg3, boolean arg4, byte arg5) {
      try {
         com.spire.presentation.packages.sprtqea recoveredValue0 = ((com.spire.presentation.packages.sprvkfa)(arg0)).spr_u251D__u00A9__uFEFF__u2014_();
         com.spire.presentation.packages.sprvna recoveredValue1 = ((com.spire.presentation.packages.sprtqea)(recoveredValue0)).spr_u2579__u2512_();
         com.spire.presentation.packages.sprtqea recoveredValue2 = ((com.spire.presentation.packages.sprvkfa)(arg0)).spr_u251D__u00A9__uFEFF__u2014_();
         int recoveredValue3 = ((com.spire.presentation.packages.sprtqea)(recoveredValue2)).spr_u222B__u00AC_();
         com.spire.presentation.packages.sprtqea recoveredValue4 = ((com.spire.presentation.packages.sprvkfa)(arg0)).spr_u251D__u00A9__uFEFF__u2014_();
         int recoveredValue5 = ((com.spire.presentation.packages.sprtqea)(recoveredValue4)).spr_u2525__uFEFF__u2014_();
         this.spr_u252D__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(recoveredValue1), (int)(arg1), (int)(arg2), (int)(recoveredValue3), (int)(recoveredValue5), (boolean)(arg3), (boolean)(arg4), (byte)(arg5));
         com.spire.presentation.packages.sprtqea recoveredValue6 = ((com.spire.presentation.packages.sprvkfa)(arg0)).spr_u251D__u00A9__uFEFF__u2014_();
         com.spire.presentation.packages.sprvna recoveredValue7 = ((com.spire.presentation.packages.sprtqea)(recoveredValue6)).spr_u2579__u2512_();
         ((com.spire.presentation.packages.sprmefa)(this)).spr_u00A7__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(recoveredValue7));
         ((com.spire.presentation.packages.sprmefa)(this)).spr_uFE3B__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprgha)(arg0));
         return;
      } catch (java.lang.RuntimeException recoveredValue8) {
         ((com.spire.presentation.packages.sprvkfa)(arg0)).dispose();
         throw recoveredValue8;
      }
   }

   private static void spr_u3027__u2026__uFEFF__u2014_(com.spire.presentation.packages.sprtqea arg0, com.spire.presentation.packages.sprvsea arg1, com.spire.presentation.packages.sprvna arg2, byte arg3, boolean arg4) {
      com.spire.presentation.packages.sprxffa recoveredValue5 = new com.spire.presentation.packages.sprxffa((com.spire.presentation.packages.sprtqea)(arg0), (com.spire.presentation.packages.sprvsea)(arg1), (com.spire.presentation.packages.sprvna)(arg2), (int)((com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)((java.lang.Byte.valueOf((byte)(arg3)))), (int)(6)))), (int)((((com.spire.presentation.packages.sprtqea)(arg0)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprtqea)(arg0)).spr_u2525__uFEFF__u2014_())));
      com.spire.presentation.packages.sprxffa recoveredValue6 = recoveredValue5;
      tryExitrecoveredValue7: {
tryExitrecoveredValue8: {
try {
         if ((arg4 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprcrfa recoveredValue9 = ((com.spire.presentation.packages.sprtqea)(arg0)).spr_u2122__u2013_();
            com.spire.presentation.packages.sprcrfa recoveredValue10 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue9)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprztfa.spr_u2528__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue10), (com.spire.presentation.packages.sprcca)(recoveredValue6));
            
            break tryExitrecoveredValue7;
         } else {
            com.spire.presentation.packages.sprcrfa recoveredValue12 = ((com.spire.presentation.packages.sprtqea)(arg0)).spr_u2122__u2013_();
            com.spire.presentation.packages.sprcrfa recoveredValue13 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue12)).spr_u215C__u2530_();
            int recoveredValue14 = ((com.spire.presentation.packages.sprtqea)(arg0)).spr_u222B__u00AC_();
            int recoveredValue15 = ((com.spire.presentation.packages.sprtqea)(arg0)).spr_u2525__uFEFF__u2014_();
            com.spire.presentation.packages.sprztfa.spr_u252F__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue13), (int)(recoveredValue14), (int)(recoveredValue15), (com.spire.presentation.packages.sprcca)(recoveredValue6));
            
            break tryExitrecoveredValue8;
         }
      } catch (java.lang.Throwable recoveredValue17) {
         if (recoveredValue6 == null) {
            throw recoveredValue17;
         } else {
            ((com.spire.presentation.packages.sprxt)(recoveredValue6)).dispose();
            throw recoveredValue17;
         }
      }
      }
      if (!(recoveredValue6 == null)) {
         ((com.spire.presentation.packages.sprxt)(recoveredValue6)).dispose();
         return;
      }
      return;

      }
      if (!(recoveredValue6 == null)) {
         ((com.spire.presentation.packages.sprxt)(recoveredValue6)).dispose();
         return;
      }
      return;

   }
}
