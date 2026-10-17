package com.spire.presentation.packages;

public class sprjria extends spreen implements sprxt {
   private int spr_u2018_;
   private spriwia spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_ = false;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public int spr_u232E__u2502_/* $VF was: spr⌮│ */() {
      int i;
      return (i = this.spr_u2020_.spr_u2551__u2243__uFEFF__u2014_/* $VF was: spr║≃﻿— */()) <= 0 ? sprunha.spr_u2031_ : i;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      throw new sprmmia();
   }

   @Override
   public void spr_u2526__u2502_/* $VF was: spr┦│ */(sprmja sprmja) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (sprmja == null) {
         throw new sprkyja(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("#>;#!m0(18.9b$1m,8.!"));
      }

      spriwia spriwia = this.spr_u2020_;
      if (this.spr_u2020_ == null) {
         throw new sprwdda(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":P\u0017Q\u001c\\\rV\u0016QY\\\u0015P\nZ\u001d"));
      }

      try {
         spriwia.spr_u2554__u2243__uFEFF__u2014_/* $VF was: spr╔≃﻿— */(sprmja);
      } catch (RuntimeException runtimeexception) {
         throw new sprwdda(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007#&\u001a0$6(b+#$.80("), runtimeexception);
      }
   }

   public sprjria(spriwia spriwia, int i, boolean j) {
      if (spriwia == null) {
         throw new sprkyja(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0016\\\u0012Z\r\u001f\u0010LYQ\fS\u0015"));
      }

      if (spriwia.spr_u25A7__u224C__uFEFF__u2014_/* $VF was: spr▧≌﻿— */() != 1) {
         throw new sprquha(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\"!&'9b$1m,\"6m-+b9;='m\u001190(# "), sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0016\\\u0012Z\r"));
      }

      if (!spriwia.spr_u2543__u2243__uFEFF__u2014_/* $VF was: spr╃≃﻿— */()) {
         throw new sprwdda(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003-9b.-#,(!9')"));
      }

      if (!spriwia.spr_u215C__u224B__uFEFF__u2014_/* $VF was: spr⅜≋﻿— */()) {
         throw new sprwdda(
            sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "6O\u001cM\u0018K\u0010P\u0017\u001f\u0017P\r\u001f\u0018S\u0015P\u000eZ\u001d\u001f\u0016QY^YQ\u0016QT]\u0015P\u001aT\u0010Q\u001e\u001f\nP\u001aT\u001cKW"
            )
         );
      }

      this.spr_u2020_ = spriwia;
      this.spr_u201D_ = (boolean)j;
      this.spr_u2018_ = i;
      this.spr_u2031_ = this.spr_u251D__u2502_/* $VF was: spr┝│ */();
      this.spr_u2026_ = this.spr_u201D__u2502_/* $VF was: spr”│ */();
   }

   public boolean spr_u2533__u224C__uFEFF__u2014_/* $VF was: spr┳≌﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25A1__u2501_/* $VF was: spr□━ */(int i) {
      if (i <= 0 && i != sprunha.spr_u2031_) {
         throw new sprawja("value", sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016%'m4,.8'm1='.+++(&m+>b!'>1m6%##b\"0m'<7,.m6\"b7'?-m##&m+>b#-9b\u0004,++#+9'c"));
      }

      this.spr_u2020_.spr_u2517__u2243__uFEFF__u2014_/* $VF was: spr┗≃﻿— */(i);
   }

   @Override
   public void spr_u2022__u2502_/* $VF was: spr•│ */(int i) {
      if (i <= 0 && i != sprunha.spr_u2031_) {
         throw new sprawja(
            "value",
            sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "-W\u001c\u001f\u000f^\u0015J\u001c\u001f\nO\u001c\\\u0010Y\u0010Z\u001d\u001f\u0010LYS\u001cL\n\u001f\rW\u0018QYP\u000b\u001f\u001cN\f^\u0015\u001f\rPYE\u001cM\u0016\u001f\u0018Q\u001d\u001f\u0010LYQ\u0016KYv\u0017Y\u0010Q\u0010K\u001c"
            )
         );
      }

      this.spr_u2020_.spr_u2538__u224B__uFEFF__u2014_/* $VF was: spr┸≋﻿— */(i);
   }

   public boolean spr_u21C6__u224C__uFEFF__u2014_/* $VF was: spr⇆≌﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public void finalize() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(false);
   }

   @Override
   public boolean spr_uFEFF__u2014__u2503_/* $VF was: spr﻿—┃ */() {
      return true;
   }

   public void spr_u201C__u2247__uFEFF__u2014_/* $VF was: spr“≇﻿— */() {
      this.spr_u2020_.spr_u253D__u2243__uFEFF__u2014_/* $VF was: spr┽≃﻿— */();
   }

   public sprjria(spriwia spriwia, boolean i) {
      this(spriwia, 3, (boolean)i);
   }

   public sprjria(spriwia spriwia) {
      this(spriwia, 3, false);
   }

   public void spr_u00B6__u224C__uFEFF__u2014_/* $VF was: spr¶≌﻿— */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   @Override
   public int spr_u2590__u2502_/* $VF was: spr▐│ */(sprmja sprmja) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (sprmja == null) {
         throw new sprkyja(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("#>;#!m0(18.9b$1m,8.!"));
      }

      spriwia spriwia = this.spr_u2020_;
      if (this.spr_u2020_ == null) {
         throw new sprwdda(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":P\u0017Q\u001c\\\rV\u0016QY\\\u0015P\nZ\u001d"));
      }

      try {
         return spriwia.spr_u222B__u2247__uFEFF__u2014_/* $VF was: spr∫≇﻿— */(sprmja);
      } catch (RuntimeException runtimeexception) {
         throw new sprwdda(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b,)\u0010(#)b+#$.80("), runtimeexception);
      }
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia();
   }

   @Override
   public sprmja spr_u2592__u2501_/* $VF was: spr▒━ */(byte[] abyte, int i, int j, sprljda sprljda, Object object) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (abyte == null) {
         throw new sprkyja(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\fY\u001fZ\u000b\u001f\u0010LYQ\fS\u0015"));
      }

      int k = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */();
      if (i >= 0 && i <= k) {
         if (j >= 0 && i + j <= k) {
            spriwia spriwia = this.spr_u2020_;
            if (this.spr_u2020_ == null) {
               throw new sprwdda(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e-#,(!9+\",m!!->')"));
            }

            try {
               return spriwia.spr_u2510__u224C__uFEFF__u2014_/* $VF was: spr┐≌﻿— */(abyte, i, j, 0, sprljda, object);
            } catch (RuntimeException runtimeexception) {
               throw new sprwdda(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u001cX\u0010Q.M\u0010K\u001c\u001f\u001f^\u0010S\fM\u001c"), runtimeexception);
            }
         } else {
            throw new sprawja(
               sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001fY\nZ\r\u0014\nV\u0003ZYZ\u0001\\\u001cZ\u001dLYK\u0011ZYL\u0010E\u001c\u001f\u0016YY]\fY\u001fZ\u000b")
            );
         }
      } else {
         throw new sprawja(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"$+1(6m'5!(')1m6%'m1$8(b\"$m 8$+'?"));
      }
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(@sprbqa @sprkua byte[] abyte, int i, int j) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (abyte == null) {
         throw new sprkyja(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 8$+'?b$1m,8.!"));
      }

      if (i >= 0 && i <= sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */()) {
         if (j >= 0 && i + j <= sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */()) {
            spriwia spriwia = this.spr_u2020_;
            if (this.spr_u2020_ == null) {
               throw new sprwdda(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":P\u0017Q\u001c\\\rV\u0016QY\\\u0015P\nZ\u001d"));
            }

            try {
               return spriwia.spr_u253F_/* $VF was: spr┿ */(abyte, i, j, 0);
            } catch (RuntimeException runtimeexception) {
               throw new sprwdda(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010(#)b+#$.80("), runtimeexception);
            }
         } else {
            throw new sprawja(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("-+$>'9i>+7'm'5!(')1m6%'m1$8(b\"$m 8$+'?"));
         }
      } else {
         throw new sprawja(
            sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016Y\u001fL\u001cKYZ\u0001\\\u001cZ\u001dLYK\u0011ZYL\u0010E\u001c\u001f\u0016YY]\fY\u001fZ\u000b")
         );
      }
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia();
   }

   public boolean spr_u2585__u224C__uFEFF__u2014_/* $VF was: spr▅≌﻿— */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u2020_.spr_u3028__u2243__uFEFF__u2014_/* $VF was: spr〨≃﻿— */() > 0;
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u2018_ == 3 || this.spr_u2018_ == 2;
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia();
   }

   public spriwia spr_u2508__u00AE_/* $VF was: spr┈® */() {
      return this.spr_u2020_;
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      throw new sprmmia();
   }

   @Override
   public sprmja spr_u2582__u2502_/* $VF was: spr▂│ */(byte[] abyte, int i, int j, sprljda sprljda, Object object) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (abyte == null) {
         throw new sprkyja(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\fY\u001fZ\u000b\u001f\u0010LYQ\fS\u0015"));
      }

      int k = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */();
      if (i >= 0 && i <= k) {
         if (j >= 0 && i + j <= k) {
            spriwia spriwia = this.spr_u2020_;
            if (this.spr_u2020_ == null) {
               throw new sprwdda(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e-#,(!9+\",m!!->')"));
            }

            try {
               return spriwia.spr_u252E__u224B__uFEFF__u2014_/* $VF was: spr┮≋﻿— */(abyte, i, j, 0, sprljda, object);
            } catch (RuntimeException runtimeexception) {
               throw new sprwdda(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u001cX\u0010Q+Z\u001aZ\u0010I\u001c\u001f\u001f^\u0010S\fM\u001c"), runtimeexception);
            }
         } else {
            throw new sprawja(
               sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001fY\nZ\r\u0014\nV\u0003ZYZ\u0001\\\u001cZ\u001dLYK\u0011ZYL\u0010E\u001c\u001f\u0016YY]\fY\u001fZ\u000b")
            );
         }
      } else {
         throw new sprawja(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"$+1(6m'5!(')1m6%'m1$8(b\"$m 8$+'?"));
      }
   }

   public void spr_u322C__u20DD__u224B__uFEFF__u2014_/* $VF was: spr㈬⃝≋﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u203C_) {
         this.spr_u203C_ = true;
         if (this.spr_u201D_) {
            spriwia spriwia = this.spr_u2020_;
            if (this.spr_u2020_ != null) {
               spriwia.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }

         this.spr_u2020_ = null;
         this.spr_u2018_ = 0;
         if (i) {
            sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
         }
      }
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   @Override
   public int spr_u2449__u2502_/* $VF was: spr⑉│ */() {
      int i;
      return (i = this.spr_u2020_.spr_u2557__u2243__uFEFF__u2014_/* $VF was: spr╗≃﻿— */()) <= 0 ? sprunha.spr_u2031_ : i;
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u2018_ == 3 || this.spr_u2018_ == 1;
   }

   public void spr_u2587__u2243__uFEFF__u2014_/* $VF was: spr▇≃﻿— */(int i) {
      if (i < -1) {
         throw new sprawja(
            sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("9+ '\"79"),
            sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rV\u0014Z\u0016J\r\u001f\u0010LYS\u001cL\n\u001f\rW\u0018QY\u0012H")
         );
      }

      sprmkha sprmkha = new sprmkha();
      sprmkha.spr_u2026_.spr_u3181__u252C_/* $VF was: sprㆁ┬ */(new sprepia(this));
      sprmkha.spr_u2595__u21C7__uFEFF__u2014_/* $VF was: spr▕⇇﻿— */(spresca.spr_u224B__u2157_/* $VF was: spr≋⅗ */(i, 9));
      sprmkha.spr_u2247__u21C6__uFEFF__u2014_/* $VF was: spr≇⇆﻿— */(false);
      sprmkha.spr_u00A9__u21C7__uFEFF__u2014_/* $VF was: spr©⇇﻿— */(true);
   }

   public sprjria(spriwia spriwia, int i) {
      this(spriwia, i, false);
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (abyte == null) {
         throw new sprkyja(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 8$+'?"));
      }

      if (i >= 0 && i <= sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */()) {
         if (j >= 0 && j <= sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */() - i) {
            spriwia spriwia = this.spr_u2020_;
            if (this.spr_u2020_ == null) {
               throw new sprwdda(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":P\u0017Q\u001c\\\rV\u0016QY\\\u0015P\nZ\u001d"));
            }

            try {
               int k = 0;

               while (j - k > 0) {
                  k += spriwia.spr_u253E__u224B__uFEFF__u2014_/* $VF was: spr┾≋﻿— */(abyte, i + k, j - k, 0);
               }
            } catch (RuntimeException runtimeexception) {
               throw new sprwdda(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a0$6(b+#$.80("), runtimeexception);
            }
         } else {
            throw new sprawja(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("-+$>'9i>+7'm'5!(')1m6%'m1$8(b\"$m 8$+'?"));
         }
      } else {
         throw new sprawja(
            sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016Y\u001fL\u001cKYZ\u0001\\\u001cZ\u001dLYK\u0011ZYL\u0010E\u001c\u001f\u0016YY]\fY\u001fZ\u000b")
         );
      }
   }

   
       private /* synthetic */ void spr_u222C__u215C_() {
           if (this.spr_u203C_) {
               throw new sprofia(sprriia.spr_u233E__u2022_((Object)((Object)this)).spr_u2551__u250C_());
           }
       }

   public static void spr_u00A7__u224C__uFEFF__u2014_(com.spire.presentation.packages.sprjria arg0, java.lang.Object arg1, com.spire.presentation.packages.sprbkha arg2) {
      arg0.spr_u215E__u224C__uFEFF__u2014_((java.lang.Object)(arg1), (com.spire.presentation.packages.sprbkha)(arg2));
      return;
   }

   private void spr_u215E__u224C__uFEFF__u2014_(java.lang.Object arg0, com.spire.presentation.packages.sprbkha arg1) {
      ((com.spire.presentation.packages.sprjria)(this)).spr_u222C__uFEFF__u2014_();
      return;
   }
}
