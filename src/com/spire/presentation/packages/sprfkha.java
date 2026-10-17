package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.spraws;
import com.spire.presentation.packages.sprblha;
import com.spire.presentation.packages.sprczha;
import com.spire.presentation.packages.sprgpha;
import com.spire.presentation.packages.sprhzca;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprndda;
import com.spire.presentation.packages.spromha;
import com.spire.presentation.packages.sprpcda;
import com.spire.presentation.packages.sprquca;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprukha;
import com.spire.presentation.packages.sprzaia;
import com.spire.presentation.packages.sprzyaa;
@sprrsa
public class sprfkha extends sprblha {
   public static final int spr_u2026_ = 1200;
   private boolean spr_u203C_;
   public static final int spr_u201D_ = 1201;
   private boolean spr_u2031_;

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u2505__u21C6__uFEFF__u2014_/* $VF was: spr┅⇆﻿— */(abyte, i, j, achar, k);
   }

   @Override
   public sprndda spr_u25A9__u215B_/* $VF was: spr▩⅛ */() {
      return new sprgpha(this.spr_u2031_, this.spr_u252A__u215C_/* $VF was: spr┪⅜ */());
   }

   @Override
   public int spr_u2555__u215C_/* $VF was: spr╕⅜ */(char[] achar, int i, int j, byte[] abyte, int k) {
      if (achar == null) {
         throw new sprkyja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0012I\b["));
      }

      if (abyte == null) {
         throw new sprkyja(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("C0U,R"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j < 0 || j > achar.length - i) {
            throw new sprawja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0012I\bk\u0015]\u0014\\"), spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bS.s(O.D\u0016`;S(X"));
         }

         if (k >= 0 && k <= abyte.length) {
            int l = abyte.length - k;
            if (abyte.length == 0) {
               byte[] abyte1 = new byte[1];
               boolean flag = true;
               abyte = abyte1;
            }

            return this.spr_u233B__u21C7__uFEFF__u2014_/* $VF was: spr⌻⇇﻿— */(achar, i, j, abyte, k, l);
         } else {
            throw new sprawja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0003\\\u001fa\u0014L\u001fP"), spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bS.s(O.D\u0016`;S(X"));
         }
      } else {
         throw new sprawja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0012I\ba\u0014L\u001fP"), spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bS.s(O.D\u0016`;S(X"));
      }
   }

   @Override
   public sprhzca spr_u25A1__u215B_/* $VF was: spr□⅛ */() {
      return new spromha(this.spr_u2031_, this.spr_uFE3B__u215C_/* $VF was: spr︻⅜ */(), null);
   }

   public sprfkha(boolean i, boolean j, boolean k) {
      super(i ? 1201 : 1200);
      sprfkha sprfkha;
      if (k) {
         sprfkha = this;
         Object object = null;
         this.spr_u2556__u215C_/* $VF was: spr╖⅜ */(null, new sprczha());
      } else {
         sprfkha = this;
         this.spr_u2556__u215C_/* $VF was: spr╖⅜ */(null, new sprzaia(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("ￜ")));
      }

      sprfkha.spr_u2031_ = (boolean)i;
      this.spr_u203C_ = (boolean)j;
      if (i) {
         this.spr_u00A7_ = "unicodeFFFE";
         sprfkha = this;
         super.spr_u2026_ = "Unicode (Big-Endian)";
         this.spr_u224B_ = "unicodeFFFE";
         this.spr_u232B_ = false;
         this.spr_uFE34_ = "unicodeFFFE";
      } else {
         this.spr_u00A7_ = "utf-16";
         sprfkha = this;
         super.spr_u2026_ = "Unicode";
         this.spr_u224B_ = "utf-16";
         this.spr_u232B_ = true;
         this.spr_uFE34_ = "utf-16";
      }

      sprfkha.spr_u2042_ = 1200;
   }

   @Override
   public int spr_u232E__u215C_/* $VF was: spr⌮⅜ */(String s) {
      if (s == null) {
         throw new sprkyja("s");
      } else {
         return this.spr_u2505__u2515_/* $VF was: spr┅┕ */(s.length());
      }
   }

   @Override
   public int spr_u2018__u215C_/* $VF was: spr‘⅜ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0012I\b["));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && j <= achar.length - i) {
            return this.spr_u2505__u2515_/* $VF was: spr┅┕ */(j);
         } else {
            throw new sprawja("count", spr_u252D__u215C_/* $VF was: spr┭⅜ */(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";Z\u001dz\u001bF\u001dM%i\bZ\u001bQ")));
         }
      } else {
         throw new sprawja("index", spr_u252D__u215C_/* $VF was: spr┭⅜ */(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bS.s(O.D\u0016`;S(X")));
      }
   }

   @Override
   public byte[] spr_u2529__u215B_/* $VF was: spr┩⅛ */() {
      if (this.spr_u203C_) {
         if (this.spr_u2031_) {
            byte[] abyte1 = new byte[2];
            boolean flag1 = true;
            abyte1[0] = -2;
            abyte1[1] = -1;
            return abyte1;
         } else {
            byte[] abyte = new byte[2];
            boolean flag = true;
            abyte[0] = -1;
            abyte[1] = -2;
            return abyte;
         }
      } else {
         byte[] abyte2 = new byte[0];
         boolean flag2 = true;
         return abyte2;
      }
   }

   public sprfkha(boolean i, boolean j) {
      this((boolean)i, (boolean)j, false);
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("C0U,R"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && j <= abyte.length - i) {
            return new sprquca(this.spr_u2031_, this.spr_u252A__u215C_/* $VF was: spr┪⅜ */()).spr_u2509__u2019_/* $VF was: spr┉’ */(abyte, i, j);
         } else {
            throw new sprawja("count", spr_u252D__u215C_/* $VF was: spr┭⅜ */(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bS.s(O.D\u0016`;S(X")));
         }
      } else {
         throw new sprawja("index", spr_u252D__u215C_/* $VF was: spr┭⅜ */(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";Z\u001dz\u001bF\u001dM%i\bZ\u001bQ")));
      }
   }

   @Override
   public int spr_u322B__u20E1__u215B_/* $VF was: spr㈫⃡⅛ */(String s, int i, int j, byte[] abyte, int k) {
      if (s == null) {
         throw new sprkyja("s");
      }

      char[] achar = sprraia.spr_u2553__u21C6__uFEFF__u2014_/* $VF was: spr╓⇆﻿— */(s);
      return this.spr_u2555__u215C_/* $VF was: spr╕⅜ */(achar, i, j, abyte, k);
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(
            sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0003\\\u001fk\u0015]\u0014\\"), spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("o&OdO,F(U W,\u0001'T$C,SiS,P<H;D-\u000f")
         );
      } else {
         return (int)((i >> 1) + (i & 1) + 1L);
      }
   }

   public sprfkha() {
      this(false, true);
      this.spr_u2031_ = false;
      this.spr_u203C_ = true;
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      if (i < 0) {
         throw new sprawja(
            sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0012I\bk\u0015]\u0014\\"), spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("o&OdO,F(U W,\u0001'T$C,SiS,P<H;D-\u000f")
         );
      } else {
         return (int)(i + 1L) << 1;
      }
   }

   @Override
   public String spr_u252C__u215B_/* $VF was: spr┬⅛ */(byte[] abyte, int i, int j) {
      if (j == 0) {
         return sprraia.spr_u201D_;
      }

      char[] achar1 = new char[this.spr_u2509__u2019_/* $VF was: spr┉’ */(abyte, i, j)];
      boolean flag = true;
      char[] achar = achar1;
      this.spr_u2505__u21C6__uFEFF__u2014_/* $VF was: spr┅⇆﻿— */(abyte, i, j, achar, 0);
      String s = sprraia.spr_u2159__u21C6__uFEFF__u2014_/* $VF was: spr⅙⇆﻿— */(achar);
      Object object = null;
      return s;
   }

   private /* synthetic */ int spr_u2505__u21C6__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, char[] arg3, int arg4) {
        return new sprquca(this.spr_u2031_, this.spr_u252A__u215C_()).spr_u2476__u2018_(arg0, arg1, arg2, arg3, arg4);
    }

   private /* synthetic */ int spr_u2505__u2515_(int arg0) {
        return arg0 * 2;
    }

   private int spr_u233B__u21C7__uFEFF__u2014_(char[] arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5) {
      int recoveredValue0 = this.spr_u2505__u2515_((int)(arg2));
      int recoveredValue1 = recoveredValue0;
      if (!(arg5 >= recoveredValue1)) {
         com.spire.presentation.packages.sprquha recoveredValue6 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprfkha.spr_u252D__u215C_((java.lang.String)((com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(("i\bO%a\u0014[\u000fN\u001cA\u0019A\u001fF\u000e{\nI\u0019M")))))))));
         throw recoveredValue6;
      }
      com.spire.presentation.packages.sprpcda recoveredValue10 = new com.spire.presentation.packages.sprpcda((boolean)((((com.spire.presentation.packages.sprfkha)(this)).spr_u2031_)), (com.spire.presentation.packages.sprwko)((((com.spire.presentation.packages.sprfkha)(this)).spr_uFE3B__u215C_())));
      int recoveredValue11 = ((com.spire.presentation.packages.sprpcda)(recoveredValue10)).spr_u232B__u2019_((char[])(arg0), (int)(arg1), (int)(arg2), (byte[])(arg3), (int)(arg4));
      return (int)(recoveredValue1);
   }
}
