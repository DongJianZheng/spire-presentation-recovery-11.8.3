package com.spire.presentation.packages;

public class sprrbfa {
   private byte spr_u00A9_;
   private byte spr_u2019_;
   private boolean spr_u00B6_;
   private final byte[] spr_u201C_;
   private byte spr_u2018_;
   private static final int spr_u2020_ = 6;
   private int spr_u2026_;
   private static final int spr_u203C_ = 7;
   private final byte[] spr_u201D_;
   private int spr_u2031_;

   public void spr_u2476__u2026__uFEFF__u2014_/* $VF was: spr⑶…﻿— */(int i) {
      if (i != this.spr_u2520__u2026__uFEFF__u2014_/* $VF was: spr┠…﻿— */()) {
         byte b0 = 0;

         for (int j = i; j > 3; j = i) {
            i >>= 1;
            b0++;
         }

         this.spr_u00A9_ = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) & 248);
         this.spr_u00A9_ = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6));
         this.spr_u00B6_ = true;
      }
   }

   public sprrbfa(int i, int j, byte k, byte l, byte i1) {
      this(new byte[]{71, 73, 70, 56, 57, 97}, i, j, (byte)k, (byte)l, (byte)i1);
   }

   public String spr_u215E__u25A5_/* $VF was: spr⅞▥ */() {
      return sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(this.spr_u201D_, 0, this.spr_u201D_.length);
   }

   public String spr_u2158__u2026__uFEFF__u2014_/* $VF was: spr⅘…﻿— */() {
      return sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(this.spr_u201C_, 0, this.spr_u201C_.length);
   }

   public void spr_u2532__u00AE__uFEFF__u2014_/* $VF was: spr┲®﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2019_, 6)) {
         this.spr_u2019_ = (byte)i;
         this.spr_u00B6_ = true;
      }
   }

   public sprrbfa(byte[] abyte, int i, int j, byte k, byte l, byte i1) {
      if (abyte == null) {
         throw new sprkyja(sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("7$#&0?\u0007.#88$?"));
      }

      if (abyte.length != 6) {
         throw new sprawja(
            sprvxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u001f\u0019\u001d\n\u0004=\u0015\u0019\u0003\u0002\u001f\u0005"),
            sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143!.2?4/q.)*2?=2q}q)(?48\u007f")
         );
      }

      byte[] abyte2 = new byte[3];
      boolean flag1 = true;
      this.spr_u201D_ = abyte2;
      byte[] abyte1 = new byte[3];
      boolean flag = true;
      this.spr_u201C_ = abyte1;
      sprvvja.spr_u215D__u2449__uFEFF__u2014_/* $VF was: spr⅝⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), 3);
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 3, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201C_), 0, 3);
      this.spr_u2026_ = i;
      this.spr_u2031_ = j;
      this.spr_u00A9_ = (byte)k;
      this.spr_u2019_ = (byte)l;
      this.spr_u2018_ = (byte)i1;
   }

   public void spr_u25CF__u00B6__uFEFF__u2014_/* $VF was: spr●¶﻿— */(sprvsea sprvsea) {
      if (sprvsea == null) {
         throw new sprkyja("stream");
      }

      sprvsea.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      sprvsea.spr_u25A1__u00A9_/* $VF was: spr□© */(this.spr_u201D_);
      sprvsea.spr_u25A1__u00A9_/* $VF was: spr□© */(this.spr_u201C_);
      sprvsea.spr_u25A1__u00A9_/* $VF was: spr□© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(this.spr_u2026_));
      sprvsea.spr_u25A1__u00A9_/* $VF was: spr□© */(sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(this.spr_u2031_));
      sprvsea.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u00A9_);
      sprvsea.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2019_);
      sprvsea.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2018_);
      this.spr_u00B6_ = false;
   }

   public void spr_u254B__u2026__uFEFF__u2014_/* $VF was: spr╋…﻿— */(boolean i) {
      if (i != this.spr_u322E__u20DE__u2026__uFEFF__u2014_/* $VF was: spr㈮⃞…﻿— */()) {
         sprrbfa sprrbfa;
         if (i) {
            sprrbfa = this;
            this.spr_u00A9_ = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) | 128);
         } else {
            sprrbfa = this;
            this.spr_u00A9_ = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) & 127);
         }

         sprrbfa.spr_u00B6_ = true;
      }
   }

   public boolean spr_u322D__u20DF__u00B6__uFEFF__u2014_/* $VF was: spr㈭⃟¶﻿— */() {
      return this.spr_u00B6_;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2026_;
   }

   public void spr_u244A__u2026__uFEFF__u2014_/* $VF was: spr⑊…﻿— */(boolean i) {
      if (i != this.spr_u2511__u2026__uFEFF__u2014_/* $VF was: spr┑…﻿— */()) {
         sprrbfa sprrbfa;
         if (i) {
            sprrbfa = this;
            this.spr_u00A9_ = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) | 8);
         } else {
            sprrbfa = this;
            this.spr_u00A9_ = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) & 247);
         }

         sprrbfa.spr_u00B6_ = true;
      }
   }

   public void spr_u232C__u00AE__uFEFF__u2014_/* $VF was: spr⌬®﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2018_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6)) {
         this.spr_u2018_ = (byte)i;
         this.spr_u00B6_ = true;
      }
   }

   public void spr_u2519__u00A7_/* $VF was: spr┙§ */(int i) {
      if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i, 8) != spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2031_, 8)) {
         this.spr_u2031_ = i;
         this.spr_u00B6_ = true;
      }
   }

   public int spr_u2520__u2026__uFEFF__u2014_/* $VF was: spr┠…﻿— */() {
      return 2 << (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) & 7);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = (3 ^ 5) << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u257E__u00AE__uFEFF__u2014_/* $VF was: spr╾®﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2539__u00AE__uFEFF__u2014_/* $VF was: spr┹®﻿— */(), 6)) {
         this.spr_u00A9_ = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) & 143);
         this.spr_u00A9_ = (byte)(
            spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6)
               | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(
                  spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6) & 7) << 4, 9), 6
               )
         );
         this.spr_u00B6_ = true;
      }
   }

   public void spr_u2504__u00A7_/* $VF was: spr┄§ */(int i) {
      if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i, 8) != spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_, 8)) {
         this.spr_u2026_ = i;
         this.spr_u00B6_ = true;
      }
   }

   public byte spr_u257D__u00A9__uFEFF__u2014_/* $VF was: spr╽©﻿— */() {
      return this.spr_u2018_;
   }

   public static byte spr_u215F__u00B6__uFEFF__u2014_/* $VF was: spr⅟¶﻿— */(int i, boolean j, boolean k, byte l) {
      byte b0 = 0;

      for (int i1 = i; i1 > 3; i1 = i) {
         i >>= 1;
         b0++;
      }

      byte b1 = b0;
      if (k) {
         b1 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) | 8);
      }

      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)l), 6) > 7) {
         throw new sprawja(
            sprvxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f\u0007\u001f\u0019\"\u000e\u0003\u0004\u001c\u001e\u0004\u0002\u001f\u0005"),
            sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f9.q(>'>9q948>'$?8$?k<>\"?q)4k8%q{||q90%6.\u007f")
         );
      }

      b1 = (byte)(
         spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6)
            | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)l), 6) << 4, 9), 6)
      );
      if (j) {
         b1 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) | 128);
      }

      return b1;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_;
   }

   public byte spr_u258F__u00A9__uFEFF__u2014_/* $VF was: spr▏©﻿— */() {
      return this.spr_u2019_;
   }

   public boolean spr_u322E__u20DE__u2026__uFEFF__u2014_/* $VF was: spr㈮⃞…﻿— */() {
      return (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) & 128) != 0;
   }

   public static sprrbfa spr_u322E__u20DE__u00B6__uFEFF__u2014_/* $VF was: spr㈮⃞¶﻿— */(sprvsea sprvsea, boolean i) {
      sprvsea.spr_u2155__u00AE__uFEFF__u2014_/* $VF was: spr⅕®﻿— */();
      sprrbfa sprrbfa = null;
      byte[] abyte3 = new byte[6];
      boolean flag1 = true;
      byte[] abyte = abyte3;
      int j;
      if ((j = sprvsea.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte3)) == abyte.length) {
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) == 71
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6) == 73
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[2], 6) == 70
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[3], 6) == 56
            && (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[4], 6) == 57 || spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[4], 6) == 55)
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[5], 6) == 97) {
            byte[] abyte2 = new byte[7];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            if ((j = sprvsea.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte1)) == abyte1.length) {
               int k = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte1, 0);
               int l = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte1, 2);
               byte b0 = abyte1[4];
               byte b1 = abyte1[5];
               byte b2 = abyte1[6];
               sprrbfa = new sprrbfa(abyte, k, l, b0, b1, b2);
            } else if (!i) {
               String s2 = sprvxba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "(\u0011\u0005\u001e\u0004\u0004K\u0014\u000e\u0003\u000e\u0002\u0002\u0011\u0007\u0019\u0011\u0015K\u0014\n\u0004K\u0016\u0019\u001f\u0006P\u0018\u0004\u0019\u0015\n\u001dEP?\u0018\u000e\u0002\u000eP\u0002\u0003K\u001e\u0004\u0004K\u0015\u0005\u001f\u001e\u0017\u0003P\t\t\u001f\u0015\u0018P\u001f\u001fK\u0002\u000e\u0011\u000fP\r\u0002\u0004\u001dEP.\b\u001b\u0015\b\u0004\u000e\u0014QP\u0010@\u0016P\t\t\u001f\u0015\u0018P\t\u0005\u001fP\u0007\u001f\n\u0014\u000e\u0014QP\u0010A\u0016P\t\t\u001f\u0015\u0018"
               );
               Object[] aobject = new Object[2];
               flag1 = true;
               aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1.length);
               aobject[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(j);
               String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
               throw new sprvefa(s1);
            }
         } else if (!i) {
            throw new sprvefa(sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005#4k\u0016\u0002\u0017k'.#88$?k88q%>?q8$;!$#?4/\u007f"));
         }
      } else if (!i) {
         String s3 = sprvxba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "3\n\u001e\u0005\u001f\u001fP\u000f\u0015\u0018\u0015\u0019\u0019\n\u001c\u0002\n\u000eP\u000f\u0011\u001f\u0011K\u0016\u0019\u001f\u0006P\u0018\u0004\u0019\u0015\n\u001dEP?\u0018\u000e\u0002\u000eP\u0002\u0003K\u001e\u0004\u0004K\u0015\u0005\u001f\u001e\u0017\u0003P\t\t\u001f\u0015\u0018P\u001f\u001fK\u0002\u000e\u0011\u000fP\r\u0002\u0004\u001dEP.\b\u001b\u0015\b\u0004\u000e\u0014QP\u0010@\u0016P\t\t\u001f\u0015\u0018P\t\u0005\u001fP\u0007\u001f\n\u0014\u000e\u0014QP\u0010A\u0016P\t\t\u001f\u0015\u0018"
         );
         Object[] aobject1 = new Object[2];
         flag1 = true;
         aobject1[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte.length);
         aobject1[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(j);
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject1);
         throw new sprvefa(s);
      }

      return sprrbfa;
   }

   public boolean spr_u2511__u2026__uFEFF__u2014_/* $VF was: spr┑…﻿— */() {
      return (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) & 8) != 0;
   }

   public byte spr_u2539__u00AE__uFEFF__u2014_/* $VF was: spr┹®﻿— */() {
      return spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u00A9_, 6) & 112) >> 4, 9);
   }
}
